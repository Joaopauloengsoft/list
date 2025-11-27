package Application;

import Entities.Funcionarios;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Funcionarios> list = new ArrayList<>();

        System.out.println("Quantos funcionarios deseja inserir?");
        int N = sc.nextInt();


        for(int i = 0; i < N; i++){
            System.out.println();
            System.out.println("Funcionario #" + (i+1) + ":");
            System.out.println("Id: ");
            Integer id = sc.nextInt();
            while (hasId(list, id)){
                System.out.println("Este ID já existe! Tente novamente!");
                id = sc.nextInt();
            }
            System.out.println("Nome: ");
            sc.nextLine();
            String nome = sc.nextLine();
            System.out.println("Salario: ");
            double salario = sc.nextDouble();

            Funcionarios func = new Funcionarios(id,nome,salario);
            list.add(func);
        }
        System.out.println("Digite o ID do funcionario que irá receber um incremento no salário: ");
        int idIncrementar = sc.nextInt();
        Funcionarios func = list.stream().filter(x -> x.getId() == idIncrementar).findFirst().orElse(null);
        if (func == null) {
            System.out.println("Esse ID não existe!");
        }
        else {
            System.out.println("Qual a porcentagem de aumento de salario?");
            int porcentagem = sc.nextInt();
            func.incrementarSalario(porcentagem);
        }
        System.out.println();
        System.out.println("lista de funcionarios:");
        list.forEach(System.out::println); //Este substitui o uso do FOR

        sc.close();
    }

    public static boolean hasId(List<Funcionarios> list, int id) {
        Funcionarios func = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        return func != null;
    }
}