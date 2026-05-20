import java.util.Scanner;

class scanner{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of the box: ");
        float length = sc.nextFloat();
        System.out.print("Enter the width of the box: ");
        float width = sc.nextFloat();
        System.out.printf("Area: %.2f",length*width);
    }
}