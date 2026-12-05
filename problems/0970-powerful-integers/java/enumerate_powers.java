class Solution {
    public List<Integer> powerfulIntegers(int x, int y, int bound) {
        Set<Integer> found = new HashSet<>();
        for (int a = 1; a < bound; a *= x) {
            for (int b = 1; a + b <= bound; b *= y) {
                found.add(a + b);
                if (y == 1) {
                    break; // 1^j is always 1
                }
            }
            if (x == 1) {
                break; // 1^i is always 1
            }
        }
        return new ArrayList<>(found);
    }
}
