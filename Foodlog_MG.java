import java.util.*;
/**
 * Write a description of class Foodlog_MG here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Foodlog_MG
{
    private ArrayList<Food_MG> entries;
    private String date;

    public Foodlog_MG(String date)
    {
        this.date = date;
        this.entries = new ArrayList<Food_MG>();
    }

    public void addFood(Food_MG food)
    {
        entries.add(food);
    }

    public boolean removeFood(int index) 
    {
        if (index >= 0 && index < entries.size()) 
        {
            entries.remove(index);
            return true;
        }
        else
        {
            return false;
        }
    }

    public double getTotalCalories() 
    {
        double total = 0;
        for (Food_MG f : entries) 
        {
            total += f.getCalories();
        }
        return total;
    }

    public double getTotalProtein() 
    {
        double total = 0;
        for (Food_MG f : entries) 
        {
            total += f.getProtein();
        }
        return total;
    }

    public double getTotalCarbs() 
    {
        double total = 0;
        for (Food_MG f : entries) 
        {
            total += f.getCarbs();
        }
        return total;
    }

    public double getTotalFats() 
    {
        double total = 0;
        for (Food_MG f : entries) 
        {
            total += f.getFats();
        }
        return total;
    }

    public int size() 
    {
        return entries.size();
    }

    public Food_MG getIndex(int index) 
    {
        return entries.get(index);
    }

    public ArrayList<Food_MG> getEntries() 
    {
        return entries;
    }

    public String getDate() 
    {
        return date;
    }

    public void printLog() 
    {
        System.out.println("     Food Log for " + date + "is: ");
        for (int i = 0; i < entries.size(); i++) {
            System.out.println(entries.get(i));
        }
        System.out.println ("TOTAL:" + "Calories: " + getTotalCalories() + (", proteins:") + getTotalProtein() + (", carbs:") + getTotalCarbs() + (", fats: ") + getTotalFats());
    }
}
