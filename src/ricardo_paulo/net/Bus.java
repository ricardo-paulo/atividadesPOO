package ricardo_paulo.net;

public class Bus extends TransportVehicle {

    public Bus(String model, int capacity) {
        super(model, capacity);
    }

    public void openPorts() {
        System.out.println("As portas do ônibus estão abertas.\n");
    }

    @Override
    public void stop() {
        System.out.printf("O ônibus %s está parando e abrindo as portas.\n", getModel());
    }
}
