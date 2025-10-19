package br.edu.ifrn.exemploinjecaodependencia.main;

import br.edu.ifrn.exemploinjecaodependencia.negocio.CalcularPedido;
import br.edu.ifrn.exemploinjecaodependencia.negocio.ImpostoService;
import br.edu.ifrn.exemploinjecaodependencia.negocio.TaxaEntrega;

public class Principal {

    public static void main(String[] args) {

        TaxaEntrega taxaEntrega = new TaxaEntrega();
        ImpostoService impostoService = new ImpostoService();

        CalcularPedido calcularPedido = new CalcularPedido(impostoService,taxaEntrega);
        calcularPedido.calcularPedido("RN", 300);

    }

}
