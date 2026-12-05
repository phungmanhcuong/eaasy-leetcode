class Solution {
    public int findCrossingTime(int n, int k, int[][] time) {
        // least efficient first: larger left + right crossing time, then the larger index
        Comparator<Integer> slowFirst = (a, b) -> {
            int ta = time[a][0] + time[a][2];
            int tb = time[b][0] + time[b][2];
            return ta != tb ? tb - ta : b - a;
        };
        PriorityQueue<Integer> waitLeft = new PriorityQueue<>(slowFirst);
        PriorityQueue<Integer> waitRight = new PriorityQueue<>(slowFirst);
        PriorityQueue<int[]> workLeft = new PriorityQueue<>((a, b) -> a[0] - b[0]); // {free at, worker}
        PriorityQueue<int[]> workRight = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int i = 0; i < k; i++) {
            waitLeft.add(i);
        }
        int now = 0;
        int boxesLeft = n; // boxes still to be picked up on the right side
        while (boxesLeft > 0 || !workRight.isEmpty() || !waitRight.isEmpty()) {
            while (!workLeft.isEmpty() && workLeft.peek()[0] <= now) {
                waitLeft.add(workLeft.poll()[1]);
            }
            while (!workRight.isEmpty() && workRight.peek()[0] <= now) {
                waitRight.add(workRight.poll()[1]);
            }
            if (!waitRight.isEmpty()) { // someone carrying a box always crosses first
                int w = waitRight.poll();
                now += time[w][2];
                workLeft.add(new int[] {now + time[w][3], w});
            } else if (boxesLeft > 0 && !waitLeft.isEmpty()) {
                int w = waitLeft.poll();
                now += time[w][0];
                boxesLeft--;
                workRight.add(new int[] {now + time[w][1], w});
            } else { // nobody can move: jump to the next worker who becomes free
                int next = Integer.MAX_VALUE;
                if (!workRight.isEmpty()) {
                    next = workRight.peek()[0];
                }
                if (boxesLeft > 0 && !workLeft.isEmpty()) {
                    next = Math.min(next, workLeft.peek()[0]);
                }
                now = next;
            }
        }
        return now; // the last worker has just reached the left side
    }
}
