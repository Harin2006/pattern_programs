import java.util.Scanner;

class hallow_pattern21{
    public static void main(String [] args){
        int n;
        Scanner sc = new Scanner(System.in);
        System .out.print("Enter number of rows : ");
        n = sc.nextInt();
        for(int i= 0 ; i<n;i++){
            for (int j= 0 ; j<n; j++){
                if(i==0|| j==0 || i== n-1 || j== n-1 ){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}