package academy.devdojo.maratonajava.introducao;


import java.util.Scanner;

public class Aula02TiposPrimitivos {
    public static void main(String[] args)  {

        //Exercicio de adivinhar número

        Scanner scanner = new Scanner(System.in);
        int randomNumber = GerarNumeroAleatorio();
        int tentativas = 0;

        System.out.println("Numero secreto" + randomNumber);
        System.out.println("Adivinhe o número aleatorio gerado em 5 tentativas!!");

        while (true){
            int numeroDigitado = scanner.nextInt();

            tentativas++;

            if (tentativas >= 5){
                System.out.println("Excedeu o número de tentativas :(");
                break;
            }

            if(randomNumber < numeroDigitado){
                System.out.println("Número secreto é menor");
            } else if (randomNumber > numeroDigitado) {
                System.out.println("Número secreto é maior");
            } else {
                System.out.println("Parábens você acertou o número secreto em " + tentativas + " tentivas");
                break;
            }
        }


    }

    public static int GerarNumeroAleatorio() {
        return (int) (Math.random() * 101) + 1;
    }
}
