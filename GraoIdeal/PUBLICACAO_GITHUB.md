# 🚀 Guia de Publicação no GitHub

## Passo a Passo para Publicar o Projeto

### 1. Criar Repositório no GitHub

1. Acesse [github.com](https://github.com)
2. Faça login na sua conta
3. Clique no botão **"+"** no canto superior direito
4. Selecione **"New repository"**
5. Configure:
   - **Repository name**: `GraoIdeal`
   - **Description**: `☕ App Android de recomendação de café - AP2 Programação Mobile`
   - **Public** (selecionado)
   - ❌ NÃO marque "Add a README file" (já temos um)
   - ❌ NÃO adicione .gitignore (Android Studio já cria)
6. Clique em **"Create repository"**

### 2. Inicializar Git Local

Abra o Terminal no Android Studio (Alt+F12) e execute:

```powershell
# Navegar até a pasta do projeto (se necessário)
cd C:\Users\User\AndroidStudioProjects\GraoIdeal

# Inicializar repositório Git
git init

# Adicionar todos os arquivos
git add .

# Fazer primeiro commit
git commit -m "🎉 Initial commit: Grão Ideal - Coffee Recommendation App"
```

### 3. Conectar ao GitHub

```powershell
# Adicionar repositório remoto (substitua SEU-USUARIO)
git remote add origin https://github.com/SEU-USUARIO/GraoIdeal.git

# Verificar se foi adicionado
git remote -v

# Fazer push do código
git branch -M main
git push -u origin main
```

### 4. Verificar no GitHub

1. Acesse `https://github.com/SEU-USUARIO/GraoIdeal`
2. Verifique se o README.md está sendo exibido
3. Confirme que todos os arquivos estão lá

---

## 📸 Adicionar Screenshots

### Opção 1: Durante Apresentação
1. Execute o app no emulador/dispositivo
2. Tire screenshots de cada tela
3. Salve em `GraoIdeal/screenshots/`
4. Adicione ao README.md

### Opção 2: Criar Pasta Screenshots Agora

```powershell
# Criar pasta
mkdir screenshots

# Depois de tirar os prints, adicionar ao Git
git add screenshots/
git commit -m "📸 Add app screenshots"
git push
```

### Telas para Capturar:
- ✅ Welcome (MainActivity)
- ✅ Pergunta 1 - Intensidade (Fragment)
- ✅ Pergunta 2 - Leite (CheckBoxes)
- ✅ Pergunta 3 - Doçura (SeekBar)
- ✅ Pergunta 4 - Horário/Ocasião (Spinner + Switch)
- ✅ Resultado - Cappuccino (exemplo)
- ✅ Compartilhar (Intent chooser)
- ✅ Email (Intent email)

---

## 📝 Atualizar README com Screenshots

Após adicionar as imagens, edite o README.md:

```markdown
## 📸 Screenshots

### Tela de Boas-Vindas
![Welcome Screen](screenshots/welcome.png)

### Pergunta 1 - Intensidade
![Question 1](screenshots/question1.png)

### Pergunta 2 - Preferência de Leite
![Question 2](screenshots/question2.png)

### Pergunta 3 - Nível de Doçura
![Question 3](screenshots/question3.png)

### Pergunta 4 - Horário e Ocasião
![Question 4](screenshots/question4.png)

### Resultado - Cappuccino
![Result](screenshots/result.png)

### Compartilhamento
![Share Intent](screenshots/share.png)
```

Depois:
```powershell
git add README.md
git commit -m "📝 Update README with screenshots"
git push
```

---

## 🎓 Para Apresentação

### Link do Repositório
Após publicar, copie o link:
```
https://github.com/SEU-USUARIO/GraoIdeal
```

### Durante Apresentação Oral:
1. **Demonstração ao vivo** (2-3 min):
   - Execute o app
   - Mostre o fluxo completo do quiz
   - Demonstre as Intents implícitas
   - Mostre o Fragment funcionando

2. **Explicação técnica** (2-3 min):
   - Mostre o código de uma Activity
   - Explique o algoritmo de recomendação
   - Mostre o AndroidManifest.xml
   - Destaque as Intents implícitas

3. **Apresente o GitHub** (1 min):
   - Mostre o repositório online
   - Destaque o README.md
   - Mostre a estrutura do projeto

---

## ✅ Checklist de Entrega

### Antes da Apresentação:
- [ ] Código publicado no GitHub
- [ ] README.md completo
- [ ] Screenshots do app
- [ ] App testado e funcionando
- [ ] Link do GitHub copiado

### Durante Apresentação:
- [ ] Demonstrar app funcionando
- [ ] Mostrar código-fonte
- [ ] Explicar decisões técnicas
- [ ] Apresentar repositório GitHub

---

## 🔗 Links Úteis

- **Seu Repositório**: `https://github.com/SEU-USUARIO/GraoIdeal`
- **GitHub Help**: https://docs.github.com/pt
- **Android Documentation**: https://developer.android.com/
- **Kotlin Documentation**: https://kotlinlang.org/docs/

---

## 💡 Dicas para Apresentação

### Pontos Fortes para Destacar:
1. ✅ **6 telas** (excede requisito de 5)
2. ✅ **9 Views diferentes** (excede requisito de 5)
3. ✅ **3 Intents implícitas** (Share, Web, Email)
4. ✅ **Java 21 LTS** (versão mais moderna)
5. ✅ **Algoritmo inteligente** de recomendação
6. ✅ **Fragment funcional** implementado
7. ✅ **Design coerente** com tema de café
8. ✅ **Validações** de input

### Estrutura Sugerida (5-7 min):
1. **Introdução** (30s)
   - Nome do app e propósito
   - Demonstração rápida do fluxo

2. **Requisitos Técnicos** (2 min)
   - Mostrar as 6 telas
   - Demonstrar Fragment
   - Executar Intents implícitas
   - Mostrar Views diferentes

3. **Código** (2 min)
   - MainActivity (Intent explícita)
   - ResultActivity (Intents implícitas)
   - Algoritmo de recomendação

4. **GitHub** (1 min)
   - Mostrar repositório
   - README.md
   - Estrutura organizada

5. **Conclusão** (30s)
   - Resumo dos diferenciais
   - Q&A

---

## 🎯 Comando Resumido

Se já tem Git configurado:

```powershell
cd C:\Users\User\AndroidStudioProjects\GraoIdeal
git init
git add .
git commit -m "🎉 Initial commit: Grão Ideal Coffee App"
git remote add origin https://github.com/SEU-USUARIO/GraoIdeal.git
git branch -M main
git push -u origin main
```

**Pronto! Projeto publicado! 🚀**

---

## 📧 Se Tiver Problemas

### Erro: "remote origin already exists"
```powershell
git remote remove origin
git remote add origin https://github.com/SEU-USUARIO/GraoIdeal.git
```

### Erro: Authentication
- Use GitHub Desktop (mais fácil)
- OU configure Personal Access Token

### Arquivos Grandes
O `.gitignore` do Android já ignora:
- `build/`
- `.gradle/`
- `.idea/`
- `local.properties`

---

**Boa sorte na apresentação! 🍀☕**
