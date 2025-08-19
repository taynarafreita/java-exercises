package org.example;

import java.util.List;
import java.util.Scanner;

public class AlunoExercicios {

    private final List<Aluno> alunos;

    public AlunoExercicios(List<Aluno> alunos) {
        this.alunos = alunos;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade de alunos para saber a média: ");
        int quantidadeAlunos = sc.nextInt();

        Aluno alunos[] = new Aluno[quantidadeAlunos];
        double medias[] = new double[quantidadeAlunos];

        for (int i = 0; i < alunos.length; i++) {
            System.out.println("Aluno: " + (i+1));

            System.out.println("Nome: ");
            String nome = sc.next();

            System.out.println("Nota 1: ");
            double nota1 = sc.nextDouble();

            System.out.println("Nota 2: ");
            double nota2 = sc.nextDouble();

            System.out.println("Nota 3: ");
            double nota3 = sc.nextDouble();

            alunos[i] = new Aluno(nome, nota1, nota2, nota3);

            double media = alunos[i].mediaNotas();
            System.out.printf("Média de %s: %.2f\n", nome, media);
            medias[i] = alunos[i].mediaNotas();
        }

        double soma = 0;

        for (int i = 0; i < medias.length; i++) {
            soma += medias[i];
        }

        System.out.println("Soma Total: " + soma);
        double mediaTotal = soma/ medias.length;
        System.out.println("Média Total: " + mediaTotal);

        sc.close();
//        Aluno a1 = new Aluno();
//        a1.setNome("Taynara");
//        a1.setAno("2 ano");
//        a1.setNota1(8);
//        a1.setNota2(9);
//        a1.setNota3(10);
//
//        double mediaAluno1 = mediaNotas(a1.getNota1(), a1.getNota2(), a1.getNota3());
//        System.out.println("Nome: " + a1.getNome()+ ", Média: " + String.format("%.2f",mediaAluno1));
//
//        Aluno a2 = new Aluno();
//        a2.setNome("Robson");
//        a2.setAno("2 ano");
//        a2.setNota1(5);
//        a2.setNota2(7);
//        a2.setNota3(10);
//
//        double mediaAluno2 = mediaNotas(a2.getNota1(), a2.getNota2(), a2.getNota3());
//        System.out.println("Nome: " + a2.getNome()+ ", Média: " + String.format("%.2f",mediaAluno2));
//
//        Aluno a3 = new Aluno();
//        a3.setNome("Tay");
//        a3.setAno("2 ano");
//        a3.setNota1(3);
//        a3.setNota2(5);
//        a3.setNota3(6);
//
//        double mediaAluno3 = mediaNotas(a3.getNota1(), a3.getNota2(), a3.getNota3());
//        System.out.println("Nome: " + a3.getNome()+ ", Média: " + String.format("%.2f",mediaAluno3));
//
//        double mediaTotal = mediaNotas(mediaAluno1, mediaAluno2, mediaAluno3);
//        System.out.println("Média Total: " + String.format("%.2f",mediaTotal));
    }



}
