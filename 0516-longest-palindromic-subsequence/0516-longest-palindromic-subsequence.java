// class Solution {
//     public int solve(int i, int j, StringBuilder s){
//         if(i == j) return 1;
//         if(i > j) return 0;
//         if(s.charAt(i) == s.charAt(j)) return 2 + solve(i+1, j-1, s);
//         else return Math.max(solve(i+1, j, s), solve(i, j-1, s));
//     }
//     public int longestPalindromeSubseq(String s) {
//         StringBuilder sb = new StringBuilder(s);
//         int n = sb.length();
//         if(n <= 1) return n;
//         int ans = solve(0, n-1,sb);
//         return ans;
//     }
// }



// class Solution {
//     public int solve(int i, int j, StringBuilder s, int[][] dp){
//         if(i == j) return 1;
//         if(i > j) return 0;
//         if(dp[i][j] != -1) return dp[i][j];
//         if(s.charAt(i) == s.charAt(j)) return dp[i][j] = 2 + solve(i+1, j-1,s, dp);
//         else return dp[i][j] = Math.max(solve(i+1, j, s, dp), solve(i, j-1, s, dp));
//     }
//     public int longestPalindromeSubseq(String s) {
//         StringBuilder sb = new StringBuilder(s);
//         int n = sb.length();
//         if(n <= 1) return n;
//         int[][] dp = new int[n][n];
//         for(int i = 0; i<n; i++){
//             for(int j = 0; j<n; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         int ans = solve(0, n-1,sb, dp);
//         return ans;
//     }
// }




//Method 2 : reverse the String
class Solution {
    public int solve(int i, int j, StringBuilder a, StringBuilder b, int[][] dp){
        if(i<0 || j<0) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        if(a.charAt(i) ==  b.charAt(j)) return dp[i][j] = 1 + solve(i-1, j-1, a, b, dp);
        else return dp[i][j] = Math.max(solve(i-1, j, a, b, dp), solve(i, j-1, a, b, dp));
    }
    public String reverse(String s){
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        return sb.toString();
    }
    public int longestPalindromeSubseq(String s) {
        StringBuilder a = new StringBuilder(s);
        StringBuilder b = new StringBuilder(reverse(s));
        int n1 = a.length(), n2 = b.length();
        int[][] dp = new int[n1][n2];
        for(int i = 0; i<n1; i++){
            for(int j = 0; j<n2; j++){
                dp[i][j] = -1;
            }
        }
        int ans = solve(n1-1, n2-1, a, b, dp); // i--> index of a && j--> index of b
        return ans;
    }
}