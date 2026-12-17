import java.util.Scanner;
public class Spiral {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the rows and columns:");
        int r=sc.nextInt();
        int c=sc.nextInt();
        System.out.println("Enter the values of array:");
        int[][] a=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                a[i][j]=sc.nextInt();
            }
        }
        int top=0;
        int bot=r-1;
        int left=0;
        int right=c-1;
        while(top<=bot&&left<=right){
            for(int i=left;i<=right;i++){
                System.out.print(a[top][i]+" ");
            }
            top++;
            for(int j=top;j<=bot;j++){
                System.out.print(a[j][right]+" ");
            }
            right--;
            if(top<=bot){
            for(int k=right;k>=left;k--){
                System.out.print(a[bot][k]+" ");
            }
            bot--;
            }
            if(left<=right){
            for(int l=bot;l>=top;l--){
                System.out.print(a[l][left]+" ");
            }
            left++;
            }
        }
        sc.close();
    }
    
}
