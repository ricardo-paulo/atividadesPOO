package ricardo_paulo.net;

import java.security.InvalidParameterException;

public class Ingress {

    private String movie;
    private int room;
    private double price;

    public Ingress(String movie, int room, double price) {
        setMovie(movie);
        setRoom(room);
        setPrice(price);
    }

    public String getMovie() {
        return movie;
    }

    public void setMovie(String movie) {
        if (!movie.isBlank()) {
            this.movie = movie;
        } else {
            throw new InvalidParameterException("Nome do filme não pode ser vazio.");
        }
    }

    public int getRoom() {
        return room;
    }

    public void setRoom(int room) {
        if (room > 0) {
            this.room = room;
        } else {
            throw new InvalidParameterException("Número de sala inválido.");
        }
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

    public void applyDiscount(double percent) {
        double discount = price * (percent / 100);

        if (price - discount < 0) throw new InvalidParameterException("Valor de desconto torna o preço negativo.");

        if (percent > 0 && percent <= 100) {
            price -= discount;
        } else {
            throw new InvalidParameterException("Percentual de desconto inválido.");
        }
    }

    public void applyDiscount(double value, boolean fixed) {
        if (price - value < 0) throw new InvalidParameterException("Valor de desconto torna o preço negativo.");

        if (value > 0 && fixed) {
            price -= value;
        } else if (value > 0) {
            applyDiscount((value * 100) / price);
        } else {
            throw new InvalidParameterException("Valor de desconto inválido.");
        }
    }

    public void readjustPrice(double percent) {
        if (percent > 0) {
            price *= 1 + (percent / 100);
        } else {
            throw new InvalidParameterException("Percentual de reajuste inválido.");
        }
    }

    public void showIngress() {
        System.out.println(movie);
        System.out.println(room);
        System.out.println(price);
    }
}
