package lib.Discount;
import lib.CartItem;

public class DefaultPricingStrategy implements DiscountStrategy{
    @Override
    public double calculatePrice(CartItem item) {
        return item.getproduct().getprice() * item.getquantity();
    }
 }
