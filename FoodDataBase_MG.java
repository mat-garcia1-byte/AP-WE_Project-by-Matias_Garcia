import java.util.*;
import java.util.ArrayList;
/**
 * It is a data base created with help of Claude.ai that has common foods.
 * For each food: name, calories, protein(g), carbs(g), fats(g), serving size (g), 
 *
 * @author Matias Garcia + help of Claude.ai
 * @version May 3 2026
 */
public class FoodDataBase_MG
{
    private ArrayList<Food_MG> foods;

    public FoodDataBase_MG() 
    {
        foods = new ArrayList<Food_MG>();
        loadFoods();
    }

    private void loadFoods()
    {
        foods.add(new Food_MG("Arroz blanco",       130, 2.7,  28.2, 0.3,  100));
        foods.add(new Food_MG("Frijoles rojos",    127, 8.7,  22.8, 0.5,  100));
        foods.add(new Food_MG("Lentejas",            116, 9.0,  20.1, 0.4,  100));
        foods.add(new Food_MG("Papa criolla",        77, 2.0,  17.5, 0.1,  100));
        foods.add(new Food_MG("Arepas de maiz",            218, 4.2,  42.1, 2.8,  100));
        foods.add(new Food_MG("Platano maduro",      122, 1.3,  31.2, 0.3,  100));
        foods.add(new Food_MG("Chicharron",       544, 31.6,  0.0, 46.0, 100));
        foods.add(new Food_MG("Sancocho de pollo",  180, 18.0, 12.0, 5.0,  300));
        foods.add(new Food_MG("Changua",            120, 8.0,  10.0, 4.5,  250));
        foods.add(new Food_MG("Cholado",            150, 0.5,  36.0, 0.2,  250));
        foods.add(new Food_MG("Pechuga de pollo", 165, 31.0, 0.0,  3.6, 100));
        foods.add(new Food_MG("Carne de res",            217, 26.1, 0.0, 11.8, 100));
        foods.add(new Food_MG("Atun",           116, 25.5, 0.0,  0.8, 100));
        foods.add(new Food_MG("Huevo entero cocido",            78,  6.3, 0.6,  5.3,  50));
        foods.add(new Food_MG("Yogurt natural",          100,  9.0,  7.0, 2.5, 200));
        foods.add(new Food_MG("Banano",                     89,  1.1, 22.8, 0.3, 100));
        foods.add(new Food_MG("Mango",                65,  0.8, 17.0, 0.4, 100));
        foods.add(new Food_MG("Maracuya",           97,  2.2, 23.4, 0.7, 100));
        foods.add(new Food_MG("Guayaba",                    68,  2.6, 14.3, 1.0, 100));
        foods.add(new Food_MG("Aguacate",             160,  2.0,  8.5, 14.7, 100));
        foods.add(new Food_MG("Espinaca",              23,  2.9,  3.6, 0.4, 100));
        foods.add(new Food_MG("Brocoli",              35,  2.4,  7.2, 0.4, 100));
        foods.add(new Food_MG("Zanahoria",             41,  0.9,  9.6, 0.2, 100));
        foods.add(new Food_MG("Tomate",                      18,  0.9,  3.9, 0.2, 100));
        foods.add(new Food_MG("Pan integral",       69,  3.6, 11.9, 1.1,  30));
        foods.add(new Food_MG("Avena en hojuelas",   389, 16.9, 66.3, 6.9, 100));
        foods.add(new Food_MG("Leche entera",         61,  3.2,  4.8, 3.3, 200));
        foods.add(new Food_MG("Queso campesino",            264, 18.0,  2.0, 21.0, 100));
        foods.add(new Food_MG("Chocolatina Jet", 236,  3.0, 28.0, 13.0,  45));
        foods.add(new Food_MG("Gaseosa 330ml",       139,  0.0, 35.0,  0.0, 330));
        foods.add(new Food_MG("Agua",                         0,  0.0,  0.0,  0.0, 250));
    }

    public ArrayList<Food_MG> search(String petition)
    {
        ArrayList<Food_MG> results = new ArrayList<Food_MG>();
        for (Food_MG i : foods)
        {
            if (i.getName().toLowerCase().contains(petition.toLowerCase())) 
            {
                results.add(i);
            }
        }
        return results;
    }

    public Food_MG getByIndex(int index)
    {
        if (index >= 0 && index < foods.size())
        {
            return foods.get(index);
        }   
        else
        {
            return null;
        }
    }

    public void AddFood(Food_MG food)
    {
        foods.add (food);
    }

    public void printAll()
    {
        System.out.println ("Food data base: " + foods.size() + " items");
        for (int i = 0; i < foods.size(); i++)
        {
            System.out.println(foods.get(i));
        }
    }
}
