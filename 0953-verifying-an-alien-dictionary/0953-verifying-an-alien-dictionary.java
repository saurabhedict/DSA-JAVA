class Solution {
    public boolean compare(String a, String b, HashMap<Character, Integer> map){
        int n = Math.min(a.length(), b.length());
        boolean flag = true;
        for(int i = 0; i<n; i++){
            int val1 = map.get(a.charAt(i));
            int val2 = map.get(b.charAt(i));
            if(val1 > val2) return false;
            if(val1 < val2) return true;
        }
        if(a.length() > b.length()) return false;
        return true;
    }
    public boolean isAlienSorted(String[] words, String order) {
        int n = order.length();
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i<n; i++){
            char ch = order.charAt(i);
            map.put(ch, i+1);
        }

        boolean flag = true;
        for(int i = 0; i<words.length-1; i++){
            String first = words[i];
            String second = words[i+1];
            boolean compare = compare(first, second, map);
            if(!compare) flag = false;
        }
        return flag;
    }
}