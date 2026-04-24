class MacBook extends Laptop {

    @Override
    void powerOn() {
        System.out.println("MacBook menyala...");
    }

    @Override
    void powerOff() {
        System.out.println("MacBook mati...");
    }
}