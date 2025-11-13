package com.example.recipesapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

public class dish_item extends Activity {

    private Map<String, DishDetails> dishDetailsMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dish_item);

        initializeDishDetails();

        ImageView imageDish = findViewById(R.id.image_view_dish);
        TextView textDishName = findViewById(R.id.text_view_dish_name);
        TextView textIngredients = findViewById(R.id.text_view_ingredients);
        TextView textMethod = findViewById(R.id.text_view_method);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("selected_dish")) {
            String selectedDish = intent.getStringExtra("selected_dish");

            DishDetails details = dishDetailsMap.get(selectedDish);
            if (details != null) {
                textDishName.setText(selectedDish);
                textIngredients.setText(details.getIngredients());
                textMethod.setText(details.getMethod());
                imageDish.setImageResource(details.getImageResourceId());
            }
        }
    }

    private void initializeDishDetails() {
        dishDetailsMap = new HashMap<>();
        // Add dish details to the map
        dishDetailsMap.put("Pilau", new DishDetails(
                "Pilau Ingredients:\n" +
                        "- 2 cups basmati rice\n" +
                        "- 1 onion, chopped\n" +
                        "- 2 tomatoes, chopped\n" +
                        "- 2 tablespoons oil\n" +
                        "- 2 cloves garlic, minced\n" +
                        "- 1 teaspoon ginger paste\n" +
                        "- 1 teaspoon cumin seeds\n" +
                        "- 1 teaspoon turmeric powder\n" +
                        "- 1 teaspoon garam masala\n" +
                        "- Salt to taste\n" +
                        "- 4 cups water\n",
                "Pilau Method:\n" +
                        "1. Rinse the rice in cold water until the water runs clear.\n" +
                        "2. Heat oil in a large pan and add the cumin seeds. Cook until they start to sizzle.\n" +
                        "3. Add the chopped onion, garlic, and ginger paste. Cook until the onion is soft.\n" +
                        "4. Add the chopped tomatoes, turmeric powder, and garam masala. Cook until the tomatoes are soft.\n" +
                        "5. Add the rice to the pan and stir well to coat in the spices.\n" +
                        "6. Add the water and salt, then bring to a boil. Reduce the heat, cover, and simmer for 15-20 minutes or until the rice is cooked and the water is absorbed.\n" +
                        "7. Fluff the rice with a fork before serving.",
                R.drawable.pilau
        ));
        dishDetailsMap.put("Burger", new DishDetails(
                "Burger Ingredients:\n" +
                        "- 1 lb ground beef\n" +
                        "- 1/4 cup breadcrumbs\n" +
                        "- 1 egg\n" +
                        "- 1/4 cup minced onion\n" +
                        "- 1/4 cup ketchup\n" +
                        "- 1 tablespoon mustard\n" +
                        "- Salt and pepper to taste\n",
                "Burger Method:\n" +
                        "1. In a large bowl, combine ground beef, breadcrumbs, egg, onion, ketchup, mustard, salt, and pepper.\n" +
                        "2. Shape the mixture into patties.\n" +
                        "3. Grill or fry the patties until cooked through.\n" +
                        "4. Serve on buns with desired toppings.",
                R.drawable.burger
        ));
        dishDetailsMap.put("Pasta", new DishDetails(
                "Pasta Ingredients:\n" +
                        "- 8 oz pasta\n" +
                        "- 2 tablespoons olive oil\n" +
                        "- 2 cloves garlic, minced\n" +
                        "- 1/2 cup diced tomatoes\n" +
                        "- 1/4 cup chopped basil\n" +
                        "- Salt and pepper to taste\n",
                "Pasta Method:\n" +
                        "1. Cook pasta according to package instructions. Drain and set aside.\n" +
                        "2. Heat olive oil in a pan over medium heat. Add garlic and cook until fragrant.\n" +
                        "3. Add diced tomatoes and cook until softened.\n" +
                        "4. Add cooked pasta and chopped basil to the pan. Toss to combine.\n" +
                        "5. Season with salt and pepper.\n" +
                        "6. Serve hot.",
                R.drawable.pasta
        ));
        dishDetailsMap.put("Salad", new DishDetails(
                "Salad Ingredients:\n" +
                        "- 2 cups mixed greens\n" +
                        "- 1/2 cup cherry tomatoes, halved\n" +
                        "- 1/4 cup sliced cucumber\n" +
                        "- 1/4 cup sliced red onion\n" +
                        "- 1/4 cup crumbled feta cheese\n" +
                        "- 2 tablespoons balsamic vinaigrette\n",
                "Salad Method:\n" +
                        "1. In a large bowl, combine mixed greens, cherry tomatoes, cucumber, red onion, and feta cheese.\n" +
                        "2. Drizzle with balsamic vinaigrette and toss to coat.\n" +
                        "3. Serve immediately.",
                R.drawable.salad
        ));
        dishDetailsMap.put("Sushi", new DishDetails(
                "Sushi Ingredients:\n" +
                        "- 1 cup sushi rice\n" +
                        "- 1 1/4 cups water\n" +
                        "- 2 tablespoons rice vinegar\n" +
                        "- 1 tablespoon sugar\n" +
                        "- 1 teaspoon salt\n" +
                        "- Nori sheets\n" +
                        "- Sushi fillings (e.g., fish, avocado, cucumber)\n",
                "Sushi Method:\n" +
                        "1. Rinse sushi rice under cold water until the water runs clear.\n" +
                        "2. In a saucepan, combine rice and water. Bring to a boil, then reduce heat to low and simmer for 20 minutes.\n" +
                        "3. In a small bowl, mix rice vinegar, sugar, and salt. Microwave for 30 seconds, then stir until sugar and salt are dissolved.\n" +
                        "4. Transfer cooked rice to a large bowl and fold in the vinegar mixture.\n" +
                        "5. Place a sheet of nori on a bamboo sushi mat. Spread rice evenly over the nori, leaving a 1-inch border at the top.\n" +
                        "6. Add sushi fillings in a single layer along the bottom edge of the rice.\n"+
                        "7. Roll the sushi tightly using the bamboo mat, starting from the bottom edge.\n"+
                        "8. Seal the roll by moistening the top edge of the nori with water.\n"+
                        "9. Slice the roll into bite-sized pieces using a sharp knife.\n"+
                        "10. Serve with soy sauce, wasabi, and pickled ginger.\n",
                R.drawable.sushi
                ));
                dishDetailsMap.put("Steak", new DishDetails(
                        "Steak Ingredients:\n" +
                                "- 1 lb steak (e.g., ribeye, sirloin)\n" +
                                "- Salt and pepper to taste\n" +
                                "- Olive oil\n",
                        "Steak Method:\n" +
                                "1. Preheat grill or skillet over high heat.\n" +
                                "2. Season steak generously with salt and pepper on both sides.\n" +
                                "3. Drizzle olive oil over the steak and rub to coat.\n" +
                                "4. Place steak on the grill or skillet and cook to desired doneness, flipping once.\n" +
                                "5. Let the steak rest for a few minutes before slicing.\n" +
                                "6. Serve hot.",
                        R.drawable.steak
                ));
        dishDetailsMap.put("Tacos", new DishDetails(
                "Tacos Ingredients:\n" +
                        "- 1 lb ground beef\n" +
                        "- 1 packet taco seasoning\n" +
                        "- Taco shells\n" +
                        "- Toppings: shredded lettuce, diced tomatoes, shredded cheese, salsa, sour cream\n",
                "Tacos Method:\n" +
                        "1. In a skillet, cook ground beef over medium heat until browned.\n" +
                        "2. Drain excess fat, then add taco seasoning and water according to package instructions.\n" +
                        "3. Simmer until the sauce thickens.\n" +
                        "4. Heat taco shells according to package instructions.\n" +
                        "5. Fill taco shells with seasoned beef and desired toppings.\n" +
                        "6. Serve immediately.",
                R.drawable.tacos
        ));
        dishDetailsMap.put("French fries", new DishDetails(
                "French Fries Ingredients:\n" +
                        "- 2 large potatoes\n" +
                        "- Salt to taste\n" +
                        "- Oil for frying\n",
                "French Fries Method:\n" +
                        "1. Peel and cut potatoes into thin strips.\n" +
                        "2. Rinse the potato strips under cold water to remove excess starch.\n" +
                        "3. Heat oil in a deep fryer or large pot to 350°F (175°C).\n" +
                        "4. Fry the potatoes in batches until golden brown and crispy, about 5-7 minutes.\n" +
                        "5. Remove fries from the oil and drain on paper towels.\n" +
                        "6. Season with salt and serve hot.",
                R.drawable.fries
        ));
        dishDetailsMap.put("Chicken Curry", new DishDetails(
                "Chicken Curry Ingredients:\n" +
                        "- 1 lb chicken, cut into pieces\n" +
                        "- 2 onions, chopped\n" +
                        "- 2 tomatoes, chopped\n" +
                        "- 2 tablespoons curry powder\n" +
                        "- 1 tablespoon ginger-garlic paste\n" +
                        "- 1/2 cup coconut milk\n" +
                        "- 1/2 cup chicken broth\n" +
                        "- Salt and pepper to taste\n" +
                        "- Fresh coriander leaves for garnish\n",
                "Chicken Curry Method:\n" +
                        "1. Heat oil in a pan. Add chopped onions and sauté until golden brown.\n" +
                        "2. Add ginger-garlic paste and cook until the raw smell disappears.\n" +
                        "3. Add chopped tomatoes and cook until they turn soft.\n" +
                        "4. Add curry powder, salt, and pepper. Mix well.\n" +
                        "5. Add chicken pieces and cook until they are browned.\n" +
                        "6. Add coconut milk and chicken broth. Stir well.\n" +
                        "7. Cover and cook until the chicken is tender.\n" +
                        "8. Garnish with fresh coriander leaves before serving.",
                R.drawable.chickencurry
        ));
        dishDetailsMap.put("Chicken Biryani", new DishDetails(
                "Chicken Biryani Ingredients:\n" +
                        "- 2 cups basmati rice\n" +
                        "- 1 lb chicken, cut into pieces\n" +
                        "- 2 onions, thinly sliced\n" +
                        "- 2 tomatoes, chopped\n" +
                        "- 1/2 cup yogurt\n" +
                        "- 2 tablespoons ginger-garlic paste\n" +
                        "- 2 green chilies, slit\n" +
                        "- 1/4 cup mint leaves\n" +
                        "- 1/4 cup coriander leaves\n" +
                        "- 1 teaspoon turmeric powder\n" +
                        "- 1 teaspoon red chili powder\n" +
                        "- 1 teaspoon biryani masala\n" +
                        "- Whole spices: cinnamon, cardamom, cloves, bay leaves\n" +
                        "- Salt to taste\n" +
                        "- Oil or ghee\n" +
                        "- Saffron strands soaked in milk (optional)\n",
                "Chicken Biryani Method:\n" +
                        "1. Rinse the basmati rice in cold water until the water runs clear. Soak the rice in water for 30 minutes, then drain.\n" +
                        "2. In a large bowl, marinate the chicken pieces with yogurt, ginger-garlic paste, green chilies, mint leaves, coriander leaves, turmeric powder, red chili powder, biryani masala, and salt. Let it marinate for at least 1 hour.\n" +
                        "3. In a heavy-bottomed pan or pressure cooker, heat oil or ghee. Add the whole spices and sauté until fragrant.\n" +
                        "4. Add the sliced onions and cook until golden brown.\n" +
                        "5. Add the marinated chicken pieces and chopped tomatoes. Cook until the chicken is partially cooked.\n" +
                        "6. Layer half of the soaked and drained rice over the chicken.\n" +
                        "7. Sprinkle some saffron-infused milk over the rice for color and flavor (optional).\n" +
                        "8. Add the remaining rice as the top layer.\n" +
                        "9. Pour enough water to cover the rice. Cover the pan with a tight-fitting lid and cook on low heat until the rice is fully cooked and the chicken is tender.\n" +
                        "10. Once cooked, gently fluff the biryani with a fork.\n" +
                        "11. Serve hot with raita and salad.",
                R.drawable.chikenbiryani
        ));
        dishDetailsMap.put("Chicken Tikka", new DishDetails(
                "Chicken Tikka Ingredients:\n" +
                        "- 1 lb boneless chicken, cut into cubes\n" +
                        "- 1/2 cup yogurt\n" +
                        "- 2 tablespoons ginger-garlic paste\n" +
                        "- 1 tablespoon lemon juice\n" +
                        "- 1 teaspoon chili powder\n" +
                        "- 1 teaspoon turmeric powder\n" +
                        "- 1 teaspoon garam masala\n" +
                        "- 1 teaspoon cumin powder\n" +
                        "- Salt to taste\n" +
                        "- Skewers\n",
                "Chicken Tikka Method:\n" +
                        "1. In a bowl, mix yogurt, ginger-garlic paste, lemon juice, chili powder, turmeric powder, garam masala, cumin powder, and salt to make the marinade.\n" +
                        "2. Add the chicken pieces to the marinade and mix well. Let it marinate for at least 2 hours, preferably overnight.\n" +
                        "3. Preheat the grill or oven to medium-high heat.\n" +
                        "4. Thread the marinated chicken pieces onto skewers.\n" +
                        "5. Grill the chicken skewers for 15-20 minutes, turning occasionally, until cooked through and charred.\n" +
                        "6. Serve hot with mint chutney and lemon wedges.",
                R.drawable.chickentikka
        ));

        dishDetailsMap.put("Pepperoni Pizza", new DishDetails(
                "Pepperoni Pizza Ingredients:\n" +
                        "- Pizza dough\n" +
                        "- Tomato sauce\n" +
                        "- Mozzarella cheese, shredded\n" +
                        "- Pepperoni slices\n" +
                        "- Olive oil\n" +
                        "- Dried oregano\n" +
                        "- Red pepper flakes (optional)\n",
                "Pepperoni Pizza Method:\n" +
                        "1. Preheat the oven to the highest temperature (usually around 475°F or 240°C).\n" +
                        "2. Roll out the pizza dough into a circle or rectangle, depending on your preference.\n" +
                        "3. Spread tomato sauce evenly over the dough, leaving a border around the edges.\n" +
                        "4. Sprinkle shredded mozzarella cheese over the sauce.\n" +
                        "5. Arrange pepperoni slices on top of the cheese.\n" +
                        "6. Drizzle olive oil over the pizza and sprinkle with dried oregano and red pepper flakes, if using.\n" +
                        "7. Bake the pizza in the preheated oven for 10-15 minutes, or until the crust is golden brown and the cheese is bubbly.\n" +
                        "8. Remove from the oven and let it cool for a few minutes before slicing and serving.",
                R.drawable.pepperoni
        ));

        dishDetailsMap.put("BBQ Chicken Pizza", new DishDetails(
                "BBQ Chicken Pizza Ingredients:\n" +
                        "- Pizza dough\n" +
                        "- BBQ sauce\n" +
                        "- Cooked chicken, shredded\n" +
                        "- Red onion, thinly sliced\n" +
                        "- Mozzarella cheese, shredded\n" +
                        "- Fresh cilantro, chopped\n" +
                        "- Olive oil\n",
                "BBQ Chicken Pizza Method:\n" +
                        "1. Preheat the oven to the highest temperature (usually around 475°F or 240°C).\n" +
                        "2. Roll out the pizza dough into a circle or rectangle, depending on your preference.\n" +
                        "3. Spread BBQ sauce evenly over the dough, leaving a border around the edges.\n" +
                        "4. Sprinkle shredded mozzarella cheese over the sauce.\n" +
                        "5. Top with shredded cooked chicken and thinly sliced red onion.\n" +
                        "6. Drizzle olive oil over the pizza.\n" +
                        "7. Bake the pizza in the preheated oven for 10-15 minutes, or until the crust is golden brown and the cheese is bubbly.\n" +
                        "8. Remove from the oven and sprinkle with chopped fresh cilantro before serving.",
                R.drawable.bbqchicken
        ));
        dishDetailsMap.put("Spring Rolls", new DishDetails(
                "Spring Rolls Ingredients:\n" +
                        "- Spring roll wrappers\n" +
                        "- Shredded cabbage\n" +
                        "- Shredded carrots\n" +
                        "- Bean sprouts\n" +
                        "- Cooked vermicelli noodles\n" +
                        "- Cooked shrimp or chicken (optional)\n" +
                        "- Fresh mint leaves\n" +
                        "- Fresh cilantro leaves\n" +
                        "- Soy sauce for dipping\n" +
                        "- Sweet chili sauce for dipping\n",
                "Spring Rolls Method:\n" +
                        "1. Prepare the filling by mixing shredded cabbage, carrots, bean sprouts, cooked vermicelli noodles, and cooked shrimp or chicken (if using) in a bowl.\n" +
                        "2. Dip a spring roll wrapper in warm water for a few seconds to soften it.\n" +
                        "3. Place a few mint and cilantro leaves in the center of the wrapper.\n" +
                        "4. Spoon some of the filling onto the wrapper.\n" +
                        "5. Fold the sides of the wrapper over the filling, then roll it up tightly.\n" +
                        "6. Serve the spring rolls with soy sauce and sweet chili sauce for dipping.",
                R.drawable.springrolls
        ));

        dishDetailsMap.put("Burrito", new DishDetails(
                "Burrito Ingredients:\n" +
                        "- Large flour tortillas\n" +
                        "- Cooked rice\n" +
                        "- Cooked beans (black beans, pinto beans, or refried beans)\n" +
                        "- Cooked meat (chicken, beef, or pork)\n" +
                        "- Shredded cheese\n" +
                        "- Diced tomatoes\n" +
                        "- Chopped lettuce\n" +
                        "- Salsa\n" +
                        "- Sour cream\n" +
                        "- Guacamole\n",
                "Burrito Method:\n" +
                        "1. Lay a flour tortilla flat on a clean surface.\n" +
                        "2. Spread cooked rice, beans, meat, cheese, tomatoes, lettuce, salsa, sour cream, and guacamole in the center of the tortilla.\n" +
                        "3. Fold the sides of the tortilla over the filling, then roll it up tightly.\n" +
                        "4. Serve immediately, or wrap each burrito in foil and place in a warm oven until ready to serve.",
                R.drawable.burrito
        ));

        dishDetailsMap.put("Falafel", new DishDetails(
                "Falafel Ingredients:\n" +
                        "- 1 cup dried chickpeas\n" +
                        "- 1/2 cup chopped onion\n" +
                        "- 2 cloves garlic\n" +
                        "- 1/4 cup chopped fresh parsley\n" +
                        "- 1/4 cup chopped fresh cilantro\n" +
                        "- 1 teaspoon ground cumin\n" +
                        "- 1 teaspoon ground coriander\n" +
                        "- 1/4 teaspoon cayenne pepper\n" +
                        "- Salt and pepper to taste\n" +
                        "- 1 teaspoon baking powder\n" +
                        "- 4 tablespoons all-purpose flour\n" +
                        "- Oil for frying\n",
                "Falafel Method:\n" +
                        "1. Place dried chickpeas in a bowl and cover with cold water. Let soak for at least 8 hours or overnight.\n" +
                        "2. Drain the chickpeas and transfer to a food processor.\n" +
                        "3. Add onion, garlic, parsley, cilantro, cumin, coriander, cayenne pepper, salt, and pepper to the food processor. Pulse until the mixture is finely chopped but not pureed.\n" +
                        "4. Transfer the mixture to a bowl and stir in baking powder and flour until combined.\n" +
                        "5. Heat oil in a deep fryer or large pot to 350°F (175°C).\n" +
                        "6. Form the falafel mixture into small balls or patties and fry in batches until golden brown and crispy, about 4-6 minutes.\n" +
                        "7. Remove falafel from the oil and drain on paper towels.\n" +
                        "8. Serve hot with pita bread, hummus, tahini sauce, and fresh vegetables.",
                R.drawable.falafel
        ));
        dishDetailsMap.put("Huevos Rancheros", new DishDetails(
                " Huevos Rancheros Ingredients:\n" +
                        "- 2 small corn tortillas\n" +
                        "- 1/4 cup refried beans\n" +
                        "- 1/4 cup salsa ranchera\n" +
                        "- 2 eggs\n" +
                        "- Salt and pepper to taste\n",
                " Huevos Rancheros Method:\n" +
                        "1. Fry the tortillas in a small amount of oil until crispy and lightly golden brown.\n" +
                        "2. Spread the refried beans on the tortillas followed by the salsa.\n" +
                        "3. Cook the eggs as desired and place on top of the tortillas seasoning with salt and pepper to taste.\n" +
                        "4. Top your favourite taco style toppings like sour cream,cheese,avocado,etc.\n",

                R.drawable.huevos
        ));

    }

    private static class DishDetails {
        private String ingredients;
        private String method;
        private int imageResourceId;

        public DishDetails(String ingredients, String method, int imageResourceId) {
            this.ingredients = ingredients;
            this.method = method;
            this.imageResourceId = imageResourceId;
        }

        public String getIngredients() {
            return ingredients;
        }

        public String getMethod() {
            return method;
        }

        public int getImageResourceId() {
            return imageResourceId;
        }
    }
}
