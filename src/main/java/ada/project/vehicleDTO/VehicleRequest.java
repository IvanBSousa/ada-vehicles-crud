package ada.project.vehicleDTO;

import jakarta.validation.constraints.*;

public class VehicleRequest {

    @NotBlank
    public String make;
    @NotBlank
    public String model;
    @NotNull
    @Min(1886)
    public Integer year;
    @NotBlank
    public String plate;
    public String color;

    // Default constructor for deserialization
    public VehicleRequest() {}

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
