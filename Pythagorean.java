import java.util.Scanner;
public class Pythagorean {
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the limit:");
        int l=sc.nextInt();
        System.out.println("The Phthagorean triplets in the range are :");
        for(int i=1;i<=l;i++){
            for(int j=i;j<=l;j++){
                for(int k=j;k<=l;k++){
                    if(i*i+j*j==k*k){
                        System.out.printf("%d %d %d \n",i,j,k);
                    }
                }
            }
        }
        sc.close();
    }
    
}
