package ricardo_paulo.net;

public class Main {
    public static void main(String[] args) {
        DigitalBook book1 = new DigitalBook(
                "Contos de um Lampião",
                "Aurélio de Camargo",
                23,
                87.50
        );
        DigitalBook book2 = new DigitalBook(
                "Contos de um CLT",
                "Luana Bridge",
                80,
                200.17
        );

        book1.setPrice(80);
        book2.setFileLength(87);
        book1.applyCupom(30);
        book2.applyCupom(50);

        book1.showInformation();
        book2.showInformation();
    }
}
