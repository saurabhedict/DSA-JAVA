// class Solution {
//     public void BFS(int i, int[][] isConnected, boolean[] visited){
//       Queue<Integer> q = new LinkedList<>();
//       int n = isConnected.length;
//       q.add(i);
//       visited[i] = true;
//       while(!q.isEmpty()){
//         int front = q.remove();
//         for(int j=0; j<n; j++){
//            if(isConnected[front][j] == 1 && visited[j] == false){
//             q.add(j);
//             visited[j] = true;
//            }
//         }
//       }

//     }
//     public int findCircleNum(int[][] isConnected) {
//         int n = isConnected.length; //number of cities/vertex

//         boolean[] visited = new boolean[n];
//         int count  = 0;
//         for(int i = 0; i<n; i++){
//             if(visited[i] != true){
//                 BFS(i, isConnected, visited);
//                 count++;
//             }
            
//         }
//         return count;
//     }
// }



// class Solution {
//     public void DFS(int i, int[][] isConnected, boolean[] visited){
//       int n = isConnected.length;
//       visited[i] = true;
//       for(int j = 0; j<n; j++){
//         if(isConnected[i][j] == 1 && visited[j] == false ){ //first condition kya i --> j se connected hai, if yes then kya visited[j] khi already to visited nhi if nhi then usko hi pehle DFS lga do.
//             DFS(j, isConnected, visited);
//         }
//       }

//     }
//     public int findCircleNum(int[][] isConnected) {
//         int n = isConnected.length; //number of cities/vertex

//         boolean[] visited = new boolean[n];
//         int count  = 0;
//         for(int i = 0; i<n; i++){
//             if(visited[i] != true){
//                 DFS(i, isConnected, visited);
//                 count++;
//             }
            
//         }
//         return count;
//     }
// }






// class Solution {
//     public int find(int a, int[] arr){
//         if(arr[a] == a) return a;
//         int leaderOfA = arr[a];
//         return find(leaderOfA, arr);
//     }//O(n)
//     public void union(int a, int b, int[] arr){
//         int leaderOfA = find(a, arr);
//         int leaderOfB = find(b, arr);
//         //make B's leader to A
//         arr[leaderOfB] = leaderOfA;
//     }
//     public int findCircleNum(int[][] isConnected) {
//         int n = isConnected.length;
//         int[] arr = new int[n+1];
//         for(int i = 0; i<=n; i++) arr[i] = i;

//         for(int i = 0; i<n; i++){
//             for(int j = 0; j<n; j++){
//               if(i == j) continue;
//               if(isConnected[i][j] == 1) union(i+1, j+1, arr);
//             }
//         }//O(n2)
//         int count  = 0;
//         for(int i = 1; i<arr.length; i++){
//              if(arr[i] == i) count++;
//         }
//         return count;
//     }
// }// TC = O(N3)






// class Solution {
//     public int find(int a, int[] arr){
//         if(arr[a] == a) return a;
//         int leaderOfA = arr[a];
//         return find(leaderOfA, arr);
//     }//log(n)
//     public void union(int a, int b, int[] arr, int[] size){
//         int leaderOfA = find(a, arr);
//         int leaderOfB = find(b, arr);
//         if(size[leaderOfA] > size[leaderOfB]) {
//             arr[leaderOfB] = leaderOfA;
//             size[leaderOfA] += size[leaderOfB];
//         }
//         else{
//             arr[leaderOfA] = leaderOfB;
//             size[leaderOfB] += size[leaderOfA];
//         }
        
//     } 
//     public int findCircleNum(int[][] isConnected) {
//         int n = isConnected.length;
//         int[] arr = new int[n+1];
//         int[] size = new int[n+1];
//         Arrays.fill(size, 1);
//         for(int i = 0; i<=n; i++) arr[i] = i;

//         for(int i = 0; i<n; i++){
//             for(int j = 0; j<n; j++){
//               if(i == j) continue;
//               if(isConnected[i][j] == 1) union(i+1, j+1, arr, size);
//             }
//         }//O(n2)
//         int count  = 0;
//         for(int i = 1; i<arr.length; i++){
//              if(arr[i] == i) count++;
//         }
//         return count;
//     }
// } //O(n2*log(n))








// class Solution {
//     public int find(int a, int[] arr){
//         if(arr[a] == a) return a;
//         int leaderOfA = arr[a];
//         int leaderOfGroupA = find(leaderOfA, arr);
//         arr[a] = leaderOfGroupA;
//         return leaderOfGroupA;
//     }//log(n)
//     public void union(int a, int b, int[] arr, int[] size){
//         int leaderOfA = find(a, arr);
//         int leaderOfB = find(b, arr);
//         if(size[leaderOfA] > size[leaderOfB]) {
//             arr[leaderOfB] = leaderOfA;
//             size[leaderOfA] += size[leaderOfB];
//         }
//         else{
//             arr[leaderOfA] = leaderOfB;
//             size[leaderOfB] += size[leaderOfA];
//         }
        
//     } 
//     public int findCircleNum(int[][] isConnected) {
//         int n = isConnected.length;
//         int[] arr = new int[n+1];
//         int[] size = new int[n+1];
//         Arrays.fill(size, 1);
//         for(int i = 0; i<=n; i++) arr[i] = i;

//         for(int i = 0; i<n; i++){
//             for(int j = 0; j<n; j++){
//               if(i == j) continue;
//               if(isConnected[i][j] == 1) union(i+1, j+1, arr, size);
//             }
//         }//O(n2)
//         int count  = 0;
//         for(int i = 1; i<arr.length; i++){
//              if(arr[i] == i) count++;
//         }
//         return count;
//     }
// } //O(n2*log(n))






class Solution {
    public int find(int a, int[] arr){
        if(arr[a] == a) return a;
        return arr[a] = find(arr[a], arr);
    }//O(1) : Path Compression
    public void union(int a, int b, int[] arr, int[] size){
        int leaderOfA = find(a, arr);
        int leaderOfB = find(b, arr);
        if(size[leaderOfA] > size[leaderOfB]) {
            arr[leaderOfB] = leaderOfA;
            size[leaderOfA] += size[leaderOfB];
        }
        else{
            arr[leaderOfA] = leaderOfB;
            size[leaderOfB] += size[leaderOfA];
        }
        
    } 
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int[] arr = new int[n+1];
        int[] size = new int[n+1];
        Arrays.fill(size, 1);
        for(int i = 0; i<=n; i++) arr[i] = i;

        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
              if(i == j) continue;
              if(isConnected[i][j] == 1) union(i+1, j+1, arr, size);
            }
        }//O(n2)
        int count  = 0;
        for(int i = 1; i<arr.length; i++){
             if(arr[i] == i) count++;
        }
        return count;
    }
} //O(n2)
