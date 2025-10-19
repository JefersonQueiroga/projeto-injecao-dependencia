package br.edu.ifrn.exemploinjecaodependencia.negocio;

import org.springframework.stereotype.Service;

@Service
public class CalcularPedido {
    private ImpostoService impostoService;
    private TaxaEntrega taxaEntrega;


    public CalcularPedido( ImpostoService impostoService, TaxaEntrega taxaEntrega) {
        this.impostoService = new ImpostoService();
        this.taxaEntrega = new TaxaEntrega();
    }


    public void calcularPedido(String estado, double valor){
        double imposto = impostoService.calcularImposto(valor);
        double taxa = taxaEntrega.calcularTaxta(estado);
        System.out.println("Valor Total do Pedido: " + (valor + imposto + taxa));
    }

}
