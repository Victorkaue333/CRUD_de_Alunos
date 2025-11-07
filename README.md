# 📚 CRUD de Alunos

Sistema de gerenciamento de alunos desenvolvido em Java, implementando as operações básicas de CRUD (Create, Read, Update, Delete).

## 📋 Descrição

Este projeto é um sistema simples de gerenciamento escolar que permite cadastrar, listar, editar, buscar e remover alunos. O sistema armazena informações como nome, matrícula e curso de cada aluno.

## ⚙️ Funcionalidades

- ✅ **Adicionar aluno**: Cadastra um novo aluno com nome, matrícula e curso
- ❌ **Remover aluno**: Remove um aluno do sistema pela matrícula
- ✏️ **Editar aluno**: Atualiza informações de nome e curso de um aluno existente
- 📖 **Exibir alunos**: Lista todos os alunos cadastrados no sistema
- 🔍 **Buscar aluno**: Busca um aluno específico pela matrícula
- 🚪 **Sair**: Encerra o sistema

## 🛠️ Tecnologias Utilizadas

- Java
- ArrayList (para armazenamento em memória)
- Scanner (para entrada de dados)

## 📦 Estrutura do Projeto

```
CRUD_de_Alunos/
│
├── SchoolManagementSystem.java    # Arquivo principal com todo o código
└── README.md                       # Documentação do projeto
```

## 🚀 Como Executar

### Pré-requisitos

- Java JDK 8 ou superior instalado
- Terminal ou Prompt de Comando

### Passos para Execução

1. Clone o repositório:
```bash
git clone https://github.com/Victorkaue333/CRUD_de_Alunos.git
cd CRUD_de_Alunos
```

2. Compile o código:
```bash
javac SchoolManagementSystem.java
```

3. Execute o programa:
```bash
java SchoolManagementSystem
```

## 💻 Como Usar

Ao executar o programa, você verá um menu com as seguintes opções:

```
========== SISTEMA DE GERENCIAMENTO DE ALUNOS ==========
1. Adicionar aluno
2. Remover aluno
3. Editar aluno
4. Exibir alunos
5. Buscar aluno
6. Sair
========================================================
```

### Exemplos de Uso

#### Adicionar um Aluno
- Escolha a opção `1`
- Digite o nome do aluno
- Digite o número de matrícula (único)
- Digite o curso

#### Remover um Aluno
- Escolha a opção `2`
- Digite o número de matrícula do aluno a ser removido

#### Editar um Aluno
- Escolha a opção `3`
- Digite o número de matrícula do aluno
- Digite o novo nome (ou deixe em branco para manter o atual)
- Digite o novo curso (ou deixe em branco para manter o atual)

#### Listar Todos os Alunos
- Escolha a opção `4`
- O sistema exibirá todos os alunos cadastrados

#### Buscar um Aluno
- Escolha a opção `5`
- Digite o número de matrícula do aluno

## 🎯 Características Técnicas

- **Validação de matrícula**: O sistema não permite cadastrar dois alunos com a mesma matrícula
- **Tratamento de erros**: Validação de entrada de dados e tratamento de exceções
- **Interface amigável**: Menu intuitivo com mensagens claras
- **Armazenamento em memória**: Utiliza ArrayList para armazenar os dados durante a execução

## 📝 Observações

- Os dados são armazenados apenas em memória durante a execução do programa
- Ao fechar o sistema, todos os dados são perdidos
- Para persistência de dados, seria necessário implementar salvamento em arquivo ou banco de dados

## 👨‍💻 Autor

**Victor Kaue**
- GitHub: [@Victorkaue333](https://github.com/Victorkaue333)

## 📄 Licença

Este projeto é de código aberto e está disponível para fins educacionais.

---

⭐ Se este projeto foi útil para você, considere dar uma estrela no repositório!