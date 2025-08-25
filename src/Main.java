import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o nome: ");
        String nome = sc.nextLine();
        ContaCorrente a = new ContaCorrente(nome,"123",1123,"a157",10.67,"123");
        ContaPoupanca b = new ContaPoupanca(nome,"123",1123,"a157",10000.01,"9123x");
        System.out.println("Nome A: "+a.getNome());
        System.out.println("Saldo A: "+a.getSaldo());
        System.out.println("Nome B: "+b.getNome());
        System.out.println("Saldo B: "+b.getSaldo());
    }
}