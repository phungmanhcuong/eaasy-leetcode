class Solution:
    def longestPalindrome(self, words: List[str]) -> int:
        count = Counter(words)
        length, middle = 0, False  # a word like "aa" left over can sit in the centre
        for w, c in count.items():
            rev = w[::-1]
            if w == rev:
                length += c // 2 * 4  # pairs of "aa" go on both ends
                middle = middle or c % 2 == 1
            elif w < rev:  # count each word/reverse pair once
                length += min(c, count[rev]) * 4
        return length + (2 if middle else 0)
