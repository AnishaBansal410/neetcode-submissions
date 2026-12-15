class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] price = new int[n];
        
        Arrays.fill(price,Integer.MAX_VALUE);

        price[src]=0;

        for(int i=0;i<=k;i++){
            int[] tmp = price.clone();

            for(int[] flight : flights){
                int curr = flight[0];

                if(price[curr]==Integer.MAX_VALUE){
                    continue;
                }

                int next = flight[1];
                int cost = flight[2];

                if(tmp[next]>cost+price[curr]){
                    tmp[next] = cost+price[curr];
                }
            }

            price = tmp;
        }

        return price[dst]==Integer.MAX_VALUE ? -1 : price[dst];
    }
}
