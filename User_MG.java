
/**
 * Write a description of class User_MG here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class User_MG
{
    private String name;
    private int age;
    private double weight;
    private double height;
    private String gender;       // "male" or "female"
    private String activityLevel; // "sedentary", "light", "moderate", "active", "veryActive"
    public User_MG(String name, int age, double weight, double height, String gender, String activityLevel)
    {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.gender = gender;
        this.activityLevel = activityLevel;
    }

    public double calculateBMR() 
    {
        if (gender.equals("male")) 
        {
            return (10 * weight) + (6.25 * height) - (5 * age) + 5;
        } 
        else
        {
            return (10 * weight) + (6.25 * height) - (5 * age) - 161;
        }
    }

    public double calculateDailyCalories()
    {
        double bmr = calculateBMR();
        switch (activityLevel) 
        {
            case "sedentary":   return bmr * 1.2;
            case "light":       return bmr * 1.375;
            case "moderate":    return bmr * 1.55;
            case "active":      return bmr * 1.725;
            case "veryactive":  return bmr * 1.9;
            default:            return bmr * 1.375;
        }
    }

    public double getRecommendedProtein() 
    {
        return weight * 0.8;
    }

    public double getRecommendedCarbs() 
    {
        return (calculateDailyCalories() * 0.50) / 4;
    }

    public double getRecommendedFats() 
    {
        return (calculateDailyCalories() * 0.25) / 9;
    }

    public String getName()          
    { return name; 
    }

    public int getAge()              
    { 
        return age; 
    }

    public double getWeight()      
    {
        return weight;
    }

    public double getHeight()      
    {
        return height; 
    }

    public String getGender()      
    {
        return gender; 
    }

    public String getActivityLevel() 
    {
        return activityLevel;
    }
}