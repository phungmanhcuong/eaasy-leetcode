class Solution {
    public int findNthDigit(int n) {
        long remaining = n;
        long length = 1; // digits per number in the current block
        long count = 9; // how many numbers the block has: 9, 90, 900, ...
        long first = 1; // first number of the block: 1, 10, 100, ...
        while (remaining > length * count) {
            remaining -= length * count; // skip the whole block
            length++;
            count *= 10;
            first *= 10;
        }
        long number = first + (remaining - 1) / length; // the number that contains the digit
        int index = (int) ((remaining - 1) % length); // position of the digit inside it, from the left
        return Long.toString(number).charAt(index) - '0';
    }
}
