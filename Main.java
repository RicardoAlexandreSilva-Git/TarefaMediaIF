import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Double nota1,nota2,nota3,nota4,media;
        Scanner s = new Scanner(System.in);
    System.out.println("Vamos calcular se o aluno foi aprovado!");
    System.out.println("Qual a primeira nota?");
        nota1=s.nextDouble();
    System.out.println("Qual a segunda nota?");
        nota2=s.nextDouble();
    System.out.println("Qual a terceira nota?");
        nota3=s.nextDouble();
    System.out.println("Qual a quarta nota?");
        nota4=s.nextDouble();
        media=(nota1+nota2+nota3+nota4)/4;
    System.out.println("A média de notas é "+media+".");
    if (media>=7){
        System.out.println("Aluno aprovado.");
    }
    else if(media<7 && media>=5){
        System.out.println("Aluno em recuperação.");
    }
    else{
        System.out.println("Aluno reprovado.");
        }
    }
}