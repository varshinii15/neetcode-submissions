class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        int high=max(piles);

        while(low<high){
            int mid=low+(high-low)/2;
            long hr=0;
            for(int p:piles){
                hr+=Math.ceil((p+mid-1)/mid);
            }
            if(hr<=h){
                high=mid;
            }else{
                low=mid+1;
            }
        }

        return low;

    }

    public int max(int[] p){
        int n=-1;
        for(int pi:p){
            n=Math.max(n,pi);
        }
        return n;
    }
}
