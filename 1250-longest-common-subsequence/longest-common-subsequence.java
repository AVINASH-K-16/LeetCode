class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[][] dp = new int[m][n];
        for(int i = 0 ; i < m ; i++){
            Arrays.fill(dp[i] , -1);
        }
        return solve(m-1,n-1,text1,text2,dp);
        
    }
    public static int solve(int index1 , int index2 , String s , String t , int[][] dp){
        if(index1<0 || index2<0) return 0;

        if(dp[index1][index2]!=-1) return dp[index1][index2];
        if(s.charAt(index1)==t.charAt(index2)){
            return dp[index1][index2] = 1 + solve(index1-1 , index2-1 , s , t , dp);
        }
        return dp[index1][index2] = 0 + Math.max(solve(index1-1 , index2 , s , t,dp),solve(index1,index2-1,s,t,dp));
    }
}