package com.macchanger.unitvmac;

import android.app.ActivityManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class AppMonitorService extends Service {

    private static final String PREFS_NAME = "MacChangerPrefs";
    private static final String KEY_CURRENT_MAC = "current_mac";
    private static final int NOTIFICATION_ID = 1;
    private static final long CHECK_INTERVAL = 1000; // Verificar a cada 1 segundo

    private Timer monitoringTimer;
    private String targetPackage;
    private String currentMac;
    private boolean targetAppWasRunning = false;
    private SharedPreferences preferences;
    private Handler mainHandler;

    @Override
    public void onCreate() {
        super.onCreate();
        preferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        mainHandler = new Handler(Looper.getMainLooper());
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null) {
            targetPackage = intent.getStringExtra("target_package");
            currentMac = intent.getStringExtra("current_mac");
        }

        if (targetPackage == null || targetPackage.isEmpty()) {
            targetPackage = preferences.getString(KEY_CURRENT_MAC, "com.unitv2024.unitv");
        }

        // Criar notificação para foreground service (Android 8+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundNotification();
        }

        // Iniciar monitoramento
        startMonitoring();

        return START_STICKY;
    }

    private void startForegroundNotification() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "mac_changer_channel")
                .setContentTitle("MAC Changer")
                .setContentText("Monitorando " + targetPackage)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setPriority(NotificationCompat.PRIORITY_LOW);

        startForeground(NOTIFICATION_ID, builder.build());
    }

    private void startMonitoring() {
        if (monitoringTimer != null) {
            monitoringTimer.cancel();
        }

        monitoringTimer = new Timer();
        monitoringTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                checkRunningApps();
            }
        }, 0, CHECK_INTERVAL);
    }

    private void checkRunningApps() {
        ActivityManager activityManager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        List<ActivityManager.RunningAppProcessInfo> runningProcesses = activityManager.getRunningAppProcesses();

        boolean targetAppIsRunning = false;

        if (runningProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo processInfo : runningProcesses) {
                if (processInfo.processName.equals(targetPackage)) {
                    targetAppIsRunning = true;
                    break;
                }
            }
        }

        // Se o app foi aberto (transição de não executando para executando)
        if (targetAppIsRunning && !targetAppWasRunning) {
            targetAppWasRunning = true;
            mainHandler.post(this::changeMAC);
        }
        // Se o app foi fechado
        else if (!targetAppIsRunning && targetAppWasRunning) {
            targetAppWasRunning = false;
        }
    }

    private void changeMAC() {
        String newMac = generateRandomMAC(currentMac);

        // Atualizar o MAC armazenado
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(KEY_CURRENT_MAC, newMac);
        editor.apply();

        // Aplicar a mudança de MAC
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
        try {
            // Tentar com ifconfig (método tradicional)
            executeRootCommand("ifconfig wlan0 hw ether " + newMac);

            // Alternativa: tentar com ip link (método mais moderno)
            // executeRootCommand("ip link set wlan0 address " + newMac);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void executeRootCommand(String command) {
        try {
            Process process = Runtime.getRuntime().exec("su");
            java.io.OutputStream os = process.getOutputStream();

            os.write((command + "\n").getBytes());
            os.write("exit\n".getBytes());
            os.flush();
            os.close();

            process.waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (monitoringTimer != null) {
            monitoringTimer.cancel();
            monitoringTimer = null;
        }
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}

