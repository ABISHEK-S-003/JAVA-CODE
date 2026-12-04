import java.util.Scanner;
public class valleycount{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no. of steps:");
        int steps=sc.nextInt();
        System.out.println("\nEnter the gary's steps:");
        String s=sc.next();
        int l=0;
        int v=0;
        for(int i=0;i<steps;i++){
            if(s.charAt(i)=='U'){
                l++;
            }else{
                l--;
            }
            if(l==0&&s.charAt(i)=='U'){
                v++;
            }
        }
        System.out.println("\nThe number of valley he walked through is "+v+".");
        sc.close();
    }
}