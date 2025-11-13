package com.example.recipesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

public class cakes_item extends AppCompatActivity {

    private Map<String, cakes_item.CakesDetails> cakesDetailsMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cakes_item);

        initializeCakesDetails();

        ImageView imageCakes = findViewById(R.id.cakes_image);
        TextView textCakesName = findViewById(R.id.cakes_name);
        TextView textIngredients = findViewById(R.id.cakes_ingredients);
        TextView textMethod = findViewById(R.id.cakes_method);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("selected_cakes")) {
            String selectedCakes = intent.getStringExtra("selected_cakes");

            cakes_item.CakesDetails details = cakesDetailsMap.get(selectedCakes);
            if (details != null) {
                textCakesName.setText(selectedCakes);
                textIngredients.setText(details.getIngredients());
                textMethod.setText(details.getMethod());
                imageCakes.setImageResource(details.getImageResourceId());
            }
        }
    }
    private void initializeCakesDetails() {
        cakesDetailsMap = new HashMap<>();
        cakesDetailsMap.put("Chocolate Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 and 3/4 cups all-purpose flour\n" +
                        "- 1 and 1/2 cups granulated sugar\n" +
                        "- 3/4 cup unsweetened cocoa powder\n" +
                        "- 1 and 1/2 teaspoons baking powder\n" +
                        "- 1 and 1/2 teaspoons baking soda\n" +
                        "- 1 teaspoon salt\n" +
                        "- 2 large eggs\n" +
                        "- 1 cup whole milk\n" +
                        "- 1/2 cup vegetable oil\n" +
                        "- 2 teaspoons vanilla extract\n" +
                        "- 1 cup boiling water\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour two 9-inch round cake pans.\n" +
                        "2. In a large bowl, whisk together flour, sugar, cocoa powder, baking powder, baking soda, and salt.\n" +
                        "3. Add eggs, milk, oil, and vanilla extract. Beat on medium speed for 2 minutes.\n" +
                        "4. Stir in boiling water (batter will be thin). Pour evenly into prepared pans.\n" +
                        "5. Bake for 30 to 35 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "6. Allow cakes to cool in pans for 10 minutes, then remove from pans and transfer to wire racks to cool completely.",
                R.drawable.chocolate_cake
        ));

        cakesDetailsMap.put("Vanilla Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 2 and 1/2 cups all-purpose flour\n" +
                        "- 1 and 1/2 cups granulated sugar\n" +
                        "- 3 teaspoons baking powder\n" +
                        "- 1 teaspoon salt\n" +
                        "- 1 cup unsalted butter, softened\n" +
                        "- 4 large eggs\n" +
                        "- 1 cup whole milk\n" +
                        "- 2 teaspoons vanilla extract\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour two 9-inch round cake pans.\n" +
                        "2. In a large mixing bowl, cream together butter and sugar until light and fluffy.\n" +
                        "3. Add eggs one at a time, beating well after each addition. Stir in vanilla extract.\n" +
                        "4. Combine flour, baking powder, and salt. Gradually add flour mixture to creamed mixture alternately with milk, beginning and ending with flour mixture.\n" +
                        "5. Pour batter into prepared cake pans and smooth the tops.\n" +
                        "6. Bake for 25 to 30 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "7. Allow cakes to cool in pans for 10 minutes before removing to wire racks to cool completely.",
                R.drawable.vanilla_cake
        ));

        cakesDetailsMap.put("Red Velvet Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 2 and 1/2 cups all-purpose flour\n" +
                        "- 1 and 1/2 cups granulated sugar\n" +
                        "- 1 teaspoon baking soda\n" +
                        "- 1 teaspoon salt\n" +
                        "- 1 teaspoon cocoa powder\n" +
                        "- 1 and 1/2 cups vegetable oil\n" +
                        "- 1 cup buttermilk, room temperature\n" +
                        "- 2 large eggs, room temperature\n" +
                        "- 2 tablespoons red food coloring\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1 teaspoon white distilled vinegar\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour two 9-inch round cake pans.\n" +
                        "2. In a large mixing bowl, sift together flour, sugar, baking soda, salt, and cocoa powder.\n" +
                        "3. In another mixing bowl, beat together oil, buttermilk, eggs, food coloring, vanilla extract, and vinegar until well combined.\n" +
                        "4. Gradually add dry ingredients to wet ingredients, mixing until smooth.\n" +
                        "5. Divide batter evenly between prepared pans and smooth the tops.\n" +
                        "6. Bake for 25 to 30 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "7. Let cakes cool in pans for 10 minutes before transferring to wire racks to cool completely.",
                R.drawable.red_velvet_cake
        ));

        cakesDetailsMap.put("Carrot Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 2 cups all-purpose flour\n" +
                        "- 2 teaspoons baking powder\n" +
                        "- 2 teaspoons baking soda\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 2 teaspoons ground cinnamon\n" +
                        "- 4 large eggs\n" +
                        "- 1 and 1/2 cups granulated sugar\n" +
                        "- 1 cup vegetable oil\n" +
                        "- 1/2 cup unsweetened applesauce\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 3 cups grated carrots\n" +
                        "- 1 cup chopped nuts (optional)\n" +
                        "- 1/2 cup raisins (optional)\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour a 9x13-inch baking pan.\n" +
                        "2. In a large mixing bowl, sift together flour, baking powder, baking soda, salt, and cinnamon.\n" +
                        "3. In another bowl, beat together eggs, sugar, oil, applesauce, and vanilla extract until well combined.\n" +
                        "4. Gradually add dry ingredients to wet ingredients, mixing until smooth.\n" +
                        "5. Stir in grated carrots, nuts, and raisins (if using) until evenly distributed.\n" +
                        "6. Pour batter into prepared pan and spread evenly.\n" +
                        "7. Bake for 35 to 40 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "8. Allow cake to cool completely before frosting.",
                R.drawable.carrot_cake
        ));

        cakesDetailsMap.put("Lemon Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 and 1/2 cups all-purpose flour\n" +
                        "- 2 teaspoons baking powder\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 1/2 cup unsalted butter, softened\n" +
                        "- 1 cup granulated sugar\n" +
                        "- 2 large eggs\n" +
                        "- 2 teaspoons lemon zest\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1/2 cup whole milk\n" +
                        "- 1/4 cup fresh lemon juice\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour a 9x5-inch loaf pan.\n" +
                        "2. In a medium bowl, whisk together flour, baking powder, and salt.\n" +
                        "3. In a large mixing bowl, beat butter and sugar until light and fluffy. Add eggs one at a time, beating well after each addition.\n" +
                        "4. Stir in lemon zest and vanilla extract.\n" +
                        "5. Gradually add flour mixture to creamed mixture alternately with milk, beginning and ending with flour mixture.\n" +
                        "6. Stir in lemon juice until combined.\n" +
                        "7. Pour batter into prepared loaf pan and smooth the top.\n" +
                        "8. Bake for 45 to 50 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "9. Allow cake to cool in pan for 10 minutes, then remove from pan and transfer to a wire rack to cool completely.",
                R.drawable.lemon_cake
        ));

