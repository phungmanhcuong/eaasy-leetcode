class Solution:
    def findItinerary(self, tickets: List[List[str]]) -> List[str]:
        flights = defaultdict(list)
        for src, dst in sorted(tickets, reverse=True):
            flights[src].append(dst)  # reverse sorted: pop() takes the smallest destination
        route = []

        def visit(airport: str) -> None:
            while flights[airport]:
                visit(flights[airport].pop())  # use the smallest remaining ticket
            route.append(airport)  # no ticket left here: the airport is placed, last airports first

        visit("JFK")
        return route[::-1]
