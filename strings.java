import java.util.*;

public class strings {
    public static void main(String args[]) {
        String s = "mitul bhai ya ki jai";
        String s1 = "abcdef";
        s1 += "k";
        System.out.println(s1);
        System.out.println(s);
        System.out.println(s1.charAt(0));
        String[] arr = s.split(" ");
        for (String val : arr)
            System.out.println(val);
        for (int i = 0; i < s1.length(); i++) {
            for (int j = i; j <= s1.length(); j++) {
                System.out.println(s1.substring(i, j));
            }
        }

        // strings are immutable
        // below two strings have same acess same refrence point that then points to hello  
        String s3="hello";
        String s4="hello";
        // this creates a new refrence to hello array which now points to hello
        String s5=new String("hello");
        System.out.println(s3==s4);      // this gives true 

        System.out.println(s3==s5);        //while this gives false 
        //  so always use euquals to compare two string 
        System.out.println(s3.equals(s5));  // now it will give true 

        char ch1=s5.charAt(2);
        System.out.println(ch1);


    }
}