// Strawberry Cake
        cakesDetailsMap.put("Strawberry Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 and 1/2 cups all-purpose flour\n" +
                        "- 1 and 1/2 teaspoons baking powder\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 1/2 cup unsalted butter, softened\n" +
                        "- 1 cup granulated sugar\n" +
                        "- 2 large eggs\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1/2 cup whole milk\n" +
                        "- 1/4 cup strawberry puree\n" +
                        "- Pink food coloring (optional)\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour a 9-inch round cake pan.\n" +
                        "2. In a medium bowl, whisk together flour, baking powder, and salt.\n" +
                        "3. In a large mixing bowl, cream together butter and sugar until light and fluffy. Add eggs one at a time, beating well after each addition.\n" +
                        "4. Stir in vanilla extract.\n" +
                        "5. Gradually add flour mixture to creamed mixture alternately with milk, beginning and ending with flour mixture.\n" +
                        "6. Stir in strawberry puree and pink food coloring (if using) until well combined.\n" +
                        "7. Pour batter into prepared cake pan and smooth the top.\n" +
                        "8. Bake for 25 to 30 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "9. Allow cake to cool in pan for 10 minutes, then remove from pan and transfer to a wire rack to cool completely.",
                R.drawable.strawberry_cake
        ));

// Coconut Cake
        cakesDetailsMap.put("Coconut Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 and 1/2 cups all-purpose flour\n" +
                        "- 1 and 1/2 teaspoons baking powder\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 1/2 cup unsalted butter, softened\n" +
                        "- 1 cup granulated sugar\n" +
                        "- 2 large eggs\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1/2 cup coconut milk\n" +
                        "- 1/2 cup shredded coconut\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour a 9-inch round cake pan.\n" +
                        "2. In a medium bowl, whisk together flour, baking powder, and salt.\n" +
                        "3. In a large mixing bowl, cream together butter and sugar until light and fluffy. Add eggs one at a time, beating well after each addition.\n" +
                        "4. Stir in vanilla extract.\n" +
                        "5. Gradually add flour mixture to creamed mixture alternately with coconut milk, beginning and ending with flour mixture.\n" +
                        "6. Stir in shredded coconut until well combined.\n" +
                        "7. Pour batter into prepared cake pan and smooth the top.\n" +
                        "8. Bake for 25 to 30 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "9. Allow cake to cool in pan for 10 minutes, then remove from pan and transfer to a wire rack to cool completely.",
                R.drawable.coconut_cake
        ));

