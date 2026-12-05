class Solution:
    def countCompleteSubstrings(self, word: str, k: int) -> int:
        def count_piece(s: str) -> int:
            count = 0
            for d in range(1, 27):  # d different letters, each k times
                length = d * k
                if length > len(s):
                    break
                freq = Counter()
                exact = 0  # letters that appear exactly k times in the window
                for i, c in enumerate(s):
                    freq[c] += 1
                    if freq[c] == k:
                        exact += 1
                    elif freq[c] == k + 1:
                        exact -= 1
                    if i >= length:  # the leftmost letter falls out
                        old = s[i - length]
                        freq[old] -= 1
                        if freq[old] == k:
                            exact += 1
                        elif freq[old] == k - 1:
                            exact -= 1
                    if i >= length - 1 and exact == d:
                        count += 1  # d letters with exactly k each fill the whole window
            return count

        total, start = 0, 0
        for i in range(1, len(word) + 1):
            if i == len(word) or abs(ord(word[i]) - ord(word[i - 1])) > 2:
                total += count_piece(word[start:i])  # no good substring crosses a big jump
                start = i
        return total
