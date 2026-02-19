import java.util.Scanner;
import java.util.Locale;

class LuasVolumeKubus {
    public static void main(String args[]) {

        Scanner input = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("## Cube Surface Area & Volume Calculator ##");
        System.out.println("==============================================");
        System.out.println();

        double side, surface_area, volume;

        System.out.print("Enter cube side length: ");
        side = input.nextDouble();
        System.out.println();

        surface_area = 6 * (side * side);
        surface_area = Math.round(surface_area * 100)/100.0;

        volume = side * side * side;
        volume = Math.round(volume * 100)/100.0;

        System.out.println("Cube surface area = "+surface_area);
        System.out.println("Cube volume ="+volume);

        input.close();
    }
}