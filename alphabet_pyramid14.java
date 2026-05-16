
import java.util.Scanner;

class alphabet_pyramid14{
    public static void main(String [] args){
        int n;
        Scanner sc = new Scanner(System.in);
        System .out.print("Enter number of rows : ");
        n = sc.nextInt();

        for (int  i = 0 ; i <= n ; i++){
            for(char ch = 'A'; ch <= 'A'+i;ch++){
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}