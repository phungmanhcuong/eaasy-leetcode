class Cashier:
    def __init__(self, n: int, discount: int, products: List[int], prices: List[int]):
        self.n = n
        self.discount = discount
        self.price = dict(zip(products, prices))
        self.customers = 0

    def getBill(self, product: List[int], amount: List[int]) -> float:
        self.customers += 1
        total = sum(self.price[p] * a for p, a in zip(product, amount))
        if self.customers % self.n == 0:
            total -= total * self.discount / 100  # every n-th customer gets the discount
        return total
