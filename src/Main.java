
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Kullanıcı Adı: ");
        String username = input.nextLine().toLowerCase();
        System.out.print("Şifre: ");
        String password = input.nextLine();
        if (username.equals("uykucuben") && password.equals("12344411")) {
            System.out.println("Giriş Yapıldı.");
        }else {
            System.out.println("Yanlış şifre veya kullanıcı adı!");
        }
    }
}