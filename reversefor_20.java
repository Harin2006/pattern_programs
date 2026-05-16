import java.util.*;
class reversefor_20{
    public static void main(String[] args){
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("enter no of rows :");
        n =  sc.nextInt();
        int space = 2*n;
        for(int i = 0; i<n; i++){
            for(int j = n; j>i;j--){
                System.out.print("*");
            }
            for(int j = 0;j<2*i ;j++){
                System.out.print(" ");
                
            }
            for(int j = n; j>i;j--){
                System.out.print("*");
            }
            System.out.println();
        }
        
    }
}