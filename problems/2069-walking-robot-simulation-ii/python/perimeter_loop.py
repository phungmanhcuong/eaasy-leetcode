class Robot:
    def __init__(self, width: int, height: int):
        # edge cells in walking order, each with the direction used to arrive there
        self.cells = [((0, 0), "South")]  # after a full loop the robot arrives at (0, 0) walking south
        self.cells += [((x, 0), "East") for x in range(1, width)]
        self.cells += [((width - 1, y), "North") for y in range(1, height)]
        self.cells += [((x, height - 1), "West") for x in range(width - 2, -1, -1)]
        self.cells += [((0, y), "South") for y in range(height - 2, 0, -1)]
        self.at = 0
        self.moved = False

    def step(self, num: int) -> None:
        self.moved = True
        self.at = (self.at + num) % len(self.cells)

    def getPos(self) -> List[int]:
        return list(self.cells[self.at][0])

    def getDir(self) -> str:
        return self.cells[self.at][1] if self.moved else "East"  # before any move it faces east
