import java.util.Scanner;

public class For1 {

    void main(){
        Scanner sc = new Scanner(System.in);

        IO.println("\nPara calcular o fatorial, digite um numero de sua escolha:");
        int fatorial = sc.nextInt();
        int n = fatorial;
        for (int i = 1; i < n; i++){
            fatorial *= i;
        }
        IO.println(fatorial);
    }
}