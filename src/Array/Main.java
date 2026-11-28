package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Arrayss P =new Arrayss();
        Scanner in = new Scanner(System.in);
        int[] numbers = new int[5];

        P.input(numbers);
        System.out.println("Enter number to search: ");
        int oo= in.nextInt();

        Arrays.sort(numbers);

        int result=P.binarySearch(numbers,0, numbers.length-1, oo);
        //int result=P.linearSearch(num,8 );

       // int []num={1,2,13,4,5,8,9,15,10,6};
        //P.shift_left_delete(num, 2);
        //P.Traversal(num);

        if(result!=-1)
            System.out.println("value found at index: "+result);
        else
            System.out.println("value not found!");


        }
    }
