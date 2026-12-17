// class Solution {
//     public int solve(int i, int j, String s){
//         if(i >= j) return 0;
//         if(s.charAt(i) == s.charAt(j)) return solve(i+1, j-1, s);
//         else return 1 + Math.min(solve(i+1, j, s), solve(i, j-1, s));
//     }
//     public int minInsertions(String s) {
//         int n = s.length();
//         int i = 0;
//         int j = n-1;
//         int ans = solve(i, j, s);
//         return ans;
//     }
// }




class Solution {
    public int solve(int i, int j, String s, int[][] dp){
        if(i >= j) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        if(s.charAt(i) == s.charAt(j)) return dp[i][j] = solve(i+1, j-1, s, dp);
        else return dp[i][j] = 1 + Math.min(solve(i+1, j, s, dp), solve(i, j-1, s, dp));
    }
    public int minInsertions(String s) {
        int n = s.length();
        int i = 0;
        int j = n-1;
        int[][] dp = new int[n][n];
        for(int x = 0; x<n; x++){
            for(int k = 0; k<n; k++){
               dp[x][k] = -1;
            }
        }
        int ans = solve(i, j, s, dp);
        return ans;
    }
}