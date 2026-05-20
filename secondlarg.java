import java.util.Scanner;

class secondlarg{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int num = sc.nextInt();
        int arr[] = new int[num];
        for(int i = 0;i<num;i++){
            System.out.print("Enter a number: ");
            arr[i]= sc.nextInt();
        }
        int largest =0;
        int second = 0;
        for (int i = 1;i<num;i++){
            if(arr[largest]<arr[i]){
                second = largest;
                largest = i;
            }
            else{
                if(arr[second]<arr[i]){
                    second = i;
                }
            }
        }
        System.out.printf("Second largest is: %d",arr[second]);
    }
}