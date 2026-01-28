package VehicleService;

import java.util.List;


public interface ServiceDAO {

    void addService(ServiceDTO s);

    ServiceDTO getServiceById(int id);

    List<ServiceDTO> getAllServices();

    void updateServiceCost(int id, double cost);

    void deleteService(int id);
}

