import java.util.Scanner;

class primerange{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        for(int i = 2;i<=num;i++){
            boolean x= true;
            for(int j = 2 ;j<=i/2;j++){
                if (i%j ==0){
                    x = false;
                    break;
                }
            }
            if (x == true){
                System.out.printf("%d ", i);
            }
        }
    }
}