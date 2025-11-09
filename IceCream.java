/*
 * We can implement the logic for the Dessert related operations here
 */

class IceCream implements Dessert {

    private final String flavor;
    private final double cost;

    public IceCream(String flavor, double cost) {
        this.flavor = flavor;
        this.cost = cost;
    }

    @Override
    public String getDescription() {
        return "Ice Cream Flavor: " + flavor;
    }

    @Override
    public double getCost() {
        return cost;
    }

    @Override
    public String getType() {
        return "Dessert";
    }
}

/*
 * Since this is a dessert we are implementing Dessert interface.
 */
class ChocolateCakeIceCream implements Dessert {

    private final double cost;

    public ChocolateCakeIceCream(double cost) {
        this.cost = cost;
    }

    @Override
    public String getDescription() {
        return "Chocolate Cake";
    }

    @Override
    public double getCost() {
        return cost;
    }

    @Override
    public String getType() {
        return "Dessert";
    }
}

/*
 * New requirement is that we have a new dessert item called choco lava cake
 * This is where OCP open closed principle comes into picture
 * We added one more dessert item without modifying existing code.
 */
class ChocoLavaCakeIceCream implements Dessert {

    private final double cost;

    public ChocoLavaCakeIceCream(double cost) {
        this.cost = cost;
    }

    @Override
    public String getDescription() {
        return "Choco Lava Cake";
    }

    @Override
    public double getCost() {
        return cost;
    }

    @Override
    public String getType() {
        return "Dessert";
    }
}
