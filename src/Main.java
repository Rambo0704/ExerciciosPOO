import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //exercicio1
        Exercicio1 exercicio1 = new Exercicio1();
        exercicio1.soma();

        // exercicio2
        Exercicio2 exercicio2 = new Exercicio2();
        exercicio2.media();

        //exercicio3

        Exercicio3 exercicio3 = new Exercicio3();
        exercicio3.media_ponderada();
    }

}

class Exercicio1 {
    private int num1, num2, num3, num4;

    public Exercicio1() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        this.num1 = scanner.nextInt();

        System.out.println("Digite o segundo numero: ");
        this.num2 = scanner.nextInt();

        System.out.println("Digite o terceiro numero: ");
        this.num3 = scanner.nextInt();

        System.out.println("Digite o quarto numero: ");
        this.num4 = scanner.nextInt();
    }

    public void soma() {
        int soma = this.num1 + this.num2 + this.num3 + this.num4;
        System.out.println("A soma é: " + soma);
    }
}

class Exercicio2 {
    private float n1, n2, n3;

    public Exercicio2() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite n1: ");
        this.n1 = scanner.nextFloat();
        System.out.print("Digite n2: ");
        this.n2 = scanner.nextFloat();
        System.out.print("Digite n3: ");
        this.n3 = scanner.nextFloat();
    }

    public void media() {
        float media = (this.n1 + this.n2 + this.n3) / 3;
        System.out.println("A média é: " + media);
    }
}


class Exercicio3 {
    private float n1,n2,n3;
    private int p1,p2,p3;


    public Exercicio3() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite n1: ");
        this.n1 = scanner.nextFloat();
        System.out.print("Digite p1: ");
        this.p1 = scanner.nextInt();
        System.out.print("Digite n2: ");
        this.n2 = scanner.nextFloat();
        System.out.print("Digite p2: ");
        this.p2 = scanner.nextInt();
        System.out.print("Digite n3: ");
        this.n3 = scanner.nextFloat();
        System.out.print("Digite p3: ");
        this.p3 = scanner.nextInt();
    }

    public void media_ponderada() {
        float media_ponderada = ((this.n1*this.p1) + (this.n2*this.p2) + (this.n3*this.p3)) / (this.p1 + this.p2 + this.p3);
        System.out.println("Media Ponderada: " + media_ponderada);
    }

}