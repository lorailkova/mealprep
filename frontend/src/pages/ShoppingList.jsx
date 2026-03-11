import React, { useState } from "react";

function ShoppingList({ list }) {

  const [bought, setBought] = useState({});

  const toggleBought = (name) => {
    setBought({
      ...bought,
      [name]: !bought[name]
    });
  };

  return (
    <div>

      <h1>Shopping List</h1>

      <ul>
        {list.map((item, index) => (

          <li
            key={index}
            style={{
              textDecoration: bought[item.name] ? "line-through" : "none"
            }}
          >

            <input
              type="checkbox"
              checked={bought[item.name] || false}
              onChange={() => toggleBought(item.name)}
            />

            {item.name} - {item.amount}

          </li>

        ))}
      </ul>

    </div>
  );
}

export default ShoppingList;