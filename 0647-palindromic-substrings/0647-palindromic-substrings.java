class Solution {
    public boolean isPalindrome(String s){
        int n = s.length();
        int i = 0; int j = n-1;
        while(i<=j){
            if(s.charAt(i) != s.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }
    public int countSubstrings(String s) {
        int n = s.length();
        int count = 0;
        for(int i = 0; i<n; i++){
            for(int j = i; j<n; j++){
               boolean ans = isPalindrome(s.substring(i, j+1));
               if(ans) count++;
            }
        }
        return count;
    }
}