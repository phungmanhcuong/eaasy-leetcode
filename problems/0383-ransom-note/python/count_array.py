class Solution:
    def canConstruct(self, ransomNote: str, magazine: str) -> bool:
        if len(ransomNote) > len(magazine):
            return False
        available = [0] * 26
        for c in magazine:
            available[ord(c) - 97] += 1
        for c in ransomNote:
            available[ord(c) - 97] -= 1
            if available[ord(c) - 97] < 0:
                return False  # the note needs more copies of this letter than the magazine has
        return True
