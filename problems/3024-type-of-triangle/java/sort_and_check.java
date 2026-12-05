class Solution {
    public String triangleType(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        if (a[0] + a[1] <= a[2]) {
            return "none"; // the two short sides cannot reach across
        }
        if (a[0] == a[2]) {
            return "equilateral";
        }
        if (a[0] == a[1] || a[1] == a[2]) {
            return "isosceles";
        }
        return "scalene";
    }
}
