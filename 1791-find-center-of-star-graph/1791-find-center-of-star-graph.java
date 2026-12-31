class Solution {
    public int findCenter(int[][] edges) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<edges.length;i++){
            int x=edges[i][0];
            int y=edges[i][1];
            if(set.contains(x)){
                return x;
            }
            else if(set.contains(y)){
                return y;
            }
            else{
                set.add(x);
                set.add(y);
            }
        }
        return 1;
    }
}