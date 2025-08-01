
package macalinao;

import java.util.Scanner;

public class Macalinao {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        
        System.out.println("Enter name:");  
        String name = sc.nextLine();
        
        System.out.println("Enter Birth Year:");
        int by = sc.nextInt();
        
            int age = 2025 - by;
            
        System.out.println("\nHello" + "youre age is"+age);
        
             
                
    }
    
}
