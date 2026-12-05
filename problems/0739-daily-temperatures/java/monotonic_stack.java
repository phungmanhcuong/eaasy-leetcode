class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];
        Deque<Integer> waiting = new ArrayDeque<>(); // indices of days without a warmer day yet; temperatures decrease
        for (int i = 0; i < n; i++) {
            while (!waiting.isEmpty() && temperatures[waiting.peek()] < temperatures[i]) {
                int day = waiting.pop();
                res[day] = i - day; // today is the first warmer day for it
            }
            waiting.push(i);
        }
        return res; // days still on the stack keep 0
    }
}
