# 🚀 Como Usar Este Repositório para Compilar o APK

## Opção 1: Usar GitHub Actions (Recomendado - Automático)

### Passo 1: Criar uma Conta GitHub
1. Acesse https://github.com
2. Clique em "Sign up"
3. Preencha os dados e confirme o email

### Passo 2: Fazer Upload do Projeto
1. Clique em "+" no canto superior direito
2. Selecione "New repository"
3. Nome: `MacChangerApp`
4. Descrição: `Aplicativo Android para alterar MAC automaticamente`
5. Clique em "Create repository"

### Passo 3: Upload dos Arquivos
```bash
git clone https://github.com/SEU_USUARIO/MacChangerApp.git
cd MacChangerApp
# Copie todos os arquivos do projeto aqui
git add .
git commit -m "Initial commit"
git push origin main
```

### Passo 4: Compilação Automática
1. Vá para a aba "Actions" no seu repositório
2. Clique em "Build APK"
3. Aguarde a compilação (2-5 minutos)
4. Clique em "Artifacts" para baixar o APK

---

## Opção 2: Compilar Localmente (Se Preferir)

### Pré-requisitos
- Java JDK 11+
- Android SDK (ou Android Studio)

### Passos
```bash
cd android-app
./gradlew assembleDebug
```

O APK será gerado em:
```
app/build/outputs/apk/debug/app-debug.apk
```

---

## 📱 Instalar na TV Box

Após obter o APK:

```bash
adb install app-debug.apk
```

---

## ❓ Dúvidas?

Consulte a documentação completa em `DOCUMENTACAO.md`
