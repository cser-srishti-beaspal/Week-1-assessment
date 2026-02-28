package cap.t4.companyname.projectname;

public class Machine {

    static int machineCount;

    int machineId;
    String machineType;

    // Static block
    static {
        System.out.println("Factory Monitoring System Started");
    }

    // Instance block
    {
        System.out.println("Machine Object Created");
    }

    // Constructor
    public Machine(int machineId, String machineType) {
        this.machineId = machineId;
        this.machineType = machineType;
        machineCount++;
    }

    // Method
    public void display() {
        System.out.println(machineId + " " + machineType);
    }
}