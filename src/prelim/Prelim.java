
package prelim;

import java.util.Scanner;


public class Prelim {

    
    public static void main(String[] args) {
        
        Scanner input = new Scanner (System.in);
       
        System.out.print("Enter Prelim Score: ");
        float prescore = input.nextFloat();
        
        System.out.print("Enter Midterm Score: ");
        float midscore = input.nextFloat();
        
        float total = (prescore + midscore)/2;
        
        System.out.printf("Total Average:%.2f\n", total);
        
    }
    
}
