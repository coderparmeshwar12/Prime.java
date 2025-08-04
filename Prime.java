import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        int count=0;
        System.out.println("write any number: ");
        Scanner jc=new Scanner(System.in);
        int op=jc.nextInt();
        for(int i=1;i<=op;){
            if(op%2==0) {
                count += 1;
            }
        if(count==0){
            System.out.println("prime number");
            break;
        }
        else{
            System.out.println("non prime number");
            break;
        }
        }
    }
}
