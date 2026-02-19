import java.util.Scanner;
import java.util.Locale;

class LuasPersegiPanjang {
    public static void main(String args[]){

        Scanner input = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("## Rectangle Area Calculator ##");
        System.out.println("=======================================");
        System.out.println();

        double length, width, area;

        System.out.print("Enter rectangle length: ");
        length = input.nextDouble();

        System.out.print("Enter rectangle width: ");
        width = input.nextDouble();

        area = length * width;
        area = Math.round(area*100)/100.0;

        System.out.println("Rectangle area: "+area);
    }
}