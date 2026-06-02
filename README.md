# Pré-natal App

Aplicativo Android para registro e acompanhamento de consultas pré-natais.

Desenvolvido como atividade de extensão da disciplina **Programação para Dispositivos Móveis em Android (305)** — 2026.1.

**Aluno:** Breno de Souza Romeiro — 202403134306  
**Parceira:** Rayanne Coco Cunha, enfermeira obstetra (COREN-RJ nº 703.993)

---

## Como abrir no Android Studio

1. Descompacte o arquivo `.zip`
2. Abra o **Android Studio** → `File → Open`
3. Selecione a pasta `PrenatalApp`
4. Aguarde o **Gradle** sincronizar (~2 min na primeira vez)
5. Conecte um dispositivo Android ou inicie o emulador
6. Clique em **Run ▶**

**Requisitos:**
- Android Studio Hedgehog ou superior
- JDK 17+
- Android SDK 34

---

## Funcionalidades

- **Lista de pacientes** com busca por nome e destaque para retornos urgentes
- **Cadastro** com todos os dados levantados na entrevista de requisitos:
  - Nome, idade, contato, semana gestacional, tipo sanguíneo
  - Data da última consulta e próximo retorno
  - Observações livres
- **Detalhe da paciente** com histórico de consultas
- **Registro de consulta** com controle de semana (+/−) e histórico anterior

## Tecnologias

- **Kotlin** + Android SDK 34
- **MVVM** (ViewModel + LiveData)
- **Navigation Component** (NavController)
- **SharedPreferences + Gson** — dados salvos localmente, sem internet
- **Material Design 3**

## Estrutura do projeto

```
app/src/main/java/com/prenatal/app/
├── model/          → Gestante.kt, Consulta.kt
├── repository/     → GestanteRepository.kt (SharedPreferences)
├── viewmodel/      → GestanteViewModel.kt
├── ui/
│   ├── lista/      → ListaFragment + GestanteAdapter
│   ├── cadastro/   → CadastroFragment
│   ├── detalhe/    → DetalheFragment
│   └── consulta/   → RegistroConsultaFragment
└── MainActivity.kt
```
