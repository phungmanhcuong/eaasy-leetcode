class Solution:
    def licenseKeyFormatting(self, s: str, k: int) -> str:
        clean = s.replace("-", "").upper()
        first = len(clean) % k or k  # length of the first group
        groups = [clean[:first]] + [clean[i:i + k] for i in range(first, len(clean), k)]
        return "-".join(g for g in groups if g)
