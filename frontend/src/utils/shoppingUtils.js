export const generateShoppingList = (plan, recipes) => {
  const list = {};

  Object.values(plan).forEach((meals) => {
    Object.values(meals).forEach((recipeId) => {
      const recipe = recipes.find(r => r.id === recipeId);
      if (!recipe) return;
      recipe.ingredients.forEach(({name, quantity}) => {
        if (list[name]) {
          list[name] += parseFloat(quantity) || 0; // сумиране на количества
        } else {
          list[name] = parseFloat(quantity) || 0;
        }
      });
    });
  });

  return list; // {IngredientName: totalQuantity}
};