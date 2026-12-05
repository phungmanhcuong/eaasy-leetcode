class NumArray {
    private final int[] nums;
    private final int[] blockSum;
    private final int size; // length of a block, about sqrt(n)

    public NumArray(int[] nums) {
        this.nums = nums.clone();
        size = Math.max(1, (int) Math.sqrt(nums.length));
        blockSum = new int[(nums.length + size - 1) / size];
        for (int i = 0; i < nums.length; i++) {
            blockSum[i / size] += nums[i];
        }
    }

    public void update(int index, int val) {
        blockSum[index / size] += val - nums[index];
        nums[index] = val;
    }

    public int sumRange(int left, int right) {
        int sum = 0;
        int i = left;
        while (i <= right) {
            if (i % size == 0 && i + size - 1 <= right) {
                sum += blockSum[i / size]; // a whole block lies inside the range
                i += size;
            } else {
                sum += nums[i++]; // a loose element at either end
            }
        }
        return sum;
    }
}
