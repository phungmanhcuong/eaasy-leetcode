class Solution {
    public int numOfWays(int n) {
        final long mod = 1_000_000_007;
        long aba = 6; // rows like red-green-red: 3 choices for the outer colour * 2 for the middle
        long abc = 6; // rows with three different colours: 3!
        for (int i = 2; i <= n; i++) {
            long nextAba = (3 * aba + 2 * abc) % mod; // how many rows of each type fit below
            long nextAbc = (2 * aba + 2 * abc) % mod;
            aba = nextAba;
            abc = nextAbc;
        }
        return (int) ((aba + abc) % mod);
    }
}
