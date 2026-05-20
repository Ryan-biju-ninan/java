import java.util.Scanner;


class input{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //read integer
        int num = sc.nextInt();
        System.out.println(num);
        //read a String
        String name = sc.next();
        System.out.println(name);
        Scanner sc1 = new Scanner(System.in);
        String par = sc1.nextLine();
        System.out.println(par);

        
    }
}