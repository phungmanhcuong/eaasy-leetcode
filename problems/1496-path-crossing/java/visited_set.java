class Solution {
    public boolean isPathCrossing(String path) {
        Set<Long> seen = new HashSet<>();
        long x = 0;
        long y = 0;
        seen.add(0L);
        for (char c : path.toCharArray()) {
            switch (c) {
                case 'N': y++; break;
                case 'S': y--; break;
                case 'E': x++; break;
                default: x--;
            }
            if (!seen.add(x * 100_000 + y)) { // one number per point; |x|, |y| <= 10^4
                return true; // this point was visited before
            }
        }
        return false;
    }
}
