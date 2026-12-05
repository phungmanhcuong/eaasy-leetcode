class Solution:
    def averageWaitingTime(self, customers: List[List[int]]) -> float:
        free = total_wait = 0  # free: the time the chef finishes the current order
        for arrival, cook in customers:
            free = max(free, arrival) + cook  # the chef starts when both are ready
            total_wait += free - arrival  # from arrival until the food is done
        return total_wait / len(customers)
