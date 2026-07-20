package codingal.SecondSetOfClasses.classFive;

import java.util.Scanner;

public class project {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the combination you would like to rotate: ");
        String str = scn.next();

        for (int i = 0; i < str.length(); i++) {
            String rotated = str.substring(str.length()-i)+str.substring(0,str.length()-1);     
            System.out.println(rotated);
        }
        scn.close();
    }
    
}
