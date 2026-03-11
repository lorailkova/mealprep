import React, { useState } from "react";
import { BrowserRouter as Router, Routes, Route, Link } from "react-router-dom";

import Home from "./pages/Home";
import Recipes from "./pages/Recipes";
import CreateRecipe from "./pages/CreateRecipe";
import WeeklyPlan from "./pages/WeeklyPlan";
import ShoppingList from "./pages/ShoppingList";

function App() {

  const [recipes, setRecipes] = useState([]);
  const deleteRecipe = (id) => {
    setRecipes(recipes.filter(r => r.id !== id));
  };
  const [weeklyPlan, setWeeklyPlan] = useState([]);

  const addRecipe = (recipe) => {
    setRecipes([...recipes, recipe]);
  };

  const addMeal = (meal) => {
    setWeeklyPlan([...weeklyPlan, meal]);
  };

  const generateShoppingList = () => {

    const ingredientsMap = {};

    weeklyPlan.forEach((meal) => {

      const recipe = recipes.find(r => r.id == meal.recipeId);
      if (!recipe) return;

      recipe.ingredients.forEach((ingredient) => {

        const parts = ingredient.amount.split(" ");
        const amount = parseFloat(parts[0]);
        const unit = parts[1] || "";

        if (ingredientsMap[ingredient.name]) {

          ingredientsMap[ingredient.name].amount += amount;

        } else {

          ingredientsMap[ingredient.name] = {
            amount: amount,
            unit: unit
          };

        }

      });

    });

    const list = [];

    for (let name in ingredientsMap) {

      list.push({
        name,
        amount: ingredientsMap[name].amount + " " + ingredientsMap[name].unit
      });

    }

    return list;
  };

  return (

    <Router>

      <nav>

        <Link to="/">Home</Link>{" | "}
        <Link to="/recipes">Recipes</Link>{" | "}
        <Link to="/create">Create Recipe</Link>{" | "}
        <Link to="/plan">Weekly Plan</Link>{" | "}
        <Link to="/shopping">Shopping List</Link>

      </nav>

      <hr />

      <Routes>

        <Route path="/" element={<Home />} />

        <Route
          path="/recipes"
          element={<Recipes recipes={recipes} deleteRecipe={deleteRecipe} />}
        />
        <Route
          path="/create"
          element={<CreateRecipe addRecipe={addRecipe} />}
        />

        <Route
          path="/plan"
          element={<WeeklyPlan recipes={recipes} addMeal={addMeal} />}
        />

        <Route
          path="/shopping"
          element={<ShoppingList list={generateShoppingList()} />}
        />

      </Routes>

    </Router>

  );
}

export default App;