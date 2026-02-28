package cap.t4.companyname.projectname;

public class FactoryMain {

    public static void main(String[] args) {

        Machine m1 = new Machine(201, "CNC");
        Machine m2 = new Machine(202, "Robotic Arm");

        m1.display();
        m2.display();

        System.out.println("Total Machines: " + Machine.machineCount);
    }
}