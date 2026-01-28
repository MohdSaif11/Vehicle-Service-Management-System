package VehicleService;
import java.sql.*;
import java.util.*;

public class ServiceDAOImpl implements ServiceDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/vehicleservicedb";
    private static final String USER = "root";
    private static final String PASS = "mehsaif";

    public void addService(ServiceDTO s) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            String sql =
              "INSERT INTO service_records(customer_name, vehicle_number, service_type, cost) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getCustomerName());
            ps.setString(2, s.getVehicleNumber());
            ps.setString(3, s.getServiceType());
            ps.setDouble(4, s.getCost());

            ps.executeUpdate();
            con.close();

            System.out.println("Service record added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public ServiceDTO getServiceById(int id) {
        ServiceDTO s = null;

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            String sql = "SELECT * FROM service_records WHERE service_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new ServiceDTO(
                        rs.getInt("service_id"),
                        rs.getString("customer_name"),
                        rs.getString("vehicle_number"),
                        rs.getString("service_type"),
                        rs.getDouble("cost")
                );
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return s;
    }

    @Override
    public List<ServiceDTO> getAllServices() {
        List<ServiceDTO> list = new ArrayList<>();

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM service_records");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new ServiceDTO(
                        rs.getInt("service_id"),
                        rs.getString("customer_name"),
                        rs.getString("vehicle_number"),
                        rs.getString("service_type"),
                        rs.getDouble("cost")
                ));
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateServiceCost(int id, double cost) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            String sql = "UPDATE service_records SET cost=? WHERE service_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, cost);
            ps.setInt(2, id);

            ps.executeUpdate();
            con.close();

            System.out.println("Service cost updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteService(int id) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            PreparedStatement ps =
                    con.prepareStatement("DELETE FROM service_records WHERE service_id=?");
            ps.setInt(1, id);

            ps.executeUpdate();
            con.close();

            System.out.println("Service deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
