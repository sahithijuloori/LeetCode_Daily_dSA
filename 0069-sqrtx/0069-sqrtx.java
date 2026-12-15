class Solution {
    public int mySqrt(int x) {
        long l=0;
        long h=x;
        while(l<=h){
            long mid=l+(h-l)/2;
            long y=mid*mid;
            if(y==x){
                return (int)mid;
            }
            else if(y<x){
                l=mid+1;
            }
            else{
                h=mid-1;
            }
        }
        return (int)h;
    }
}