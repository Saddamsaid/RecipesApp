package com.example.recipesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

public class cookies_item extends AppCompatActivity {

    private Map<String, cookies_item.CookiesDetails> cookiesDetailsMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cookies_item);

        initializeCookiesDetails();

        ImageView imageCookies = findViewById(R.id.cookies_image);
        TextView textCookiesName = findViewById(R.id.cookies_name);
        TextView textIngredients = findViewById(R.id.cookies_ingredients);
        TextView textMethod = findViewById(R.id.cookies_method);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("selected_cookies")) {
            String selectedCookies = intent.getStringExtra("selected_cookies");

            cookies_item.CookiesDetails details = cookiesDetailsMap.get(selectedCookies);
            if (details != null) {
                textCookiesName.setText(selectedCookies);
                textIngredients.setText(details.getIngredients());
                textMethod.setText(details.getMethod());
                imageCookies.setImageResource(details.getImageResourceId());
            }
        }
    }
    private void initializeCookiesDetails() {
        cookiesDetailsMap = new HashMap<>();
        cookiesDetailsMap.put("Chocolate Chip Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup (2 sticks) unsalted butter, at room temperature\n" +
                        "- 3/4 cup granulated sugar\n" +
                        "- 3/4 cup packed brown sugar\n" +
                        "- 2 large eggs\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 3 cups all-purpose flour\n" +
                        "- 1 teaspoon baking soda\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 2 cups semisweet chocolate chips",
                "Method:\n" +
                        "1. Preheat the oven to 350°F (175°C).\n" +
                        "2. In a large bowl, cream together the butter, granulated sugar, and brown sugar until smooth.\n" +
                        "3. Beat in the eggs one at a time, then stir in the vanilla.\n" +
                        "4. Combine the flour, baking soda, and salt; gradually stir into the creamed mixture.\n" +
                        "5. Fold in the chocolate chips.\n" +
                        "6. Drop by rounded spoonfuls onto ungreased cookie sheets.\n" +
                        "7. Bake for 8 to 10 minutes in the preheated oven, or until golden brown.\n" +
                        "8. Allow cookies to cool on baking sheet for 5 minutes before removing to a wire rack to cool completely.",
                R.drawable.chocolate_chip_cookies
        ));

        cookiesDetailsMap.put("Snickerdoodles", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1/2 cup unsalted butter, at room temperature\n" +
                        "- 1 cup granulated sugar\n" +
                        "- 1 large egg\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1 3/4 cups all-purpose flour\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 1/2 teaspoon baking soda\n" +
                        "- 1/4 teaspoon cream of tartar\n" +
                        "- 2 tablespoons granulated sugar\n" +
                        "- 1 teaspoon ground cinnamon",
                "Method:\n" +
                        "1. Preheat oven to 375°F (190°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter and 1 cup of sugar until light and fluffy.\n" +
                        "3. Beat in egg and vanilla extract.\n" +
                        "4. In a separate bowl, whisk together flour, salt, baking soda, and cream of tartar.\n" +
                        "5. Gradually add dry ingredients to the creamed mixture, mixing until well combined.\n" +
                        "6. In a small bowl, mix together 2 tablespoons sugar and cinnamon.\n" +
                        "7. Shape dough into 1-inch balls, then roll in the cinnamon-sugar mixture to coat.\n" +
                        "8. Place coated dough balls 2 inches apart on prepared baking sheets.\n" +
                        "9. Bake for 8 to 10 minutes or until edges are set and tops are cracked.\n" +
                        "10. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.snickerdoodles
        ));
        cookiesDetailsMap.put("Sugar Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsalted butter, at room temperature\n" +
                        "- 1 cup granulated sugar\n" +
                        "- 1 large egg\n" +
                        "- 1 1/2 teaspoons vanilla extract\n" +
                        "- 3 cups all-purpose flour\n" +
                        "- 1/2 teaspoon baking powder\n" +
                        "- 1/2 teaspoon salt",
                "Method:\n" +
                        "1. In a large bowl, cream together butter and sugar until light and fluffy.\n" +
                        "2. Beat in egg and vanilla extract.\n" +
                        "3. In a separate bowl, whisk together flour, baking powder, and salt.\n" +
                        "4. Gradually add dry ingredients to the creamed mixture, mixing until well combined.\n" +
                        "5. Divide dough in half, shape into disks, wrap in plastic wrap, and chill for at least 1 hour.\n" +
                        "6. Preheat oven to 375°F (190°C) and line baking sheets with parchment paper.\n" +
                        "7. On a lightly floured surface, roll out dough to 1/4-inch thickness.\n" +
                        "8. Cut out shapes using cookie cutters and place on prepared baking sheets.\n" +
                        "9. Bake for 8 to 10 minutes or until edges are lightly golden.\n" +
                        "10. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.sugar_cookies
        ));

        cookiesDetailsMap.put("Peanut Butter Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1/2 cup unsalted butter, at room temperature\n" +
                        "- 1/2 cup granulated sugar\n" +
                        "- 1/2 cup packed brown sugar\n" +
                        "- 1/2 cup creamy peanut butter\n" +
                        "- 1 large egg\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1 1/4 cups all-purpose flour\n" +
                        "- 3/4 teaspoon baking soda\n" +
                        "- 1/4 teaspoon salt",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter, granulated sugar, and brown sugar until smooth.\n" +
                        "3. Mix in peanut butter, egg, and vanilla extract until well combined.\n" +
                        "4. In a separate bowl, whisk together flour, baking soda, and salt.\n" +
                        "5. Gradually add dry ingredients to the peanut butter mixture, mixing until dough forms.\n" +
                        "6. Roll dough into 1-inch balls and place on prepared baking sheets.\n" +
                        "7. Use a fork to flatten each ball and create a crisscross pattern.\n" +
                        "8. Bake for 8 to 10 minutes or until cookies are lightly golden.\n" +
                        "9. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.peanut_butter_cookies
        ));
        cookiesDetailsMap.put("Oatmeal Raisin Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsalted butter, at room temperature\n" +
                        "- 1 cup packed brown sugar\n" +
                        "- 1/2 cup granulated sugar\n" +
                        "- 2 large eggs\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1 1/2 cups all-purpose flour\n" +
                        "- 1 teaspoon baking soda\n" +
                        "- 1 teaspoon ground cinnamon\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 3 cups old-fashioned oats\n" +
                        "- 1 cup raisins",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter, brown sugar, and granulated sugar until light and fluffy.\n" +
                        "3. Beat in eggs and vanilla extract until well combined.\n" +
                        "4. In a separate bowl, whisk together flour, baking soda, cinnamon, and salt.\n" +
                        "5. Gradually add dry ingredients to the creamed mixture, mixing until just combined.\n" +
                        "6. Stir in oats and raisins until evenly distributed.\n" +
                        "7. Drop dough by rounded tablespoons onto prepared baking sheets.\n" +
                        "8. Bake for 10 to 12 minutes or until edges are golden brown.\n" +
                        "9. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.oatmeal_raisin_cookies
        ));

        cookiesDetailsMap.put("Gingerbread Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 3 cups all-purpose flour\n" +
                        "- 3/4 teaspoon baking soda\n" +
                        "- 1 tablespoon ground ginger\n" +
                        "- 1 tablespoon ground cinnamon\n" +
                        "- 1/2 teaspoon ground cloves\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 3/4 cup unsalted butter, at room temperature\n" +
                        "- 1/2 cup packed brown sugar\n" +
                        "- 1/2 cup unsulfured molasses\n" +
                        "- 1 large egg",
                "Method:\n" +
                        "1. In a medium bowl, whisk together flour, baking soda, ginger, cinnamon, cloves, and salt.\n" +
                        "2. In a large bowl, cream together butter and brown sugar until light and fluffy.\n" +
                        "3. Beat in molasses and egg until well combined.\n" +
                        "4. Gradually add dry ingredients to the creamed mixture, mixing until dough forms.\n" +
                        "5. Divide dough in half, shape into disks, wrap in plastic wrap, and chill for at least 2 hours.\n" +
                        "6. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "7. On a lightly floured surface, roll out dough to 1/4-inch thickness.\n" +
                        "8. Cut out shapes using cookie cutters and place on prepared baking sheets.\n" +
                        "9. Bake for 8 to 10 minutes or until edges are set.\n" +
                        "10. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.gingerbread_cookies
        ));
        cookiesDetailsMap.put("Shortbread Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsalted butter, at room temperature\n" +
                        "- 1/2 cup powdered sugar\n" +
                        "- 2 cups all-purpose flour\n" +
                        "- 1/4 teaspoon salt",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter and powdered sugar until light and fluffy.\n" +
                        "3. Gradually add flour and salt to the creamed mixture, mixing until dough forms.\n" +
                        "4. Roll out dough on a lightly floured surface to 1/4-inch thickness.\n" +
                        "5. Cut out shapes using cookie cutters or slice into squares.\n" +
                        "6. Place cookies on prepared baking sheets and prick with a fork.\n" +
                        "7. Bake for 10 to 12 minutes or until edges are lightly golden.\n" +
                        "8. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.shortbread_cookies
        ));

        cookiesDetailsMap.put("Linzer Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsalted butter, at room temperature\n" +
                        "- 1/2 cup granulated sugar\n" +
                        "- 1 large egg\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 2 cups all-purpose flour\n" +
                        "- 1/2 cup almond flour\n" +
                        "- 1/2 teaspoon ground cinnamon\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 1/2 cup raspberry jam\n" +
                        "- Powdered sugar, for dusting",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter and sugar until light and fluffy.\n" +
                        "3. Beat in egg and vanilla extract until well combined.\n" +
                        "4. In a separate bowl, whisk together all-purpose flour, almond flour, cinnamon, and salt.\n" +
                        "5. Gradually add dry ingredients to the creamed mixture, mixing until dough forms.\n" +
                        "6. Divide dough in half, shape into disks, wrap in plastic wrap, and chill for at least 1 hour.\n" +
                        "7. Roll out dough on a lightly floured surface to 1/4-inch thickness.\n" +
                        "8. Cut out shapes using cookie cutters, making sure to cut a small window in half of the cookies.\n" +
                        "9. Place cookies on prepared baking sheets and bake for 10 to 12 minutes or until edges are lightly golden.\n" +
                        "10. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.\n" +
                        "11. Spread raspberry jam on the bottom halves of the cookies without windows.\n" +
                        "12. Dust cookies with windows with powdered sugar and place on top of jam-covered cookies.",
                R.drawable.linzer_cookies
        ));
        cookiesDetailsMap.put("Spritz Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsalted butter, at room temperature\n" +
                        "- 3/4 cup granulated sugar\n" +
                        "- 1 large egg\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 2 1/4 cups all-purpose flour\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- Food coloring (optional)",
                "Method:\n" +
                        "1. Preheat oven to 375°F (190°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter and sugar until light and fluffy.\n" +
                        "3. Beat in egg and vanilla extract until well combined.\n" +
                        "4. Gradually add flour and salt to the creamed mixture, mixing until dough forms.\n" +
                        "5. If using food coloring, divide dough into portions and tint each portion with desired colors.\n" +
                        "6. Fill cookie press with dough and press cookies onto prepared baking sheets.\n" +
                        "7. Bake for 8 to 10 minutes or until edges are lightly golden.\n" +
                        "8. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.spritz_cookies
        ));

        cookiesDetailsMap.put("Biscotti", new CookiesDetails(
                "Ingredients:\n" +
                        "- 2 cups all-purpose flour\n" +
                        "- 1 1/2 teaspoons baking powder\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 1/2 cup unsalted butter, at room temperature\n" +
                        "- 3/4 cup granulated sugar\n" +
                        "- 2 large eggs\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1/2 cup almonds, chopped",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C) and line a baking sheet with parchment paper.\n" +
                        "2. In a medium bowl, whisk together flour, baking powder, and salt.\n" +
                        "3. In a large bowl, cream together butter and sugar until light and fluffy.\n" +
                        "4. Beat in eggs and vanilla extract until well combined.\n" +
                        "5. Gradually add dry ingredients to the creamed mixture, mixing until dough forms.\n" +
                        "6. Fold in chopped almonds.\n" +
                        "7. Divide dough in half and shape each half into a log on the prepared baking sheet.\n" +
                        "8. Bake for 25 to 30 minutes or until firm to the touch.\n" +
                        "9. Remove from oven and let cool for 10 minutes.\n" +
                        "10. Slice logs diagonally into 1/2-inch thick slices.\n" +
                        "11. Place slices cut side down on baking sheet and bake for an additional 15 minutes, flipping halfway through.\n" +
                        "12. Allow biscotti to cool completely on wire racks before serving.",
                R.drawable.biscotti
        ));
        cookiesDetailsMap.put("Macarons", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup almond flour\n" +
                        "- 2 cups powdered sugar\n" +
                        "- 3 large egg whites\n" +
                        "- 1/4 cup granulated sugar\n" +
                        "- 1/2 teaspoon vanilla extract\n" +
                        "- Food coloring (optional)\n" +
                        "- Your choice of filling (e.g., ganache, buttercream)",
                "Method:\n" +
                        "1. Preheat oven to 300°F (150°C) and line baking sheets with parchment paper.\n" +
                        "2. In a food processor, pulse almond flour and powdered sugar until well combined.\n" +
                        "3. In a large bowl, beat egg whites until foamy.\n" +
                        "4. Gradually add granulated sugar, continuing to beat until stiff peaks form.\n" +
                        "5. Gently fold in vanilla extract and food coloring, if using.\n" +
                        "6. Gradually fold in almond flour mixture until smooth and shiny.\n" +
                        "7. Transfer batter to a piping bag fitted with a round tip.\n" +
                        "8. Pipe small circles onto prepared baking sheets, spacing them about 1 inch apart.\n" +
                        "9. Let macarons sit at room temperature for 20-30 minutes to develop a skin.\n" +
                        "10. Bake for 15-18 minutes or until macarons are set and have formed feet.\n" +
                        "11. Let macarons cool completely on baking sheets before removing.\n" +
                        "12. Sandwich two macarons together with your choice of filling.",
                R.drawable.makarons
        ));

        cookiesDetailsMap.put("Brownies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsalted butter\n" +
                        "- 2 cups granulated sugar\n" +
                        "- 4 large eggs\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 3/4 cup cocoa powder\n" +
                        "- 1 cup all-purpose flour\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 1/2 teaspoon baking powder\n" +
                        "- 1/2 cup chopped nuts (optional)",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C) and grease a 9x13-inch baking pan.\n" +
                        "2. In a large saucepan, melt butter over low heat.\n" +
                        "3. Remove from heat and stir in sugar, eggs, and vanilla extract.\n" +
                        "4. Beat in cocoa powder, flour, salt, and baking powder until well combined.\n" +
                        "5. If using nuts, stir them into the batter.\n" +
                        "6. Spread batter evenly into prepared baking pan.\n" +
                        "7. Bake for 25 to 30 minutes or until a toothpick inserted into the center comes out with a few moist crumbs.\n" +
                        "8. Allow brownies to cool completely in pan before cutting into squares.",
                R.drawable.brownies
        ));

        cookiesDetailsMap.put("Crinkle Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1/2 cup unsalted butter, melted\n" +
                        "- 1 cup granulated sugar\n" +
                        "- 2 large eggs\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1 3/4 cups all-purpose flour\n" +
                        "- 1/2 cup unsweetened cocoa powder\n" +
                        "- 1 teaspoon baking powder\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 1/2 cup powdered sugar",
                "Method:\n" +
                        "1. In a large bowl, whisk together melted butter and granulated sugar.\n" +
                        "2. Beat in eggs and vanilla extract until well combined.\n" +
                        "3. In a separate bowl, whisk together flour, cocoa powder, baking powder, and salt.\n" +
                        "4. Gradually add dry ingredients to the wet ingredients, mixing until dough forms.\n" +
                        "5. Cover dough and refrigerate for at least 2 hours.\n" +
                        "6. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "7. Shape dough into 1-inch balls and roll in powdered sugar to coat.\n" +
                        "8. Place coated dough balls 2 inches apart on prepared baking sheets.\n" +
                        "9. Bake for 10 to 12 minutes or until edges are set.\n" +
                        "10. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.crinkle_cookies
        ));

        cookiesDetailsMap.put("Thumbprint Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsalted butter, at room temperature\n" +
                        "- 2/3 cup granulated sugar\n" +
                        "- 2 large egg yolks\n" +
                        "- 2 teaspoons vanilla extract\n" +
                        "- 2 cups all-purpose flour\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- Jam or preserves of your choice",
                "Method:\n" +
                        "1. Preheat oven to 375°F (190°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter and sugar until light and fluffy.\n" +
                        "3. Beat in egg yolks and vanilla extract until well combined.\n" +
                        "4. Gradually add flour and salt to the creamed mixture, mixing until dough forms.\n" +
                        "5. Shape dough into 1-inch balls and place on prepared baking sheets.\n" +
                        "6. Make an indentation in the center of each cookie with your thumb or the back of a spoon.\n" +
                        "7. Fill each indentation with a small amount of jam or preserves.\n" +
                        "8. Bake for 10 to 12 minutes or until edges are lightly golden.\n" +
                        "9. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.thumbprint_cookies
        ));
        cookiesDetailsMap.put("Snowball Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsalted butter, softened\n" +
                        "- 1/2 cup powdered sugar, plus more for coating\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 2 1/4 cups all-purpose flour\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 3/4 cup finely chopped pecans or walnuts",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter, powdered sugar, and vanilla extract until light and fluffy.\n" +
                        "3. Gradually add flour and salt to the creamed mixture, mixing until dough forms.\n" +
                        "4. Stir in chopped nuts until evenly distributed.\n" +
                        "5. Shape dough into 1-inch balls and place on prepared baking sheets.\n" +
                        "6. Bake for 12 to 14 minutes or until bottoms are lightly golden.\n" +
                        "7. Allow cookies to cool on baking sheets for 5 minutes.\n" +
                        "8. Roll warm cookies in powdered sugar until coated.\n" +
                        "9. Place coated cookies on wire racks to cool completely, then roll in powdered sugar again before serving.",
                R.drawable.snowball_cookies
        ));

        cookiesDetailsMap.put("Pecan Sandies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsalted butter, softened\n" +
                        "- 1/2 cup granulated sugar\n" +
                        "- 2 teaspoons vanilla extract\n" +
                        "- 2 cups all-purpose flour\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 1 cup finely chopped pecans",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter, sugar, and vanilla extract until light and fluffy.\n" +
                        "3. Gradually add flour and salt to the creamed mixture, mixing until dough forms.\n" +
                        "4. Stir in chopped pecans until evenly distributed.\n" +
                        "5. Shape dough into 1-inch balls and place on prepared baking sheets.\n" +
                        "6. Flatten each ball slightly with the bottom of a glass.\n" +
                        "7. Bake for 12 to 14 minutes or until bottoms are lightly golden.\n" +
                        "8. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.pecan_sandies
        ));

        cookiesDetailsMap.put("Chocolate Crinkle Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsweetened cocoa powder\n" +
                        "- 2 cups granulated sugar\n" +
                        "- 1/2 cup vegetable oil\n" +
                        "- 4 large eggs\n" +
                        "- 2 teaspoons vanilla extract\n" +
                        "- 2 cups all-purpose flour\n" +
                        "- 2 teaspoons baking powder\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 1 cup powdered sugar",
                "Method:\n" +
                        "1. In a large bowl, mix together cocoa powder, granulated sugar, and vegetable oil.\n" +
                        "2. Beat in eggs one at a time, then stir in vanilla extract.\n" +
                        "3. In a separate bowl, whisk together flour, baking powder, and salt.\n" +
                        "4. Gradually add dry ingredients to the cocoa mixture, mixing until well combined.\n" +
                        "5. Cover dough and refrigerate for at least 4 hours or overnight.\n" +
                        "6. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "7. Shape dough into 1-inch balls and roll in powdered sugar to coat.\n" +
                        "8. Place coated dough balls 2 inches apart on prepared baking sheets.\n" +
                        "9. Bake for 10 to 12 minutes or until edges are set and tops are crackled.\n" +
                        "10. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.chocolate_crinkle_cookies
        ));
        cookiesDetailsMap.put("White Chocolate Macadamia Nut Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1/2 cup unsalted butter, softened\n" +
                        "- 1/2 cup granulated sugar\n" +
                        "- 1/2 cup packed light brown sugar\n" +
                        "- 1 large egg\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 1 1/2 cups all-purpose flour\n" +
                        "- 1/2 teaspoon baking soda\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 3/4 cup white chocolate chips\n" +
                        "- 3/4 cup chopped macadamia nuts",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter, granulated sugar, and brown sugar until light and fluffy.\n" +
                        "3. Beat in egg and vanilla extract until well combined.\n" +
                        "4. In a separate bowl, whisk together flour, baking soda, and salt.\n" +
                        "5. Gradually add dry ingredients to the creamed mixture, mixing until just combined.\n" +
                        "6. Stir in white chocolate chips and chopped macadamia nuts until evenly distributed.\n" +
                        "7. Drop dough by rounded tablespoons onto prepared baking sheets.\n" +
                        "8. Bake for 10 to 12 minutes or until edges are golden brown.\n" +
                        "9. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.white_chocolate_macadamia_nut_cookies
        ));

        cookiesDetailsMap.put("M&M Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsalted butter, softened\n" +
                        "- 1 cup packed light brown sugar\n" +
                        "- 1/2 cup granulated sugar\n" +
                        "- 2 large eggs\n" +
                        "- 2 teaspoons vanilla extract\n" +
                        "- 2 1/4 cups all-purpose flour\n" +
                        "- 1 teaspoon baking soda\n" +
                        "- 1/2 teaspoon salt\n" +
                        "- 1 1/2 cups M&M's candies",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter, brown sugar, and granulated sugar until light and fluffy.\n" +
                        "3. Beat in eggs, one at a time, until well combined.\n" +
                        "4. Stir in vanilla extract.\n" +
                        "5. In a separate bowl, whisk together flour, baking soda, and salt.\n" +
                        "6. Gradually add dry ingredients to the creamed mixture, mixing until just combined.\n" +
                        "7. Gently fold in M&M's candies.\n" +
                        "8. Drop dough by rounded tablespoons onto prepared baking sheets.\n" +
                        "9. Bake for 10 to 12 minutes or until edges are golden brown.\n" +
                        "10. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.mm_cookies
        ));

        cookiesDetailsMap.put("Double Chocolate Chip Cookies", new CookiesDetails(
                "Ingredients:\n" +
                        "- 1 cup unsalted butter, softened\n" +
                        "- 1 cup granulated sugar\n" +
                        "- 3/4 cup packed light brown sugar\n" +
                        "- 2 large eggs\n" +
                        "- 1 teaspoon vanilla extract\n" +
                        "- 2 cups all-purpose flour\n" +
                        "- 2/3 cup unsweetened cocoa powder\n" +
                        "- 1 teaspoon baking soda\n" +
                        "- 1/4 teaspoon salt\n" +
                        "- 2 cups semisweet chocolate chips",
                "Method:\n" +
                        "1. Preheat oven to 350°F (175°C) and line baking sheets with parchment paper.\n" +
                        "2. In a large bowl, cream together butter, granulated sugar, and brown sugar until light and fluffy.\n" +
                        "3. Beat in eggs, one at a time, until well combined.\n" +
                        "4. Stir in vanilla extract.\n" +
                        "5. In a separate bowl, whisk together flour, cocoa powder, baking soda, and salt.\n" +
                        "6. Gradually add dry ingredients to the creamed mixture, mixing until just combined.\n" +
                        "7. Stir in chocolate chips until evenly distributed.\n" +
                        "8. Drop dough by rounded tablespoons onto prepared baking sheets.\n" +
                        "9. Bake for 10 to 12 minutes or until edges are set.\n" +
                        "10. Allow cookies to cool on baking sheets for 5 minutes before transferring to wire racks to cool completely.",
                R.drawable.double_chocolate_chip_cookies
        ));
    }
    private static class CookiesDetails {
        private String ingredients;
        private String method;
        private int imageResourceId;

        public CookiesDetails(String ingredients, String method, int imageResourceId) {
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
