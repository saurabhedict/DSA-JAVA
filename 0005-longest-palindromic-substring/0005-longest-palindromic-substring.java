class Solution {
    public String longestPalindrome(String s) {
       int n = s.length();
       int[][] dp = new int[n][n];
       int max = Integer.MIN_VALUE;
       int[] arr = {-1, -1};
       for(int k = 0; k<n; k++){  //always remeber this loop condition
          int i = 0;
          int j = k;
        while(i<n && j<n){
         if(i == j){
            dp[i][j] = 1;
            if(dp[i][j] >= max){
                max = Math.max(max, dp[i][j]);
                arr[0] = i;
                arr[1] = j;
            } 
         }
         else if(j == i+1){
            if(s.charAt(i) == s.charAt(j)){
                dp[i][j] = 2;
                if(dp[i][j] >= max){
                  max = Math.max(max, dp[i][j]);
                  arr[0] = i;
                  arr[1] = j;
                }
            }
         }
         else{
            if(s.charAt(i) == s.charAt(j)){
                if(dp[i+1][j-1] > 0){
                    dp[i][j] = dp[i+1][j-1] + 2;
                    if(dp[i][j] >= max){
                      max = Math.max(max, dp[i][j]);
                      arr[0] = i;
                      arr[1] = j;
                    }
                }
            }
         }
         i++;j++;
       }
    }
    return s.substring(arr[0], arr[1]+1);

    }
}