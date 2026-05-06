# 🏆 Sistema Bolão Profissional (Java Swing)

---

## 📌 Sobre o projeto

O **Sistema Bolão Profissional** é uma aplicação desktop desenvolvida em **Java + Swing**, com foco em simular um sistema real de apostas esportivas.

O projeto foi construído com foco em **lógica de programação, orientação a objetos e arquitetura de software**, aplicando boas práticas de desenvolvimento utilizadas no mercado.

---

## 🚀 Objetivo

Este sistema foi desenvolvido para:

- Aplicar **Programação Orientada a Objetos (POO) na prática**
- Simular regras reais de um sistema de apostas esportivas
- Trabalhar com **interface gráfica (Java Swing)**
- Praticar organização de código em camadas (Model / View)
- Desenvolver lógica de negócio e validações reais

---

## ⚙️ Funcionalidades

### ⚽ Clubes
- Cadastro de clubes
- Validação de campos vazios
- Bloqueio de duplicidade
- Atualização automática na interface

---

### 🏆 Campeonatos
- Criação de campeonatos
- Associação com clubes
- Controle de dados dinâmico

---

### 👤 Participantes
- Cadastro de apostadores
- Validação de nome e e-mail
- Integração automática com apostas

---

### 📅 Partidas / Apostas
- Seleção de:
  - Clube **casa**
  - Clube **visitante**
  - **Campeonato**
  - **Participante**
- Registro de placar da aposta
- Criação de partida vinculada

---

## 📊 Regras de negócio

- ❌ Não permite campos vazios
- ❌ Evita cadastro duplicado de clubes
- ✅ Validação de entrada de dados
- ✅ Atualização automática de combobox e tabelas
- ✅ Sincronização entre telas (dados em tempo real)

---

## 🧠 Conceitos aplicados

Este projeto reforça conceitos fundamentais de engenharia de software:

- **Orientação a Objetos**
  - Herança
  - Encapsulamento
  - Abstração

- **Lógica de programação**
- **Modelagem de sistemas**
- **Separação de responsabilidades**
- **Manipulação de eventos (Swing)**
- **Atualização dinâmica de interface**

---

## ▶️ Como executar

### 🔧 Compilar o projeto

```bash
javac -d out src/model/*.java src/view/*.java src/Main.java

java -cp out view.TelaPrincipal
