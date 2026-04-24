import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Laptop laptop;

        System.out.println("Pilih Laptop:");
        System.out.println("1. Toshiba");
        System.out.println("2. MacBook");
        System.out.print("Pilihan: ");
        int pilihan = input.nextInt();
        input.nextLine();

        if (pilihan == 1) {
            laptop = new Toshiba();
        } else {
            laptop = new MacBook();
        }

        String command;

        do {
            System.out.println("\nKetik perintah: ON / OFF / UP / DOWN / EXIT");
            System.out.print("Input: ");
            command = input.nextLine().toUpperCase();

            switch (command) {
                case "ON":
                    laptop.powerOn();
                    break;
                case "OFF":
                    laptop.powerOff();
                    break;
                case "UP":
                    laptop.volumeUp();
                    break;
                case "DOWN":
                    laptop.volumeDown();
                    break;
                case "EXIT":
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Perintah tidak dikenal!");
            }

        } while (!command.equals("EXIT"));

        input.close();
    }
}