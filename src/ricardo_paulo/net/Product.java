package ricardo_paulo.net;

public class Product {

    private String name;
    private int code;
    private int quantity;
    private double price;

    public Product (String name, int code, int quantity, double price) {
        setName(name);
        setCode(code);
        setQuantity(quantity);
        setPrice(price);
    }

    public Product (String name, String code, String quantity, String price) {
        setName(name);
        setCode(code);
        setQuantity(quantity);
        setPrice(price);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (!name.isEmpty()) {
            this.name = name;
        }
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        if (code >= 0) {
            this.code = code;
        }
    }

    public void setCode(String stringCode) {
        int code = Integer.parseInt(stringCode);
        if (code >= 0) {
            this.code = code;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        }
    }

    public void setQuantity(String stringQuantity) {
        int quantity = Integer.parseInt(stringQuantity);
        if (quantity >= 0) {
            this.quantity = quantity;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public void setPrice(String stringPrice) {
        double price = Double.parseDouble(stringPrice.replace(",", "."));
        if (price >= 0) {
            this.price = price;
        }
    }
}
