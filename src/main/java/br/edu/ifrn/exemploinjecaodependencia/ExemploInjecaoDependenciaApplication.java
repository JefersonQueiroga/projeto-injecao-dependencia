package br.edu.ifrn.exemploinjecaodependencia;

import br.edu.ifrn.exemploinjecaodependencia.negocio.CalcularPedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExemploInjecaoDependenciaApplication implements CommandLineRunner {

    @Autowired
    private CalcularPedido calcularPedido;

    public static void main(String[] args) {
        SpringApplication.run(ExemploInjecaoDependenciaApplication.class, args);
    }


    @Override
    public void run(String... args) throws Exception {
        System.out.println("Aplicação iniciada com sucesso!");
        calcularPedido.calcularPedido("RN", 300);
    }
}
