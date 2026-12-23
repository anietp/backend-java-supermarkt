package supermarket;

public class SuperMarket {
    private Product bread;
    private Product fruit;
    private Product cheese;
    private Product toiletPaper;

    public SuperMarket(Product bread, Product fruit, Product cheese, Product toiletPaper) {
        if (bread != null) {
            this.bread = bread;
        } else {
            this.bread = new Product("fake", 0, 0);
        }
        if (fruit != null) {
            this.fruit = fruit;
        } else {
            this.fruit = new Product("fake", 0, 0);
        }
        if (cheese != null) {
            this.cheese = cheese;
        } else {
            this.cheese = new Product("fake", 0, 0);
        }
        if (toiletPaper != null) {
            this.toiletPaper = toiletPaper;
        } else {
            this.toiletPaper = new Product("fake", 0, 0);
        }
    }

    public void buyItem(Product product, int amount) {
      if (amount <= product.getAmount()) {
        double total = amount * product.getPrice();
        product.setAmount(product.getAmount() - amount);
          System.out.println("You bought " + amount + " " + product.getName() + " for " + total + " euro");
      } else {
          System.out.println("You cannot buy " + amount + " " + product.getName() + ", we only have " + product.getAmount() + " " + product.getName() + " in stock.");
      }
    }

    public void buyBread(int amount) {
        buyItem(bread, amount);
    }

    public void buyFruit(int amount) {
        buyItem(fruit, amount);
    }

    public void buyCheese(int amount) {
        buyItem(cheese, amount);
    }

    public void buyToiletPaper(int amount) {
        buyItem(toiletPaper, amount);
    }

    @Override
    public String toString() {
        return "SuperMarket{" +
                "bread=" + bread +
                ", fruit=" + fruit +
                ", toiletPaper=" + toiletPaper +
                ", cheese=" + cheese +
                '}';
    }
}
