public class CountSubset{
    static int countSubset(int[] nums,int T){
        int n=nums.length;
        int[][] dp=new int[n+1][T+1];
        for(int i=1;i<=n;i++)
            dp[i][0]=1;
            for(int i=1;i<=n;i++){
            for(int j=1;j<=T;j++){
                if(nums[i-1]<=j)
                dp[i][j]=dp[i-1][j] + dp[i-1][j-nums[i-1]];
                else
                dp[i][j]=dp[i-1][j];
            }
        }
        return dp[n][T];
    }
    public static void main(String args[]){
        int[] nums={2,1,3};
        int ans=countSubset(nums,3);
        System.out.println(ans);
    }
}                               