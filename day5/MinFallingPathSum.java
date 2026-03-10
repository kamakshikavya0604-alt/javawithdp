class MinFallingPathSum {
    public int minFallingPathSum(int[][] matrix) {
       int n=matrix.length;
       int[][] dp=new int[n][n];
       for(int i=0;i<n;i++)
       dp[0][i]=matrix[0][i];
       for(int i=1;i<n;i++){
            for(int j=0;j<n;j++){
                int up=dp[i-1][j];
                int upleft=(j>0)?dp[i-1][j-1]:Integer.MAX_VALUE;
                int upright=(j<n-1)?dp[i-1][j+1]:Integer.MAX_VALUE;
                dp[i][j]=matrix[i][j]+Math.min(up,Math.min(upleft,upright));
            }
        }
        int min=Integer.MAX_VALUE;
        for (int i=0;i<n;i++)
        min=Math.min(min,dp[n-1][i]);
        return min; 
    }
    public static void main(String[] args) {
        MinFallingPathSum mf=new MinFallingPathSum();
        int[][] matrix= {{2,1,3},{6,5,4},{7,8,9}};
        int result=mf.minFallingPathSum(matrix);
        System.out.println(result);
    }
}