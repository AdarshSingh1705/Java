public class SideItem extends Item {

    public SideItem(String name, double price) {
        super("SIDE", name, price);
    }

    @Override
    public double getAdjustedPrice() {
        return getBasePrice();
    }

    @Override
    public void printItem() {
        printItem(getRawName(), getAdjustedPrice());
    }
}