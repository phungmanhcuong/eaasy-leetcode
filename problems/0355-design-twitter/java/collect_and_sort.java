class Twitter {
    private int clock = 0;
    private final Map<Integer, List<int[]>> tweets = new HashMap<>(); // user -> {time, tweetId}, oldest first
    private final Map<Integer, Set<Integer>> following = new HashMap<>();

    public Twitter() {
    }

    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[] {clock++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> sources = new HashSet<>(following.getOrDefault(userId, Set.of()));
        sources.add(userId);
        List<int[]> candidates = new ArrayList<>();
        for (int author : sources) {
            List<int[]> list = tweets.getOrDefault(author, List.of());
            // only an author's 10 newest tweets can be in the feed
            candidates.addAll(list.subList(Math.max(0, list.size() - 10), list.size()));
        }
        candidates.sort((a, b) -> Integer.compare(b[0], a[0])); // newest first
        List<Integer> feed = new ArrayList<>();
        for (int i = 0; i < Math.min(10, candidates.size()); i++) {
            feed.add(candidates.get(i)[1]);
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
