package Array;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.awt.*;

import java.util.Scanner;



public class Main {
    public static void main(String[] args) {
        // int []num={1,2,3,4,5,6,7,8};
        Scanner N=new Scanner(System.in);
        Arrayss P =new Arrayss();

        int []num=new int[6];

        System.out.println("Enter "+num.length+" element");

        for(int i=0;i<num.length;i++){

            num[i]=N.nextInt();
        }
        P.Traversal(num);
        P.raverseTraversal(num);

        }

    }
