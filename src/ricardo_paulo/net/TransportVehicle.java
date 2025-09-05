package ricardo_paulo.net;

public class TransportVehicle {

    private final String model;
    private int capacity;

    public TransportVehicle(String model, int capacity) {
        this.model = model;
        if (capacity >= 0) {
            this.capacity = capacity;
        }
    }

    public String getModel() {
        return model;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void startTravel() {
        System.out.printf("O veículo %s está iniciando a viagem com %d passageiros.\n", model, capacity);
    }

    public void stop() {
        System.out.printf("O veículo %s está parando.\n", model);
    }

}
