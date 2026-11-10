package Array;

import java.util.Scanner;

public class Arrayss {

    public void Traversal(int []a){
        System.out.println("The Traversa");
        for (int i = 0; i<a.length; i++)
            System.out.println("Index["+i+"]="+a[i]);
  }

    public void raverseTraversal(int []a) {
        System.out.println("The raverseTraversal");
        for (int i = a.length-1;i>=0;i--)
            System.out.println("Index[" + i + "]="+a[i]);
    }  }
