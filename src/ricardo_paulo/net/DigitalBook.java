package ricardo_paulo.net;

import java.security.InvalidParameterException;

public class DigitalBook {

    private String title;
    private String author;
    private int fileLength;
    private double price;

    public DigitalBook(String title, String author, int fileLength, double price) {
        this.title = title;
        this.author = author;

        if (isValidLength(fileLength)) {
            this.fileLength = fileLength;
        } else {
            throw new InvalidParameterException("Tamanho para o arquivo inválido!");
        }

        if (isValidPrice(price)) {
            this.price = price;
        } else {
            throw new InvalidParameterException("Preço inválido!");
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getFileLength() {
        return fileLength;
    }

    public void setFileLength(int fileLength) {
        if (isValidLength(fileLength)) {
            this.fileLength = fileLength;
        } else {
            throw new InvalidParameterException("Tamanho de arquivo inválido!");
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (isValidPrice(price)) {
            this.price = price;
        } else {
            throw new InvalidParameterException("Tamanho de arquivo inválido!");
        }
    }

    private static boolean isValidLength(int length) {
        return length >= 1;
    }

    private static boolean isValidPrice(double price) {
        return price >= 0;
    }

    public void applyCupom(double percent) {
        if (percent > 0 && percent <= 100) {
            price *= (percent/100);
        } else {
            throw new InvalidParameterException("""
                    Percentual inválido! Limites: 0 < percentual <= 100
                    """);
        }
    }

    public void showInformation() {
        System.out.println(title);
        System.out.println(author);
        System.out.println(fileLength);
        System.out.printf("%.2f\n", price);
    }

}
