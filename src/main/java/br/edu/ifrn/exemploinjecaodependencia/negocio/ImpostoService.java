package br.edu.ifrn.exemploinjecaodependencia.negocio;

import org.springframework.stereotype.Service;

@Service
public class ImpostoService {

    public double calcularImposto(double valor){
        return valor * 0.1;
    }
}
