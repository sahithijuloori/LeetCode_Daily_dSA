class Solution {
    public int minDeletion(String s, int k) {
      HashMap<Character,Integer> map=new HashMap<>();
      for(int i=0;i<s.length();i++){
        char c=s.charAt(i);
        map.put(c,map.getOrDefault(c,0)+1);
      }  
      List<Map.Entry<Character,Integer>> l=new ArrayList<>(map.entrySet());
      Collections.sort(l,(a,b)->a.getValue().compareTo(b.getValue()));
      int ans=0;
      int j=0;
      int z=l.size();
      while(z>k && z!=k){
        ans+=l.get(j).getValue();
        j++;
        z--;
      }
      return ans;
    }
}