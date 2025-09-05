package ricardo_paulo.net;

public class LVT extends TransportVehicle {

    public LVT(String model, int capacity) {
        super(model, capacity);
    }

    public void turnOffEnergy() {
        System.out.println("O sistema de energia do VLT está sendo desligado.\n");
    }

    @Override
    public void stop() {
        System.out.printf("O VLT %s está parando e desligando o sistema de energia.\n", getModel());
    }

}
