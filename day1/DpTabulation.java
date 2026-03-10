public class DpTabulation {
    static int fibDt(int n){
        int[] fib=new int[8];
        fib[0]=0;
        fib[1]=1;
        for(int i=2;i<=n;i++){
        fib[i]=fib[i-1]+fib[i-2];
    }
        return fib[n];
    }
public static void main(String args[]){
    int ans=fibDt(5);
    System.out.println(ans);
}
}