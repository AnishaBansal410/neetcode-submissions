class Solution {
    public int trap(int[] height) {

        int n = height.length; 

        int[] prefixMax = new int[n];
        int[] suffixMax = new int[n];

        prefixMax[0] = 0;
        suffixMax[n-1] = 0;

        for(int i=1;i<n;i++){
            prefixMax[i]=Math.max(prefixMax[i-1],height[i-1]);
        }

        for(int i=n-2;i>=0;i--){
            suffixMax[i]=Math.max(suffixMax[i+1],height[i+1]);
        }

        int ans=0;

        for(int i=0;i<n;i++){
            int curr = Math.min(prefixMax[i],suffixMax[i]);

            if(height[i]<curr){
                ans+=curr-height[i];
            }
        }

        return ans;
    }
}
