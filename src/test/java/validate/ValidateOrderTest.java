package validate;
import com.spring.vehicleRepair.model.Order;
import com.spring.vehicleRepair.model.Vehicle;
import com.spring.vehicleRepair.validate.ValidateOrder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ValidateOrderTest {
    @Test
    public void validateOrderId() {
        Order order = new Order();
        order.setIdOrder(1L);
        ValidateOrder validateOrder  = new ValidateOrder(order);
        assertEquals(1L, validateOrder.validateId(), "The order Id match");
    }

    @Test
    public void validateOrderVIN() {
        Order order = new Order();
        order.setVin("1HGCM82633A123456");
        ValidateOrder validateOrder  = new ValidateOrder(order);
        assertEquals("1HGCM82633A123456", validateOrder.validateVIN(), "The order VIN match");
    }

    @Test
    public void validateOrderStep() {
        Order order = new Order();
        order.setStepName("Repair");
        ValidateOrder validateOrder  = new ValidateOrder(order);
        assertEquals("Repair", validateOrder.validateStep(), "The order Step match");
    }

    @Test
    public void validateOrderVehicle() {
        /* Crear instancias → inicializar objetos */
        Order order = new Order();
        Vehicle vehicle = new Vehicle();
        vehicle.setVin("1HGCM82633A123456");
        vehicle.setBrand("Honda");
        vehicle.setModel("Civic");
        vehicle.setYear(2020);
        vehicle.setLicensePlate("ABC1234");
        vehicle.setOwner("John Doe");
        order.setVehicle(vehicle);
        ValidateOrder validateOrder  = new ValidateOrder(order);
        assertEquals(vehicle, validateOrder.validateVehicle(), "The order Vehicle match");
    }
}
