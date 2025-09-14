import java.util.*;
import java.util.Scanner;
public class guessnumber {

    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        int myNumber=(int) (Math.random()*100);
        int usernumber=0;
        do{
            System.out.println("guess my number(1-100)");
            usernumber=Sc.nextInt();
            if (usernumber ==myNumber) {
                System.out.println(" Congratulation  you won the game yaa  ");
                break;
                
            }
            else if (usernumber> myNumber) {
                System.out.println("the number is large");

                
            }
            else{
                System.out.println("your number is small");
            }
        


        } while(usernumber>=0);
        System.out.println("my number was");
        System.out.println(myNumber);
    }
}