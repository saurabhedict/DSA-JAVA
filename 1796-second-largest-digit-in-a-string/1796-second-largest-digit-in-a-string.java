class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for(int i = 0 ; i<n; i++){
            char ch = s.charAt(i);
            int asccii = (int)ch;
            if(ch>= 97 && ch <= 122) continue;
            else{
                int num = ch - '0';
                max = Math.max(max, num);
            }
        }
         for(int i = 0 ; i<n; i++){
            char ch = s.charAt(i);
            int asccii = (int)ch;
            if(ch>= 97 && ch <= 122) continue;
            else{
                int num = ch - '0';
                if(num != max) smax = Math.max(num, smax);
            }
        }

        if(max == smax || max == Integer.MIN_VALUE || smax == Integer.MIN_VALUE) return -1;
        return smax;
      
    }
}
