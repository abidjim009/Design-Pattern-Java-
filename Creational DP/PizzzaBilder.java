class Pizza {

    private String size;
    private boolean cheese;
    private boolean pepperoni;

    public static class Builder {

        private String size;
        private boolean cheese;
        private boolean pepperoni;

        public Builder setSize(String size) {
            this.size = size;
            return this;
        }

        public Builder addCheese() {
            this.cheese = true;
            return this;
        }

        public Builder addPepperoni() {
            this.pepperoni = true;
            return this;
        }

        public Pizza build() {
            Pizza p = new Pizza();
            p.size = this.size;
            p.cheese = this.cheese;
            p.pepperoni = this.pepperoni;
            return p;
        }
    }

    public void showPizza() {
        System.out.println("Size: " + size +
                ", Cheese: " + cheese +
                ", Pepperoni: " + pepperoni);
    }
}

public class PizzzaBilder {
    public static void main(String[] args) {

        Pizza pizza = new Pizza.Builder()
                .setSize("Large")
                .addCheese()
                .addPepperoni()
                .build();

        pizza.showPizza();
    }
}