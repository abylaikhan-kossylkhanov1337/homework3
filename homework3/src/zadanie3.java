public class PrinterApp {
    public static void main(String[] args) {

        PrintDevice printer = new BasicPrinter();
        printer.print("Hello ISP");

        MultiFunctionPrinter mfp = new AllInOnePrinter();
        mfp.print("Document");
        mfp.scan("Document");
        mfp.fax("Document");
    }
}


interface PrintDevice {
    void print(String content);
}

interface ScanDevice {
    void scan(String content);
}

interface FaxDevice {
    void fax(String content);
}


interface MultiFunctionPrinter extends PrintDevice, ScanDevice, FaxDevice {
}


class AllInOnePrinter implements MultiFunctionPrinter {

    @Override
    public void print(String content) {
        System.out.println("Printing: " + content);
    }

    @Override
    public void scan(String content) {
        System.out.println("Scanning: " + content);
    }

    @Override
    public void fax(String content) {
        System.out.println("Faxing: " + content);
    }
}


class BasicPrinter implements PrintDevice {

    @Override
    public void print(String content) {
        System.out.println("Printing: " + content);
    }
}
