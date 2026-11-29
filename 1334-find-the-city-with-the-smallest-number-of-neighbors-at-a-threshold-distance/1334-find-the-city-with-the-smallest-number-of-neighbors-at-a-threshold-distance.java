class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] dist = new int[n][n];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                if(i == j) dist[i][j] = 0;
                else dist[i][j] = Integer.MAX_VALUE;
            }
        }
        
        for(int i = 0; i<edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];
            dist[u][v] = wt;
            dist[v][u] = wt;
        }

        for(int k = 0; k < n; k++){
            for(int i = 0; i<n; i++){
                if(i == k) continue;
                for(int j = 0; j<n; j++){
                    if(i == j || j == k) continue;
                    if(dist[i][k] == Integer.MAX_VALUE || dist[k][j] == Integer.MAX_VALUE) continue;
                    if(dist[i][j] > dist[i][k] + dist[k][j]) dist[i][j] = dist[i][k] + dist[k][j];
                }
            }
        }

        int[] arr = new int[n];

        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                if(dist[i][j] >0 && dist[i][j] <= distanceThreshold) arr[i]++;
            }
        }
        int value = Integer.MAX_VALUE;
        int city = n;
        for(int i = 0; i<arr.length; i++){
            if(value >= arr[i]){
                value = arr[i];
                city = i;
            }
        }
         return city;

    }
}