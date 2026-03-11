import React, { useState } from "react";

function Recipes({ recipes, deleteRecipe }) {

  const [search, setSearch] = useState("");

  const filteredRecipes = recipes.filter(recipe => {
    const keyword = search.toLowerCase();

    return (
      recipe.name.toLowerCase().includes(keyword) ||
      recipe.tags?.some(tag => tag.toLowerCase().includes(keyword))
    );
  });

  return (
    <div>

      <h1>Recipes</h1>

      <input
        placeholder="Search recipe..."
        value={search}
        onChange={(e) => setSearch(e.target.value)}
      />

      <ul>

        {filteredRecipes.map(recipe => (

          <li key={recipe.id}>

            <strong>{recipe.name}</strong>

            <div>
              Tags: {recipe.tags?.join(", ")}
            </div>

            <button onClick={() => deleteRecipe(recipe.id)}>
              Delete
            </button>

          </li>

        ))}

      </ul>

    </div>
  );
}

export default Recipes;