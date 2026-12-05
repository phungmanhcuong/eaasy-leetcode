class Solution {
    public int thirdMax(int[] nums) {
        TreeSet<Integer> top = new TreeSet<>(); // at most the three largest distinct values
        for (int x : nums) {
            top.add(x);
            if (top.size() > 3) {
                top.pollFirst(); // drop the smallest of the four
            }
        }
        return top.size() == 3 ? top.first() : top.last();
    }
}
