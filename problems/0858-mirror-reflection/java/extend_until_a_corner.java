class Solution {
    public int mirrorReflection(int p, int q) {
        int crossings = 1; // after each crossing of the room the ray has climbed q more
        long height = q;
        while (height % p != 0) {
            crossings++;
            height += q;
        }
        long floors = height / p; // how many room heights were climbed
        if (crossings % 2 == 0) {
            return 2;
        }
        return floors % 2 == 0 ? 0 : 1;
    }
}
