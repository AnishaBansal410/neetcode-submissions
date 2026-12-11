class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int min=0;
        int max=0;

        for(int i:weights){
            min=Math.max(min,i);
            max+=i;
        }

        int ans=0;

        while(min<=max){
            int mid = min+(max-min)/2;

            if(isValid(weights,mid,days)){
                ans=mid;
                max=mid-1;
            }
            else{
                min=mid+1;
            }
        }

        return ans;
    }

    public boolean isValid(int[] weights,int cap,int days){
        int currDays=0;

        int i=0;
        while(i<weights.length){
            int sum=0;
            int j=i;
            while(j<weights.length && sum+weights[j]<=cap){
                sum+=weights[j];
                j++;
            }
            currDays++;
            i=j;

            if(currDays>days){
                return false;
            }
        }

        return currDays<=days;
    }
}