package ada.project.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import ada.project.model.Vehicle;

@ApplicationScoped
public class VehicleRepository implements PanacheRepository<Vehicle> {}