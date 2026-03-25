package org.acme.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.*;

import org.acme.models.CpuRequest;
import org.acme.services.CpuService;

@Path("/optimize")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)

public class FakeKruize {

    @Inject
    CpuService cpuService;

    @POST
    @Path("/cpu")
    public Map<String, Double> calculateP90(CpuRequest inputValues) {
        List<Double> values = inputValues.values;

        if (values == null || values.isEmpty()) {
            throw new BadRequestException("Input list cannot be empty");
        }

        double p90 = cpuService.calculateP90(values);

        return Map.of("p90", p90);
    }
}

