import java.util.*;

public class array{

    public static void fun(int[][] arr){

        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int[][] arr= new int[2][3];
        arr[0][0]=11;
        arr[0][1]=12;
        arr[0][2]=13;
        arr[1][0]=14;
        arr[1][1]=15;
        arr[1][2]=16;
        
        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        int [][]  arr1= new int[2][];
        arr1[0]=new int [3];
        arr1[1]=new int [4];
        arr1[0][0]=11;
        arr1[0][1]=12;
        arr1[0][2]=13;
        arr1[1][0]=14;
        arr1[1][1]=15;
        arr1[1][2]=16;
        arr1[1][3]=17;
        // for (int i=0;i<arr1.length;i++){
        //     for (int j=0;j<arr1[i].length;j++){
        //         System.out.print(arr1[i][j]+" ");
        //     }
        //     System.out.println();
        // }
        fun(arr1);
    }
}