class Solution {
    private final Map<Integer, Integer> remap = new HashMap<>(); // blacklisted number below the cut -> allowed number above it
    private final int allowed; // how many numbers may be returned
    private final Random random = new Random();

    public Solution(int n, int[] blacklist) {
        allowed = n - blacklist.length;
        Set<Integer> blocked = new HashSet<>();
        for (int b : blacklist) {
            blocked.add(b);
        }
        int spare = allowed; // candidates in the tail [allowed, n)
        for (int b : blacklist) {
            if (b < allowed) { // b can be drawn: give it a stand-in from the tail
                while (blocked.contains(spare)) {
                    spare++;
                }
                remap.put(b, spare++);
            }
        }
    }

    public int pick() {
        int r = random.nextInt(allowed);
        return remap.getOrDefault(r, r);
    }
}
