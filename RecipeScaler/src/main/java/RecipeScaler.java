// Recipe Scaler - scale a recipe's ingredients for different serving sizes

void main() {
    // let user input the Recipe name and how many people its serve
    final String nameOfRecipe = IO.readln("What is the name of your recipe?");
    String originalServing = IO.readln("How many people the original recipe serve?");

    // converts the string to an int to do math with it
    final int originalServe = Integer.parseInt(originalServing);

    // take the recipe ingredients from user
    IO.println();
    IO.println("Input the " + nameOfRecipe + " recipe ingredients:");

    String eggs = IO.readln("How many eggs?");
    String cupsFlour = IO.readln("How many cups of flour?");
    String cupsMilk = IO.readln("How many cups of Milk?");
    String tapSalt = IO.readln("How much tea spoon of salt?");
    String tbspButter = IO.readln("How much table spoons of butter?");

    // converts the ingredients from string to int/double
    int wholeEggs = Integer.parseInt(eggs);
    double cupsOfFlour = Double.parseDouble(cupsFlour);
    double cupsOfMilk = Double.parseDouble(cupsMilk);
    double tapOfSalt = Double.parseDouble(tapSalt);
    int tbspOfButter = Integer.parseInt(tbspButter);

    IO.println();
    IO.println("Original recipe: " + nameOfRecipe + "( Serve " + originalServe + ")");
    IO.println("=======================");
    IO.println(wholeEggs + " eggs");
    IO.println( cupsOfFlour + " Cups of flour");
    IO.println(cupsOfMilk + " Cups of milk");
    IO.println(tapOfSalt + " tsp of salt");
    IO.println(tbspOfButter + " tbsp of butter");
    IO.println("=======================");
    IO.println();
    String servingInput = IO.readln("How many people would you serve?");

    // converts the servingInput from string to int
    int servingWant = Integer.parseInt(servingInput); // string -> int
    double exactServings = Double.parseDouble(servingInput); // string -> double

    IO.println("Parsed as int:    " + servingWant);
    IO.println("Parsed as double: " + exactServings);

    // --- Calculate The Scale Factor ---
    // Both originalServe and servingWant are int.
    // we cast one to double BEFORE dividing so we get a decimal result.
    double scaleFactor = (double) exactServings / originalServe;

    IO.println();
    IO.println("Scale Factor: " + exactServings + "/" + originalServe
            + "=" + String.format("%.2f", scaleFactor));

    boolean isScalingUp = exactServings > originalServe;
    IO.println("==========================");
    IO.println("Scaling Up: " + isScalingUp);

    // Scale the ingredients
    double scaledEggs = wholeEggs * scaleFactor;
    double scaleFlour = cupsOfFlour * scaleFactor;
    double scaleMilk = cupsOfMilk * scaleFactor;
    double scaleSalt = tapOfSalt * scaleFactor;
    double scaleButter = tbspOfButter * scaleFactor;

    IO.println();
    IO.println("Scaled Recipe: " + nameOfRecipe + "(serves " + servingWant + ")");
    IO.println("  Eggs:    " + String.format("%.1f", scaledEggs));
    IO.println("  Flour:   " + String.format("%.2f", scaleFlour) + " cups");
    IO.println("  Milk:    " + String.format("%.2f", scaleMilk) + " cups");
    IO.println("  Salt:    " + String.format("%.2f", scaleSalt) + " tsp");
    IO.println("  Butter:  " + String.format("%.1f", scaleButter) + " tbsp");
    IO.println("==========================");
}