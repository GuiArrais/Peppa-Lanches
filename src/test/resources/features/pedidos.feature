# language: pt
@hamburgueria
Funcionalidade: Pedidos na hamburgueria Peppa Lanches
  Para realizar pedidos corretos
  Como cliente
  Eu quero saber se o item pode ser pedido, o valor total e o tempo estimado

  Contexto:
    Dado que o cardápio contém os itens:
      | item         | preco |
      | x-bacon      | 25.00 |
      | x-salada     | 22.00 |
      | batata frita | 12.00 |

  @feliz
  Cenário: Pedido simples de item existente
    Quando eu peço 2 unidades de "x-bacon"
    Então o valor total deve ser 50.00
    E o pedido deve ser aceito

  @inexistente
  Cenário: Pedido de item inexistente
    Quando eu peço 1 unidade de "x-tudo"
    Então o sistema deve retornar a mensagem "Item indisponível no cardápio"

  @quantidade
  Cenário: Pedido com quantidade inválida
    Quando eu peço 0 unidades de "x-salada"
    Então o sistema deve retornar a mensagem "Quantidade inválida"

  @desconto
  Cenário: Pedido com desconto de 10 por cento
    Quando eu peço 3 unidades de "batata frita"
    E aplico um desconto de 10 por cento
    Então o valor total deve ser 32.40

  @sla
  Cenário: Calcular tempo estimado de preparo
    Quando eu peço 5 unidades de "x-salada"
    Então o tempo estimado de preparo deve ser 18 minutos
