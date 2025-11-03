import java.util.Scanner;
public class SoalSedang1 {
    public static void main(String[] args) {
        //SOAL 1
        //MENGHITUNG FAKTORIAL
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan sebuah bilangan bulat positif: ");
        int n = input.nextInt();
        int faktorial = 1;
        for (int i = 1; i <= n; i++) {
            faktorial *= i;
        }

        System.out.println("Faktorial dari " + n + " adalah: " + faktorial);
        input.close();
    }
}
