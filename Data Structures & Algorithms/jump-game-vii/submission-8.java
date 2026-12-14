class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        if(s.charAt(0)=='1'){
            return false;
        }

        Queue<Integer> q = new ArrayDeque<>();

        q.offer(0);

        int dest = s.length()-1;

        HashSet<Integer> visited = new HashSet<>();

        visited.add(0);

        while(!q.isEmpty()){
            int curr = q.poll();

            if(curr==dest){
                return true;
            }

            int min = curr+minJump;
            int max = Math.min(curr+maxJump,s.length()-1);

            for(int i=min;i<=max;i++){
                if(i<s.length() && s.charAt(i)=='0' && !visited.contains(i)){
                    q.offer(i);
                    visited.add(i);
                }
            }
        }

        return false;
    }
}