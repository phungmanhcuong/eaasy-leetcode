class Solution:
    def largestTimeFromDigits(self, arr: List[int]) -> str:
        want = sorted(arr)
        for t in range(23 * 60 + 59, -1, -1):
            text = f"{t // 60:02d}{t % 60:02d}"
            if sorted(map(int, text)) == want:
                return f"{text[:2]}:{text[2:]}"  # the first match from the top is the latest time
        return ""
