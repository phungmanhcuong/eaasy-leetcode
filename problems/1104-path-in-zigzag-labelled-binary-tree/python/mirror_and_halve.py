class Solution:
    def pathInZigZagTree(self, label: int) -> List[int]:
        path = []
        level_start = 1 << (label.bit_length() - 1)  # first label of the level that contains `label`
        while label >= 1:
            path.append(label)
            level_end = 2 * level_start - 1
            mirrored = level_start + level_end - label  # the label this position has in a plain tree
            label = mirrored // 2  # its parent in the plain tree is the true label one level up
            level_start //= 2
        return path[::-1]
