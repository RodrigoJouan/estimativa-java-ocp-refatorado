package br.com.valueprojects.app;

import br.com.valueprojects.dominio.EstimativaJava;
import br.com.valueprojects.dominio.Tarefa;
import br.com.valueprojects.infra.notificacao.EmissorDeSms;
import br.com.valueprojects.infra.persistencia.EstimativaJavaDao;
import br.com.valueprojects.service.NotificadorEstimativa;
import br.com.valueprojects.service.EstimativaRepository;
import br.com.valueprojects.service.CalculadoraProdutividade;
import br.com.valueprojects.service.CriadorEstimativaJava;
import br.com.valueprojects.service.CalculadoraProdutividadeJunior;

public class Main {

    public static void main(String[] args) {

            Tarefa tarefa = new Tarefa(1, "Criar API de cadastro de clientes", 120.0);

            CalculadoraProdutividade calculadora = new CalculadoraProdutividadeJunior();
            NotificadorEstimativa notificador = new EmissorDeSms();
            EstimativaRepository repository = new EstimativaJavaDao();

            CriadorEstimativaJava criador = new CriadorEstimativaJava(
                    calculadora,
                    notificador,
                    repository
            );

            EstimativaJava estimativa = criador.cria(tarefa);

            System.out.println("Resultado Final da Estimativa: " + estimativa);
    }
}
