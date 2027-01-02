class Solution {
    public int secondHighest(String s) {
        String y=s.replaceAll("[^0-9]","");
        List<Integer> l=new ArrayList<>();
        for(int i=0;i<y.length();i++){
            int x=y.charAt(i)-'0';
            if(!l.contains(x)){
                l.add(x);
            }
        }
        if(l.size()<2){
            return -1;
        }
        else{
            Collections.sort(l);
            return l.get(l.size()-2);
        }
    }
}