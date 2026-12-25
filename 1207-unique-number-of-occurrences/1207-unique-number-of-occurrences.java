class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> map=new HashMap<>();
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(int num:map.keySet()){
            int x=map.get(num);
            if(set.contains(x)){
                return false;
            }
            else{
                set.add(x);
            }
        }
        return true;
    }
}