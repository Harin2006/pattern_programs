public class reverseStarPattern1 {
    /*
          *
         **
        ***
          */
    public static void main(String[] args) {
        int space=4;
        for (int i = 1; i <= 5; i++) { 
            //space 
            //4,3,2,1
            for(int j=1;j<=space;j++){
                System.out.print( " ");

            }     
            
            for (int j = 1; j <=i; j++) { 
                System.out.print("*");
            }
            space --;
            System.out.println();           
        }
    }
}