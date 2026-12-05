class Solution:
    def movesToStamp(self, stamp: str, target: str) -> List[int]:
        s = list(target)
        n, m = len(s), len(stamp)
        order = []  # positions in the order they are erased
        done = [False] * (n - m + 1)  # windows already erased
        erased = 0
        progress = True
        while erased < n and progress:
            progress = False
            for i in range(n - m + 1):
                if done[i]:
                    continue
                window = s[i : i + m]
                # a wildcard is covered by a later stamp: anything fits there
                if all(c == "?" or c == t for c, t in zip(window, stamp)) and any(c != "?" for c in window):
                    erased += sum(c != "?" for c in window)
                    s[i : i + m] = "?" * m
                    done[i] = True
                    order.append(i)
                    progress = True
        return order[::-1] if erased == n else []  # the last window erased was the first stamp applied
