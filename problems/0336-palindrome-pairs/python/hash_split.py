class Solution:
    def palindromePairs(self, words: List[str]) -> List[List[int]]:
        index = {w[::-1]: i for i, w in enumerate(words)}  # reversed word -> its index
        res = []
        for i, w in enumerate(words):
            for cut in range(len(w) + 1):
                left, right = w[:cut], w[cut:]
                if left == left[::-1]:
                    # left is a palindrome: a word equal to reverse(right) can stand in FRONT of w
                    j = index.get(right)
                    if j is not None and j != i:
                        res.append([j, i])
                if cut < len(w) and right == right[::-1]:
                    # right is a palindrome: a word equal to reverse(left) can stand BEHIND w
                    # (cut == len(w) is left out: that whole-word match is found from the partner's side)
                    j = index.get(left)
                    if j is not None and j != i:
                        res.append([i, j])
        return res
