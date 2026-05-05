
/**
 * Write a description of class Food_MG here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Food_MG
{
    private String name;
    private double calories;
    private double protein;
    private double carbs;
    private double fats;
    private double servings;
    public Food_MG(String name, double calories, double protein, double carbs, double fats, double servings)
    {
        this.name = name;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
        this.servings = servings;
    }

    public String getName()        
    {
        return name; 
    }

    public double getCalories()    
    {
        return calories; 
    }

    public double getProtein()    
    { 
        return protein; 
    }

    public double getCarbs()      
    {
        return carbs; 
    }

    public double getFats()       
    {
        return fats; 
    }

    public double getServings()
    {
        return servings; 
    }
}