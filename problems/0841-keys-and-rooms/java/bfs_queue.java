class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] seen = new boolean[rooms.size()];
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        seen[0] = true;
        int visited = 0;
        while (!queue.isEmpty()) {
            int room = queue.poll();
            visited++;
            for (int key : rooms.get(room)) {
                if (!seen[key]) {
                    seen[key] = true;
                    queue.add(key);
                }
            }
        }
        return visited == rooms.size();
    }
}
