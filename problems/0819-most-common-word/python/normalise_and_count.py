class Solution:
    def mostCommonWord(self, paragraph: str, banned: List[str]) -> str:
        excluded = set(banned)
        # every character that is not a letter separates words
        words = re.findall(r"[a-z]+", paragraph.lower())
        count = Counter(w for w in words if w not in excluded)
        return max(count, key=count.get)
