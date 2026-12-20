// class Solution {
//     public String LCS(String a, String b){
//         int n = a.length();
//         int m = b.length();
//         int[][] dp = new int[n+1][m+1];
//         for(int i = 1; i<n+1; i++){
//             for(int j = 1; j<m+1; j++){
//                 if(a.charAt(i-1) == b.charAt(j-1)){
//                     dp[i][j] = 1 + dp[i-1][j-1];
//                 }
//                 else dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
//             }
//         }
//         StringBuilder sb = new StringBuilder("");
//         int i = n, j = m;
//         while(i>0 && j>0){
//             if(a.charAt(i-1) == b.charAt(j-1)){
//                 sb.append(a.charAt(i-1));
//                 i--; j--;
//             }
//             else{
//                 int left = dp[i][j-1];
//                 int top = dp[i-1][j];
//                 if(left > top) j--;
//                 else i--;
//             }
//         }
//         sb.reverse();
//         System.out.println(sb);
//         return sb.toString();
//     }
//     public String shortestCommonSupersequence(String a, String b) {
//         String lcs = LCS(a, b);
//         int i = 0, j = 0, k = 0; //i -->a, j -->b, k -->lcs
//         StringBuilder ans = new StringBuilder("");
//         while(i<a.length() && j<b.length() && k<lcs.length()){
//             while(a.charAt(i) != lcs.charAt(k)){
//                 ans.append(a.charAt(i));
//                 i++;
//             }
//             while(b.charAt(j) != lcs.charAt(k)){
//                 ans.append(b.charAt(j));
//                 j++;
//             }
//             ans.append(lcs.charAt(k));
//             i++; j++; k++;
//         }
//         while(i<a.length()){
//                 ans.append(a.charAt(i));
//                 i++;
//         }
//         while(j < b.length()){
//                 ans.append(b.charAt(j));
//                 j++;
//         }
//         return ans.toString();
//     }
// }




class Solution {
    public String LCS(String a, String b){
        int n = a.length();
        int m = b.length();
        int[][] dp = new int[n+1][m+1];
        for(int i = 1; i<n+1; i++){
            for(int j = 1; j<m+1; j++){
                if(a.charAt(i-1) == b.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }
                else dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
            }
        }
        StringBuilder sb = new StringBuilder("");
        int i = n, j = m;
        while(i>0 && j>0){
            if(a.charAt(i-1) == b.charAt(j-1)){
                sb.append(a.charAt(i-1));
                i--; j--;
            }
            else{
                int left = dp[i][j-1];
                int top = dp[i-1][j];
                if(left > top) j--;
                else i--;
            }
        }
        sb.reverse();
        // System.out.println(sb);
        return sb.toString();
    }
    public String shortestCommonSupersequence(String a, String b) {
        String lcs = LCS(a, b);
        int i = 0, j = 0, k = 0; //i -->a, j -->b, k -->lcs
        StringBuilder ans = new StringBuilder("");
        while(k<lcs.length()){
            while(a.charAt(i) != lcs.charAt(k)){
                ans.append(a.charAt(i));
                i++;
            }
            while(b.charAt(j) != lcs.charAt(k)){
                ans.append(b.charAt(j));
                j++;
            }
            ans.append(lcs.charAt(k));
            i++; j++; k++;
        }
        while(i<a.length()){
                ans.append(a.charAt(i));
                i++;
        }
        while(j < b.length()){
                ans.append(b.charAt(j));
                j++;
        }
        return ans.toString();
    }
}