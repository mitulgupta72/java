import java.util.*;

public class stringB{
    public static void main(String args[]){
        StringBuilder sb= new StringBuilder("hellow");
        System.out.println(sb);
        char ch =sb.charAt(0);
        System.out.println(ch);
        sb.setCharAt(0,'d');
        System.out.println(sb);
        sb.insert(2,"k");
        System.out.println(sb); 
        sb.deleteCharAt(0);
        System.out.println(sb); 
        sb.append('k');
        System.out.println(sb); 

    }
}