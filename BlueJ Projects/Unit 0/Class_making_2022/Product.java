

public class Product
{
    private String product;
    private double price;
    
    
    public Product(String productName, double initialPrice)
    {
        product = productName;
        price = initialPrice;
    }
    
    public void reducePrice(double reduction) {
        price = price - reduction;
    }
    
    public String getName() {
        return product;
    }
    public double getPrice() {
        return price;
    }
}
