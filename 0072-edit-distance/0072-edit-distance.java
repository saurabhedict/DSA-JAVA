// class Solution {
//     public int solve(int i, int j, StringBuilder a, StringBuilder b){
//         if(i<0 && j<0) return 0;
//         if(i<0) return j+1;
//         if(j<0) return i+1;
//         if(a.charAt(i) == b.charAt(j)) return solve(i-1, j-1, a, b);
//         else{
//             int replace =  1 + solve(i-1, j-1, a, b);
//             int delete = 1 + solve(i-1, j, a, b);
//             int insert = 1 + solve(i, j-1, a, b);
//             return Math.min(replace, Math.min(delete, insert));
//         }
//     }
//     public int minDistance(String word1, String word2) {
//         int n1 = word1.length();
//         int n2 = word2.length();
//         if(n1 ==0 && n2 == 0) return 0;
//         if(n1 == 0) return n2;
//         if(n2 == 0) return n1;
//         StringBuilder a = new StringBuilder(word1);
//         StringBuilder b = new StringBuilder(word2);
//         int ans = solve(n1-1, n2-1, a, b);
//         return ans;
//         }
// }



// class Solution {
//     public int solve(int i, int j, StringBuilder a, StringBuilder b, int[][] dp){
//         if(i<0 && j<0) return 0;
//         if(i<0) return j+1;
//         if(j<0) return i+1;
//         if(dp[i][j] != -1) return dp[i][j];
//         if(a.charAt(i) == b.charAt(j)) return dp[i][j] = solve(i-1, j-1, a, b, dp);
//         else{
//             int replace =  1 + solve(i-1, j-1, a, b, dp);
//             int delete = 1 + solve(i-1, j, a, b, dp);
//             int insert = 1 + solve(i, j-1, a, b, dp);
//             return dp[i][j] = Math.min(replace, Math.min(delete, insert));
//         }
//     }
//     public int minDistance(String word1, String word2) {
//         int n1 = word1.length();
//         int n2 = word2.length();
//         if(n1 ==0 && n2 == 0) return 0;
//         if(n1 == 0) return n2;
//         if(n2 == 0) return n1;
//         StringBuilder a = new StringBuilder(word1);
//         StringBuilder b = new StringBuilder(word2);
//         int[][] dp = new int[n1][n2];
//         for(int i = 0; i<n1; i++){
//             for(int j = 0; j<n2; j++){
//                 dp[i][j] = -1;
//             }
//         }
//         int ans = solve(n1-1, n2-1, a, b, dp);
//         return ans;
//         }
// }





class Solution {
    public int minDistance(String a, String b) {
        int n = a.length();
        int m = b.length();
        if(n ==0 && m == 0) return 0;
        if(n == 0) return m;
        if(m == 0) return n;
        int[][] dp = new int[n][m];
        for(int i = 0; i<n; i++) {
            for(int j = 0; j<m; j++){
                int p = (i<=0 && j<=0) ? 0 : (j<=0) ? i : (i<=0) ? j : dp[i-1][j-1];
                int q = (j<=0) ? i : dp[i][j-1];
                int r = (i<=0) ? j : dp[i-1][j];
                if(a.charAt(i) == b.charAt(j)) dp[i][j] = p;
                else dp[i][j] = 1 + Math.min(p, Math.min(r, q));
            }
            }
        
         return dp[n-1][m-1];
    }
}




// class Solution {
//     public int minDistance(String a, String b) {
//         int n = a.length();
//         int m = b.length();
//         if(n ==0 && m == 0) return 0;
//         if(n == 0) return m;
//         if(m == 0) return n;
//         int[][] dp = new int[n+1][m+1];
//         for(int i = 1; i<=n; i++) {
//             for(int j = 1; j<=m; j++){
//                 int p = (j<=1) ? i-1 : (i<=1) ? j-1 : dp[i-1][j-1];
//                 int q = (j<=1) ? i-1 : dp[i][j-1];
//                 int r = (i<=1) ? j-1 : dp[i-1][j];
//                 if(a.charAt(i-1) == b.charAt(j-1)) dp[i][j] = p;
//                 else dp[i][j] = 1 + Math.min(p, Math.min(r, q));
//             }
//             }
        
//          return dp[n][m];
//     }
// }