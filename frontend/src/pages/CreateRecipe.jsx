import React, { useState } from "react";

const CreateRecipe = ({ addRecipe }) => {

  const [name, setName] = useState("");
  const [tags, setTags] = useState("");
  const [instructions, setInstructions] = useState("");

  const [ingredients, setIngredients] = useState([
    { name: "", amount: "" }
  ]);

  const handleIngredientChange = (index, field, value) => {
    const newIngredients = [...ingredients];
    newIngredients[index][field] = value;
    setIngredients(newIngredients);
  };

  const addIngredient = () => {
    setIngredients([...ingredients, { name: "", amount: "" }]);
  };

  const handleSubmit = (e) => {
    e.preventDefault();

    const recipe = {
      id: Date.now(),
      name,
      ingredients,
      instructions,
      tags: tags.split(",").map(tag => tag.trim())
    };

    addRecipe(recipe);

    setName("");
    setTags("");
    setInstructions("");
    setIngredients([{ name: "", amount: "" }]);
  };

  return (
    <div>

      <h2>Create Recipe</h2>

      <form onSubmit={handleSubmit}>

        <input
          placeholder="Enter recipe name"
          value={name}
          onChange={(e) => setName(e.target.value)}
        />

        <br /><br />

        <input
          type="text"
          placeholder="Tags (e.g. healthy, chicken, dinner)"
          value={tags}
          onChange={(e) => setTags(e.target.value)}
        />

        <br /><br />

        <textarea
          placeholder="Instructions"
          value={instructions}
          onChange={(e) => setInstructions(e.target.value)}
        />

        <h3>Ingredients</h3>

        {ingredients.map((ingredient, index) => (

          <div key={index}>

            <input
              placeholder="Ingredient"
              value={ingredient.name}
              onChange={(e) =>
                handleIngredientChange(index, "name", e.target.value)
              }
            />

            <input
              placeholder="Amount"
              value={ingredient.amount}
              onChange={(e) =>
                handleIngredientChange(index, "amount", e.target.value)
              }
            />

          </div>
        ))}

        <br />

        <button type="button" onClick={addIngredient}>
          Add ingredient
        </button>

        <br /><br />

        <button type="submit">s
          Save Recipe
        </button>

      </form>

    </div>
  );
};

export default CreateRecipe;