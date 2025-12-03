package steps;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.E;
import io.cucumber.datatable.DataTable;
import peppa.hamburgueria.CardapioService;
import peppa.hamburgueria.PedidoService;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class PedidoSteps {
    private CardapioService cardapio;
    private PedidoService pedidoService;
    private double valorTotal;
    private int tempoEstimado;
    private String mensagemErro;
    private boolean pedidoAceito;

    @Dado("que o cardápio contém os itens:")
    public void queOCardapioContemOsItens(DataTable dataTable) {
        cardapio = new CardapioService();
        pedidoService = new PedidoService(cardapio);
        
        List<Map<String, String>> itens = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> item : itens) {
            String nome = item.get("item");
            double preco = Double.parseDouble(item.get("preco"));
            cardapio.cadastrarItem(nome, preco);
        }
    }

    @Quando("eu peço {int} unidade de {string}")
    public void euPecoUnidadeDe(int quantidade, String item) {
        euPecoUnidadesDe(quantidade, item);
    }

    @Quando("eu peço {int} unidades de {string}")
    public void euPecoUnidadesDe(int quantidade, String item) {
        try {
            valorTotal = pedidoService.calcularTotal(item, quantidade);
            tempoEstimado = pedidoService.calcularTempoEstimado(quantidade);
            pedidoAceito = true;
            mensagemErro = null;
        } catch (IllegalArgumentException e) {
            mensagemErro = e.getMessage();
            pedidoAceito = false;
        }
    }

    @E("aplico um desconto de {int} por cento")
    public void aplicoUmDescontoDePorCento(int percentualDesconto) {
        double desconto = valorTotal * percentualDesconto / 100.0;
        valorTotal = valorTotal - desconto;
        valorTotal = Math.round(valorTotal * 100.0) / 100.0;
    }

    @Então("o valor total deve ser {valor}")
    public void oValorTotalDeveSerValor(Double valorEsperado) {
        assertEquals(valorEsperado, valorTotal, 0.01, 
            "O valor total esperado era " + valorEsperado + " mas foi " + valorTotal);
    }

    @Então("o pedido deve ser aceito")
    public void oPedidoDeveSerAceito() {
        assertTrue(pedidoAceito, "O pedido deveria ter sido aceito");
    }

    @Então("o sistema deve retornar a mensagem {string}")
    public void oSistemaDeveRetornarAMensagem(String mensagemEsperada) {
        assertNotNull(mensagemErro, "Era esperada uma mensagem de erro, mas nenhuma foi retornada");
        assertEquals(mensagemEsperada, mensagemErro, 
            "A mensagem esperada era '" + mensagemEsperada + "' mas foi '" + mensagemErro + "'");
    }

    @Então("o tempo estimado de preparo deve ser {int} minutos")
    public void oTempoEstimadoDePreparoDeveSerMinutos(int tempoEsperado) {
        assertEquals(tempoEsperado, tempoEstimado, 
            "O tempo estimado esperado era " + tempoEsperado + " minutos mas foi " + tempoEstimado + " minutos");
    }
}
