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



class Solution {
    public int solve(int i, int j, StringBuilder a, StringBuilder b, int[][] dp){
        if(i<0 && j<0) return 0;
        if(i<0) return j+1;
        if(j<0) return i+1;
        if(dp[i][j] != -1) return dp[i][j];
        if(a.charAt(i) == b.charAt(j)) return dp[i][j] = solve(i-1, j-1, a, b, dp);
        else{
            int replace =  1 + solve(i-1, j-1, a, b, dp);
            int delete = 1 + solve(i-1, j, a, b, dp);
            int insert = 1 + solve(i, j-1, a, b, dp);
            return dp[i][j] = Math.min(replace, Math.min(delete, insert));
        }
    }
    public int minDistance(String word1, String word2) {
        int n1 = word1.length();
        int n2 = word2.length();
        if(n1 ==0 && n2 == 0) return 0;
        if(n1 == 0) return n2;
        if(n2 == 0) return n1;
        StringBuilder a = new StringBuilder(word1);
        StringBuilder b = new StringBuilder(word2);
        int[][] dp = new int[n1][n2];
        for(int i = 0; i<n1; i++){
            for(int j = 0; j<n2; j++){
                dp[i][j] = -1;
            }
        }
        int ans = solve(n1-1, n2-1, a, b, dp);
        return ans;
        }
}