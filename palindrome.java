import java.util.Scanner;
class leetcode{
public static void main(String args[]){
  Scanner sc= new Scanner(System.in);
  int x= sc.nextInt();
  if(x<0) return false;
  int rev=0;
  int org= x;
  while(x>0){
    rev= rev*org +(x%10);
    x=x/10;
  } return rev==org;
  
}
}
