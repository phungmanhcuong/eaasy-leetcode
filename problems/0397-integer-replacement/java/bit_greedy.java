class Solution {
    public int integerReplacement(int n) {
        long x = n; // long: x + 1 overflows an int for n = 2^31 - 1
        int steps = 0;
        while (x != 1) {
            if ((x & 1) == 0) {
                x >>= 1;
            } else if (x == 3 || (x & 3) == 1) {
                x--; // ...01 -> ...00: two halvings follow (3 is the exception: 3 -> 2 -> 1)
            } else {
                x++; // ...11 -> ...00 with a carry: removes a whole run of ones
            }
            steps++;
        }
        return steps;
    }
}
