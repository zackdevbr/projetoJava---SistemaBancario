# 🏦 Sistema Bancário em Java

## 📌 Sobre o projeto

Este projeto consiste em um sistema bancário desenvolvido em Java com foco em aplicar conceitos fundamentais de programação orientada a objetos (POO).

O sistema simula operações básicas de um banco, permitindo o gerenciamento de contas, clientes e transações diretamente pelo terminal.

Este projeto foi desenvolvido como parte da minha jornada de aprendizado em desenvolvimento back-end.

---

## 🚀 Funcionalidades

* ✔️ Criar conta bancária (Corrente ou Poupança)
* ✔️ Realizar depósito
* ✔️ Realizar saque
* ✔️ Exibir saldo da conta
* ✔️ Listar todas as contas cadastradas
* ✔️ Aplicar juros em contas poupança
* ✔️ Validação básica de operações (valores inválidos e saldo insuficiente)

---

## 🧠 Conceitos aplicados

* Programação Orientada a Objetos (POO)
* Encapsulamento
* Herança
* Polimorfismo
* Uso de listas (`ArrayList`)
* Estrutura de dados e organização de classes
* Interação com usuário via `Scanner`
* Tratamento básico de regras de negócio

---

## 🏗️ Estrutura do projeto

```
📁 Estrutura
 ┣ 📄 Cliente.java
 ┣ 📄 Conta.java
 ┣ 📄 ContaCorrente.java
 ┣ 📄 ContaPoupanca.java
 ┣ 📄 Banco.java
 ┗ 📄 Main.java
```

---

## 🧩 Arquitetura

* **Cliente** → Representa o titular da conta
* **Conta** → Classe base com operações bancárias
* **ContaCorrente** → Conta com limite
* **ContaPoupanca** → Conta com rendimento de juros
* **Banco** → Responsável por gerenciar todas as contas
* **Main** → Interface via terminal (menu interativo)

---

## 💻 Como executar

1. Clone o repositório:

```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
```

2. Abra o projeto em sua IDE (IntelliJ, Eclipse ou VS Code)

3. Execute a classe `Main.java`

---

## 📈 Próximas melhorias

* 🔹 Validação de CPF (lógica + API externa)
* 🔹 Transferência entre contas
* 🔹 Histórico de transações
* 🔹 Persistência de dados (arquivos ou banco de dados)
* 🔹 Transformação em API REST com Spring Boot

---

## 🎯 Objetivo

Consolidar fundamentos de desenvolvimento back-end em Java e evoluir gradualmente para projetos mais robustos com integração de APIs e banco de dados.

---

## 👨‍💻 Autor

Desenvolvido por Isac
Em constante evolução na área de tecnologia 🚀
