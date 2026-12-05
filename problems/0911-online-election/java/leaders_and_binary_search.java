class TopVotedCandidate {
    private final int[] times;
    private final int[] leaders; // leaders[i]: who leads right after vote i

    public TopVotedCandidate(int[] persons, int[] times) {
        this.times = times;
        leaders = new int[persons.length];
        Map<Integer, Integer> votes = new HashMap<>();
        int leader = -1;
        int most = 0;
        for (int i = 0; i < persons.length; i++) {
            int count = votes.merge(persons[i], 1, Integer::sum);
            if (count >= most) { // >= : on a tie the candidate who was voted for most recently leads
                most = count;
                leader = persons[i];
            }
            leaders[i] = leader;
        }
    }

    public int q(int t) {
        int lo = 0;
        int hi = times.length; // first index with times[i] > t
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (times[mid] <= t) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return leaders[lo - 1]; // the last vote cast at or before t
    }
}
