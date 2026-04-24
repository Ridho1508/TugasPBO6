abstract class Laptop {
    protected int volume = 50;

    abstract void powerOn();
    abstract void powerOff();

    public void volumeUp() {
        volume += 10;
        System.out.println("Volume: " + volume);
    }

    public void volumeDown() {
        volume -= 10;
        System.out.println("Volume: " + volume);
    }
}