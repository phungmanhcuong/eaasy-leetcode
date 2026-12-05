class LUPrefix:
    def __init__(self, n: int):
        self.uploaded = [False] * (n + 2)
        self.prefix = 0  # videos 1..prefix are all uploaded

    def upload(self, video: int) -> None:
        self.uploaded[video] = True
        while self.uploaded[self.prefix + 1]:
            self.prefix += 1  # each video is passed over once in total

    def longest(self) -> int:
        return self.prefix
