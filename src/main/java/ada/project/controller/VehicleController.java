package ada.project.controller;

import ada.project.model.Vehicle;
import ada.project.vehicleDTO.VehicleRequest;
import ada.project.vehicleDTO.VehicleResponse;

public class VehicleController {

    public static Vehicle fromRequest(VehicleRequest req) {
        Vehicle v = new Vehicle();
        v.make = req.make;
        v.model = req.model;
        v.year = req.year;
        v.plate = req.plate;
        v.color = req.color;
        return v;
    }
    public static void updateFromRequest(Vehicle v, VehicleRequest req) {
        if (req.make != null) v.make = req.make;
        if (req.model != null) v.model = req.model;
        if (req.year != null) v.year = req.year;
        if (req.plate != null) v.plate = req.plate;
        if (req.color != null) v.color = req.color;
    }
    public static VehicleResponse toResponse(Vehicle v) {
        VehicleResponse res = new VehicleResponse();
        res.id = v.id;
        res.make = v.make;
        res.model = v.model;
        res.year = v.year;
        res.plate = v.plate;
        res.color = v.color;
        res.createdAt = v.createdAt;
        res.updatedAt = v.updatedAt;
        return res;
    }
}
