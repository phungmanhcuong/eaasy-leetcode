class ParkingSystem:
    def __init__(self, big: int, medium: int, small: int):
        self.free = [0, big, medium, small]  # spaces left for big (1), medium (2), small (3) cars

    def addCar(self, carType: int) -> bool:
        if self.free[carType] == 0:
            return False
        self.free[carType] -= 1
        return True
