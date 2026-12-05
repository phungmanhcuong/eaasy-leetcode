class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int a = 0;
        int b = 0;
        int countA = 0;
        int countB = 0;
        for (int x : nums) {
            if (countA > 0 && x == a) {
                countA++;
            } else if (countB > 0 && x == b) {
                countB++;
            } else if (countA == 0) {
                a = x;
                countA = 1;
            } else if (countB == 0) {
                b = x;
                countB = 1;
            } else {
                countA--; // x, one copy of a and one copy of b: three different values cancel
                countB--;
            }
        }
        // the survivors are only candidates: count them for real
        int realA = 0;
        int realB = 0;
        for (int x : nums) {
            if (countA > 0 && x == a) {
                realA++;
            } else if (countB > 0 && x == b) {
                realB++;
            }
        }
        List<Integer> res = new ArrayList<>();
        if (realA > nums.length / 3) {
            res.add(a);
        }
        if (realB > nums.length / 3) {
            res.add(b);
        }
        return res;
    }
}
