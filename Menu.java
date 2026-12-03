import java.util.ArrayList;
import java.util.HashMap;

public class Menu {
   // instance vars
   private String restaurauntName;
   private String cuisine;
   private HashMap<String, MenuItem> items;
   
   // constructors
   public Menu (String restaurauntName, String cuisine) {
      this.restaurauntName = restaurauntName;
      this.cuisine = cuisine;
      this.items = new HashMap<String, MenuItem>();
   }
   
   // methods
   public void addItem (String name, String course, int timeToPrep, double prodCost, double retailCost) {
      if (items.get(name) == null) {
         items.put(name, new MenuItem(name, course, timeToPrep, prodCost, retailCost));
      } else {
         System.out.println("ERROR: " + name + " already exists on the menu!");
      }
   }
   
   public void addItem (String name, double retailCost) {
      if (items.get(name) == null) {
         items.put(name, new MenuItem(name, retailCost));
      } else {
         System.out.println("ERROR: " + name + " already exists on the menu!");
      }
   }
   
   public void addBurger () {
      if (items.get("Cheeseburger") == null) {
         items.put("Cheeseburger", new MenuItem());
      } else {
         System.out.println("ERROR: " + "Cheeseburger" + " already exists on the menu!");
      }
   }
   
   public void addIngredient (String item, String ingredient) {
      items.get(item).addIngredient(ingredient);
   }
   
   public void remIngredient (String item, String ingredient) {
      items.get(item).remIngredient(ingredient);
   }
   
   public String listIngredients (String item) {
      return items.get(item).listIngredients();
   }
   
   
}