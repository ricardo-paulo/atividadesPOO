package ricardo_paulo.net;

public class Train extends TransportVehicle {

    public Train(String model, int capacity) {
        super(model, capacity);
    }

    public void applyBreak() {
        System.out.println("Os freios do trem estão sendo acionados.\n");
    }

    @Override
    public void stop() {
        System.out.printf("O trem %s está parando e acionando os freios.\n", getModel());
    }

}
