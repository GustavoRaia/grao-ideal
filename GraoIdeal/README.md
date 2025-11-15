# ☕ Grão Ideal - Aplicativo de Recomendação de Café

## 📱 Sobre o Projeto

**Grão Ideal** é um aplicativo Android interativo desenvolvido em Kotlin que ajuda os usuários a descobrirem qual tipo de café ideal combina com suas preferências pessoais. Através de um quiz intuitivo de 4 perguntas, o app analisa as respostas e recomenda a bebida de café perfeita, desde um espresso intenso até um affogato especial.

Desenvolvido como projeto acadêmico para a disciplina de Programação Mobile, o app demonstra domínio técnico da plataforma Android, incluindo navegação entre telas, uso de Fragments, diversos tipos de Views e integração com Intents implícitas.

---

## ✨ Funcionalidades

### Quiz Interativo
- **6 Telas Distintas**: Welcome, 4 perguntas e tela de resultado
- **Fragment Implementado**: Tela da primeira pergunta utiliza Fragment para demonstrar modularidade
- **Navegação Fluida**: Transições suaves entre Activities usando Intents explícitas
- **Interface Personalizada**: Design temático de café com paleta de cores marrom/creme

### Tipos de Café Recomendados
O app recomenda entre 8 tipos diferentes de café:
- ☕ **Espresso** - Para quem aprecia intensidade pura
- ☕ **Americano** - Suave e prolongado
- ☕ **Cappuccino** - Equilíbrio perfeito
- ☕ **Latte** - Cremoso e suave
- ☕ **Macchiato** - Intenso com um toque de espuma
- ☕ **Mocha** - Doce com chocolate
- ☕ **Flat White** - Forte e aveludado
- ☕ **Affogato** - Sobremesa especial com sorvete

### Intents Implícitas (3 implementadas)
1. **Compartilhar** - Compartilha o resultado em redes sociais e apps de mensagem
2. **Saiba Mais** - Abre navegador web com informações do café (Wikipedia)
3. **Contato** - Envia email com pré-preenchimento de assunto e corpo

---

## 🛠️ Tecnologias e Requisitos Atendidos

### Estrutura e Navegação ✅
- [x] **6 Activities**: MainActivity, QuestionOne, QuestionTwo, QuestionThree, QuestionFour, ResultActivity
- [x] **1 Fragment**: IntensityFragment (pergunta 1)
- [x] **Intents Explícitas**: Navegação entre todas as telas do quiz
- [x] **Intents Implícitas**: Share (ACTION_SEND), Web (ACTION_VIEW), Email (ACTION_SENDTO)

### Views Implementadas (9 tipos diferentes) ✅
1. **TextView** - Títulos, descrições e labels
2. **Button** - Navegação e ações
3. **ImageView** - Ícones decorativos
4. **RadioButton/RadioGroup** - Seleção de intensidade (Pergunta 1)
5. **CheckBox** - Preferência de leite (Pergunta 2)
6. **SeekBar** - Nível de doçura (Pergunta 3)
7. **Spinner** - Horário do café (Pergunta 4)
8. **Switch** - Ocasião especial (Pergunta 4)
9. **ScrollView** - Tela de resultado com scroll

### Configurações Técnicas
- **Linguagem**: Kotlin
- **Java Runtime**: Java 21 LTS ✅
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 36
- **Android Gradle Plugin**: 8.13.1
- **Kotlin**: 2.0.21

---

## 📂 Estrutura do Projeto

```
GraoIdeal/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/graoideal/
│   │   │   │   ├── MainActivity.kt              # Tela de boas-vindas
│   │   │   │   ├── QuestionOneActivity.kt       # Pergunta 1 (com Fragment)
│   │   │   │   ├── IntensityFragment.kt         # Fragment da intensidade
│   │   │   │   ├── QuestionTwoActivity.kt       # Pergunta 2 (leite)
│   │   │   │   ├── QuestionThreeActivity.kt     # Pergunta 3 (doçura)
│   │   │   │   ├── QuestionFourActivity.kt      # Pergunta 4 (horário)
│   │   │   │   └── ResultActivity.kt            # Resultado final
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml
│   │   │   │   │   ├── activity_question_one.xml
│   │   │   │   │   ├── fragment_intensity.xml
│   │   │   │   │   ├── activity_question_two.xml
│   │   │   │   │   ├── activity_question_three.xml
│   │   │   │   │   ├── activity_question_four.xml
│   │   │   │   │   └── activity_result.xml
│   │   │   │   ├── values/
│   │   │   │   │   ├── strings.xml             # Todas as strings do app
│   │   │   │   │   ├── colors.xml              # Paleta de cores tema café
│   │   │   │   │   └── themes.xml
│   │   │   └── AndroidManifest.xml             # Registro de Activities
│   └── build.gradle.kts                         # Java 21 configurado
├── gradle/
│   └── libs.versions.toml
└── README.md                                     # Este arquivo
```

