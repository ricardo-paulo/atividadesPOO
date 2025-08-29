package ricardo_paulo.net;

import java.security.InvalidParameterException;

public class Order {

    private static int orderCounter = 0;
    private final int number;
    private String clientName;
    private double orderValue;

    public Order(String clientName) {
        orderCounter++;
        this.number = orderCounter;
        this.clientName = clientName;
        this.orderValue = 0;
    }

    public int getNumber() {
        return number;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public double getOrderValue() {
        return orderValue;
    }

    public void setOrderValue(double orderValue) {
        if (orderValue >= 0) {
            this.orderValue = orderValue;
        } else {
            throw new InvalidParameterException("Valor de pedido inválido.");
        }
    }

    public void addItem(double value) {
        if (value > 0) {
            orderValue += value;
        } else {
            throw new InvalidParameterException("Valor de item inválido");
        }
    }

    public void cancelOrder() {
        orderValue = 0;
        System.out.println("Pedido cancelado.");
    }

    public void showResume() {
        System.out.println(number);
        System.out.println(clientName);
        System.out.printf("R$ %.2f\n", orderValue);
    }

    public void applyServiceTax(double tax) {
        if (tax > 0 && tax <= 100) {
            orderValue += orderValue * (tax / 100);
        }
    }
}