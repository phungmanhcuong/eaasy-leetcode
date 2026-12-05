class Solution:
    def spellchecker(self, wordlist: List[str], queries: List[str]) -> List[str]:
        def mask(lower: str) -> str:
            return "".join("*" if c in "aeiou" else c for c in lower)

        exact = set(wordlist)
        by_case, by_vowels = {}, {}  # canonical key -> first word of the list with that key
        for word in wordlist:
            lower = word.lower()
            by_case.setdefault(lower, word)
            by_vowels.setdefault(mask(lower), word)
        res = []
        for q in queries:
            lower = q.lower()
            if q in exact:
                res.append(q)
            elif lower in by_case:
                res.append(by_case[lower])
            else:
                res.append(by_vowels.get(mask(lower), ""))
        return res
