## 💰 Conversor de Moedas - Java + API ExchangeRate

## 📄 Descrição do Projeto

Este projeto é um console application (aplicação de console) em Java que atua como um conversor de moedas interativo. Ele utiliza uma API de terceiros para obter taxas de câmbio em tempo real, permitindo ao usuário escolher entre diversas opções de conversão e visualizar o resultado instantaneamente.

O projeto foi desenvolvido como parte do desafio proposto pelo programa [Oracle ONE / Alura], com foco em boas práticas de Java, Programação Orientação a Objetos (POO), manipulação de JSON e consumo de APIs externas.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 17+ (necessário para o uso de Records e HttpClient)
- **Comunicação HTTP:** Java Net/HTTP Client (módulo nativo do Java)
- **Serialização JSON:** Gson (Biblioteca do Google)
- **API Externa:** ExchangeRate-API - Consulta por pares (pair)

---

## 🎯 Moedas Suportadas
O conversor suporta atualmente as seguintes moedas sul-americanas e o dólar americano, conforme especificado no desafio:

### **USD** - `Dólar Americano`

### **ARS** - `Peso Argentino`

### **BRL** - `Real Brasileiro`

### **BOB** - `Boliviano Boliviano`

### **CLP** - `Peso Chileno`

### **COP** - `Peso Colombiano`

---

## ⚙️ Como Rodar o Projeto

### 1. Pré-requisitos

- JDK (Java Development Kit) 17 ou superior instalado.

- Uma IDE (Integrated Development Environment) como IntelliJ IDEA ou VS Code.

- Uma chave de API válida da ExchangeRate-API.

### 2. Configuração da Chave Secreta

Por segurança, a chave da API é carregada de um arquivo de propriedades, que é ignorado pelo Git.

Crie um arquivo chamado config.properties na raiz do projeto (ao lado da pasta src).

Insira sua chave de API nele no formato chave=valor:

---

## config.properties
```
api.key=SUA_CHAVE_PESSOAL_AQUI
```
- Certifique-se de que config.properties está listado no seu arquivo .gitignore.

## 3. Execução

 **Clone este repositório.**

**Abra o projeto na sua IDE.**

**Execute a classe principal: Main.java.**

**O programa iniciará um menu interativo no console.**

## 💻 Estrutura e Boas Práticas

### O projeto segue a estrutura baseada na separação de responsabilidades (SRP - Single Responsibility Principle):

**Main.java:** Lida exclusivamente com a interface do usuário (menu e entradas via Scanner).

**Conversor.java:** Contém a lógica de comunicação com a API (HTTP Client, Gson) e o carregamento seguro da chave.

**modelo/TaxaDeConversao.java:** Um Java Record simples para mapear o JSON de resposta da API (DTO - Data Transfer Object), garantindo imutabilidade e concisão.

**ConversaoException.java:** Exceção customizada para tratar falhas de rede ou erros de status da API de forma explícita.