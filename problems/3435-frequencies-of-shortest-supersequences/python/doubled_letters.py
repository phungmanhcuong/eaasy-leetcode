class Solution:
    def supersequences(self, words: List[str]) -> List[List[int]]:
        letters = sorted({c for w in words for c in w})
        idx = {c: i for i, c in enumerate(letters)}
        count = len(letters)
        before = [0] * count  # before[v]: letters that must come before v
        for a, b in words:
            before[idx[b]] |= 1 << idx[a]

        def no_cycle(once: int) -> bool:
            """Can these letters be ordered so every rule between them holds?"""
            left, moved = once, True
            while left and moved:
                moved = False
                for v in range(count):
                    if left >> v & 1 and not before[v] & left:  # nothing left must come before v
                        left &= ~(1 << v)
                        moved = True
            return left == 0

        full = (1 << count) - 1
        for size in range(count + 1):  # try sets of doubled letters from small to large
            found = []
            for twice in range(1 << count):
                if bin(twice).count("1") == size and no_cycle(full & ~twice):
                    freq = [0] * 26
                    for i, c in enumerate(letters):
                        freq[ord(c) - 97] = 2 if twice >> i & 1 else 1
                    found.append(freq)
            if found:
                return found
        return []
