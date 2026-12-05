class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        Map<Integer, List<Integer>> waiting = new HashMap<>(); // size -> people still waiting for that size
        List<List<Integer>> groups = new ArrayList<>();
        for (int person = 0; person < groupSizes.length; person++) {
            int size = groupSizes[person];
            List<Integer> bucket = waiting.computeIfAbsent(size, k -> new ArrayList<>());
            bucket.add(person);
            if (bucket.size() == size) {
                groups.add(bucket); // full: this group is finished
                waiting.put(size, new ArrayList<>());
            }
        }
        return groups;
    }
}
