class Solution:
    def removeAnagrams(self, words: List[str]) -> List[str]:
        res, last_key = [], None
        for w in words:
            key = sorted(w)  # anagrams have the same sorted letters
            if key != last_key:
                res.append(w)
                last_key = key
        return res
