class OrangeSoda implements IBeverage {
    @Override
    public String getDescription() {
        return "Orange Soda";
    }

    @Override
    public double getCost() {
        return 1.5;
    }
}

class Coffee implements IBeverage {
    @Override
    public String getDescription() {
        return "Coffee";
    }

    @Override
    public double getCost() {
        return 2.0;
    }
}


