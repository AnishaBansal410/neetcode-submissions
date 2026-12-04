class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int st = 0;
        int end = 0;

        for(int i:weights){
            st=Math.max(st,i);
            end+=i;
        }
        int ans=-1;
        while(st<=end){
            int mid = st+(end-st)/2;

            if(isValid(weights,days,mid)){
                ans=mid;
                end=mid-1;
            }
            else{
                st=mid+1;
            }
        }

        return ans;
    }

    public boolean isValid(int[] weights,int days,int cap){
        int currDays=0;

        int i=0;

        while(i<weights.length){
            int sum=0;
            int j=i;

            while(j<weights.length && sum+weights[j]<=cap){
                sum+=weights[j++];
            }

            currDays++;
            if(currDays>days){
                return false;
            }
            i=j;
        }

        return currDays<=days;
    }
}