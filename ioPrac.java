import java.util.*;
public class ioPrac{

    public static void fun(int [] array,int k){
        k=0;
        array[3]=4;
        array[4]=5;
        // array[5]=6;
    }
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        // either this 
        int k= sc.nextInt();
        sc.nextLine(); 
        // or this way 
        int m= Integer.parseInt(sc.nextLine());
        String name=sc.nextLine();
        System.out.println(name+k);
        System.out.println(m);
        int[] arr = new int[5];
        arr[1]=1;
        arr[0]=2;
        arr[2]=7;
        // System.out.println(k);
        sc.close();

        fun(arr,k);
        System.out.println(k);
        for(int v:arr){
            System.out.println(v);
        }
    }
}