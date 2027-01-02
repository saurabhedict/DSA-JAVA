class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0 ; i<n; i++){
            char ch = s.charAt(i);
            int asccii = (int)ch;
            if(ch>= 97 && ch <= 122) continue;
            else{
                int num = ch - '0';
                list.add(num);
            }
        }
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i<list.size(); i++) set.add(list.get(i));   
        list.clear();
        for(int num : set) list.add(num);
        Collections.sort(list);
        if(list.size() <= 1) return -1;
        return list.get(list.size()-2);
    }
}