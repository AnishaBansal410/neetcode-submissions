class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> ans = new ArrayList<>();

        Arrays.sort(intervals,(a,b)->a[0]-b[0]);

        int i=0;

        while(i<intervals.length){
            int j=i+1;
            int end = intervals[i][1];

            while(j<intervals.length && intervals[j][0]<=end){
                end = Math.max(end,intervals[j][1]);
                j++;
            }

            ans.add(new int[]{intervals[i][0],end});

            i=j;
        }

        int[][] result = new int[ans.size()][2];
        int j=0;

        while(j<result.length){
            result[j]=ans.get(j);
            j++;
        }

        return result;
    }
}
