class Solution:
    def stringSequence(self, target: str) -> List[str]:
        screens = []
        done = ""
        for c in target:
            for letter in range(ord("a"), ord(c) + 1):  # 'a', then key 2 until we reach c
                screens.append(done + chr(letter))
            done += c
        return screens
