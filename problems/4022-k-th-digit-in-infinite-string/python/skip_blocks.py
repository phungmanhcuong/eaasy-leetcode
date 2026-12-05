class Solution:
    def kthDigit(self, k: int) -> int:
        if k <= 9:
            return k  # block 0 is 1, 2, ..., 9
        k -= 9
        first_block, length = 1, 2  # blocks whose numbers have `length` digits start here
        while k > 9 * first_block * 10 * length:
            k -= 9 * first_block * 10 * length
            first_block *= 10
            length += 1
        index = k - 1  # 0-based digit inside this group
        block = first_block + index // (10 * length)
        in_block = index % (10 * length)
        pos = in_block // length  # which number in the block's written order
        number = 10 * block + pos if block % 2 == 0 else 10 * block + 9 - pos  # odd blocks count down
        return int(str(number)[in_block % length])
