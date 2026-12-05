class Solution:
    def lexSmallestAfterDeletion(self, s: str) -> str:
        left = Counter(s)  # copies not looked at yet
        kept = Counter()  # copies on the stack
        st = []
        for c in s:
            left[c] -= 1
            while st and st[-1] > c and kept[st[-1]] + left[st[-1]] > 1:  # a bigger letter with a spare copy
                kept[st.pop()] -= 1
            st.append(c)
            kept[c] += 1
        while st and kept[st[-1]] > 1:  # a shorter prefix is smaller
            kept[st.pop()] -= 1
        return "".join(st)
