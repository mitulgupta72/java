import java.util.*;

public class solution{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int l1=sc.nextInt();
        sc.nextLine();
        int l2=sc.nextInt();
        sc.nextLine();
        int[] arr= new int[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            sc.nextLine();

        }
        int sum=0,count=0;
        for(int j=0;j<arr.length;j++){
            if(arr[j]<l2 && arr[j]>l1){
                sum+=arr[j];
                count++;
            }
            
        }
        int avg =sum/count;
        System.out.println(avg);
        sc.close();

    }
}