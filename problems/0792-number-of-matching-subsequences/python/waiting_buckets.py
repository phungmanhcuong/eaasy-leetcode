class Solution:
    def numMatchingSubseq(self, s: str, words: List[str]) -> int:
        waiting = defaultdict(list)  # letter -> iterators over the rest of the words that wait for it
        for word in words:
            it = iter(word)
            waiting[next(it)].append(it)
        matched = 0
        for c in s:
            for it in waiting.pop(c, ()):  # pop: a word may wait for the same letter again
                nxt = next(it, None)
                if nxt is None:
                    matched += 1  # every letter of the word has been found in order
                else:
                    waiting[nxt].append(it)
        return matched