// Pineapple Upside-Down Cake
        cakesDetailsMap.put("Pineapple Upside-Down Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 and 1/2 cups all-purpose flour\n" +
                        "- 1 and 1/2 teaspoons baking powder\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 1/2 cup unsalted butter, melted\n" +
                        "- 1 cup brown sugar\n" +
                        "- 1 can (20 oz) pineapple slices in juice, drained\n" +
                        "- Maraschino cherries\n" +
                        "- 2 large eggs\n" +
                        "- 1 cup granulated sugar\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1/2 cup whole milk\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour a 9-inch round cake pan.\n" +
                        "2. In a small bowl, whisk together flour, baking powder, and salt.\n" +
                        "3. In the prepared cake pan, arrange pineapple slices in a single layer. Place a maraschino cherry in the center of each pineapple slice and in any gaps between slices.\n" +
                        "4. Sprinkle brown sugar evenly over pineapple slices.\n" +
                        "5. In a large mixing bowl, beat melted butter, granulated sugar, and vanilla extract until well combined.\n" +
                        "6. Add eggs one at a time, beating well after each addition.\n" +
                        "7. Gradually add flour mixture to the wet ingredients alternately with milk, beginning and ending with flour mixture. Mix until smooth.\n" +
                        "8. Pour batter over pineapple slices in the prepared pan and spread evenly.\n" +
                        "9. Bake for 30 to 35 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "10. Allow cake to cool in pan for 10 minutes.\n" +
                        "11. Carefully invert cake onto a serving plate and remove the pan. Serve warm or at room temperature.",
                R.drawable.pineapple_upside_down_cake
        ));

// Peanut Butter Cake
        cakesDetailsMap.put("Peanut Butter Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 and 1/2 cups all-purpose flour\n" +
                        "- 1 and 1/2 teaspoons baking powder\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 1/2 cup unsalted butter, softened\n" +
                        "- 1 and 1/4 cups granulated sugar\n" +
                        "- 3 large eggs\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1/2 cup creamy peanut butter\n" +
                        "- 1/2 cup whole milk\n" +
                        "- 1/2 cup sour cream\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour a 9x13-inch baking pan.\n" +
                        "2. In a medium bowl, whisk together flour, baking powder, and salt.\n" +
                        "3. In a large mixing bowl, beat butter and sugar until light and fluffy. Add eggs one at a time, beating well after each addition.\n" +
                        "4. Stir in vanilla extract.\n" +
                        "5. Gradually add flour mixture to creamed mixture alternately with milk, beginning and ending with flour mixture.\n" +
                        "6. Stir in peanut butter until well combined, then fold in sour cream until smooth.\n" +
                        "7. Pour batter into prepared pan and spread evenly.\n" +
                        "8. Bake for 30 to 35 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "9. Allow cake to cool in pan for 10 minutes, then remove from pan and transfer to a wire rack to cool completely.",
                R.drawable.peanut_butter_cake
        ));

