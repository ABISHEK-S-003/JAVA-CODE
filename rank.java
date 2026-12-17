import java.util.Scanner;
public class rank {
        public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no. of ranks:");
        int n=sc.nextInt();
        System.out.println("Enter the ranks:");
        int[] a=new int[n];
        int c=0;
        int min=sc.nextInt();
        a[0]=min;
        
        for(int i=1;i<n;i++){
            a[i]=sc.nextInt();
            if(min>a[i]){
                min=a[i];
                c++;
            }
        }
        System.out.println("The no. of ranks cut is "+c+".");
        sc.close();
    }
}