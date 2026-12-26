class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> li=new ArrayList<>();
        HashMap<Integer,Integer> map =new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            int x=bulbs.get(i);
            map.put(x,map.getOrDefault(x,0)+1);
        }
        for(int num:map.keySet()){
            int y=map.get(num);
            if(y%2!=0){
                li.add(num);
            }
        }
        Collections.sort(li);
        return li;
    }
}