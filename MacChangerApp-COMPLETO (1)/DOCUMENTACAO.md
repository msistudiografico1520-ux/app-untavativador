# MAC Changer UniTV - Documentação Completa

## Visão Geral

O **MAC Changer UniTV** é um aplicativo Android desenvolvido especificamente para **TV Box** que monitora a abertura do aplicativo **UniTV Free** e altera automaticamente os **últimos 4 dígitos do endereço MAC** do dispositivo de forma aleatória sempre que o app é aberto.

Este sistema foi projetado para contornar restrições baseadas em endereço MAC que alguns serviços de streaming podem implementar.

---

## Requisitos do Sistema

### Hardware
- **TV Box Android** com processador ARM (ARMv7 ou ARMv8)
- Mínimo de 512 MB de RAM
- Mínimo de 50 MB de espaço livre no armazenamento

### Software
- **Android 5.0 (API 21)** ou superior
- **Acesso Root** (obrigatório para modificar o endereço MAC)
- **Aplicativo UniTV Free** instalado

### Permissões Necessárias
O aplicativo requer as seguintes permissões:
- `INTERNET` - Para comunicação de rede
- `ACCESS_NETWORK_STATE` - Para verificar estado da rede
- `CHANGE_NETWORK_STATE` - Para alterar configurações de rede
- `GET_TASKS` - Para monitorar aplicativos em execução
- `QUERY_ALL_PACKAGES` - Para listar todos os pacotes instalados

---

## Instalação

### Passo 1: Preparar o Arquivo APK

1. Compile o projeto Android usando Android Studio ou Gradle:
   ```bash
   cd android-app
   ./gradlew assembleDebug
   ```

2. O arquivo APK será gerado em:
   ```
   app/build/outputs/apk/debug/app-debug.apk
   ```

### Passo 2: Transferir para a TV Box

Existem várias formas de transferir o APK para sua TV Box:

#### Opção A: Via ADB (Android Debug Bridge)
1. Conecte a TV Box ao computador via USB ou pela rede
2. Ative o modo de depuração (Developer Mode) na TV Box
3. Execute o comando:
   ```bash
   adb install app-debug.apk
   ```

#### Opção B: Via Navegador
1. Coloque o arquivo APK em um servidor web ou compartilhamento de arquivos
2. Abra um navegador na TV Box e baixe o arquivo
3. Use um gerenciador de arquivos para instalar o APK

#### Opção C: Via Pendrive
1. Copie o arquivo APK para um pendrive formatado em FAT32
2. Conecte o pendrive à TV Box
3. Use o gerenciador de arquivos para instalar o APK

### Passo 3: Conceder Permissões de Root

Após a instalação, o aplicativo solicitará acesso root. Você deve:

1. Abrir o aplicativo **MAC Changer UniTV**
2. Quando solicitado, permitir o acesso root (geralmente aparece um prompt do SuperUser ou Magisk)
3. Confirmar as permissões

---

## Como Usar

### Interface Principal

A interface do aplicativo é dividida em três seções principais:

#### 1. Seção de Status
- **Status Atual**: Mostra se o monitoramento está ativo ou parado
- **Switch de Monitoramento**: Liga/desliga o monitoramento com um toque

#### 2. Seção de Configurações
- **Pacote do Aplicativo**: Nome do pacote do app a ser monitorado (padrão: `com.unitv2024.unitv`)
- **Endereço MAC Atual**: Seu endereço MAC atual (padrão: `9c:00:d3:d9:c4:21`)

#### 3. Seção de Controles
- **Botão Iniciar**: Inicia o monitoramento
- **Botão Parar**: Para o monitoramento
- **Botão Alterar MAC Agora**: Altera o MAC imediatamente (útil para testes)

### Fluxo de Uso

1. **Abra o aplicativo MAC Changer UniTV** na sua TV Box
2. **Verifique o endereço MAC atual** no campo "Endereço MAC Atual"
   - Se não souber, você pode encontrá-lo em Configurações > Sobre > Status
3. **Confirme o pacote do aplicativo** (padrão: `com.unitv2024.unitv`)
   - Se usar uma versão diferente do UniTV, altere o nome do pacote
