import java.util.*;

 public class condition{
  
 public static void main(String[]args){ 
        Scanner sc = new Scanner(System.in); 

        

        char op = sc.next().charAt(0);

        switch(op){
            case ('+'):{

            
                int a = sc.nextInt();
                int b = sc.nextInt();
                int sum = a + b;
                System.out.println(a+b);
                
                break;}
            case ('-'):{
            
                int a= sc.nextInt();
                int b= sc.nextInt();
                int sub = a - b;
                System.out.println(a-b);
                break; }
            case ('*'): {

            
                int a = sc.nextInt();
                int b = sc.nextInt();
                int mul = a * b;
                System.out.println(a*b);
                break; }
            case ('/'): {

                int a = sc.nextInt();
                int b = sc.nextInt();
            int div = a / b;
                System.out.println(a/b); 
                break; } 
            
            default:{
                System.out.println("Invalid operator");
                break;
             }
               
            } // switch close
        } // main method close
 
 } // class close

              
