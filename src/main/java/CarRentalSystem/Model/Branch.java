package CarRentalSystem.Model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Getter
public class Branch {
    private final String branchId;
    private final String city;
    private final ConcurrentMap<VehicleType, List<Vehicle>> vehicles= new ConcurrentHashMap<>();
    public Branch(String branchId, String city){
        this.branchId=branchId;
        this.city=city;
    }
    public void addVehicle(Vehicle vehicle){
        vehicles.computeIfAbsent(vehicle.getVehicleType(),(t)-> Collections.synchronizedList(new ArrayList<>())).add(vehicle);
    }
    void removeVehicle(Vehicle vehicle){
        List<Vehicle> lst = vehicles.get(vehicle.getVehicleType());
        if (lst != null) {
            synchronized (lst) {
                lst.remove(vehicle);
            }
        }
    }

}
