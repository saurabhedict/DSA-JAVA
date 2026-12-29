class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int arr[] = new int[n+1];
        for(int i = 0; i<n; i++){
            if(lights[i] == 0) continue;
            int from = Math.max(0, i-lights[i]);
            int to = Math.min(n-1, i+lights[i]);
            arr[from]++; //V. imp
            arr[to+1]--; // V. imp
        }//O(n)

        for(int i = 1; i<=n; i++){
             arr[i] += arr[i-1];
        }//O(n)
        //Simple intuition: Prefix sum har index par batata hai ki kitni lights us index ko cover kar rahi hain.

        int i = 0;
        int j = i+1;
        int count = 0;
        while(i<n && j<n){
          if(arr[i] != 0){
            i++;
            j++;
          }
          else{
            if(arr[j] != 0){
               int x = j - i;
               if(x> 0 && x<=3) count++;
               else{
                 count += x/3;
                 if(x%3 != 0) count++;
                }
               i = j + 1;
               j = i + 1;
            }
            else j++;
          }

        }
        j--;
        int x = 0;
        for(int k = i; k<=j; k++){
            if(arr[k] == 0) x++;
        }
        if(x == 0) return count;
        if(x > 0 && x<=3) count++;
        else{
            count += x/3;
            if(x%3 != 0) count++;
        }
    
        return count;
    }
}