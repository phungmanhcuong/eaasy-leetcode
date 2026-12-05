class Solution:
    def shiftingLetters(self, s: str, shifts: List[List[int]]) -> str:
        diff = [0] * (len(s) + 1)  # a change starts here and is undone after the end
        for start, end, forward in shifts:
            d = 1 if forward else -1
            diff[start] += d
            diff[end + 1] -= d
        out, shift = [], 0
        for i, c in enumerate(s):
            shift += diff[i]  # the total shift for letter i
            out.append(chr(97 + (ord(c) - 97 + shift) % 26))
        return "".join(out)
