import java.util.*;
public class maxmin{
    public static void main(String[] args){
         Scanner Sc=new Scanner(System.in);
         System.out.println("enter the size");
          int size=Sc.nextInt();
         int[] number=new int[size];
         System.out.println("enter the numbers");
        for(int i=0;i<size;i++){
            number[i]=Sc.nextInt();
        }
        int max =  Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        
         
    for(int i=0;i<number.length;i++){
        if (number[i]<min) {
            
           min=number[i];
            
        }
        if (number[i]>max){
           max=number[i];
            
        }
        
            
        }
        System.out.println("the number is minimum"  +min);
        System.out.println("the number is minimum"  +max);
       
    }

    }

