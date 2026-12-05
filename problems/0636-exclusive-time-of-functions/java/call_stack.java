class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // ids of the functions that are open; the top one is running
        int prev = 0; // the moment from which the function on top has been running
        for (String log : logs) {
            String[] parts = log.split(":");
            int id = Integer.parseInt(parts[0]);
            int time = Integer.parseInt(parts[2]);
            if (parts[1].equals("start")) {
                if (!stack.isEmpty()) {
                    res[stack.peek()] += time - prev; // the caller ran until just before this moment
                }
                stack.push(id);
                prev = time;
            } else {
                res[stack.pop()] += time - prev + 1; // an end stamp includes its whole time unit
                prev = time + 1; // the caller resumes at the next unit
            }
        }
        return res;
    }
}
