
package abelido.prelim;

import java.util.Scanner;

public class AbelidoPrelim {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        double pa;
        double ir;
        
        System.out.print("Enter principal amount: ");
        pa = sc.nextDouble();
        System.out.print("Enter annual interest rate (%):");
        ir = sc.nextDouble();
        
        float tot = (float)(pa * ir);
        float total = tot / 100;
                
                
        System.out.printf("Interest for one year: %.2f", total);
    }
    
}
