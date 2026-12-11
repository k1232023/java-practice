import java.util.*;

public class Hello {
    public static void main( String[]args) {
      Scanner sc= new Scanner( System.in);
      int choice;
      do{
        System.out.println("Enter 1 for enter");
        System.out.println("Enter 0 for exit");
          choice = sc.nextInt();
      if(choice==1){
    System.out.println("Enter marks:");
    int marks = sc.nextInt();

    if( marks>=90){
      
        System.out.println(" This is good");
      
      }  else if(marks>=60 ){
            System.out.println("This is also good");
        }else if (marks>=0){
    System.out.println(" This is as well");
 }else{
        System.out.println(" invalid marks");
 }
    }
} while(choice!=0);
            System.out.println("program ended");
} // main closer
      } // class closer
      
    

