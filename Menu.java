import java.util.HashMap;

public class Menu {
   // instance vars
   private String restaurauntName;
   private String cuisine;
   private HashMap<String, MenuItem> items;
   private MenuItem special;
   
   // constructors
   public Menu () {
      this.restaurauntName = "McDonald's";
      this.cuisine = "Fast Food";
      this.items = new HashMap<String, MenuItem>();
      items.put("Big Mac", new MenuItem());
      special = items.get("Big Mac");
   }

   public Menu (String restaurauntName) {
      this.restaurauntName = restaurauntName;
      this.cuisine = "Fast Food";
      this.items = new HashMap<String, MenuItem>();
   }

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

   public void addItem (MenuItem item) {
      if (items.get(item.getName()) == null) {
         items.put(item.getName(), item);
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
   
   public void printMenu () {
      System.out.println("----- " + restaurauntName + " -----");
      System.out.println("A " + cuisine + " restauraunt");
      
      for (String i : items.keySet()) {
         if (items.get(i) == special) {System.out.println("!!!!! MENU SPECIAL !!!!!");}
         System.out.println(items.get(i).getMetadata());
      }
   }

   public String toString() {
      String result = "";
      result += "----- " + restaurauntName + " -----\n";
      result += "A " + cuisine + " restauraunt\n";
      for (String i : items.keySet()) {
         if (items.get(i) == special) {result += "!!!!! MENU SPECIAL !!!!!\n";}
         result += items.get(i).getMetadata() + "\n";
      }
      return result;
   }
}