// Caramel Cake
        cakesDetailsMap.put("Caramel Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 2 cups all-purpose flour\n" +
                        "- 1 and 1/2 teaspoons baking powder\n" +
                        "- 1/2 teaspoon baking soda\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 1 cup unsalted butter, softened\n" +
                        "- 1 and 1/2 cups granulated sugar\n" +
                        "- 3 large eggs\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 3/4 cup buttermilk\n" +
                        "- 1/4 cup caramel sauce\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour two 9-inch round cake pans.\n" +
                        "2. In a medium bowl, whisk together flour, baking powder, baking soda, and salt.\n" +
                        "3. In a large mixing bowl, beat butter and sugar until light and fluffy. Add eggs one at a time, beating well after each addition.\n" +
                        "4. Stir in vanilla extract.\n" +
                        "5. Gradually add flour mixture to creamed mixture alternately with buttermilk, beginning and ending with flour mixture.\n" +
                        "6. Stir in caramel sauce until well combined.\n" +
                        "7. Pour batter evenly into prepared pans and smooth the tops.\n" +
                        "8. Bake for 25 to 30 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "9. Allow cakes to cool in pans for 10 minutes, then remove from pans and transfer to wire racks to cool completely.",
                R.drawable.caramel_cake
        ));

// Cheesecake
        cakesDetailsMap.put("Cheesecake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 and 1/2 cups graham cracker crumbs\n" +
                        "- 1/4 cup granulated sugar\n" +
                        "- 1/2 cup unsalted butter, melted\n" +
                        "- 4 packages " +
                        "- 8 ounces each cream cheese, softened\n" +
                        "- 1 cup granulated sugar\n" +
                        "- 4 large eggs\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1 cup sour cream\n",
                "Method:\n" +
                        "1. Preheat oven to 325°F (160°C). Grease a 9-inch springform pan.\n" +
                        "2. In a medium bowl, combine graham cracker crumbs, sugar, and melted butter. Press mixture into the bottom of the prepared pan.\n" +
                        "3. In a large mixing bowl, beat cream cheese and sugar until smooth. Add eggs one at a time, beating well after each addition.\n" +
                        "4. Stir in vanilla extract. Fold in sour cream until well combined.\n" +
                        "5. Pour batter over crust in the pan and smooth the top.\n" +
                        "6. Bake for 45 to 50 minutes or until the edges are set and the center is slightly jiggly.\n" +
                        "7. Turn off the oven and let the cheesecake cool in the oven with the door closed for 1 hour.\n" +
                        "8. Remove cheesecake from the oven and run a knife around the edges to loosen. Allow cheesecake to cool completely in the pan on a wire rack.\n" +
                        "9. Chill cheesecake in the refrigerator for at least 4 hours or overnight before serving.",
                R.drawable.cheesecake
        ));

// Ice Cream Cake
        cakesDetailsMap.put("Ice Cream Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 box chocolate cake mix (plus ingredients listed on the box)\n" +
                        "- 1/2 gallon vanilla ice cream\n" +
                        "- 1/2 gallon chocolate ice cream\n" +
                        "- 2 cups crushed chocolate cookies\n" +
                        "- Chocolate syrup\n" +
                        "- Whipped cream (optional)\n" +
                        "- Maraschino cherries (optional)\n",
                "Method:\n" +
                        "1. Preheat oven to the temperature specified on the cake mix box. Grease and flour two 9-inch round cake pans.\n" +
                        "2. Prepare the chocolate cake according to the instructions on the box. Divide the batter evenly between the prepared pans and bake as directed.\n" +
                        "3. Allow the cakes to cool completely. Once cooled, place one cake layer on a serving plate.\n" +
                        "4. Soften the vanilla ice cream and spread it evenly over the first cake layer.\n" +
                        "5. Place the second cake layer on top of the ice cream and press down gently.\n" +
                        "6. Soften the chocolate ice cream and spread it evenly over the second cake layer.\n" +
                        "7. Sprinkle crushed chocolate cookies over the top of the ice cream layer.\n" +
                        "8. Drizzle chocolate syrup over the cookies.\n" +
                        "9. Freeze the cake for at least 4 hours or until firm.\n" +
                        "10. Before serving, decorate with whipped cream and maraschino cherries if desired. Slice and serve immediately.",
                R.drawable.ice_cream_cake
        ));

