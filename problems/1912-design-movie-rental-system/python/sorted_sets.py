class MovieRentingSystem:
    def __init__(self, n: int, entries: List[List[int]]):
        self.price = {}  # (shop, movie) -> price
        self.unrented = defaultdict(list)  # movie -> sorted (price, shop)
        self.rented = []  # sorted (price, shop, movie)
        for shop, movie, p in entries:
            self.price[shop, movie] = p
            self.unrented[movie].append((p, shop))
        for copies in self.unrented.values():
            copies.sort()

    def search(self, movie: int) -> List[int]:
        return [shop for _, shop in self.unrented[movie][:5]]

    def rent(self, shop: int, movie: int) -> None:
        p = self.price[shop, movie]
        copies = self.unrented[movie]
        copies.pop(bisect_left(copies, (p, shop)))
        insort(self.rented, (p, shop, movie))

    def drop(self, shop: int, movie: int) -> None:
        p = self.price[shop, movie]
        self.rented.pop(bisect_left(self.rented, (p, shop, movie)))
        insort(self.unrented[movie], (p, shop))

    def report(self) -> List[List[int]]:
        return [[shop, movie] for _, shop, movie in self.rented[:5]]