---

## 🚀 Como Executar

### Pré-requisitos
- **Android Studio** (Ladybug 2024.2.1 ou superior)
- **JDK 21** (configurado automaticamente pelo Android Studio)
- **Dispositivo Android** (físico ou emulador) com Android 7.0+ (API 24+)

### Passos para Execução

1. **Clone o repositório**
   ```bash
   git clone https://github.com/seu-usuario/GraoIdeal.git
   cd GraoIdeal
   ```

2. **Abra no Android Studio**
   - File → Open → Selecione a pasta `GraoIdeal`
   - Aguarde o Gradle Sync completar

3. **Configure o emulador ou dispositivo**
   - **Emulador**: Tools → Device Manager → Create Device
   - **Dispositivo físico**: Habilite "Opções do desenvolvedor" e "Depuração USB"

4. **Execute o aplicativo**
   - Clique no botão ▶ **Run** (ou Shift+F10)
   - Selecione o dispositivo/emulador
   - Aguarde a instalação e abertura automática

5. **Use o app!**
   - Toque em "Começar Quiz"
   - Responda as 4 perguntas sobre suas preferências
   - Veja sua recomendação de café personalizada
   - Experimente compartilhar o resultado!

---

## 🎯 Fluxo de Navegação

```
┌─────────────────┐
│  MainActivity   │  ← Tela inicial com botão "Começar Quiz"
│  (Welcome)      │
└────────┬────────┘
         │ Intent explícita
         ▼
┌─────────────────┐
│ QuestionOne     │  ← Pergunta 1: Intensidade (RadioButtons)
│ + Fragment      │     Usa IntensityFragment
└────────┬────────┘
         │ Intent explícita + extra "intensity"
         ▼
┌─────────────────┐
│ QuestionTwo     │  ← Pergunta 2: Preferência de leite (CheckBoxes)
└────────┬────────┘
         │ Intent explícita + extras anteriores
         ▼
┌─────────────────┐
│ QuestionThree   │  ← Pergunta 3: Doçura (SeekBar)
└────────┬────────┘
         │ Intent explícita + extras anteriores
         ▼
┌─────────────────┐
│ QuestionFour    │  ← Pergunta 4: Horário + Ocasião (Spinner + Switch)
└────────┬────────┘
         │ Intent explícita + todos os extras
         ▼
┌─────────────────┐
│ ResultActivity  │  ← Resultado personalizado + 4 botões:
│                 │     • Compartilhar (Intent implícita SEND)
│                 │     • Saiba Mais (Intent implícita VIEW)
│                 │     • Contato (Intent implícita SENDTO)
│                 │     • Refazer Quiz (volta ao início)
└─────────────────┘
```

---

## 🧮 Lógica de Recomendação

O algoritmo analisa as respostas do usuário seguindo esta hierarquia:

### 1. Ocasião Especial
- Se `Switch` ativado → **Affogato** (sobremesa especial)

### 2. Intensidade Forte
- Sem leite → **Espresso**
- Com espuma → **Macchiato**
- Pouco leite → **Flat White**
- Muito leite → **Cappuccino**

### 3. Intensidade Leve
- Sem leite → **Americano**
- Muito leite → **Latte**
- Doce → **Mocha**
- Outros casos → **Latte**

### 4. Intensidade Média (Balanceada)
- Doce + com leite → **Mocha**
- Espuma/pouco leite → **Cappuccino**
- Muito leite → **Latte**
- Sem leite → **Americano**
- Padrão → **Cappuccino**

Cada resultado inclui:
- **Nome do café** em destaque
- **Descrição personalizada** explicando o porquê da escolha
- **Opções de compartilhamento** e aprendizado

---

## 📸 Screenshots

### Tela de Boas-Vindas
- Design clean com ícone de café
- Título e subtítulo explicativo
- Botão "Começar Quiz" em destaque

### Pergunta 1 - Intensidade (Fragment)
- RadioButtons para escolha única
- Labels descritivos
- Indicador "Pergunta 1 de 4"

