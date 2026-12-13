class Twitter {
    HashMap<Integer,PriorityQueue<int[]>> tweetMap;
    HashMap<Integer,HashSet<Integer>> followMap;
    int time;

    public Twitter() {
        tweetMap = new HashMap<>();
        followMap = new HashMap<>();
        time = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.computeIfAbsent(userId,k -> new PriorityQueue<>((a,b)->a[1]-b[1])).offer(new int[]{tweetId,time++});

        if(tweetMap.get(userId).size()>10){
            tweetMap.get(userId).poll();
        }
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> ans = new ArrayList<>();

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[1]-b[1]);

        if(followMap.containsKey(userId)){
            for(int follower : followMap.get(userId)){
                if(!tweetMap.containsKey(follower)){
                    continue;
                }
                for(int[] tweet : tweetMap.get(follower)){
                    pq.offer(tweet);
                    if(pq.size()>10){
                        pq.poll();
                    }
                }
            }
        }

        if(tweetMap.containsKey(userId))
        for(int[] tweet : tweetMap.get(userId)){
            pq.offer(tweet);
            if(pq.size()>10){
                pq.poll();
            }            
        }

        while(!pq.isEmpty()){
            ans.add(pq.poll()[0]);
        }

        Collections.reverse(ans);

        return ans;
    }
    
    public void follow(int followerId, int followeeId) {
        followMap.computeIfAbsent(followerId,k->new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(!followMap.containsKey(followerId)){
            return;
        }

        followMap.get(followerId).remove(followeeId);
    }
}
