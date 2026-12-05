class Solution {
    public int maxChunksToSorted(int[] arr) {
        Deque<Integer> maxima = new ArrayDeque<>(); // the maximum of each chunk so far; increasing towards the top
        for (int x : arr) {
            if (maxima.isEmpty() || x >= maxima.peek()) {
                maxima.push(x); // x can be a chunk of its own
            } else {
                int top = maxima.pop(); // x belongs before this chunk's maximum: merge
                while (!maxima.isEmpty() && maxima.peek() > x) {
                    maxima.pop(); // every chunk with a larger maximum is merged too
                }
                maxima.push(top); // the merged chunk keeps the largest maximum
            }
        }
        return maxima.size();
    }
}
