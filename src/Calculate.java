import java.util.Scanner;

public class Calculate {
    public static void calculate() {
        Scanner sc1 = new Scanner(System.in);
        System.out.println("Seciminizi daxil edin:"
                +"\n1.Toplama"
                +"\n2.Cixma"
                +"\n3.Vurma"
                +"\n4-Bolme");
        int seciminiz = sc1.nextInt();

        if (seciminiz == 1) {
            Process.Topla();
        }
        if (seciminiz == 2) {
            Process.Cixma();
        }
        if (seciminiz == 3) {
            Process.Vurma();
        }
        if (seciminiz == 4) {
            Process.Bolme();
        }
        if (seciminiz >= 5 | seciminiz<1 ) {
            String Sehv =  Process.Error();
            System.out.println(Sehv);
        }
    }
}
