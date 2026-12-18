class Solution {
    public int compress(char[] chars) {
      StringBuilder sb=new StringBuilder();
      int i=0;
      int j=0;
      while(j<chars.length){
        while(j < chars.length && chars[i]==chars[j]){
            j++;
        }
        int x=j-i;
        sb.append(chars[i]);
        if(x>1){
            sb.append(x);
        }
        i=j;
      }
      for(int k=0;k<sb.length();k++){
        chars[k]=sb.charAt(k);
      }
      return sb.length();
    }
}