package ricardo_paulo.net;

public class Main {
    public static void main(String[] args) {
        Bus bus = new Bus("X", 50);
        Train train = new Train("Y", 200);
        LVT lvt = new LVT("Z", 80);

        bus.startTravel();
        bus.stop();
        bus.openPorts();

        train.startTravel();
        train.stop();
        train.applyBreak();

        lvt.startTravel();
        lvt.stop();
        lvt.turnOffEnergy();
    }
}