// Angel Food Cake
        cakesDetailsMap.put("Angel Food Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 cup cake flour\n" +
                        "- 1 and 1/2 cups granulated sugar, divided\n" +
                        "- 12 large egg whites, room temperature\n" +
                        "- 1 teaspoon cream of tartar\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 1 teaspoon vanilla extract\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Have an ungreased 10-inch tube pan ready.\n" +
                        "2. Sift cake flour and 3/4 cup sugar together three times; set aside.\n" +
                        "3. In a large mixing bowl, beat egg whites, cream of tartar, and salt until soft peaks form.\n" +
                        "4. Gradually add remaining sugar, about 2 tablespoons at a time, beating on high until stiff peaks form.\n" +
                        "5. Gradually fold in flour mixture, about 1/4 cup at a time, until fully incorporated.\n" +
                        "6. Fold in vanilla extract.\n" +
                        "7. Gently spoon batter into an ungreased tube pan. Cut through batter with a knife to remove air pockets.\n" +
                        "8. Bake for 35 to 40 minutes or until the top springs back when lightly touched.\n" +
                        "9. Immediately invert pan; cool completely before removing cake from pan.\n" +
                        "10. Run a knife around sides and center tube of pan to remove cake. Slice and serve as desired.",
                R.drawable.angel_food_cake
        ));

// Pound Cake
        cakesDetailsMap.put("Pound Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 and 1/2 cups unsalted butter, softened\n" +
                        "- 2 cups granulated sugar\n" +
                        "- 6 large eggs\n" +
                        "- 3cups all-purpose flour\n" +
                        "- 1/2 teaspoon baking powder\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 1 cup sour cream\n" +
                        "- 1 tablespoon vanilla extract\n",
                "Method:\n" +
                        "1. Preheat oven to 325°F (160°C). Grease and flour a 10-inch tube or bundt pan.\n" +
                        "2. In a large mixing bowl, cream together butter and sugar until light and fluffy.\n" +
                        "3. Add eggs, one at a time, beating well after each addition.\n" +
                        "4. In a separate bowl, combine flour, baking powder, and salt.\n" +
                        "5. Gradually add flour mixture to creamed mixture alternately with sour cream, beginning and ending with flour mixture.\n" +
                        "6. Stir in vanilla extract until well combined.\n" +
                        "7. Pour batter into prepared pan and spread evenly.\n" +
                        "8. Bake for 70 to 80 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "9. Allow cake to cool in pan for 15 minutes before removing to a wire rack to cool completely.",
                R.drawable.pound_cake
        ));

// Genoise Cake
        cakesDetailsMap.put("Genoise Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 4 large eggs\n" +
                        "- 2/3 cup granulated sugar\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1 cup cake flour\n" +
                        "- 4 tablespoons unsalted butter, melted\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour a 9-inch round cake pan.\n" +
                        "2. In a heatproof bowl, whisk together eggs, sugar, and vanilla extract.\n" +
                        "3. Place the bowl over a pot of simmering water, ensuring the bottom of the bowl does not touch the water. Whisk constantly until the mixture reaches 110°F (45°C).\n" +
                        "4. Remove from heat and transfer the mixture to the bowl of a stand mixer.\n" +
                        "5. Beat the mixture on high speed until it becomes thick, pale, and tripled in volume.\n" +
                        "6. Sift flour over the egg mixture in three additions, gently folding after each addition.\n" +
                        "7. Take about 1 cup of the batter and fold it into the melted butter until well combined.\n" +
                        "8. Gently fold the butter mixture back into the remaining batter until fully incorporated.\n" +
                        "9. Pour batter into prepared pan and smooth the top.\n" +
                        "10. Bake for 20 to 25 minutes or until the cake is golden brown and springs back when lightly touched.\n" +
                        "11. Allow cake to cool in pan for 10 minutes before transferring to a wire rack to cool completely.",
                R.drawable.genoise_cake
        ));

