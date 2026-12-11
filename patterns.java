import java.util.*;

public class patterns {
    public static void main(String[] args) {
        int n=5;
       
// outer loop
        for( int i=1; i<=n;i++){
for( int s=1; s<=n-i; s++){
    System.out.print(" ");
}
// inner loop
for( int j=i; j>=1;j--){
    System.out.print(j+" ");
}
for( int j=2; j<=i; j++) {
System.out.print(j+" ");
}
System.out.println(" *");
        }
}
    }
    
