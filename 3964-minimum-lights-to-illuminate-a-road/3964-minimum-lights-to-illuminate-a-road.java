// class Solution {
//     public int minLights(int[] lights) {
//         int n = lights.length;
//         int[] arr = new int[n];
//         for(int i = 0; i<n; i++){
//             if(lights[i] == 0) continue;
//             int from = Math.max(0, i-lights[i]);
//             int to = Math.min(n-1, i+lights[i]);
//             for(int j = from; j<=to; j++){
//                 arr[j] = 1;
//             }
//         }
        
//         int count = 0;
//         int i = 0;
//         int j = i+1;
//         while(j < n){
//            if(arr[i] != 1){
//              if(arr[j] == 0) j++;
//              else{
//                 int x =  j - i;
//                 int req = 0;
//                 if(x <= 3) req += 1;
//                 else{
//                     req += x/3;
//                     if(x % 3 > 0) req +=1;
//                 }
//                 count += req;
//                 i = j;
//                 j = i+1;
//              }
//            }
//            else{
//              i = j;
//              j = i+1;
//            }

//         }
//         j--;
//         int length = 0;
//         int req  = 0;
//         for(int k = i; k<=j; k++){
//             if(arr[k] == 0) length++;
//         }
//         if(length <= 3 && length > 0) req += 1;
//         else{
//             req += length/3;
//             if(length % 3 > 0) req +=1;
//         }
//         count += req;
//         return count;
//     }
// }





class Solution {
    public int minLights(int[] lights) {
       int n = lights.length;
int[] arr = new int[n + 1];

for(int i = 0; i < n; i++){
    if(lights[i] == 0) continue;

    int from = Math.max(0, i - lights[i]);
    int to = Math.min(n - 1, i + lights[i]);

    arr[from]++;
    arr[to + 1]--;
}

// Prefix Sum
for(int i = 1; i < n; i++){
    arr[i] += arr[i - 1];
}

// Convert coverage into 0 or 1
for(int i = 0; i < n; i++){
    if(arr[i] > 0) arr[i] = 1;
}
        
        int count = 0;
        int i = 0;
        int j = i+1;
        while(j < n){
           if(arr[i] != 1){
             if(arr[j] == 0) j++;
             else{
                int x =  j - i;
                int req = 0;
                if(x <= 3) req += 1;
                else{
                    req += x/3;
                    if(x % 3 > 0) req +=1;
                }
                count += req;
                i = j;
                j = i+1;
             }
           }
           else{
             i = j;
             j = i+1;
           }

        }
        j--;
        int length = 0;
        int req  = 0;
        for(int k = i; k<=j; k++){
            if(arr[k] == 0) length++;
        }
        if(length <= 3 && length > 0) req += 1;
        else{
            req += length/3;
            if(length % 3 > 0) req +=1;
        }
        count += req;
        return count;
    }
}


