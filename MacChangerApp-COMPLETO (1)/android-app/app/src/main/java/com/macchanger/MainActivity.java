package com.macchanger.unitvmac;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "MacChangerPrefs";
    private static final String KEY_MONITORING_ENABLED = "monitoring_enabled";
    private static final String KEY_CURRENT_MAC = "current_mac";
    private static final String KEY_TARGET_PACKAGE = "target_package";

    private Switch monitoringSwitch;
    private TextView statusTextView;
    private EditText targetPackageEditText;
    private EditText currentMacEditText;
    private Button startButton;
    private Button stopButton;
    private Button changeNowButton;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar SharedPreferences
        preferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // Inicializar views
        monitoringSwitch = findViewById(R.id.monitoring_switch);
        statusTextView = findViewById(R.id.status_text);
        targetPackageEditText = findViewById(R.id.target_package_input);
        currentMacEditText = findViewById(R.id.current_mac_input);
        startButton = findViewById(R.id.start_button);
        stopButton = findViewById(R.id.stop_button);
        changeNowButton = findViewById(R.id.change_now_button);

        // Carregar valores salvos
        loadPreferences();

        // Configurar listeners
        monitoringSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                startMonitoring();
            } else {
                stopMonitoring();
            }
        });

        startButton.setOnClickListener(v -> startMonitoring());
        stopButton.setOnClickListener(v -> stopMonitoring());
        changeNowButton.setOnClickListener(v -> changeMAC());

        // Verificar se o serviço já está em execução
        updateStatus();
    }

    private void loadPreferences() {
        String savedPackage = preferences.getString(KEY_TARGET_PACKAGE, "com.unitv2024.unitv");
        String savedMac = preferences.getString(KEY_CURRENT_MAC, "9c:00:d3:d9:c4:21");
        boolean monitoringEnabled = preferences.getBoolean(KEY_MONITORING_ENABLED, false);

        targetPackageEditText.setText(savedPackage);
        currentMacEditText.setText(savedMac);
        monitoringSwitch.setChecked(monitoringEnabled);
    }

    private void savePreferences() {
        String targetPackage = targetPackageEditText.getText().toString().trim();
        String currentMac = currentMacEditText.getText().toString().trim();

        if (targetPackage.isEmpty() || currentMac.isEmpty()) {
            Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(KEY_TARGET_PACKAGE, targetPackage);
        editor.putString(KEY_CURRENT_MAC, currentMac);
        editor.apply();

        Toast.makeText(this, "Configurações salvas", Toast.LENGTH_SHORT).show();
    }

    private void startMonitoring() {
        savePreferences();

        // Iniciar o serviço de monitoramento
        Intent serviceIntent = new Intent(this, AppMonitorService.class);
        String targetPackage = targetPackageEditText.getText().toString().trim();
        String currentMac = currentMacEditText.getText().toString().trim();

        serviceIntent.putExtra("target_package", targetPackage);
        serviceIntent.putExtra("current_mac", currentMac);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent);
        } else {
            startService(serviceIntent);
        }

        monitoringSwitch.setChecked(true);
        statusTextView.setText("Status: Monitorando...");
        statusTextView.setTextColor(getResources().getColor(android.R.color.holo_green_dark));

        SharedPreferences.Editor editor = preferences.edit();
        editor.putBoolean(KEY_MONITORING_ENABLED, true);
        editor.apply();

        Toast.makeText(this, "Monitoramento iniciado", Toast.LENGTH_SHORT).show();
    }

    private void stopMonitoring() {
        // Parar o serviço
        Intent serviceIntent = new Intent(this, AppMonitorService.class);
        stopService(serviceIntent);

        monitoringSwitch.setChecked(false);
        statusTextView.setText("Status: Parado");
        statusTextView.setTextColor(getResources().getColor(android.R.color.holo_red_dark));

        SharedPreferences.Editor editor = preferences.edit();
        editor.putBoolean(KEY_MONITORING_ENABLED, false);
        editor.apply();

        Toast.makeText(this, "Monitoramento parado", Toast.LENGTH_SHORT).show();
    }

    private void changeMAC() {
        String currentMac = currentMacEditText.getText().toString().trim();
        if (currentMac.isEmpty()) {
            Toast.makeText(this, "Por favor, insira o MAC atual", Toast.LENGTH_SHORT).show();
            return;
        }

        // Executar a mudança de MAC
        String newMac = generateRandomMAC(currentMac);
        currentMacEditText.setText(newMac);

        // Aplicar a mudança
        applyMACChange(newMac);
    }

    private String generateRandomMAC(String baseMac) {
        // Mantém os primeiros 2 octetos (9c:00) e altera os últimos 4
        String[] parts = baseMac.split(":");
        if (parts.length < 6) {
            return baseMac;
        }

        StringBuilder newMac = new StringBuilder();
        // Mantém os 2 primeiros octetos
        newMac.append(parts[0]).append(":").append(parts[1]).append(":");
        // Altera os últimos 4 octetos aleatoriamente
        for (int i = 0; i < 4; i++) {
            int random = (int) (Math.random() * 256);
            newMac.append(String.format("%02x", random));
            if (i < 3) {
                newMac.append(":");
            }
        }

        return newMac.toString();
    }

    private void applyMACChange(String newMac) {
        // Executar comando com acesso root
        try {
            Process process = Runtime.getRuntime().exec("su");
            java.io.OutputStream os = process.getOutputStream();

            // Comando para alterar o MAC usando ifconfig (requer root)
            String command = "ifconfig wlan0 hw ether " + newMac + "\n";
            os.write(command.getBytes());
            os.write("exit\n".getBytes());
            os.flush();
            os.close();

            int exitCode = process.waitFor();
            if (exitCode == 0) {
                Toast.makeText(this, "MAC alterado para: " + newMac, Toast.LENGTH_SHORT).show();
                savePreferences();
            } else {
                Toast.makeText(this, "Erro ao alterar MAC. Verifique se tem acesso root.", Toast.LENGTH_LONG).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Erro: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void updateStatus() {
        // Verificar se o serviço está em execução
        ActivityManager manager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        boolean isServiceRunning = false;

        for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
            if (AppMonitorService.class.getName().equals(service.service.getClassName())) {
                isServiceRunning = true;
                break;
            }
        }

        if (isServiceRunning) {
            statusTextView.setText("Status: Monitorando...");
            statusTextView.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            statusTextView.setText("Status: Parado");
            statusTextView.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStatus();
    }
}

