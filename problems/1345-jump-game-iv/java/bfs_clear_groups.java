class Solution {
    public int minJumps(int[] arr) {
        int n = arr.length;
        Map<Integer, List<Integer>> same = new HashMap<>(); // value -> every index with that value
        for (int i = 0; i < n; i++) {
            same.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }
        boolean[] seen = new boolean[n];
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        seen[0] = true;
        for (int steps = 0; !queue.isEmpty(); steps++) {
            for (int size = queue.size(); size > 0; size--) {
                int i = queue.poll();
                if (i == n - 1) {
                    return steps;
                }
                List<Integer> next = same.getOrDefault(arr[i], new ArrayList<>());
                next.add(i - 1);
                next.add(i + 1);
                for (int j : next) {
                    if (j >= 0 && j < n && !seen[j]) {
                        seen[j] = true;
                        queue.add(j);
                    }
                }
                same.remove(arr[i]); // all these indices are now queued: never scan this group again
            }
        }
        return -1; // not reached
    }
}
