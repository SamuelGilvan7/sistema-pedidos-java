# 📦 Sistema de Pedidos (Order System)

Exercício prático em **Java puro** desenvolvido para praticar Programação Orientada a Objetos (POO), composição de objetos, enumerações (`enum`), listas e leitura de dados via console.

## 📋 Enunciado

Ler os dados de um pedido com `N` itens (`N` fornecido pelo usuário). Depois, exibir um sumário do pedido com os dados do cliente, status, itens e valor total, registrando o instante do pedido com `new Date()`.

## 🧩 Estrutura do Projeto

```text
src/
├── main/
│   └── Main.java
└── entities/
    ├── Client.java
    ├── Order.java
    ├── OrderItem.java
    ├── Product.java
    └── OrderStatus.java # ou entities/enums/OrderStatus.java
```

## 🎯 O que foi aplicado no código

* **Entrada de dados com `Scanner`** e configuração de localidade (`Locale.US`)
* **Conversão e formatação de datas** com `SimpleDateFormat` (`dd/MM/yyyy`) e captura do instante atual com `new Date()`
* **Enumeração (`OrderStatus`)** convertida a partir da entrada do usuário via `OrderStatus.valueOf(...)`
* **Composição de objetos** associando `Client`, `Order`, `OrderItem` e `Product`
* **Laço de repetição (`for`)** para cadastrar `N` itens e adicionar cada `OrderItem` ao `Order`
* **Impressão formatada** via `toString()` na exibição final do pedido (`System.out.println(order)`)

## ▶️ Como executar

1. Clone o repositório:
   ```bash
   git clone [https://github.com/seu-usuario/seu-repositorio.git](https://github.com/seu-usuario/seu-repositorio.git)
   ```
2. Abra o projeto na sua IDE ou compile via terminal.
3. Execute a classe `main.Main` e informe os dados do cliente, o status do pedido, a quantidade de itens e os detalhes de cada produto.