package demosel;

class Hospital {

    void emergencyService() {
        System.out.println("Hospital: Basic emergency services available");
    }
}

class CityHospital extends Hospital {

    void emergencyService() {
        super.emergencyService();
        System.out.println("CityHospital: Advanced emergency services available 24/7");
    }
}

public class methodsuperovertk {
    public static void main(String[] args) {

        CityHospital ch = new CityHospital();
        ch.emergencyService();
    }
}