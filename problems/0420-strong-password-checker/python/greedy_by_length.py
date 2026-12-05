class Solution:
    def strongPasswordChecker(self, password: str) -> int:
        n = len(password)
        missing = 3 - (any(c.islower() for c in password)
                       + any(c.isupper() for c in password)
                       + any(c.isdigit() for c in password))  # character types to add

        runs = [len(list(g)) for _, g in groupby(password)]
        runs = [length for length in runs if length >= 3]  # runs of 3 or more equal characters

        if n < 6:
            # insertions fix the length; each can also add a missing type and break a run (n < 6: one run at most)
            return max(6 - n, missing)
        if n <= 20:
            # one replacement breaks three equal characters and can supply a missing type at the same time
            return max(sum(length // 3 for length in runs), missing)

        delete = n - 20  # deletions that must happen anyway: use them to shorten runs where it pays most
        left = delete
        # a run of length L needs L // 3 replacements; deleting (L mod 3) + 1 characters saves one of them.
        # Cheapest first: runs with L mod 3 == 0 (1 deletion), then L mod 3 == 1 (2 deletions), then 3 per saving.
        for mod in (0, 1):
            for i, length in enumerate(runs):
                if left > mod and length >= 3 and length % 3 == mod:
                    runs[i] -= mod + 1
                    left -= mod + 1
        replace = 0
        for length in runs:
            if length >= 3 and left >= 3:
                cut = min(left // 3, (length - 2) // 3) * 3  # whole groups of three
                length -= cut
                left -= cut
            if length >= 3:
                replace += length // 3
        return delete + max(replace, missing)
