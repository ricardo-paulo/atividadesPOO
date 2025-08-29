package ricardo_paulo.net;

import java.security.InvalidParameterException;

public class Ticket {
    
    private String passanger;
    private String destiny;
    private double price;
    
    public Ticket() {
        this.passanger = "Alguém";
        this.destiny = "Não definido";
        this.price = 0;
    }

    public Ticket(String passanger, String destiny, double price) {
        this.passanger = passanger;
        this.destiny = destiny;
        if (price >= 0) {
            this.price = price;
        } else {
            throw new InvalidParameterException("Preço inválido.");
        }
    }

    public String getPassanger() {
        return passanger;
    }

    public void setPassanger(String passanger) {
        this.passanger = passanger;
    }

    public String getDestiny() {
        return destiny;
    }

    public void setDestiny(String destiny) {
        this.destiny = destiny;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            throw new InvalidParameterException("Preço inválido.");
        }
    }

    public void showDetails() {
        System.out.println(passanger);
        System.out.println(destiny);
        System.out.printf("R$ %.2f\n", price);
    }

    public void applyDiscount(double percent) {
        if (percent > 0 && percent <= 100) {
            price -= price * (percent / 100);
        } else {
            throw new InvalidParameterException("Percentual de desconto inválido.");
        }
    }
}
