class Solution {
    public int minFlips(String target) {
        int flips = 0;
        char current = '0'; // what the bits from here on look like right now
        for (char c : target.toCharArray()) {
            if (c != current) {
                flips++; // flip everything from here to the end
                current = c;
            }
        }
        return flips;
    }
}
