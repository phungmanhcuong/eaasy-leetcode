class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        String digits = "123456789";
        List<Integer> res = new ArrayList<>();
        for (int len = 2; len <= 9; len++) { // shorter numbers first, so the list comes out sorted
            for (int start = 0; start + len <= 9; start++) {
                int value = Integer.parseInt(digits.substring(start, start + len));
                if (value >= low && value <= high) {
                    res.add(value);
                }
            }
        }
        return res;
    }
}
