/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

// class Solution {
//     public void BFS(Node node, HashMap<Node, Node> map){
//        Queue<Node> q = new LinkedList<>();
//        for(Node n : node.neighbors){
//            Node p = new Node(n.val);
//            map.put(n, p);
//            map.get(node).neighbors.add(p);
//            q.add(n);
//        }
//        while(!q.isEmpty()){
//           Node front = q.remove();
//            for(Node n : front.neighbors){
//                 if(!map.containsKey(n)){
//                      q.add(n);
//                      Node x = new Node(n.val);
//                      map.put(n, x);
//                      map.get(front).neighbors.add(x);
//                 }
//                 else map.get(front).neighbors.add(map.get(n));
                
//             }
//        }

//     }
//     public Node cloneGraph(Node node) {
//       if(node == null) return null;
//       HashMap<Node, Node> map = new HashMap<>();
//       Node n = new Node(node.val);
//       map.put(node, n);
//       BFS(node, map);
//       return n;
//     }
// }




class Solution {
    public void BFS(Node node, HashMap<Node, Node> map){
       Queue<Node> q = new LinkedList<>();
       q.add(node);
       while(!q.isEmpty()){
          Node front = q.remove();
           for(Node n : front.neighbors){
                if(!map.containsKey(n)){
                     q.add(n);
                     Node x = new Node(n.val);
                     map.put(n, x);
                     map.get(front).neighbors.add(x);
                }
                else map.get(front).neighbors.add(map.get(n));
                
            }
       }

    }
    public Node cloneGraph(Node node) {
      if(node == null) return null; //edge case
      HashMap<Node, Node> map = new HashMap<>();
      Node n = new Node(node.val);
      map.put(node, n);
      BFS(node, map);
      return n;
    }
}