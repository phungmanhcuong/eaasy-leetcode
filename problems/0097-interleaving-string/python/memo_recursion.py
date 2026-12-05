class Solution:
    def isInterleave(self, s1: str, s2: str, s3: str) -> bool:
        if len(s1) + len(s2) != len(s3):
            return False

        @cache
        def can(i: int, j: int) -> bool:
            """Can s1[i:] and s2[j:] be interleaved into s3[i + j:]?"""
            if i == len(s1) and j == len(s2):
                return True
            want = s3[i + j]
            return (i < len(s1) and s1[i] == want and can(i + 1, j)) or (
                j < len(s2) and s2[j] == want and can(i, j + 1)
            )

        return can(0, 0)
