class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ops = new ArrayList<>();
        int next = 1; // the next number in the stream
        for (int t : target) {
            while (next < t) { // numbers not in the target: push, then pop right away
                ops.add("Push");
                ops.add("Pop");
                next++;
            }
            ops.add("Push");
            next++;
        }
        return ops; // stop after the last target number: the rest of the stream is not read
    }
}
