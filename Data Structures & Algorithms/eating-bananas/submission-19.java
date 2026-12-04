class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int st=1;
        int end=0;
        for(int i:piles){
            end=Math.max(i,end);
        }

        int ans = -1;

        while(st<=end){
            int mid = st+(end-st)/2;

            if(isValid(piles,h,mid)){
                ans=mid;
                end=mid-1;
            }
            else{
                st=mid+1;
            }
        }

        return ans;
    }

    public boolean isValid(int[] piles,int h,int k){
        long x=0;

        for(int i:piles){
            x+=i/k;
            if(i%k!=0){
                x++;
            }
            if(x>h){
                return false;
            }
        }

        return x<=h;
    }
}
