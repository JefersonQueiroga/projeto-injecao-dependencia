package br.edu.ifrn.exemploinjecaodependencia.negocio;

import org.springframework.stereotype.Service;

@Service
public class TaxaEntrega {

    public double calcularTaxta(String estado){
        if(estado.equals("RN")){
            return 10.0;
        }
        return 20.0;
    }
}
