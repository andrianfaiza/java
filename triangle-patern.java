import java.util.Scanner;

class SegitigaBintang {
    public static void main(String args[]){

        Scanner input = new Scanner(System.in);

        System.out.println("## Triangle Star Program ##");
        System.out.println("===================================");
        System.out.println();

        int triangle_height,i,j;

        System.out.print("Enter triangle height: ");
        triangle_height = input.nextInt();

        System.out.println();

        for(i=1; i<=triangle_height; i++) {
            for(j=1; j<=i; j++) {
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}