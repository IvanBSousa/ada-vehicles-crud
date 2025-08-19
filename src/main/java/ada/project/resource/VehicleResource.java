package ada.project.resource;

import ada.project.vehicleDTO.VehicleRequest;
import ada.project.vehicleDTO.VehicleResponse;
import ada.project.controller.VehicleController;
import ada.project.model.Vehicle;
import ada.project.repository.VehicleRepository;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.panache.common.Page;
import io.quarkus.panache.common.Sort;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@Path("/vehicles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VehicleResource {

    @Inject
    VehicleRepository repository;

    @GET
    public List<VehicleResponse> list(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("10") int size,
            @QueryParam("sort") @DefaultValue("id") String sort,
            @QueryParam("dir") @DefaultValue("asc") String dir,
            @QueryParam("q") String q
    ) {
        Sort.Direction direction = "desc".equalsIgnoreCase(dir) ? Sort.Direction.Descending : Sort.Direction.Ascending;
        Sort sortBy = Sort.by(sort, direction);

        PanacheQuery<Vehicle> query;
        if (q != null && !q.isBlank()) {
            query = repository.find("lower(make) like ?1 or lower(model) like ?1 or lower(plate) like ?1",
                    sortBy, "%" + q.toLowerCase() + "%");
        } else {
            query = repository.findAll(sortBy);
        }
        query.page(Page.of(page, size));
        return query.list().stream().map(VehicleController::toResponse).collect(Collectors.toList());
    }

    @GET
    @Path("/{id}")
    public VehicleResponse get(@PathParam("id") Long id) {
        Vehicle v = repository.findById(id);
        if (v == null) throw new NotFoundException("Vehicle not found");
        return VehicleController.toResponse(v);
    }

    @POST
    @Transactional
    public Response create(@Valid VehicleRequest req) {
        Vehicle v = VehicleController.fromRequest(req);
        repository.persist(v);
        return Response.created(URI.create("/vehicles/" + v.id))
                .entity(VehicleController.toResponse(v))
                .build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public VehicleResponse update(@PathParam("id") Long id, @Valid VehicleRequest req) {
        Vehicle v = repository.findById(id);
        if (v == null) throw new NotFoundException("Vehicle not found");
        v.make = req.make;
        v.model = req.model;
        v.year = req.year;
        v.plate = req.plate;
        v.color = req.color;
        return VehicleController.toResponse(v);
    }

    @PATCH
    @Path("/{id}")
    @Transactional
    public VehicleResponse patch(@PathParam("id") Long id, VehicleRequest req) {
        Vehicle v = repository.findById(id);
        if (v == null) throw new NotFoundException("Vehicle not found");
        VehicleController.updateFromRequest(v, req);
        return VehicleController.toResponse(v);
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = repository.deleteById(id);
        if (!deleted) throw new NotFoundException("Vehicle not found");
        return Response.noContent().build();
    }
}