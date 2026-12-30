class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        HashMap<String, Integer> map = new HashMap<>();
        
        for(int i = 0; i<n; i++){
            if(map.containsKey(arr[i])){
                int freq = map.get(arr[i]);
                map.put(arr[i], freq+1);
            }
            else map.put(arr[i], 1); 
        }

        int x =  1;
        for(int i = 0; i<n; i++){
            if(map.get(arr[i]) == 1 && x == k) return arr[i];
            if(map.get(arr[i]) == 1) x++;
        }
        return "";
    }
}