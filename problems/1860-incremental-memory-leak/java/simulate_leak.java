class Solution {
    public int[] memLeak(int memory1, int memory2) {
        int i = 1; // the leak at second i takes i bits
        while (Math.max(memory1, memory2) >= i) {
            if (memory1 >= memory2) { // the stick with more free memory (the first one on ties)
                memory1 -= i;
            } else {
                memory2 -= i;
            }
            i++;
        }
        return new int[] {i, memory1, memory2}; // the crash time and what was left
    }
}
