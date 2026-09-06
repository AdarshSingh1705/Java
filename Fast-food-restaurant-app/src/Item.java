public class Item {

    private String type;
    private String name;
    private double price;
    private String size;

    public Item(String type, String name, double price, String size) {
        this.type  = type.toUpperCase();
        this.name  = name.toUpperCase();
        this.price = price;
        this.size  = size.toUpperCase();
    }

    public Item(String type, String name, double price) {
        this(type, name, price, "—");
    }

    public String getType() { return type; }
    public String getSize() { return size; }

    public String getRawName() { return name; }

    public String getName() {
        if (type.equals("DRINK")) {
            return size + " " + name;
        }
        return name;
    }

    protected void setSize(String size)   { this.size  = size.toUpperCase(); }
    protected void setPrice(double price) { this.price = price; }

    public double getBasePrice() { return price; }

    public double getAdjustedPrice() { return price; }

    public static void printItem(String name, double price) {
        System.out.printf("%25s : $%6.2f%n", name, price);
    }

    public static void printItem(String name, String note) {
        System.out.printf("%25s : %s%n", name, note);
    }

    public void printItem() {
        printItem(getName(), getAdjustedPrice());
    }
}