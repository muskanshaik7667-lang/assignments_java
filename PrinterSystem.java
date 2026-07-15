class Printer {
    void print() {
        System.out.println("Printing document...");
    }
}

class InkjetPrinter extends Printer {
    @Override
    void print() {
        System.out.println("Printing using Inkjet Printer");
    }
}

class LaserPrinter extends Printer {
    @Override
    void print() {
        System.out.println("Printing using Laser Printer");
    }
}

public class PrinterSystem {
    public static void main(String[] args) {

        Printer p; // Parent class reference

        p = new InkjetPrinter();
        p.print();

        p = new LaserPrinter();
        p.print();
    }
}