interface Charge {
    void calc();
    void show();
}

class Vehicle {
    String reg, type;
    int hr;

    Vehicle(String r, String t, int h) {
        reg = r; type = t; hr = h;
    }
}

class Wheeler2 extends Vehicle implements Charge {
    double amt;

    Wheeler2(String r, int h) {
        super(r, "2-Wheeler", h);
    }

    public void calc() {
        amt = (hr <= 2) ? hr * 20 : 40 + (hr - 2) * 10;
    }

    public void show() {
        System.out.println("\nReg No: " + reg + "\nType: " + type + "\nHours: " + hr + "\nCharge: Rs." + amt);
    }
}

class Wheeler4 extends Vehicle implements Charge {
    double amt;

    Wheeler4(String r, int h) {
        super(r, "4-Wheeler", h);
    }

    public void calc() {
        amt = (hr <= 2) ? hr * 50 : 100 + (hr - 2) * 30;
    }

    public void show() {
        System.out.println("\nReg No: " + reg + "\nType: " + type + "\nHours: " + hr + "\nCharge: Rs." + amt);
    }
}

public class VehicleAI2 {
    public static void main(String[] args) {
        Charge v1 = new Wheeler2("KA03-1234", 5);
        Charge v2 = new Wheeler4("DL01-5678", 4);

        v1.calc(); v1.show();
        v2.calc(); v2.show();
        
        System.out.println("\n\n\n\nBharath U \n1WN25CS051");
    }
}
