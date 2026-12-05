class Solution {
    public int countPoints(String rings) {
        int[] mask = new int[10]; // bit 0: red, bit 1: green, bit 2: blue
        for (int i = 0; i < rings.length(); i += 2) {
            int bit = "RGB".indexOf(rings.charAt(i));
            mask[rings.charAt(i + 1) - '0'] |= 1 << bit;
        }
        int count = 0;
        for (int m : mask) {
            if (m == 7) {
                count++; // all three colors
            }
        }
        return count;
    }
}
