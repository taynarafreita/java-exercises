package org.example;

import java.util.Scanner;

public class Vetores {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Pessoa pessoa[] = new Pessoa[3];
        pessoa[0] = new Pessoa("João", 20);
        pessoa[1] = new Pessoa("Maria", 22);
        pessoa[2] = new Pessoa("José", 24);

        int contador = 1;
        for (Pessoa vetor : pessoa) {
            System.out.println("Pessoa " + contador + ": " + vetor);
            contador++;
        }

        System.out.println("Digite um nome: ");
        String nome = sc.nextLine();

        contador = 1;
        for (Pessoa vetor : pessoa) {
            if (nome.equals(vetor.getNome())) {
                System.out.println(nome + " encontrado no índice: " + contador);
                System.out.println("Idade dessa pessoa: " + vetor.getIdade());
            } else {
                System.out.println(nome + " não foi encontrado no índice: " + contador);
                contador++;
            }
        }
    }
}
