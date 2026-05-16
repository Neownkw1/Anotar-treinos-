import java.io.*;
import java.time.LocalDate;
import java.util.Scanner;

class Treino {
    Scanner sc = new Scanner(System.in);

    public void menu() {
        int op = 3;
        while (op != 0) {
            System.out.println("1 novo treino");
            System.out.println("2 ver resultados");
            System.out.println("3 buscar");
            op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1:
                    novotreino();
                    break;
                case 2:
                    vertreinos();
                    break;
                    case 3:
                        buscar();
                        break;
            }
        }
    }

    public void novotreino() {
        LocalDate hoje = LocalDate.now();
        System.out.println("qual o treino de hj: ");
        String treino = sc.nextLine();
        try {
            FileWriter fw = new FileWriter("dados.txt", true);
            fw.write("\n=== " + hoje + " - " + treino + " ===\n");
            fw.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        exercios();
    }

    public void exercios() {
        System.out.println("quantos exercicios voce vai fazer hj: ");
        int n1 = sc.nextInt();
        sc.nextLine();
        try {
            FileWriter fw = new FileWriter("dados.txt", true);
            for (int i = 1; i <= n1; i++) {
                System.out.println("nome do exercicio " + i + ": ");
                String nomeexercicio = sc.nextLine();
                System.out.println("quantas series: ");
                int series = sc.nextInt();
                sc.nextLine();
                fw.write("\n" + nomeexercicio + " (" + series + " series)\n"); 
                for (int i2 = 0; i2 < series; i2++) {
                    System.out.println("serie " + (i2 + 1) + " - peso: ");
                    int peso = sc.nextInt();
                    sc.nextLine();
                    System.out.println("serie " + (i2 + 1) + " - reps: ");
                    int reps = sc.nextInt();
                    sc.nextLine();
                    fw.write("  serie " + (i2 + 1) + ": " + peso + "kg x " + reps + " reps\n"); 
                }
            }
            fw.write("\n---\n");
            fw.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void vertreinos() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("dados.txt"));
            String linha;
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
            br.close();
        } catch (Exception e) {
            System.out.println("nenhum treino encontrado");
        }
    }
    public void buscar(){
        try{
            BufferedReader br = new BufferedReader(new FileReader("dados.txt"));
            String linha;
            System.out.println("digite o treino q vc deseja buscar: ");
            String busca = sc.nextLine();
            boolean achou=false;
            while((linha = br.readLine())!=null){
                if(linha.contains(busca)){
                    achou=true;
                    while(!linha.equals("---")){
                        System.out.println(linha);
                        linha=br.readLine();
                    }
                }
            }
        }catch(Exception e){
            System.out.println("erro ao buscar treino ");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Treino t = new Treino();
        t.menu();
    }
}