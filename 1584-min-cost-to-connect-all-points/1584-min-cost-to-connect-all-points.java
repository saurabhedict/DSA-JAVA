// class Solution {
//     public class Triplet implements Comparable<Triplet>{
//         int node;
//         int parent;
//         int dist;
//         Triplet(int node, int parent, int dist){
//             this.node = node;
//             this.parent = parent;
//             this.dist = dist;
//         }
//         public int compareTo(Triplet t){
//             if(this.dist == t.dist) return Integer.compare(this.node, t.node);
//             return Integer.compare(this.dist, t.dist);
//         }

//     }
//     public int minCostConnectPoints(int[][] points) {
//         int n = points.length;
//         PriorityQueue<Triplet> pq = new PriorityQueue<>();
//         pq.add(new Triplet(0, -1, 0));
//         int sum = 0;
//         boolean vis[] = new boolean[n];

//         while(!pq.isEmpty()){
//           Triplet top = pq.remove();
//           if(vis[top.node]==false) sum += top.dist;
//           vis[top.node] = true;

//           for(int i =0; i<n; i++){
//             if(i == top.node || i == top.parent || vis[i] == true) continue;
//               int x1 = points[top.node][0], y1 = points[top.node][1];
//               int x2 = points[i][0], y2 = points[i][1];
//               int dist = Math.abs(x1-x2) + Math.abs(y1-y2);
//               pq.add(new Triplet(i, top.node, dist));
//           }
//         }
//         return sum;
// }
// }



class Solution {
    public class Triplet implements Comparable<Triplet>{
        int node;
        int parent;
        int dist;
        Triplet(int node, int parent, int dist){
            this.node = node;
            this.parent = parent;
            this.dist = dist;
        }
        public int compareTo(Triplet t){
            if(this.dist == t.dist) return Integer.compare(this.node, t.node);
            return Integer.compare(this.dist, t.dist);
        }

    }
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        PriorityQueue<Triplet> pq = new PriorityQueue<>();
        pq.add(new Triplet(0, -1, 0));
        int sum = 0;
        boolean vis[] = new boolean[n];

        while(!pq.isEmpty()){
          Triplet top = pq.remove();
          if(vis[top.node]==true) continue; //Agar PriorityQueue se same node do baar nikalta hai, toh kya hum uska cost bhi do baar add karenge?
          vis[top.node] = true;
          sum += top.dist; 

          for(int i =0; i<n; i++){
            if(i == top.node || i == top.parent || vis[i] == true) continue;
              int x1 = points[top.node][0], y1 = points[top.node][1];
              int x2 = points[i][0], y2 = points[i][1];
              int dist = Math.abs(x1-x2) + Math.abs(y1-y2);
              pq.add(new Triplet(i, top.node, dist));
          }
        }
        return sum;
}
}

