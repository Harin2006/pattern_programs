// 0 1  1  2  3  5  8  13
class fibanocci{
public static void main(String[]args){
    int n1 =0 ;
    int n2 = 1;
   for(int i=1; i<=7;i++){
    System.out.print( n1 + " ");
    int sum = n1+n2;
    n1 = n2;
    n2 = sum;
   }
   
}
}