4. **Clique em "Iniciar"** ou **ative o switch de monitoramento**
5. **Abra o aplicativo UniTV Free**
   - O MAC será alterado automaticamente
   - Uma notificação será exibida confirmando a mudança
6. **Verifique o novo endereço MAC** em Configurações > Sobre > Status

---

## Configuração Avançada

### Alterar o Pacote Monitorado

Se você estiver usando uma versão diferente do UniTV ou quiser monitorar outro aplicativo:

1. Abra o aplicativo MAC Changer UniTV
2. No campo **"Pacote do Aplicativo"**, altere para o nome do pacote desejado
3. Clique em **"Iniciar"** para aplicar a mudança

### Encontrar o Nome do Pacote de um Aplicativo

Se não souber o nome do pacote exato do seu aplicativo:

1. **Método 1 - Usando Terminal (requer root)**:
   ```bash
   su
   pm list packages | grep unitv
   ```

2. **Método 2 - Usando Aplicativo de Terceiros**:
   - Instale um aplicativo como "Package Name Viewer" ou "App Inspector"
   - Procure pelo aplicativo desejado e veja seu nome de pacote

3. **Método 3 - Via ADB**:
   ```bash
   adb shell pm list packages | grep unitv
   ```

### Alterar o Intervalo de Verificação

Para modificar a frequência de verificação de aplicativos abertos, edite o arquivo `AppMonitorService.java`:

```java
private static final long CHECK_INTERVAL = 1000; // Em milissegundos (1000 = 1 segundo)
```

Valores recomendados:
- `500` - Verificação muito frequente (mais bateria consumida)
- `1000` - Verificação padrão (recomendado)
- `2000` - Verificação menos frequente (menos bateria consumida)

---

## Solução de Problemas

### Problema: "Erro ao alterar MAC. Verifique se tem acesso root."

**Causa**: O aplicativo não conseguiu obter acesso root.

**Solução**:
1. Verifique se a TV Box está realmente rooteada
2. Tente usar um gerenciador de root como Magisk ou SuperSU
3. Reinicie a TV Box e tente novamente
4. Verifique se o BusyBox está instalado (necessário para o comando `ifconfig`)

### Problema: O MAC não está sendo alterado

**Causa**: O nome do pacote pode estar incorreto.

**Solução**:
1. Verifique o nome exato do pacote do UniTV Free
2. Use um dos métodos acima para encontrar o nome correto
3. Altere o campo "Pacote do Aplicativo" com o nome correto
4. Reinicie o monitoramento

### Problema: O aplicativo está consumindo muita bateria

**Causa**: O intervalo de verificação está muito curto.

**Solução**:
1. Aumente o valor de `CHECK_INTERVAL` em `AppMonitorService.java`
2. Recompile o aplicativo com o novo valor
3. Reinstale o APK

### Problema: A notificação não aparece

**Causa**: Notificações podem estar desativadas para o aplicativo.

**Solução**:
1. Vá para Configurações > Aplicativos > MAC Changer UniTV
2. Ative as notificações
3. Reinicie o aplicativo

---

## Estrutura do Projeto

```
MacChangerApp/
├── android-app/
│   ├── app/
│   │   ├── src/
│   │   │   ├── main/
│   │   │   │   ├── java/com/macchanger/
│   │   │   │   │   ├── MainActivity.java          # Atividade principal
│   │   │   │   │   ├── AppMonitorService.java     # Serviço de monitoramento
│   │   │   │   │   └── AppChangeReceiver.java     # Receptor de broadcast
│   │   │   │   ├── res/
│   │   │   │   │   ├── layout/
│   │   │   │   │   │   └── activity_main.xml      # Layout da interface
│   │   │   │   │   ├── values/
│   │   │   │   │   │   ├── strings.xml            # Strings da aplicação
│   │   │   │   │   │   ├── colors.xml             # Cores
│   │   │   │   │   │   └── styles.xml             # Estilos
│   │   │   │   │   └── drawable/
│   │   │   │   │       ├── card_background.xml
│   │   │   │   │       ├── button_primary.xml
│   │   │   │   │       └── ... (outros drawables)
│   │   │   │   └── AndroidManifest.xml            # Configuração do app
│   │   │   └── test/
│   │   │       └── java/com/macchanger/
│   │   │           ├── MACGeneratorTest.java      # Testes de geração de MAC
│   │   │           └── AppDetectionTest.java      # Testes de detecção
│   │   ├── build.gradle                           # Configuração do módulo
│   │   └── proguard-rules.pro
│   ├── build.gradle                               # Configuração do projeto
│   ├── settings.gradle
│   └── gradle.properties
└── DOCUMENTACAO.md                                # Este arquivo
```

