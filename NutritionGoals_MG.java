
/**
 * Write a description of class NutritionGoals_MG here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NutritionGoals_MG
{
    private User_MG user;
    private Foodlog_MG log;
    public NutritionGoals_MG(User_MG user, Foodlog_MG log) 
    {
        this.user = user;
        this.log = log;
    }

    public double caloriesRemaining() 
    {
        double calories = user.calculateDailyCalories() - log.getTotalCalories();
        return calories;
    }

    public double calorieProgress() 
    {
        double progress = Math.min(log.getTotalCalories() / user.calculateDailyCalories(), 1.0);
        return progress;
    }

    public boolean metProteinGoal() 
    {
        boolean pgoal = log.getTotalProtein() >= user.getRecommendedProtein();
        return pgoal;
    }

    public boolean overCaloricGoal() 
    {
        boolean Cgoal = log.getTotalCalories() > user.calculateDailyCalories();
        return Cgoal;
    }

    public int nutritionScore()
    {
        int score = 0;
        double calRatio = log.getTotalCalories() / user.calculateDailyCalories();
        if (calRatio >= 0.85 && calRatio <= 1.10) 
        {
            score += 40;
        } 
        else if (calRatio >= 0.70 && calRatio <= 1.20) 
        {
            score += 25;
        } 
        else if (calRatio >= 0.50 && calRatio <= 1.35)
        {
            score += 10;
        }
        double proteinRatio = log.getTotalProtein() / user.getRecommendedProtein();
        if (proteinRatio >= 0.90) 
        {
            score += 30;
        } 
        else if (proteinRatio >= 0.70) 
        {
            score += 18;
        } 
        else if (proteinRatio >= 0.50) 
        {
            score += 8;
        }
        double totalCal = log.getTotalCalories();
        if (totalCal > 0) 
        {
            double protCal = log.getTotalProtein() * 4;
            double carbCal = log.getTotalCarbs() * 4;
            double fatCal  = log.getTotalFats() * 9;
            double protPct = protCal / totalCal;
            double carbPct = carbCal / totalCal;
            double fatPct  = fatCal  / totalCal;
            if (protPct >= 0.20 && protPct <= 0.35) 
            {
                score += 10;
            }
            if (carbPct >= 0.40 && carbPct <= 0.60) 
            {
                score += 10;
            }
            if (fatPct  >= 0.15 && fatPct  <= 0.35)
            {
                score += 10;
            }
        }
        return score;
    }
    
     public String generateReport() 
     {
        StringBuilder sb = new StringBuilder();
        double goal     = user.calculateDailyCalories();
        double consumed = log.getTotalCalories();
        double remaining = caloriesRemaining();
        int score = nutritionScore();
        System.out.println("     Nutrition Report for " + log.getDate());
        System.out.println("  User: " + user.getName());
         System.out.println("  Nutrition Score: " + score + "/100  ");
    }
}