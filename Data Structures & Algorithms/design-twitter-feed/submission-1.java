class Twitter {

    int seq = 0;
    Map<Integer, Set<Integer>> followings;
    Map<Integer, List<int[]>> tweets;
    public Twitter() {
        followings = new HashMap<>();
        tweets = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        List<int[]> userTweets = tweets.getOrDefault(userId, new ArrayList<>());
        userTweets.add(new int[]{tweetId, seq});
        tweets.put(userId, userTweets);
        seq++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(b[2], a[2]));
        List<Integer> feed = new ArrayList<>();

        for (int followeeId : followings.getOrDefault(userId, new HashSet<>())){
            if (!tweets.containsKey(followeeId)){
                continue;
            }
            List<int[]> followeeTweets = tweets.get(followeeId);
            int[] lastTweet = followeeTweets.get(followeeTweets.size() - 1); // twtId, seq
            heap.offer(new int[]{followeeId, lastTweet[0], lastTweet[1], followeeTweets.size() - 1});
        }

        List<int[]> userTweets = tweets.getOrDefault(userId, new ArrayList<>());
        if (userTweets.size() != 0){
            int[] lastUserTweet = userTweets.get(userTweets.size() - 1); // twtId, seq
            heap.offer(new int[]{userId, lastUserTweet[0], lastUserTweet[1], userTweets.size() - 1});
        }



        while (feed.size() < 10 && !heap.isEmpty()){
            int[] tweet = heap.poll(); // followeeId, twtId, seq
            int authorId = tweet[0];
            int tweetId = tweet[1];
            int tweetIdx = tweet[3];
            feed.add(tweetId);

            List<int[]> followeeTweets = tweets.get(authorId);
            int nextUserTweetIdx = tweetIdx - 1;
            if (nextUserTweetIdx >= 0){
                int[] nextTweet = followeeTweets.get(nextUserTweetIdx);
                heap.offer(new int[]{authorId, nextTweet[0], nextTweet[1], nextUserTweetIdx});
            }
        }

        return feed;
    }
    
    public void follow(int followerId, int followeeId) {
        Set<Integer> userFollowings = followings.getOrDefault(followerId, new HashSet<>());
        userFollowings.add(followeeId);
        followings.put(followerId, userFollowings);
    }
    
    public void unfollow(int followerId, int followeeId) {
        Set<Integer> userFollowings = followings.getOrDefault(followerId, new HashSet<>());
        if (!userFollowings.isEmpty() && userFollowings.contains(followeeId)){
            userFollowings.remove(followeeId);
            followings.put(followerId, userFollowings);
        }
    }
}
