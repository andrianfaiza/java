import java.util.Scanner;

class BelajarJava {
    public static void main(String args[]){

        char nilai;
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Your Grade (A - E): ");
        nilai = input.next().charAt(0);

        switch (nilai) {
            case 'A':
            System.out.println("Keep it up");
            break;
            case 'B':
            System.out.println("Do better");
            break;
            case 'C':
            System.out.println("Study more");
            break;
            case 'D':
            System.out.println("Don't play too much");
            break;
            case 'E':
            System.out.println("Too much skipping");
            break;
            case 'F':
            System.out.println("Sorry, grade format is invalid");
            break;
        }
    }
}