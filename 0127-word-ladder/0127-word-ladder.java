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
    public void solve(HashSet<String> set, StringBuilder sb, String endWord){
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(sb, 1));

        while(!q.isEmpty()){
            Pair top = q.remove();
            StringBuilder curr = top.sb;
            int level = top.level;

            if(endWord.equals(curr.toString())){
                minMove = Math.min(minMove, level);
                return;
            }

            for(int i = 0; i<endWord.length(); i++){
                 char chh = curr.charAt(i);
                for(int j = 97; j<=122; j++){
                    char ch = (char)j;
                    if(ch == chh) continue;
                    StringBuilder temp = new StringBuilder(curr);
                    temp.setCharAt(i, ch);
                    if(set.contains(temp.toString())){
                        set.remove(temp.toString());
                        q.add(new Pair(temp, level+1));
                    }
                }
            }
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        int n = wordList.size();
        HashSet<String> set = new HashSet<>();
        for(int i = 0; i<n; i++){
            set.add(wordList.get(i));
        }
        if(!set.contains(endWord)) return 0;
        StringBuilder sb = new StringBuilder(beginWord);
        solve(set, sb, endWord);
        if(minMove == Integer.MAX_VALUE) return 0;
        return minMove;
    }
}

//Suppose set becomes empty, but your queue still contains words waiting to be processed.

// Your current condition will stop BFS even though the queue has elements. You should process every element in the queue until either you find endWord or the queue becomes empty.