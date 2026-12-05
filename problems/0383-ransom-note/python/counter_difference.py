class Solution:
    def canConstruct(self, ransomNote: str, magazine: str) -> bool:
        # Counter subtraction keeps only positive counts: what the note needs beyond the magazine
        return not Counter(ransomNote) - Counter(magazine)
