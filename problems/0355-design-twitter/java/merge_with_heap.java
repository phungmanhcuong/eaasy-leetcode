class Twitter {
    private int clock = 0; // a global counter orders all tweets
    private final Map<Integer, List<int[]>> tweets = new HashMap<>(); // user -> {time, tweetId}, oldest first
    private final Map<Integer, Set<Integer>> following = new HashMap<>();

    public Twitter() {
    }

    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[] {clock++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        // heap entries {time, tweetId, author, index in the author's list}; the newest tweet on top
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        Set<Integer> sources = new HashSet<>(following.getOrDefault(userId, Set.of()));
        sources.add(userId);
        for (int author : sources) {
            List<int[]> list = tweets.get(author);
            if (list != null) {
                int last = list.size() - 1; // each author starts with the newest tweet
                heap.add(new int[] {list.get(last)[0], list.get(last)[1], author, last});
            }
        }
        List<Integer> feed = new ArrayList<>();
        while (!heap.isEmpty() && feed.size() < 10) {
            int[] top = heap.poll();
            feed.add(top[1]);
            if (top[3] > 0) { // the same author's next older tweet becomes a candidate
                int[] older = tweets.get(top[2]).get(top[3] - 1);
                heap.add(new int[] {older[0], older[1], top[2], top[3] - 1});
            }
        }
        return feed;
    }

    public void follow(int followerId, int followeeId) {
        following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> set = following.get(followerId);
        if (set != null) {
            set.remove(followeeId);
        }
    }
}
