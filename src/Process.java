import java.util.Scanner;

public class Process {
    public static void Topla() {
        Scanner sc = new Scanner(System.in);
        System.out.print("1ci Ededi daxil edin: ");
        int n1 = sc.nextInt();
        System.out.print("2ci Ededi daxil edin: ");
        int n2 = sc.nextInt();
        int c = n1 + n2;
        System.out.println("Netice:" +c);
    }

    public static void Cixma() {
        Scanner sc = new Scanner(System.in);
        System.out.print("1ci Ededi daxil edin: ");
        int n1 = sc.nextInt();
        System.out.print("2ci Ededi daxil edin: ");
        int n2 = sc.nextInt();
        int c = n1 - n2;
        System.out.println("Netice:" +c);
    }
    public static void Vurma() {
        Scanner sc = new Scanner(System.in);
        System.out.print("1ci Ededi daxil edin: ");
        int n1 = sc.nextInt();
        System.out.print("2ci Ededi daxil edin: ");
        int n2 = sc.nextInt();
        int c = n1 * n2;
        System.out.println("Netice:" +c);
    }

    public static void Bolme() {
        Scanner sc = new Scanner(System.in);
        System.out.print("1ci Ededi daxil edin: ");
        int n1 = sc.nextInt();
        System.out.print("2ci Ededi daxil edin: ");
        int n2 = sc.nextInt();
        int c = n1 / n2;
        System.out.println("Netice:" +c);
    }
    public static String Error() {
        return "Error!";
    }
}
