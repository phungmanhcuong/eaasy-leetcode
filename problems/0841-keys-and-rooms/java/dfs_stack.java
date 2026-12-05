class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] seen = new boolean[rooms.size()];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        seen[0] = true;
        int visited = 0;
        while (!stack.isEmpty()) {
            int room = stack.pop();
            visited++;
            for (int key : rooms.get(room)) {
                if (!seen[key]) {
                    seen[key] = true; // mark when the key is picked up: each room enters the stack once
                    stack.push(key);
                }
            }
        }
        return visited == rooms.size();
    }
}
