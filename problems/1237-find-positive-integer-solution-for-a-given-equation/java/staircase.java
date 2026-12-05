class Solution {
    public List<List<Integer>> findSolution(CustomFunction customfunction, int z) {
        List<List<Integer>> res = new ArrayList<>();
        int x = 1;
        int y = 1000;
        while (x <= 1000 && y >= 1) {
            int value = customfunction.f(x, y);
            if (value < z) {
                x++; // every smaller y is even smaller: this x is done
            } else if (value > z) {
                y--; // every larger x is even larger: this y is done
            } else {
                res.add(Arrays.asList(x, y));
                x++;
                y--;
            }
        }
        return res;
    }
}
