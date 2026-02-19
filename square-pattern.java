import java.util.Scanner;

class PersegiBintang {
    public static void main(String args[]) {

    Scanner input = new Scanner(System.in);
    
    System.out.println("## Square Star Program ##");
    System.out.println("=================================");
    System.out.println();

    int square_size,i,j;

    System.out.println("Enter square size: ");
    square_size = input.nextInt();

    System.out.println();

    for(i=1; i<=square_size; i++) {
        for(j=1; j<=square_size; j++) {
            System.out.print(" *");
        }
        System.out.println();
        }
    }
}