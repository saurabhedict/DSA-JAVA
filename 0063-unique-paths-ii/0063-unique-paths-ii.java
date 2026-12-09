// class Solution {
//     public int uniquePathsWithObstacles(int[][] arr) {
//         int m = arr.length;
//         int n = arr[0].length;
//         if(arr[0][0] == 1 || arr[m-1][n-1] == 1) return 0;

//         //first row
//         for(int i = 0; i<1; i++) {
//            for(int j = 0; j < n; j++) {
//             if(arr[i][j] != 1) arr[i][j] = 1;
//             else {
//                 arr[i][j] = 0;
//                 while(j != n) {
//                     arr[i][j] = 0;
//                      j++;
//                 }
//             }
//            }
//         }

//         //first col :
//         for(int i = 1; i<m; i++) {
//            for(int j = 0; j < 1; j++) {
//             if(arr[i][j] != 1) arr[i][j] = 1;
//             else {
//                 arr[i][j] = 0;
//                 while(i != m) {
//                     arr[i][j] = 0;
//                      i++;
//                 }
//             }
//            }
//         }

//         for(int i = 1; i<m; i++) {
//             for(int j = 1; j<n; j++) {
//                 if(arr[i][j] != 1) {
//                     arr[i][j] = arr[i-1][j] + arr[i][j-1];
//                 }
//                 else {
//                     arr[i][j] = 0;
//                 }
//             }
//         }
//         return arr[m-1][n-1];
//         }
//     } //TC = O(m*n); SC = O(1)



class Solution {
    public int uniquePathsWithObstacles(int[][] arr) {
        int r = arr.length;
        int c = arr[0].length;
        if(arr[0][0] == 1 || arr[r-1][c-1] == 1) return 0;
        boolean flag = false;
        for(int i = 0; i<c; i++){
            if(flag == true) arr[0][i] = -1;
            else if(arr[0][i] == 1) {
                flag = true;
                arr[0][i] = -1;
            }
            if(flag == false) arr[0][i] = 1;
        }
        flag = false;
        for(int i = 1; i<r; i++){
            if(flag == true) arr[i][0] = -1;
            else if(arr[i][0] == 1){
                flag = true;
                arr[i][0] = -1;
            }
             if(flag == false) arr[i][0] = 1;
        }

        for(int i = 1;  i<=r-1; i++){
            for(int j = 1; j<=c-1; j++){
                if(arr[i][j] == 1) arr[i][j] = -1;
            }
        }
        for(int i = 1;  i<=r-1; i++){
            for(int j = 1; j<=c-1; j++){
               if(arr[i][j] == -1) continue;
               if(arr[i-1][j] != -1 && arr[i][j-1] != -1){
                  arr[i][j] += arr[i-1][j] + arr[i][j-1];
               }
               else if(arr[i-1][j] != -1){
                 arr[i][j] +=  arr[i-1][j];
               }
               else if(arr[i][j-1] != -1){
                 arr[i][j] +=  arr[i][j-1];
               }
            }
        }
        if(arr[r-1][c-1] == -1) return 0;
        return arr[r-1][c-1];
    } 
    } 