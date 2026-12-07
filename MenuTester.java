public class MenuTester {
    public static void main (String[] args) {
        MenuItem whopper = new MenuItem();
        Menu mcDonalds = new Menu();
        Menu burgerKing = new Menu("Burger King");
        Menu chipotle = new Menu("Chipotle", "Mexican");

        burgerKing.addItem(whopper);

        System.out.println("Testing toString() methods:");
        System.out.println("MenuItem whopper:");
        System.out.println(whopper);
        System.out.println();
        System.out.println("Menu mcDonalds:");
        System.out.println(mcDonalds);
        System.out.println();
        System.out.println("Menu burgerKing:");
        System.out.println(burgerKing);
        System.out.println();
        System.out.println("Menu chipotle:");
        System.out.println(chipotle);
    }
}
