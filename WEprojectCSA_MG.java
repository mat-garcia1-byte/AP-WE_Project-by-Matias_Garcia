import java.util.*;
/**
 * Write a description of class WEprojectCSA_MG here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WEprojectCSA_MG
{
    static Scanner scanner = new Scanner(System.in);
    static FoodDataBase_MG db = new FoodDataBase_MG();
    static User_MG user = null;
    static Foodlog_MG log = null;

    public static void main (String[] args)
    {
        System.out.println("   GaryTracker — Personal Nutrition Tracker  ");
        setupUser();
        MainMenu();
    }

    static void setupUser()
    {
        System.out.println("Welcome! Let's set up your profile");
        System.out.println("Your name:");
        String name = scanner.nextLine();
        System.out.print("Age:");
        int age = scanner.nextInt();
        System.out.print("Weight in kilograms:");
        double weight = scanner.nextDouble();
        System.out.print("Height in cm:");
        double height = scanner.nextDouble();
        System.out.print("Gender (male/female)");
        String gender = scanner.nextLine();
        System.out.println("Activity level: (choose 1 - 5");
        System.out.println("  1. Sedentary (little or no exercise)");
        System.out.println("  2. Light (exercise 1-3 days/week)");
        System.out.println("  3. Moderate (exercise 3-5 days/week)");
        System.out.println("  4. Active (exercise 6-7 days/week)");
        System.out.println("  5. Very active (intense daily exercise)");
        int activity = scanner.nextInt();
        String[] actLevels = {"sedentary", "light", "moderate", "active", "veryActive"};
        String activityLevel = actLevels[activity];
        user = new User_MG(name, age, weight, height, gender, activityLevel);
        System.out.print("Date for today's log (e.g. 2025-05-01): ");
        String date = scanner.nextLine();
        log = new Foodlog_MG(date);
        System.out.println(user);
        System.out.println ("Starting tracker for user" + name);
    }

    static void MainMenu()
    {
        boolean running = true;
        while (running == true) 
        {
            System.out.println("  MAIN MENU  ");
            System.out.println("  1. Log a food");
            System.out.println("  2. Search food database");
            System.out.println("  3. Add custom food");
            System.out.println("  4. View today's log");
            System.out.println("  5. Remove a food from log");
            System.out.println("  6. Get nutrition analysis");
            System.out.println("  7. View my profile");
            System.out.println("  8. Exit");
            System.out.print("Choose an option (1 - 8)");
            int choice = scanner.nextInt();
            if (choice == 1)
            {
                logFood();
            }
            else if (choice == 2)
            {
                searchFood();
            }
            else if (choice == 3)
            {
                AddFood();
            }
            else if (choice == 4)
            {
                log.printLog();
            }
            else if (choice == 5)
            {
                removeFood();
            }
            else if (choice == 6)
            {
                showAnalysis();
            }
            else if (choice == 7)
            {
                System.out.println(user);
            }
            else if (choice == 8)
            {
                running = false;
            }
            else
            {
                System.out.println ("The option isnt valid, choose from 1 - 8");
            }
        }

        System.out.println ("Thanks for using GaryTracker " + user.getName() + ",stay healthy");
    }

    static void logFood()
    {
        System.out.println ("  Food Log   ");
        System.out.println ("Search for a food to log, or type list to se all the list of foods");
        String petition = scanner.nextLine();
        ArrayList<Food_MG> results;
        if (petition.equals ("list"))
        {
            db.printAll();
            System.out.println("Enter the indez of the food to log");
            int indx = scanner.nextInt();
            Food selected = db.getByIndex(indx);
            if (selected == null)
            {
                System.out.println ("Index not valid");
            }
        }
        else
        {
            results = db.search(petition);
        }
        System.out.println ("Rresults");
        for (int i = 0; i < results.size(); i++) {
            System.out.println("i" + results.get(i));
        }
        System.out.print("Enter result index to log: ");
        int idx = scanner.nextInt();
        if (idx < 0 || idx >= results.size()) {
            System.out.println("Invalid index.");
        }
        confirmAndLog(results.get(idx));
    }

    static void confirmAndLog(Food_MG food) 
    {
        System.out.println("Selected: " + food.getName());
        System.out.println("Portion size in grams (press Enter for default " + (int) food.getServings() + "g): ");
        double portionInput = scanner.nextDouble();
        Food_MG tolog;
        log = food.scale(portionInput);
        log.addFood(toLog);
        System.out.println("Added: " + toLog.getName() + " with " + toLog.getCalories() + "calories");
        log.getTotalCalories();
        user.calculateDailyCalories();
    }

    static void searchFood() 
    {
        System.out.print("Search in food database: ");
        String petition = scanner.nextLine();
        ArrayList<Food_MG> results = db.search(petition);
        System.out.println("Results:");
        for (Food_MG f : results) {
            System.out.println(f);
        }
    }

    static void addCustomFood() 
    {
        System.out.println("   Add Custom Food   ");
        System.out.print("Food name: ");
        String name = scanner.nextLine();
        System.out.print("Calories (kcal per 100g): ");
        double cal = scanner.nextDouble();
        System.out.print("Protein (g per 100g): ");
        double prot = scanner.nextDouble();
        System.out.print("Carbs (g per 100g): ");
        double carbs = scanner.nextDouble();
        System.out.print("Fats (g per 100g): ");
        double fats = scanner.nextDouble();
        Food custom = new Food(name, cal, prot, carbs, fats, 100);
        db.addCustomFood(custom);
        System.out.println("Custom food " + name + " added to database!");
        System.out.print("Log it now? (y/n): ");
        String answ = scanner.nextLine();
        if (answ.equals ("y")) 
        {
            confirmAndLog(custom);
        }
    }

    static void removeFood() 
    {
        log.printLog();
        if (log.size() == 0) 
        {
            return;
        }
        System.out.print("Enter index of food to remove: ");
        int idx = scanner.nextInt();
        if (log.removeFood(idx))
        {
            System.out.println("Food removed.");
        } 
    }

    static void showAnalysis() 
    {
        if (log.size() == 0) 
        {
            System.out.println("Log some foods first to get your analysis!");
            return;
        }
        NutritionGoals analyzer = new NutritionGoals(user, log);
        System.out.println(analyzer.generateReport());
    }
}