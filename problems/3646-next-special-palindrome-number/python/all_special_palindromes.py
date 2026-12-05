class Solution:
    def specialPalindrome(self, n: int) -> int:
        found = []
        for size in range(1, 10):
            for digits in combinations(range(1, 10), size):  # which digits are used
                odd = [d for d in digits if d % 2]
                if sum(digits) > 17 or len(odd) > 1:
                    continue  # too long, or no way to form a palindrome
                half = "".join(str(d) * (d // 2) for d in digits)  # digit d appears d times in total
                middle = str(odd[0]) if odd else ""
                for p in set(permutations(half)):  # every order of the half
                    h = "".join(p)
                    found.append(int(h + middle + h[::-1]))
        found.sort()
        return found[bisect_right(found, n)]  # the first one above n
