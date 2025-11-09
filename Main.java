
public class Main {
    /*
     * Let's use LSP here rather than using dessert that is the parent class
     * will use the child class to fetch the property 
     */
    public static void main(String[] args) {
        IceCream iceCream = new IceCream("vanilla", 2.5);
        System.out.println(iceCream.getDescription() + " Cost: " + iceCream.getCost());
        OrangeSoda orangeSoda = new OrangeSoda();
        System.out.println(orangeSoda.getDescription() + " Cost: " + orangeSoda.getCost());
        Coffee coffee = new Coffee();
        System.out.println(coffee.getDescription() + " Cost: " + coffee.getCost());
        ChocolateCakeIceCream iceCream1 = new ChocolateCakeIceCream(3.0);
        System.out.println("Chocolate Cake Ice Cream" + " Cost: " + iceCream1.getCost());
        System.out.println(iceCream1.getType());
    }

}
