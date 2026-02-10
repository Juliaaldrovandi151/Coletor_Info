package Logica_Automacao;
import java.util.Random;

/*
    PROJETO: Coletor de Dados de Automação.
    OBJETIVO: Exemplificar:
     - Coleta;
     - Tratamento;
     - Validação de dados industriais.
 */
public class Main {
    // O metodo MAIN é o ponto de partida; Tudo começa aqui!
    public static void main(String[] args) {
    // Exibição do cabeçalho: Simula a inicialização de um sistema de informação
        System.out.println("ㅤㅤㅤㅤㅤㅤㅤ───────────────────-`\uD81B\uDE6D´-─────────────────────");
        System.out.println("ㅤㅤㅤㅤㅤㅤㅤ| SISTEMA DE MONITORAMENTO INDÚSTRIAL - V01 |");
        System.out.println("ㅤㅤㅤㅤㅤㅤㅤ─────────────────────────────────────────────");

    // Criamos um laço em loop para repetir a coleta 5 vezes
    // Isso é somente uma simulação, na realidade isso rodaria infinitamente para monitorar a máquina

        for ( int i = 1; i <= 5; i++){
            System.out.println(" Lendo os dados do processo - Ciclo: " + i + "       │");

            // 1. COLETA DE DADOS
                double valorTemperatura = lerSensor("TEMPERATURA FORNO O1");

            // 2/3 TRATAMENTO E VALIDAÇÃO
                validarDadosSeg("Temperatura", valorTemperatura, 20, 80);

                try{
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    System.out.println("ERRO NO TEMPORIZADOR!");
                }
        }
        System.out.println("ㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤ─────────────────────");
        System.out.println("ㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤ| COLETA FINALIZADA |");
        System.out.println("ㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤㅤ────────-`\uD81B\uDE6D´-────────");

        }
        // METODO ESPECIAL
    public static double lerSensor (String tag){
            Random gerador = new Random();
    // Gerar de fato um número entre 10 e 100 para simular a variação de temperatura real do processo
            double valorLido = 10 + (100 - 10) * gerador.nextDouble();

            return valorLido;
    }

    //METODO ESPECIAL 2
    public static void validarDadosSeg(String nomeSensor,double valor,double min, double max) {
// Ecibir o valor formatado com duas casas decimais
        System.out.printf(" Sensor: %s | Valor Atual: %.2f°C", nomeSensor, valor);
        //Logica de programação
        if( valor >= min && valor <= max ) {
            System.out.println("  │  ▪ >> OPERAÇÃO NORMAL  ");
        }
        else{
            System.out.println("  │  ▪ >> FORA DOS NÍVEIS DE SEGURANÇA ");
        }

    }
}
