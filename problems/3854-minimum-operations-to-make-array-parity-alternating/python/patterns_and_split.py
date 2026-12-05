class Solution:
    def makeParityAlternating(self, nums: List[int]) -> List[int]:
        def is_wrong(i: int, x: int, p: int) -> bool:  # pattern p: index i should have parity (i + p) % 2
            return (x & 1) != ((i + p) & 1)

        def best_range(p: int) -> int:
            """Smallest max - min when every wrong-parity number moves by exactly 1."""
            fixed = [x for i, x in enumerate(nums) if not is_wrong(i, x, p)]
            move = sorted(x for i, x in enumerate(nums) if is_wrong(i, x, p))
            f_lo = min(fixed) if fixed else inf
            f_hi = max(fixed) if fixed else -inf
            m, best = len(move), inf
            for split in range(m + 1):  # move[:split] go up, the rest go down
                lo, hi = f_lo, f_hi
                if split > 0:
                    lo, hi = min(lo, move[0] + 1), max(hi, move[split - 1] + 1)
                if split < m:
                    lo, hi = min(lo, move[split] - 1), max(hi, move[-1] - 1)
                best = min(best, hi - lo)
            return best

        wrong = [sum(is_wrong(i, x, p) for i, x in enumerate(nums)) for p in (0, 1)]
        ops = min(wrong)
        return [ops, min(best_range(p) for p in (0, 1) if wrong[p] == ops)]
