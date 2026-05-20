import java.util.Scanner;

class armstrong{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        int sum = 0;
        int num1 = num;
        while(num>0){
            sum = sum + ((num % 10) * (num%10) * (num%10));
            num = num/10;
        }
        if(sum == num1){
            System.out.print("Number is armstrong number");
        }
        else{
            System.out.print("Number is not an armstrong number");
        }
    }
}