class Solution {
    public int kthDigit(long k) {
        if (k <= 9) {
            return (int) k; // block 0 is 1, 2, ..., 9
        }
        k -= 9;
        long firstBlock = 1; // blocks whose numbers have `len` digits start here
        int len = 2;
        while (true) {
            long blocks = 9 * firstBlock; // blocks 10^(len-2) .. 10^(len-1) - 1
            long digits = blocks * 10 * len;
            if (k <= digits) {
                break;
            }
            k -= digits;
            firstBlock *= 10;
            len++;
        }
        long index = k - 1; // 0-based digit inside this group
        long block = firstBlock + index / (10L * len);
        long inBlock = index % (10L * len);
        long pos = inBlock / len; // which number in the block's written order
        long number = block % 2 == 0 ? 10 * block + pos : 10 * block + 9 - pos; // odd blocks count down
        String s = Long.toString(number);
        return s.charAt((int) (inBlock % len)) - '0';
    }
}
