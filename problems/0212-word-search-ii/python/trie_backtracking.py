class Solution:
    def findWords(self, board: List[List[str]], words: List[str]) -> List[str]:
        WORD, LIVE = "$", "#"  # keys for "the word that ends here" and "words below still to be found"
        root = {LIVE: 0}
        for w in words:
            node = root
            node[LIVE] += 1
            for ch in w:
                node = node.setdefault(ch, {LIVE: 0})
                node[LIVE] += 1
            node[WORD] = w
        m, n = len(board), len(board[0])
        res = []

        def search(r: int, c: int, parent: dict) -> int:
            """Steps onto cell (r, c) from trie node `parent`; returns how many words were found below."""
            if not (0 <= r < m and 0 <= c < n):
                return 0
            ch = board[r][c]
            node = parent.get(ch)  # a used cell holds "*", which is never a key
            if node is None or node[LIVE] == 0:
                return 0  # no remaining word continues with this letter
            found = 0
            word = node.pop(WORD, None)  # report each word once
            if word is not None:
                res.append(word)
                found += 1
            board[r][c] = "*"  # mark the cell as used on the current path
            found += search(r + 1, c, node)
            found += search(r - 1, c, node)
            found += search(r, c + 1, node)
            found += search(r, c - 1, node)
            board[r][c] = ch
            node[LIVE] -= found  # branches whose words are all found will not be entered again
            return found

        for r in range(m):
            for c in range(n):
                search(r, c, root)
        return res
