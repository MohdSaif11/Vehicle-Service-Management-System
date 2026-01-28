package VehicleService;

import java.util.Scanner;

public class main{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ServiceDAOImpl dao = new ServiceDAOImpl();

        while (true) {

            System.out.println("\n--- VEHICLE SERVICE MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Service");
            System.out.println("2. View Service by ID");
            System.out.println("3. View All Services");
            System.out.println("4. Update Service Cost");
            System.out.println("5. Delete Service");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // 🔥 CLEAR BUFFER (VERY IMPORTANT)

            switch (choice) {

                case 1:
                    System.out.print("Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Vehicle Number: ");
                    String vno = sc.nextLine();

                    System.out.print("Service Type: ");
                    String type = sc.nextLine();

                    System.out.print("Cost: ");
                    double cost = sc.nextDouble();
                    sc.nextLine(); // clear again

                    dao.addService(
                        new ServiceDTO(0, name, vno, type, cost)
                    );
                    break;

                case 2:
                    System.out.print("Service ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    ServiceDTO s = dao.getServiceById(id);

                    if (s != null)
                        System.out.println(
                            s.getServiceId() + " " +
                            s.getCustomerName() + " " +
                            s.getVehicleNumber() + " " +
                            s.getServiceType() + " " +
                            s.getCost());
                    else
                        System.out.println("❌ Service not found");
                    break;

                case 3:
                    dao.getAllServices().forEach(sr ->
                        System.out.println(
                            sr.getServiceId() + " " +
                            sr.getCustomerName() + " " +
                            sr.getVehicleNumber() + " " +
                            sr.getServiceType() + " " +
                            sr.getCost()));
                    break;

                case 4:
                    System.out.print("Service ID: ");
                    int uid = sc.nextInt();

                    System.out.print("New Cost: ");
                    double newCost = sc.nextDouble();
                    sc.nextLine();

                    dao.updateServiceCost(uid, newCost);
                    break;

                case 5:
                    System.out.print("Service ID: ");
                    int did = sc.nextInt();
                    sc.nextLine();

                    dao.deleteService(did);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
