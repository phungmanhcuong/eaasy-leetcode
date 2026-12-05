class Solution {
    public int[] sortByReflection(int[] nums) {
        Integer[] a = new Integer[nums.length];
        for (int i = 0; i < a.length; i++) {
            a[i] = nums[i];
        }
        Arrays.sort(a, (x, y) -> {
            int rx = reflect(x);
            int ry = reflect(y);
            return rx != ry ? Integer.compare(rx, ry) : Integer.compare(x, y); // tie: the smaller number
        });
        int[] res = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            res[i] = a[i];
        }
        return res;
    }

    private int reflect(int x) {
        return Integer.parseInt(new StringBuilder(Integer.toBinaryString(x)).reverse().toString(), 2);
    }
}
