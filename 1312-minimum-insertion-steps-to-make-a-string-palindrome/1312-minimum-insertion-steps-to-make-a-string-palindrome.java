class Solution {
    public int solve(int i, int j, StringBuilder a, StringBuilder b, int[][] dp){
        if(i < 0 || j < 0) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        if(a.charAt(i) == b.charAt(j)) return 1 + solve(i-1, j-1, a, b, dp);
        else return dp[i][j] = Math.max(solve(i-1, j, a, b, dp), solve(i, j-1, a, b, dp));
    }
    public String reverse(String s){
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        return sb.toString();
    }
    public int minInsertions(String s) {
        int n = s.length();
        StringBuilder a = new StringBuilder(s);
        StringBuilder b = new StringBuilder(reverse(s));
        int[][] dp = new int[n][n];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                dp[i][j] = -1;
            }
        }
        int ans = n - solve(n-1, n-1, a, b, dp);
        return ans;
    }
}




//M2 : recursion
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





//M2 recursion + memoization: 
// class Solution {
//     public int solve(int i, int j, String s, int[][] dp){
//         if(i >= j) return 0;
//         if(dp[i][j] != -1) return dp[i][j];
//         if(s.charAt(i) == s.charAt(j)) return dp[i][j] = solve(i+1, j-1, s, dp);
//         else return dp[i][j] = 1 + Math.min(solve(i+1, j, s, dp), solve(i, j-1, s, dp));
//     }
//     public int minInsertions(String s) {
//         int n = s.length();
//         int i = 0;
//         int j = n-1;
//         int[][] dp = new int[n][n];
//         for(int x = 0; x<n; x++){
//             for(int k = 0; k<n; k++){
//                dp[x][k] = -1;
//             }
//         }
//         int ans = solve(i, j, s, dp);
//         return ans;
//     }
// }