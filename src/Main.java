import com.carro.entity.Carro;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int tamanhoVetor;


        System.out.print("Olá, seja Bem-vindo ao nosso programa de carros! ");

            //entrada de dados
            do {
                 System.out.print("Digite quantos carros quer adicionar na lista (max.50): ");
                 tamanhoVetor = scanner.nextInt();

                 if (tamanhoVetor > 50){
                     System.out.println("Valor invalido!O tamanho máximo é 50.");
                 }
            }while (tamanhoVetor > 50 || tamanhoVetor <=0);

            Carro[] listaCarro = new Carro[tamanhoVetor];
            double total = 0;




            for (int i = 0; i < tamanhoVetor; i++) {
                Carro carros = new Carro();

                //Bug do java , não sei porque, mas tenho que colocar antes e depois se nao passa direto.
                carros.nome = scanner.nextLine();

                System.out.print("digite o Carro " + i + " da sua lista:");
                carros.nome = scanner.nextLine();

                System.out.print("Digite a Cor do Carro " + carros.nome + ":");
                carros.cor = scanner.nextLine();

                System.out.print("Seu Carro " + carros.nome + " é Hatch, Sedan, SUV...:");
                carros.tipo = scanner.nextLine();

                System.out.print("Quantas portas seu Carro " + carros.nome + " tem? 2 portas, 4 portas...:");
                carros.portas = scanner.nextLine();

                System.out.print("Seu Carro " + carros.nome + " é tração traseira, dianteira ou nas quatro rodas?:");
                carros.tracao = scanner.nextLine();

                System.out.print("Qual o Valor do veiculo: ");
                carros.preco = scanner.nextDouble();


                listaCarro[i] = carros;

                total += carros.preco;
            }


            //Saida de dados
            System.out.println("\nCarros na Lista:");
            for (Carro carro : listaCarro){
                System.out.println(carro);
            }

        System.out.println("\nContem " + Carro.exibequantidade() + " Carros na sua Lista.");
        System.out.println("Total de valor de todos os carros: R$" + total);








    }
}

