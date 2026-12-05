class Solution {
    public String largestNumber(int[] nums) {
        String[] parts = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            parts[i] = String.valueOf(nums[i]);
        }
        // a goes before b when putting a first gives the larger text: a+b > b+a
        Arrays.sort(parts, (a, b) -> (b + a).compareTo(a + b));
        if (parts[0].equals("0")) {
            return "0"; // the largest piece is 0, so all are: "000" must be written "0"
        }
        return String.join("", parts);
    }
}