### Pergunta 2 - Preferência de Leite
- CheckBoxes (comportamento de seleção única)
- 4 opções disponíveis
- Validação de resposta obrigatória

### Pergunta 3 - Nível de Doçura
- SeekBar com 3 níveis
- Feedback visual da seleção
- Labels "Amargo" e "Doce"

### Pergunta 4 - Horário e Ocasião
- Spinner dropdown com 4 horários
- Switch para "Ocasião especial"
- Botão "Ver Resultado"

### Tela de Resultado
- Nome do café em destaque
- Descrição detalhada
- 4 botões de ação:
  - Compartilhar (ícone de share)
  - Saiba Mais (abre navegador)
  - Entre em Contato (abre email)
  - Fazer Novamente (reinicia quiz)

---

## 🎨 Design e UX

### Paleta de Cores
- **Primary**: `#6F4E37` (Coffee Brown)
- **Primary Dark**: `#3E2723` (Espresso)
- **Accent**: `#A67B5B` (Coffee Light)
- **Background**: `#FFF8DC` (Cream)
- **Text Primary**: `#3E2723`
- **Text Secondary**: `#6F4E37`

### Tipografia
- Títulos: 24-32sp, Bold
- Subtítulos: 18-20sp
- Corpo: 16sp
- Labels: 14sp

### Interações
- Feedback visual em todos os cliques
- Toasts para validação de campos obrigatórios
- Animações de transição suaves
- Estados de seleção destacados

---

## 📋 Checklist de Requisitos (AP2)

### Estrutura e Navegação ✅
- [x] Mínimo 5 telas distintas (temos 6)
- [x] Pelo menos 1 Fragment (IntensityFragment)
- [x] Intents explícitas funcionais
- [x] Intents implícitas (3 implementadas: Share, Web, Email)

### Interface e Interatividade ✅
- [x] Mínimo 5 tipos de Views (temos 9)
  - [x] TextView
  - [x] EditText (não usado, substituído por outros inputs mais adequados)
  - [x] Button
  - [x] ImageView
  - [x] CheckBox
  - [x] RadioButton
  - [x] Spinner
  - [x] Switch
  - [x] SeekBar
- [x] Interface coerente e atrativa
- [x] Feedback adequado ao usuário

### Recursos e Integração ✅
- [x] Intent implícita: Compartilhar (ACTION_SEND)
- [x] Intent implícita: Abrir web (ACTION_VIEW)
- [x] Intent implícita: Enviar email (ACTION_SENDTO)

### Publicação e Documentação ✅
- [x] Código no GitHub
- [x] Projeto completo e funcional
- [x] README.md detalhado
- [x] Descrição e instruções claras
- [x] Tema: Recomendador de Café ☕

### Extras Implementados 🌟
- [x] Java 21 LTS (upgrade de runtime)
- [x] Algoritmo de recomendação inteligente
- [x] 8 tipos de café diferentes
- [x] ScrollView para conteúdo extenso
- [x] Paleta de cores personalizada
- [x] Strings externalizadas
- [x] Validação de inputs
- [x] Navegação limpa ao reiniciar quiz

---

## 🔧 Melhorias Futuras

- [ ] Adicionar animações entre telas
- [ ] Salvar histórico de resultados (SharedPreferences)
- [ ] Integração com banco de dados (Room)
- [ ] Adicionar imagens reais de cada tipo de café
- [ ] Sistema de favoritos
- [ ] Modo escuro (Dark Theme)
- [ ] Suporte a múltiplos idiomas (i18n)
- [ ] Testes unitários e instrumentados
- [ ] Integração com API de cafeterias locais

---

## 👨‍💻 Autor

**Seu Nome**  
Programação Mobile - 2024.2  
Universidade/Faculdade

---

## 📄 Licença

Este projeto foi desenvolvido para fins acadêmicos como parte da Avaliação Parcial 2 (AP2) da disciplina de Programação Mobile.

---

## 🙏 Agradecimentos

- Professor(a) da disciplina pelo desafio proposto
- Comunidade Android pela documentação oficial
- Stack Overflow pelas soluções práticas
- Wikipedia pelo conteúdo sobre tipos de café

---

## 📞 Contato

Para dúvidas ou sugestões sobre o projeto:
- **Email**: contato@graoideal.com (fictício)
- **GitHub**: [seu-usuario](https://github.com/seu-usuario)

---

**Desenvolvido com ☕ e Kotlin**
