import java.util.*;
class alpha_pyramid_18{
    public static void main(String[] args){
        int  n ;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows : ");
        n = sc.nextInt();
       for(int i=0 ; i<n ; i++){
        for (int j=0;j<(n-i-1);j++){
            System.out.print(" ");
        }
        char ch = 'A';
        int breakpoint = (2*i+1)/2;
        for(int j=0 ; j<2*i+1;j++){
            System.out.print(ch);
            if(j<= breakpoint){
                ch++;
            }else{
                ch--;
            }  
        }
        for (int j=0;j<(n-i-1);j++){
            System.out.print(" ");
        }
        System.out.println();
       }
    }
}