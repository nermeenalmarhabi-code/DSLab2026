package Array;

public class Main {
    public static void main(String[] args) {
        Arrayss P =new Arrayss();
        int []num={1,2,3,4,1,5,8,9,3,2,6};
        int result=P.linearSearch(num,8 );

        P.update(num,2,10);

        if(result!=-1)
            System.out.println("value found at index: "+result);
        else
            System.out.println("value not found!");

        }
    }
