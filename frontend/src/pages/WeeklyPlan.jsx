import React, { useState } from "react";

const days = ["Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"];
const meals = ["Breakfast","Lunch","Dinner"];

const WeeklyPlan = ({ recipes, addMeal }) => {

  const [selectedRecipe, setSelectedRecipe] = useState("");
  const [day, setDay] = useState("Monday");
  const [meal, setMeal] = useState("Breakfast");

  const handleSubmit = (e) => {
    e.preventDefault();

    addMeal({
      day,
      meal,
      recipeId: selectedRecipe
    });
  };

  return (
    <div>

      <h2>Weekly Plan</h2>

      <form onSubmit={handleSubmit}>

        <select onChange={(e) => setSelectedRecipe(e.target.value)}>

          <option>Select recipe</option>

          {recipes.map((r) => (
            <option key={r.id} value={r.id}>
              {r.name}
            </option>
          ))}

        </select>

        <br /><br />

        <select onChange={(e) => setDay(e.target.value)}>

          {days.map((d) => (
            <option key={d}>{d}</option>
          ))}

        </select>

        <br /><br />

        <select onChange={(e) => setMeal(e.target.value)}>

          {meals.map((m) => (
            <option key={m}>{m}</option>
          ))}

        </select>

        <br /><br />

        <button type="submit">
          Add to plan
        </button>
      </form>

    </div>
  );
};

export default WeeklyPlan;