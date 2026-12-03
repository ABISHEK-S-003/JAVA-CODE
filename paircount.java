public class paircount {
    public static void main(String[] args){
        int[] a={1,2,1,2,1,3,2};
        int[] f=new int[100];
        int pair=0;
        for(int i=0;i<a.length;i++){
            f[a[i]]++;
            if(f[a[i]]==2){
                pair++;
                f[a[i]]=0;
            }
        }
        System.out.println("The no. of pairs is "+pair+".");
    }
}