---

## Componentes Principais

### MainActivity.java
Atividade principal que fornece a interface do usuário para:
- Iniciar/parar o monitoramento
- Configurar o pacote do aplicativo e MAC
- Alterar o MAC manualmente
- Exibir o status do serviço

### AppMonitorService.java
Serviço em background que:
- Monitora continuamente os aplicativos em execução
- Detecta quando o aplicativo alvo é aberto
- Gera um novo MAC aleatório
- Aplica a mudança usando comandos root

### AppChangeReceiver.java
Receptor de broadcast que:
- Detecta instalação/remoção de aplicativos
- Pode ser usado para lógica adicional de detecção

---

## Algoritmo de Geração de MAC

O aplicativo utiliza o seguinte algoritmo para gerar novos endereços MAC:

1. **Mantém os primeiros 2 octetos** do MAC original (ex: `9c:00`)
2. **Gera aleatoriamente os últimos 4 octetos** (ex: `a1:b2:c3:d4`)
3. **Resultado final**: `9c:00:a1:b2:c3:d4`

Este método garante que o dispositivo mantenha uma identidade parcial enquanto muda frequentemente para contornar restrições.

---

## Segurança e Privacidade

### Considerações Importantes

1. **Acesso Root**: O aplicativo requer acesso root para funcionar. Isso significa que você está dando ao aplicativo permissão para fazer mudanças de baixo nível no sistema.

2. **Permissões**: O aplicativo solicita permissões para acessar informações de rede e monitorar aplicativos em execução.

3. **Dados Armazenados**: O aplicativo armazena localmente:
   - Nome do pacote monitorado
   - Endereço MAC atual
   - Status do monitoramento

4. **Sem Conexão de Internet**: O aplicativo não envia dados para servidores remotos.

---

## Compilação Personalizada

Se você quiser compilar o aplicativo com suas próprias configurações:

### Pré-requisitos
- Android Studio 2022.1 ou superior
- Android SDK 33 (ou superior)
- Java Development Kit (JDK) 11 ou superior

### Passos

1. **Abra o projeto em Android Studio**:
   ```bash
   cd android-app
   ```

2. **Sincronize as dependências**:
   - Clique em "Sync Now" quando solicitado

3. **Configure o pacote**:
   - Edite `android-app/app/build.gradle`
   - Altere `applicationId` para seu pacote personalizado

4. **Compile o APK**:
   - Clique em "Build" > "Build Bundle(s) / APK(s)" > "Build APK(s)"
   - Ou use o terminal:
     ```bash
     ./gradlew assembleDebug
     ```

5. **Localize o APK**:
   ```
   app/build/outputs/apk/debug/app-debug.apk
   ```

---

## Suporte e Contribuições

### Relatando Problemas

Se encontrar algum problema:

1. Verifique a seção "Solução de Problemas" acima
2. Verifique se sua TV Box atende aos requisitos mínimos
3. Tente reinstalar o aplicativo
4. Reinicie a TV Box

### Personalizações Futuras

Possíveis melhorias para versões futuras:

- Interface gráfica melhorada
- Suporte para múltiplos aplicativos
- Agendamento de mudanças de MAC
- Histórico de MACs alterados
- Integração com gerenciadores de root (Magisk, SuperSU)

---

## Licença

Este projeto é fornecido como está, sem garantias. Use por sua conta e risco.

---

## Changelog

### Versão 1.0 (Inicial)
- Monitoramento de aplicativos em background
- Geração aleatória de MAC
- Interface de controle simples
- Suporte para Android 5.0+

---

## Contato e Suporte

Para dúvidas ou sugestões sobre este projeto, entre em contato com o desenvolvedor ou consulte a documentação técnica incluída.

---

**Última atualização**: Outubro de 2025

**Desenvolvido por**: Manus AI

**Versão do Documento**: 1.0

