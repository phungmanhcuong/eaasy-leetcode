class Solution:
    def sumGame(self, num: str) -> bool:
        half = len(num) // 2
        diff = marks = total = 0  # left sum - right sum; left '?' - right '?'; all '?'
        for i, c in enumerate(num):
            side = 1 if i < half else -1
            if c == "?":
                marks += side
                total += 1
            else:
                diff += side * int(c)
        if total % 2:
            return True  # Alice places the last digit and can spoil the balance
        # Bob answers Alice's digit d with 9 - d on the other side; he wins only if each extra pair of '?'
        # on one side must make up exactly 9
        return 2 * diff != -9 * marks
