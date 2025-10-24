# MAC Changer UniTV

Um aplicativo Android para TV Box que monitora a abertura do **UniTV Free** e altera automaticamente os últimos 4 dígitos do endereço MAC de forma aleatória.

## 🎯 Características

- ✅ Monitora a abertura do aplicativo UniTV Free em tempo real
- ✅ Altera automaticamente os últimos 4 dígitos do MAC de forma aleatória
- ✅ Interface simples e intuitiva
- ✅ Serviço em background com notificação
- ✅ Suporta Android 5.0+
- ✅ Requer acesso root (necessário para modificar MAC)

## 📋 Requisitos

- **TV Box Android** com Android 5.0 (API 21) ou superior
- **Acesso Root** na TV Box
- **UniTV Free** instalado
- Mínimo 50 MB de espaço livre

## 🚀 Instalação Rápida

### 1. Compilar o APK
```bash
cd android-app
./gradlew assembleDebug
```

### 2. Instalar na TV Box
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

### 3. Usar o Aplicativo
1. Abra **MAC Changer UniTV**
2. Insira seu MAC atual
3. Clique em **"Iniciar"**
4. Abra o **UniTV Free** - o MAC será alterado automaticamente

## 📚 Documentação

- **[DOCUMENTACAO.md](DOCUMENTACAO.md)** - Documentação completa com instruções detalhadas
- **[GUIA_RAPIDO.md](GUIA_RAPIDO.md)** - Guia rápido para instalação e uso

## 🏗️ Estrutura do Projeto

```
android-app/
├── app/
│   ├── src/main/
│   │   ├── java/com/macchanger/
│   │   │   ├── MainActivity.java           # Interface principal
│   │   │   └── AppMonitorService.java      # Serviço de monitoramento
│   │   ├── res/
│   │   │   ├── layout/activity_main.xml    # Layout da UI
│   │   │   ├── values/                     # Strings, cores, estilos
│   │   │   └── drawable/                   # Elementos visuais
│   │   └── AndroidManifest.xml             # Configuração do app
│   └── build.gradle                        # Dependências
├── build.gradle                            # Configuração do projeto
└── settings.gradle
```

## 🔧 Configuração

### Alterar o Pacote Monitorado
Edite `AppMonitorService.java` e altere:
```java
private String targetPackage = "com.unitv2024.unitv"; // Altere aqui
```

### Ajustar Intervalo de Verificação
Em `AppMonitorService.java`:
```java
private static final long CHECK_INTERVAL = 1000; // Em milissegundos
```

## 🐛 Solução de Problemas

### Erro: "Erro ao alterar MAC"
- Verifique se a TV Box está rooteada
- Instale BusyBox se não estiver disponível
- Tente usar Magisk ou SuperSU para gerenciar root

### MAC não está sendo alterado
- Verifique o nome exato do pacote do UniTV Free
- Use: `adb shell pm list packages | grep unitv`
- Atualize o campo "Pacote do Aplicativo" no app

### Bateria drena rápido
- Aumente o valor de `CHECK_INTERVAL`
- Recompile e reinstale o APK

## 📱 Compatibilidade

| Versão Android | Suporte |
|---|---|
| 5.0 - 6.0 | ✅ Suportado |
| 7.0 - 8.0 | ✅ Suportado |
| 9.0 - 10.0 | ✅ Suportado |
| 11.0+ | ✅ Suportado |

## 🔐 Segurança

- O aplicativo requer acesso root para funcionar
- Não envia dados para servidores remotos
- Armazena configurações localmente apenas
- Permissões solicitadas: INTERNET, ACCESS_NETWORK_STATE, CHANGE_NETWORK_STATE, GET_TASKS, QUERY_ALL_PACKAGES

## 📝 Licença

Este projeto é fornecido como está, sem garantias.

## 🤝 Contribuições

Sugestões e melhorias são bem-vindas!

## 📞 Suporte

Para dúvidas ou problemas:
1. Consulte a [DOCUMENTACAO.md](DOCUMENTACAO.md)
2. Verifique a seção de "Solução de Problemas"
3. Tente os comandos de troubleshooting em [GUIA_RAPIDO.md](GUIA_RAPIDO.md)

---

**Desenvolvido com ❤️ por Manus AI**

**Versão**: 1.0  
**Última atualização**: Outubro de 2025

