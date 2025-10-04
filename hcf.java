//lcm - brute force approach
/*sample input and output
 * 5 -> 1,2,3,4,5 ->(1,5)
 * 10 -> 1,2,3,4,5,6,7,8,9,10 ->(1,5,10)
 * hcf -> is 5
 */
import java.util.Scanner;

class hcf {
    static Scanner sc = new Scanner(System.in);

    public static void main(String args[]){
       
        System.out.print("Enter two numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();

        int hcf=1;
        int smaller = a<b? a:b;
        for(int i =smaller;i>=1;i--){

            if(a%i==0 && b%i==0){
                hcf= i;
                break;
            }
        }
        System.out.println(hcf);

    }
}