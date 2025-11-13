package com.example.recipesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

public class drink_item extends AppCompatActivity {

    private Map<String, DrinkDetails> drinkDetailsMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_drink_item);

        initializeDrinkDetails();

        ImageView imageDrink = findViewById(R.id.image_view_drink);
        TextView textDrinkName = findViewById(R.id.text_view_drink_name);
        TextView textIngredients = findViewById(R.id.drink_ingredients);
        TextView textMethod = findViewById(R.id.drink_method);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("selected_drink")) {
            String selectedDrink = intent.getStringExtra("selected_drink");

            drink_item.DrinkDetails details = drinkDetailsMap.get(selectedDrink);
            if (details != null) {
                textDrinkName.setText(selectedDrink);
                textIngredients.setText(details.getIngredients());
                textMethod.setText(details.getMethod());
                imageDrink.setImageResource(details.getImageResourceId());
            }
        }
    }

    private void initializeDrinkDetails() {
        drinkDetailsMap = new HashMap<>();

        drinkDetailsMap.put("Sparkling Strawberry-ginger Lemonade", new DrinkDetails(
                "Ingredients:\n" +
                        "- Fresh strawberries\n" +
                        "- Ginger\n" +
                        "- Lemon juice\n" +
                        "- Sparkling water\n" +
                        "- Sugar",
                "Method:\n" +
                        "1. Blend strawberries, ginger, and lemon juice.\n" +
                        "2. Add sparkling water and sugar.\n" +
                        "3. Stir well and serve chilled.",
                R.drawable.lemonade
        ));
        drinkDetailsMap.put("whipped Frozen Lemonade", new DrinkDetails(
                "Ingredients:\n" +
                        "- Frozen lemonade concentrate\n" +
                        "- Whipped cream\n" +
                        "- Ice\n" +
                        "- Lemon slices (for garnish)",
                "Method:\n" +
                        "1. In a blender, combine frozen lemonade concentrate and ice.\n" +
                        "2. Blend until smooth.\n" +
                        "3. Pour into glasses and top with whipped cream.\n" +
                        "4. Garnish with lemon slices.",
                R.drawable.strawberry_lemonade
        ));

        drinkDetailsMap.put("Cucumber Mint Cooler", new DrinkDetails(
                "Ingredients:\n" +
                        "- Cucumber\n" +
                        "- Fresh mint leaves\n" +
                        "- Lime juice\n" +
                        "- Sparkling water\n" +
                        "- Sugar\n" +
                        "- Ice cubes",
                "Method:\n" +
                        "1. In a blender, combine cucumber, mint leaves, lime juice, and sugar.\n" +
                        "2. Blend until smooth.\n" +
                        "3. Pour into glasses filled with ice cubes.\n" +
                        "4. Top with sparkling water.\n" +
                        "5. Garnish with mint leaves and cucumber slices.",
                R.drawable.cucumber
        ));

        drinkDetailsMap.put("watermelon Agua Fresca", new DrinkDetails(
                "Ingredients:\n" +
                        "- Watermelon\n" +
                        "- Lime juice\n" +
                        "- Sugar\n" +
                        "- Water\n" +
                        "- Ice cubes\n" +
                        "- Mint leaves (optional, for garnish)",
                "Method:\n" +
                        "1. In a blender, combine watermelon, lime juice, sugar, and water.\n" +
                        "2. Blend until smooth.\n" +
                        "3. Strain the mixture to remove any pulp.\n" +
                        "4. Pour into glasses filled with ice cubes.\n" +
                        "5. Garnish with mint leaves, if desired.",
                R.drawable.watermelon
        ));

        drinkDetailsMap.put("Home Made Ale", new DrinkDetails(
                "Ingredients:\n" +
                        "- Malted barley\n" +
                        "- Hops\n" +
                        "- Yeast\n" +
                        "- Water",
                "Method:\n" +
                        "1. Mash malted barley in hot water to extract sugars.\n" +
                        "2. Boil the wort and add hops for flavor.\n" +
                        "3. Cool the wort and transfer it to a fermenter.\n" +
                        "4. Add yeast and ferment for several days.\n" +
                        "5. Bottle or keg the ale and let it carbonate.",
                R.drawable.ale
        ));

        drinkDetailsMap.put("Iced Hibiscus Tea", new DrinkDetails(
                "Ingredients:\n" +
                        "- Dried hibiscus flowers\n" +
                        "- Water\n" +
                        "- Sugar or honey (optional)\n" +
                        "- Lemon or lime slices (optional)",
                "Method:\n" +
                        "1. Boil water and steep dried hibiscus flowers for 10-15 minutes.\n" +
                        "2. Strain the tea and let it cool.\n" +
                        "3. Sweeten with sugar or honey, if desired.\n" +
                        "4. Serve over ice with lemon or lime slices, if desired.",
                R.drawable.hibiscus
        ));

        drinkDetailsMap.put("Sparkling Mango Lassi", new DrinkDetails(
                "Ingredients:\n" +
                        "- Ripe mangoes\n" +
                        "- Yogurt\n" +
                        "- Milk\n" +
                        "- Sugar\n" +
                        "- Cardamom powder\n" +
                        "- Sparkling water",
                "Method:\n" +
                        "1. Peel and chop ripe mangoes.\n" +
                        "2. Blend mangoes, yogurt, milk, sugar, and cardamom powder until smooth.\n" +
                        "3. Pour the mixture into glasses.\n" +
                        "4. Top with sparkling water for fizz.\n" +
                        "5. Serve chilled.",
                R.drawable.mangolassi
        ));

        drinkDetailsMap.put("Home-made Horchata", new DrinkDetails(
                "Ingredients:\n" +
                        "- Long-grain white rice\n" +
                        "- Cinnamon sticks\n" +
                        "- Water\n" +
                        "- Milk\n" +
                        "- Sugar\n" +
                        "- Vanilla extract\n" +
                        "- Ground cinnamon (for garnish)",
                "Method:\n" +
                        "1. Blend rice and cinnamon sticks with water until smooth.\n" +
                        "2. Strain the mixture through a fine mesh sieve.\n" +
                        "3. Add milk, sugar, and vanilla extract to the strained liquid.\n" +
                        "4. Stir until sugar is dissolved.\n" +
                        "5. Chill the horchata in the refrigerator.\n" +
                        "6. Serve over ice and sprinkle with ground cinnamon before serving.",
                R.drawable.horchata
        ));

        drinkDetailsMap.put("Spiced Apple Cider", new DrinkDetails(
                "Ingredients:\n" +
                        "- Apples\n" +
                        "- Cinnamon sticks\n" +
                        "- Cloves\n" +
                        "- Allspice berries\n" +
                        "- Orange peel\n" +
                        "- Water\n" +
                        "- Brown sugar",
                "Method:\n" +
                        "1. Cut apples into quarters, leaving the skins and cores intact.\n" +
                        "2. Place apples, cinnamon sticks, cloves, allspice berries, and orange peel in a large pot.\n" +
                        "3. Add enough water to cover the apples.\n" +
                        "4. Simmer over low heat for several hours until apples are soft and mushy.\n" +
                        "5. Mash the apples in the pot and let simmer for an additional hour.\n" +
                        "6. Strain the mixture through a fine mesh sieve or cheesecloth.\n" +
                        "7. Return the strained liquid to the pot and add brown sugar to taste.\n" +
                        "8. Heat until sugar is dissolved.\n" +
                        "9. Serve hot or cold, garnished with a cinnamon stick.",
                R.drawable.applecider
        ));

            drinkDetailsMap.put("Pink Drink", new DrinkDetails(
                "Ingredients:\n" +
                        "- Strawberry açaí base\n" +
                        "- Coconut milk\n" +
                        "- Freeze-dried strawberries\n" +
                        "- Ice\n" +
                        "- Optional sweetener (e.g., liquid cane sugar)",
                "Method:\n" +
                        "1. Mix the strawberry açaí base with coconut milk in a shaker.\n" +
                        "2. Shake well to combine.\n" +
                        "3. Pour the mixture over ice in a glass.\n" +
                        "4. Add freeze-dried strawberries for garnish.\n" +
                        "5. Optionally, sweeten with liquid cane sugar to taste.",
                R.drawable.pinkdrink
        ));

        drinkDetailsMap.put("Virgin Piña Colada", new DrinkDetails(
                "Ingredients:\n" +
                        "- Pineapple juice\n" +
                        "- Coconut cream\n" +
                        "- Ice\n" +
                        "- Pineapple slices (for garnish)\n" +
                        "- Maraschino cherries (for garnish)",
                "Method:\n" +
                        "1. In a blender, combine pineapple juice, coconut cream, and ice.\n" +
                        "2. Blend until smooth.\n" +
                        "3. Pour into glasses.\n" +
                        "4. Garnish with pineapple slices and maraschino cherries.\n" +
                        "5. Serve immediately.",
                R.drawable.virginpine
        ));
        drinkDetailsMap.put("Strawberry Banana Smoothie", new DrinkDetails(
                "Ingredients:\n" +
                        "- Fresh strawberries\n" +
                        "- Ripe bananas\n" +
                        "- Greek yogurt\n" +
                        "- Milk (or almond milk)\n" +
                        "- Honey (optional)\n" +
                        "- Ice cubes",
                "Method:\n" +
                        "1. Combine strawberries, bananas, Greek yogurt, milk, and honey in a blender.\n" +
                        "2. Blend until smooth.\n" +
                        "3. Add ice cubes and blend again until desired consistency is reached.\n" +
                        "4. Serve immediately.",
                R.drawable.strawberrybanana
        ));

        drinkDetailsMap.put("Green Tea Smoothie", new DrinkDetails(
                "Ingredients:\n" +
                        "- Green tea (brewed and chilled)\n" +
                        "- Spinach leaves\n" +
                        "- Ripe banana\n" +
                        "- Honey\n" +
                        "- Greek yogurt\n" +
                        "- Ice cubes",
                "Method:\n" +
                        "1. Brew green tea and let it chill.\n" +
                        "2. In a blender, combine chilled green tea, spinach leaves, banana, honey, Greek yogurt, and ice cubes.\n" +
                        "3. Blend until smooth.\n" +
                        "4. Serve immediately.",
                R.drawable.greentea
        ));

        drinkDetailsMap.put("Chocolate Peanut Butter Smoothie", new DrinkDetails(
                "Ingredients:\n" +
                        "- Banana\n" +
                        "- Milk (or almond milk)\n" +
                        "- Cocoa powder\n" +
                        "- Peanut butter\n" +
                        "- Honey (optional)\n" +
                        "- Ice cubes",
                "Method:\n" +
                        "1. Combine banana, milk, cocoa powder, peanut butter, honey, and ice cubes in a blender.\n" +
                        "2. Blend until smooth.\n" +
                        "3. Serve immediately.",
                R.drawable.chocolatepeanut
        ));

        drinkDetailsMap.put("Iced Coffee", new DrinkDetails(
                "Ingredients:\n" +
                        "- Freshly brewed coffee\n" +
                        "- Milk (or cream)\n" +
                        "- Sweetener (sugar, syrup, etc.)\n" +
                        "- Ice cubes",
                "Method:\n" +
                        "1. Brew coffee and let it cool to room temperature.\n" +
                        "2. Fill a glass with ice cubes.\n" +
                        "3. Pour coffee over the ice.\n" +
                        "4. Add milk and sweetener to taste.\n" +
                        "5. Stir well and serve immediately.",
                R.drawable.icedcoffee
        ));

        drinkDetailsMap.put("Cafe au Lait", new DrinkDetails(
                "Ingredients:\n" +
                        "- Strong brewed coffee\n" +
                        "- Hot milk",
                "Method:\n" +
                        "1. Brew a strong cup of coffee.\n" +
                        "2. Heat milk until hot but not boiling.\n" +
                        "3. Pour coffee into a cup.\n" +
                        "4. Add hot milk to the coffee, using equal parts coffee and milk.\n" +
                        "5. Stir well and serve immediately.",
                R.drawable.cafe_au_lait
        ));

        drinkDetailsMap.put("Matcha Latte", new DrinkDetails(
                "Ingredients:\n" +
                        "- Matcha green tea powder\n" +
                        "- Hot water\n" +
                        "- Steamed milk\n" +
                        "- Honey (optional)",
                "Method:\n" +
                        "1. Whisk matcha powder with hot water until smooth.\n" +
                        "2. Heat milk until steaming.\n" +
                        "3. Pour matcha mixture into a cup.\n" +
                        "4. Add steamed milk.\n" +
                        "5. Sweeten with honey if desired.\n" +
                        "6. Stir well and serve immediately.",
                R.drawable.matcha_latte
        ));

        drinkDetailsMap.put("Golden Milk", new DrinkDetails(
                "Ingredients:\n" +
                        "- Turmeric powder\n" +
                        "- Milk (or coconut milk)\n" +
                        "- Honey (or sweetener of choice)\n" +
                        "- Ground cinnamon\n" +
                        "- Ground ginger\n" +
                        "- Ground black pepper",
                "Method:\n" +
                        "1. Heat milk in a saucepan over low heat.\n" +
                        "2. Add turmeric, cinnamon, ginger, black pepper, and honey to the milk.\n" +
                        "3. Whisk until well combined and heated through.\n" +
                        "4. Pour into cups and serve immediately.",
                R.drawable.goldenmilk
        ));

        drinkDetailsMap.put("Hot Toddy (Mocktail)", new DrinkDetails(
                "Ingredients:\n" +
                        "- Hot water\n" +
                        "- Lemon juice\n" +
                        "- Honey\n" +
                        "- Ground cinnamon\n" +
                        "- Whole cloves\n" +
                        "- Optional: slice of lemon or cinnamon stick for garnish",
                "Method:\n" +
                        "1. In a mug, combine hot water, lemon juice, honey, cinnamon, and cloves.\n" +
                        "2. Stir until honey is dissolved.\n" +
                        "3. Garnish with a slice of lemon or a cinnamon stick if desired.\n" +
                        "4. Serve hot and enjoy!",
                R.drawable.hot_toddy_mocktail
        ));

        drinkDetailsMap.put("Sparkling Cranberry Limeade", new DrinkDetails(
                "Ingredients:\n" +
                        "- Fresh cranberries\n" +
                        "- Lime juice\n" +
                        "- Sugar\n" +
                        "- Sparkling water\n" +
                        "- Ice cubes",
                "Method:\n" +
                        "1. In a saucepan, combine fresh cranberries, lime juice, and sugar.\n" +
                        "2. Cook over medium heat until cranberries burst and sugar dissolves, stirring occasionally.\n" +
                        "3. Remove from heat and let cool.\n" +
                        "4. Strain the mixture to remove cranberry solids.\n" +
                        "5. Fill glasses with ice cubes.\n" +
                        "6. Pour cranberry-lime mixture over the ice.\n" +
                        "7. Top with sparkling water.\n" +
                        "8. Stir gently and serve immediately.",
                R.drawable.sparkling_cranberry_limeade
        ));




    }
    private static class DrinkDetails {
        private String ingredients;
        private String method;
        private int imageResourceId;

        public DrinkDetails(String ingredients, String method, int imageResourceId) {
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