package validate;
import com.spring.vehicleRepair.model.Vehicle;
import com.spring.vehicleRepair.validate.ValidateVehicle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ValidateVehicleTest {
    @Test
    public void validateVehicleVin() {
        Vehicle vehicle = new Vehicle();
        vehicle.setVin("1HGCM82633A123456");
        ValidateVehicle validateVehicle = new ValidateVehicle(vehicle);
        assertEquals("1HGCM82633A123456", validateVehicle.validateVin(), "The vehicle VIN match");
    }

    @Test
    public void validateVehicleLicensePlate() {
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("ABC1234");
        ValidateVehicle validateVehicle = new ValidateVehicle(vehicle);
        assertEquals("ABC1234", validateVehicle.validateLicensePlate(), "The vehicle License Plate match");
    }

    @Test
    public void validateVehicleBrand() {
        Vehicle vehicle = new Vehicle();
        vehicle.setBrand("Honda");
        ValidateVehicle validateVehicle = new ValidateVehicle(vehicle);
        assertEquals("Honda", validateVehicle.validateBrand(), "The vehicle Brand match");
    }

    @Test
    public void validateVehicleModel() {
        Vehicle vehicle = new Vehicle();
        vehicle.setModel("Civic");
        ValidateVehicle validateVehicle = new ValidateVehicle(vehicle);
        assertEquals("Civic", validateVehicle.validateModel(), "The vehicle Model match");
    }

    @Test
    public void validateVehicleYear() {
        Vehicle vehicle = new Vehicle();
        vehicle.setYear(2020);
        ValidateVehicle validateVehicle = new ValidateVehicle(vehicle);
        assertEquals(2020, validateVehicle.validateYear(), "The vehicle Year match");
    }

    @Test
    public void validateVehicleOwner() {
        Vehicle vehicle = new Vehicle();
        vehicle.setOwner("John Doe");
        ValidateVehicle validateVehicle = new ValidateVehicle(vehicle);
        assertEquals("John Doe", validateVehicle.validateOwner(), "The vehicle Owner match");
    }
}
