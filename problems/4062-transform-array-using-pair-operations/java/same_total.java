class Solution {
    public boolean canTransform(int[] source, int[] target) {
        long a = 0;
        long b = 0;
        for (int i = 0; i < source.length; i++) {
            a += source[i];
            b += target[i];
        }
        return a == b; // the total never changes, and anything with the same total can be reached
    }
}