// Opera Cake
        cakesDetailsMap.put("Opera Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1/2 cup almond flour\n" +
                        "- 1/2 cup powdered sugar\n" +
                        "- 2 large eggs\n" +
                        "- 2 large egg whites\n" +
                        "- 2 tablespoons granulated sugar\n" +
                        "- 2 tablespoons unsalted butter, melted\n" +
                        "- 2 tablespoons cake flour\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1/2 cup heavy cream\n" +
                        "- 2 tablespoons granulated sugar\n" +
                        "- 4 ounces semisweet chocolate, chopped\n" +
                        "- 1/4 cup unsalted butter, softened\n" +
                        "- 1/4 cup brewed espresso or strong coffee, cooled\n" +
                        "- 1 tablespoon granulated sugar\n" +
                        "- 1 tablespoon cocoa powder\n",
                "Method:\n" +
                        "1. Preheat oven to 425°F (220°C). Line a 9x13-inch baking sheet with parchment paper.\n" +
                        "2. In a large mixing bowl, sift together almond flour and powdered sugar.\n" +
                        "3. In another bowl, whisk together eggs, egg whites, and granulated sugar until pale and tripled in volume.\n" +
                        "4. Gently fold egg mixture into almond flour mixture.\n" +
                        "5. In a small bowl, combine melted butter, cake flour, and vanilla extract. Fold into the batter until smooth.\n" +
                        "6. Pour batter onto prepared baking sheet and spread evenly. Bake for 5 to 7 minutes or until golden brown and springy to the touch.\n" +
                        "7. Meanwhile, in a saucepan, heat heavy cream until steaming. Remove from heat and stir in granulated sugar and chopped chocolate until smooth. Set aside to cool slightly.\n" +
                        "8. In a mixing bowl, beat softened butter until light and fluffy. Gradually beat in cooled espresso or coffee until well combined.\n" +
                        "9. In another bowl, combine granulated sugar and cocoa powder.\n" +
                        "10. To assemble the cake, cut the baked cake sheet into three equal pieces. Place one layer on a serving plate and spread half of the coffee buttercream evenly over the top.\n" +
                        "11. Place another cake layer on top and spread remaining coffee buttercream over it.\n" +
                        "12. Top with the final cake layer and pour the chocolate ganache over the top, spreading it evenly to cover the entire surface.\n" +
                        "13. Refrigerate the cake for at least 4 hours or until set.\n" +
                        "14. Before serving, dust the top of the cake with the cocoa powder mixture.\n" +
                        "15. Slice and serve chilled.",
                R.drawable.opera_cake
        ));

