import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillCalculatorTest {

    private Device deviceWith(double... charges){
        Device device = new Device("Test phone");
        int id = 1;
        for (double charge : charges){
            device.addService(new Service(id++, "Service " + id, charge, 1));
        }
        return device;
    }

    @Test
    void normalBillHasNoDiscount(){
        assertEquals(5800.0, BillCalculator.calculateFinalBill(List.of(deviceWith(5000))), 0.001);
    }

    @Test
    void exactlyAtLimitGetsNoDiscount(){
        assertEquals(25000.0, BillCalculator.calculateFinalBill(List.of(deviceWith(24200))), 0.001);
    }

    @Test
    void justAboveLimitGetDiscount(){
        assertEquals(22500.9, BillCalculator.calculateFinalBill(List.of(deviceWith(24201))), 0.001);
    }

    @Test
    void feeIsChargedPerDeviceNotPerService(){
        // 2 service on 1 device: 1 fee. 800 + 1000 + 2000 = 3800
        assertEquals(3800.0, BillCalculator.calculateFinalBill(List.of(deviceWith(1000, 2000))), 0.001);
    }

    @Test
    void twoDevicesAboveLimit(){
        assertEquals(25740.0, BillCalculator.calculateFinalBill(List.of(deviceWith(15000), deviceWith(12000))), 0.001);
    }

}