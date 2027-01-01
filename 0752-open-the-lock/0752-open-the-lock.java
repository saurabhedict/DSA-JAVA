class Solution {
    int minMove = Integer.MAX_VALUE;
    public class Pair{
        StringBuilder sb;
        int level;
        Pair(StringBuilder sb, int level){
            this.sb = sb;
            this.level = level;
        }
    }
    public void solve(HashSet<String> set, StringBuilder sb, String target){
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(sb, 0));
        set.add(sb.toString());

        while(!q.isEmpty()){
            Pair front = q.remove();
            StringBuilder curr = front.sb;
            int level = front.level;
            if(target.equals(curr.toString())){
                minMove = Math.min(level, minMove);
                break;
            }

            for(int i = 0; i<4; i++){
                char ch = curr.charAt(i);
                if(ch == '0'){
                    StringBuilder temp1 = new StringBuilder(curr);
                    temp1.setCharAt(i, '1');
                    if(!set.contains(temp1.toString())){
                        q.add(new Pair(temp1, level+1));
                        set.add(temp1.toString());
                    }
                    
                    StringBuilder temp2 = new StringBuilder(curr);
                    temp2.setCharAt(i, '9');
                    if(!set.contains(temp2.toString())){
                        q.add(new Pair(temp2, level+1));
                        set.add(temp2.toString());
                    }
                }

                if(ch == '9'){
                    StringBuilder temp1 = new StringBuilder(curr);
                    temp1.setCharAt(i, '0');
                    if(!set.contains(temp1.toString())){
                        q.add(new Pair(temp1, level+1));
                         set.add(temp1.toString());
                    }
 
                    StringBuilder temp2 = new StringBuilder(curr);
                    temp2.setCharAt(i, '8');
                    if(!set.contains(temp2.toString())){
                        q.add(new Pair(temp2, level+1));
                        set.add(temp2.toString());
                    }
                }

                if(ch != '9' && ch != '0'){
                    int num = ch - '0';
                    int a = num+1;
                    int b = num-1;
                    
                    StringBuilder temp1 = new StringBuilder(curr);
                    temp1.setCharAt(i, (char)(a+'0'));
                    if(!set.contains(temp1.toString())) {
                        q.add(new Pair(temp1, level+1));
                         set.add(temp1.toString());
                    }

                    StringBuilder temp2 = new StringBuilder(curr);
                    temp2.setCharAt(i, (char)(b+'0'));
                    if(!set.contains(temp2.toString())){
                         q.add(new Pair(temp2, level+1));
                         set.add(temp2.toString());
                    }

                }
            }
        }
    }
    public int openLock(String[] deadends, String target) {
        HashSet<String> set = new HashSet<>();
        for(int i = 0; i<deadends.length; i++){
            set.add(deadends[i]);
        }
        if(set.contains("0000")) return -1;

        StringBuilder sb = new StringBuilder("0000");
        solve(set, sb, target);
        if(minMove == Integer.MAX_VALUE) return -1;
        return minMove;
    }
}