// Black Forest Cake
        cakesDetailsMap.put("Black Forest Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 and 3/4 cups all-purpose flour\n" +
                        "- 3/4 cup unsweetened cocoa powder\n" +
                        "- 1 and 1/2 teaspoons baking powder\n" +
                        "- 1 and 1/2 teaspoons baking soda\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 2 cups granulated sugar\n" +
                        "- 2 large eggs\n" +
                        "- 1 cup whole milk\n" +
                        "- 1/2 cup vegetable oil\n" +
                        "- 2 teaspoons vanilla extract\n" +
                        "- 1 cup boiling water\n" +
                        "- 1 can (21 ounces) cherry pie filling\n" +
                        "- 2 cups heavy whipping cream\n" +
                        "- 1/4 cup confectioners' sugar\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- Chocolate curls or shavings for garnish (optional)\n" +
                        "- Maraschino cherries for garnish (optional)\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour two 9-inch round cake pans.\n" +
                        "2. In a large mixing bowl, sift together flour, cocoa powder, baking powder, baking soda, and salt.\n" +
                        "3. Add sugar and eggs to the bowl of a stand mixer and beat on medium speed until light and fluffy.\n" +
                        "4. Add milk, vegetable oil, and vanilla extract to the sugar mixture and beat until well combined.\n" +
                        "5. Gradually add dry ingredients to wet ingredients, mixing on low speed until just combined.\n" +
                        "6. Stir in boiling water until the batter is smooth. The batter will be thin.\n" +
                        "7. Pour batter evenly into the prepared cake pans.\n" +
                        "8. Bake for 30 to 35 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "9. Remove cakes from oven and let them cool in the pans for 10 minutes before transferring to wire racks to cool completely.\n" +
                        "10. Once the cakes are completely cooled, slice each cake in half horizontally to create four layers.\n" +
                        "11. Place one cake layer on a serving plate and spread a layer of cherry pie filling over the top.\n" +
                        "12. Repeat with the remaining cake layers and cherry pie filling, stacking them on top of each other.\n" +
                        "13. In a mixing bowl, beat heavy whipping cream, confectioners' sugar, and vanilla extract until stiff peaks form.\n" +
                        "14. Frost the top and sides of the cake with the whipped cream.\n" +
                        "15. Garnish with chocolate curls or shavings and maraschino cherries if desired.\n" +
                        "16. Refrigerate the cake until ready to serve.",
                R.drawable.black_forest_cake
        ));

// Tres Leches Cake
        cakesDetailsMap.put("Tres Leches Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 cup all-purpose flour\n" +
                        "- 1 and 1/2 teaspoons baking powder\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 5 large eggs, separated\n" +
                        "- 1 cup granulated sugar, divided\n" +
                        "- 1/3 cup whole milk\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1 can (12 ounces) evaporated milk\n" +
                        "- 1 can (14 ounces) sweetened condensed milk\n" +
                        "- 1/2 cup heavy cream\n" +
                        "- Whipped cream and maraschino cherries for garnish (optional)\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour a 9x13-inch baking pan.\n" +
                        "2. In a medium bowl, sift together flour, baking powder, and salt.\n" +
                        "3. In a large mixing bowl, beat egg yolks and 3/4 cup sugar until light and fluffy. Stir in milk and vanilla extract.\n" +
                        "4. Gradually add flour mixture to egg yolk mixture, stirring until smooth.\n" +
                        "5. In another clean mixing bowl, beat egg whites until soft peaks form. Gradually add remaining 1/4 cup sugar and beat until stiff peaks form.\n" +
                        "6. Gently fold beaten egg whites into the batter until just combined.\n" +
                        "7. Pour batter into prepared pan and spread evenly. Bake for 25 to 30 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "8. Remove cake from oven and let it cool in the pan for 10 minutes.\n" +
                        "9. In a mixing bowl, whisk together evaporated milk, sweetened condensed milk, and heavy cream until well combined.\n" +
                        "10. Pierce the surface of the warm cake all over with a fork.\n" +
                        "11. Slowly pour the milk mixture over the cake, allowing it to soak in.\n" +
                        "12. Refrigerate the cake for at least 4 hours or overnight.\n" +
                        "13. Before serving, garnish with whipped cream and maraschino cherries if desired.",
                R.drawable.tres_leches_cake
        ));

