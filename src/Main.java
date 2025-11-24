import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Podaj bok trójątka:");
            int n =sc.nextInt();
        char znak = '*';
        for (int i = 1; i<=n; i++) {
            for (int s=0; s<n-i; s++){
                System.out.print(" ");
            }
            if (i ==1){
                System.out.print(znak);
            }else if (i==n){
            for (int j = 0; j<n; j++){
                System.out.print(znak);
            }
                System.out.println();
            }else{
                System.out.print(znak);
                for(int j=0; j<i-2; j++){
                    System.out.print(" ");
                }
                System.out.println(znak);
            }
        }
    }
}


    
                    
                
            
              
            

            
            
               