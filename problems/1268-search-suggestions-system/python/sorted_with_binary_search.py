class Solution:
    def suggestedProducts(self, products: List[str], searchWord: str) -> List[List[str]]:
        products = sorted(products)
        res = []
        prefix = ""
        for c in searchWord:
            prefix += c
            i = bisect_left(products, prefix)  # first product that is >= prefix
            # products with this prefix sit together, in sorted order
            res.append([p for p in products[i : i + 3] if p.startswith(prefix)])
        return res
