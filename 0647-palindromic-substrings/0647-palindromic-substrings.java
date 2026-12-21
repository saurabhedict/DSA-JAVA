// class Solution {
//     public boolean isPalindrome(String s){
//         int n = s.length();
//         int i = 0; int j = n-1;
//         while(i<=j){
//             if(s.charAt(i) != s.charAt(j)) return false;
//             i++; j--;
//         }
//         return true;
//     }
//     public int countSubstrings(String s) {
//         int n = s.length();
//         int count = 0;
//         for(int i = 0; i<n; i++){
//             for(int j = i; j<n; j++){
//                boolean ans = isPalindrome(s.substring(i, j+1));
//                if(ans) count++;
//             }
//         }
//         return count;
//     }
// }//Brute force



class Solution {
    public int countSubstrings(String s) {
       int n = s.length();
       int[][] dp = new int[n][n];
       int count = 0;
       for(int k = 0; k<n; k++){  //always remeber this loop condition
        int i = 0;
        int j = k;
        while(i<n && j<n){
         if(i == j){
            dp[i][j] = 1;
            count++;
         }
         else if(j == i+1){
            if(s.charAt(i) == s.charAt(j)){
                dp[i][j] = 1;
                count++;
            }
         }
         else{
            if(s.charAt(i) == s.charAt(j)){
                if(dp[i+1][j-1] == 1){
                    dp[i][j] = 1;
                    count++;
                }
            }
         }
         i++;j++;
       }
    }
    return count;
}
}