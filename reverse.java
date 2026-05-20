import java.util.Scanner;

class reverse{
    public static void main(String[] agrs){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int rev_num = 0;
        while(num>0){
            rev_num = rev_num*10+num%10;
            num=num/10; 
        }
        System.out.print(rev_num);
    }
}