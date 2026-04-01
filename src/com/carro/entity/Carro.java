package com.carro.entity;

public class Carro {
    //objetos
    public String nome;
    public String cor;
    public String tipo;
    public String portas;
    public String tracao;
    public double preco;
    public static int quantidadeCarro = 0;

    //contador de dados
    public Carro() {
     quantidadeCarro++;
    }




    //saida de dados
    @Override
    public String toString() {
        return "\nNome do Carro: " + nome + "\nCor do Carro: " + cor + "\nTipo de Carro: " + tipo + "\nQuantas portas: " + portas + "\nTipo de tração: " + tracao + "\nValor do Carro: R$" + preco;
    }


    //quantidade de carros
    public static int exibequantidade(){
        return quantidadeCarro;
    }

}
