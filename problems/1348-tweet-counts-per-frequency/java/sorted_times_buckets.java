class TweetCounts {
    private final Map<String, TreeMap<Integer, Integer>> times = new HashMap<>(); // name -> time -> count

    public TweetCounts() {
    }

    public void recordTweet(String tweetName, int time) {
        times.computeIfAbsent(tweetName, k -> new TreeMap<>()).merge(time, 1, Integer::sum);
    }

    public List<Integer> getTweetCountsPerFrequency(String freq, String tweetName, int startTime, int endTime) {
        int size = freq.equals("minute") ? 60 : freq.equals("hour") ? 3600 : 86400;
        Integer[] counts = new Integer[(endTime - startTime) / size + 1];
        Arrays.fill(counts, 0);
        TreeMap<Integer, Integer> map = times.get(tweetName);
        if (map != null) {
            for (Map.Entry<Integer, Integer> e : map.subMap(startTime, true, endTime, true).entrySet()) {
                counts[(e.getKey() - startTime) / size] += e.getValue(); // which chunk this time falls into
            }
        }
        return Arrays.asList(counts);
    }
}