// Fruit Cake
        cakesDetailsMap.put("Fruit Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- 1 and 1/2 cups all-purpose flour\n" +
                        "- 1/2 teaspoon baking powder\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 1/2 cup unsalted butter, softened\n" +
                        "- 1 cup granulated sugar\n" +
                        "- 3 large eggs\n" +
                        "- 1/4 cup orange juice\n" +
                        "- 1/4 cup brandy or rum\n" +
                        "- 1/2 cup chopped nuts (such as almonds, walnuts, or pecans)\n" +
                        "- 1/2 cup chopped mixed dried fruit (such as raisins, currants, apricots, and cherries)\n" +
                        "- 1/4 cup chopped candied citrus peel\n" +
                        "- 1/4 cup chopped dates\n" +
                        "- 1/4 cup chopped crystallized ginger\n" +
                        "- 1/2 teaspoon ground cinnamon\n" +
                        "- 1/4 teaspoon ground nutmeg\n" +
                        "- 1/4 teaspoon ground allspice\n" +
                        "- 1/4 teaspoon ground cloves\n" +
                        "- 1/4 teaspoon ground ginger\n",
                "Method:\n" +
                        "1. Preheat oven to 325°F (160°C). Grease and flour a 9x5-inch loaf pan.\n" +
                        "2. In a medium bowl, sift together flour, baking powder, and salt.\n" +
                        "3. In a large mixing bowl, cream together butter and sugar until light and fluffy.\n" +
                        "4. Add eggs, one at a time, beating well after each addition.\n" +
                        "5. Stir in orange juice and brandy or rum.\n" +
                        "6. Gradually add flour mixture to the creamed mixture, stirring until just combined.\n" +
                        "7. Fold in chopped nuts, mixed dried fruit, candied citrus peel, dates, crystallized ginger, and ground spices until evenly distributed.\n" +
                        "8. Pour batter into prepared loaf pan and spread evenly.\n" +
                        "9. Bake for 60 to 70 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "10. Allow cake to cool in pan for 10 minutes before transferring to a wire rack to cool completely.\n" +
                        "11. Once cooled, wrap the cake tightly in plastic wrap and store in an airtight container for at least 24 hours before serving to allow the flavors to develop.",
                R.drawable.fruit_cake
        ));

// Coffee Cake
        cakesDetailsMap.put("Coffee Cake", new CakesDetails(
                "Ingredients:\n" +
                        "- For the cake:\n" +
                        "  - 2 cups all-purpose flour\n" +
                        "  - 1 cup granulated sugar\n" +
                        "  - 1/2 cup unsalted butter, softened\n" +
                        "  - 2 large eggs\n" +
                        "  - 1 cup sour cream\n" +
                        "  - 1 teaspoon vanilla extract\n" +
                        "  - 1 teaspoon baking powder\n" +
                        "  - 1/2 teaspoon baking soda\n" +
                        "  - 1/4 teaspoon salt\n" +
                        "- For the streusel topping:\n" +
                        "  - 1/2 cup all-purpose flour\n" +
                        "  - 1/2 cup brown sugar\n" +
                        "  - 1/4 cup granulated sugar\n" +
                        "  - 1 teaspoon ground cinnamon\n" +
                        "  - 1/4 cup unsalted butter, melted\n" +
                        "- For the glaze:\n" +
                        "  - 1/2 cup powdered sugar\n" +
                        "  - 1-2 tablespoons milk or cream\n" +
                        "  - 1/2 teaspoon vanilla extract\n",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C). Grease and flour a 9x13-inch baking pan.\n" +
                        "2. In a medium bowl, prepare the streusel topping by combining flour, brown sugar, granulated sugar, and cinnamon. Stir in melted butter until crumbly. Set aside.\n" +
                        "3. In a large mixing bowl, cream together butter and sugar until light and fluffy. Add eggs, one at a time, beating well after each addition. Stir in sour cream and vanilla extract.\n" +
                        "4. In a separate bowl, sift together flour, baking powder, baking soda, and salt. Gradually add the dry ingredients to the wet ingredients, mixing until just combined.\n" +
                        "5. Spread half of the batter into the prepared baking pan. Sprinkle half of the streusel topping evenly over the batter. Repeat with remaining batter and streusel topping.\n" +
                        "6. Bake for 25 to 30 minutes or until a toothpick inserted into the center comes out clean.\n" +
                        "7. While the cake is baking, prepare the glaze by whisking together powdered sugar, milk or cream, and vanilla extract until smooth.\n" +
                        "8. Allow the cake to cool for 10 minutes before drizzling with glaze. Serve warm or at room temperature.",
                R.drawable.coffee_cake
        ));

    }
    private static class CakesDetails {
        private String ingredients;
        private String method;
        private int imageResourceId;

        public CakesDetails(String ingredients, String method, int imageResourceId) {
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