# Guia Rápido - MAC Changer UniTV

## Instalação em 3 Passos

### 1. Obter o APK
```bash
cd android-app
./gradlew assembleDebug
# O arquivo estará em: app/build/outputs/apk/debug/app-debug.apk
```

### 2. Instalar na TV Box
```bash
adb install app-debug.apk
```

### 3. Configurar e Usar
1. Abra o aplicativo **MAC Changer UniTV**
2. Insira seu **MAC atual** (encontre em Configurações > Sobre > Status)
3. Confirme o **pacote do aplicativo**: `com.unitv2024.unitv`
4. Clique em **"Iniciar"**
5. Abra o **UniTV Free** - o MAC será alterado automaticamente

---

## Comandos Úteis

### Encontrar o MAC Atual
```bash
adb shell getprop ro.boot.serialno
# Ou em Configurações > Sobre > Status
```

### Encontrar o Nome do Pacote do UniTV
```bash
adb shell pm list packages | grep unitv
```

### Verificar se o Serviço está Rodando
```bash
adb shell dumpsys activity services | grep AppMonitorService
```

### Desinstalar o Aplicativo
```bash
adb uninstall com.macchanger.unitvmac
```

---

## Verificação Rápida

| Item | Verificar |
|------|-----------|
| **Android Version** | 5.0 ou superior |
| **Acesso Root** | `adb shell su -c "id"` deve retornar uid=0 |
| **BusyBox** | `adb shell which ifconfig` deve retornar um caminho |
| **Permissões** | Conceder quando solicitado pelo aplicativo |

---

## Troubleshooting Rápido

| Problema | Solução |
|----------|---------|
| Erro de root | Verifique se a TV Box está rooteada com Magisk ou SuperSU |
| MAC não muda | Verifique o nome do pacote com `adb shell pm list packages \| grep unitv` |
| Bateria drena rápido | Aumente `CHECK_INTERVAL` em `AppMonitorService.java` |
| App não inicia | Verifique se Android 5.0+ está instalado |

---

## Próximos Passos

1. **Leia a documentação completa**: `DOCUMENTACAO.md`
2. **Customize o aplicativo**: Edite `AppMonitorService.java` para ajustar comportamentos
3. **Teste a alteração manual**: Use o botão "Alterar MAC Agora" para verificar se funciona

---

**Dúvidas?** Consulte a seção de "Solução de Problemas" em `DOCUMENTACAO.md`

