import java.util.Scanner;

class leftrotation{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   
        System.out.print("Enter the number of elements: ");
        int num = sc.nextInt();
        int arr[] = new int[num];
        for (int i = 0 ;i < num ;i++){
            System.out.print("Enetr the element: ");
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter number of left rotation: ");
        int rot = sc.nextInt();
        while(rot!=0){
            int first = arr[0];
            for(int i=0;i<num-1;i++){
                arr[i] = arr[i+1];
            }
            arr[num-1] = first;
            rot--;
        }
        for(int i = 0;i<num;i++){
            System.out.printf("%d ", arr[i]);
        }
    }
}