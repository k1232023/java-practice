import java.util.*;

public class Prime {
    public static void main ( String[]args){
        Scanner sc= new Scanner(System.in);


        int prime = sc.nextInt();
int i = 2;
boolean isprime = true ;   
do{
   if ( prime % i ==0){
    isprime = false;
    break;
   }
         i++;
} while( i<= prime/2);
if ( isprime){
    System.out.println("the number is prime");
}
else{
    System.out.println(" the number is not prime");

}        

    }
    
}
