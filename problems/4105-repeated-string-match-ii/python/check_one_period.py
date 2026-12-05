class Solution:
    def repeatedStringMatch(self, a: str, b: str, x: int, y: int) -> bool:
        la, lb = len(a), len(b)
        total, need = la * x, lb * y  # lengths of a * x and b * y
        check = min(need, la // gcd(la, lb) * lb)  # after one combined period both patterns repeat together
        for o in range(la):
            if o + need > total:
                break  # does not fit from here on
            if all(b[t % lb] == a[(o + t) % la] for t in range(check)):
                return True
        return False
