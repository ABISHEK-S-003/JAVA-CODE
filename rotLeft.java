import java.util.Scanner;
import java.util.Arrays;
public class rotLeft {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size and no. of left rotations :");
    int s=sc.nextInt();
    int lr=sc.nextInt();
    System.out.println("Enter the Array values:");
    int[] a=new int[s];
    int j=0;
    for(int i=0;i<s;i++){
        a[i]=sc.nextInt();
    }
    int[] ar=new int[s];
    for(int i=0;i<s;i++){
        if(i+lr<s){
            ar[i]=a[i+lr];
        }else{
            ar[i]=a[j];
            j++;
        }
    }
    String st=Arrays.toString(ar);
        System.out.println(st);
        sc.close();
}
}
