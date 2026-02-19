import java.util.Scanner;
import java.util.Locale;

class LuasBelahKetupat {
    public static void main(String args[]){

    Scanner input = new Scanner(System.in).useLocale(Locale.US);

    System.out.println("## Diamond Area Calculator ##");
    System.out.println("========================================");
    System.out.println();

    double diagonal1, diagonal2, area;

    System.out.print("Enter diagonal 1 length: ");
    diagonal1 = input.nextDouble();
    System.out.print("Enter diagonal 2 length: ");
    diagonal2 = input.nextDouble();

    area = 0.5 * diagonal1 * diagonal2;
    area = Math.round(area*100)/100.0;

    System.out.println("Diamond area = "+area);
    }
} 