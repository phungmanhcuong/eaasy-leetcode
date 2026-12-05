class Solution {
    public List<String> watchedVideosByFriends(List<List<String>> watchedVideos, int[][] friends, int id, int level) {
        int n = friends.length;
        boolean[] seen = new boolean[n];
        List<Integer> current = new ArrayList<>();
        current.add(id);
        seen[id] = true;
        for (int step = 0; step < level; step++) { // expand one ring of friends at a time
            List<Integer> next = new ArrayList<>();
            for (int person : current) {
                for (int f : friends[person]) {
                    if (!seen[f]) {
                        seen[f] = true;
                        next.add(f);
                    }
                }
            }
            current = next;
        }
        Map<String, Integer> count = new HashMap<>();
        for (int person : current) {
            for (String v : watchedVideos.get(person)) {
                count.merge(v, 1, Integer::sum);
            }
        }
        List<String> res = new ArrayList<>(count.keySet());
        res.sort((a, b) -> !count.get(a).equals(count.get(b)) ? count.get(a) - count.get(b) : a.compareTo(b));
        return res;
    }
}
