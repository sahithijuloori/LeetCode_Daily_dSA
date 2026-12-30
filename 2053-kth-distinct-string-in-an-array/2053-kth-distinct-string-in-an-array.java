class Solution {
    public String kthDistinct(String[] arr, int k) {
       LinkedHashMap<String,Integer> map=new LinkedHashMap<>();
       for(int i=0;i<arr.length;i++){
        map.put(arr[i],map.getOrDefault(arr[i],0)+1);
       }
       HashMap<Integer,String> map2=new HashMap<>();
       int j=1;
       for(String c:map.keySet()){
        if(map.get(c)==1){
            map2.put(j,c);
            j++;
        }
       }
      return map2.getOrDefault(k,"");
    }
}