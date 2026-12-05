class Solution:
    def findAllRecipes(self, recipes: List[str], ingredients: List[List[str]], supplies: List[str]) -> List[str]:
        used_by = defaultdict(list)  # item -> recipes that need it
        missing = {}  # recipe -> ingredients not yet available
        for recipe, needs in zip(recipes, ingredients):
            missing[recipe] = len(needs)
            for item in needs:
                used_by[item].append(recipe)
        have = deque(supplies)
        made = []
        while have:
            for recipe in used_by[have.popleft()]:
                missing[recipe] -= 1
                if missing[recipe] == 0:
                    made.append(recipe)  # every ingredient is now available
                    have.append(recipe)  # and the recipe itself can be used in others
        return made
