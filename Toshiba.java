class Toshiba extends Laptop {

    @Override
    void powerOn() {
        System.out.println("Toshiba menyala...");
    }

    @Override
    void powerOff() {
        System.out.println("Toshiba mati...");
    }
}