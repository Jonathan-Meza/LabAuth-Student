package com.lab.student.api;

import com.lab.common.mappers.DTOMapper;
import com.lab.student.api.dto.StudentCreateDTO;
import com.lab.student.api.dto.StudentUpdateDTO;
import com.lab.student.projection.StudentProjectionService;
import com.lab.student.business.StudentService;
import com.lab.student.business.model.Student;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/students")
public class StudentResource {
    @Inject
    StudentService service;
    @Inject
    StudentProjectionService projectionService;
    @Inject
    DTOMapper dtoMapper;

    @GET
    @Path("/hello")
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus REST";
    }

    @GET
    @Path("/sync")
    @Produces(MediaType.TEXT_PLAIN)
    public String sync() {
        projectionService.synchronize();
        return "Hello from Quarkus REST";
    }

    @PUT
    @Path("/{id}")
    public Response update(
            @PathParam("id") Long id,
            StudentUpdateDTO dto) {

        //Student student = service.update(id, dto);
        //return Response.ok(student).build();

        return Response.ok().build();
    }

    @POST
    @Path("/create")
    public Response create(StudentCreateDTO dto) {

        Student student = service.create(dtoMapper.toStudentEntity(dto));


        return Response
                .status(Response.Status.CREATED)
                .entity(dtoMapper.toStudentDTO(student))
                .build();


    }

    @GET
    @Path("/getAll")
    public Response findAll() {

        
        return Response
                .ok(dtoMapper.toStudentDTOList(service.findAll()))
                .build();



    }

    @GET
    @Path("/{id}")
    public Response findById(
            @PathParam("id") Long id) {

        /*
        return Response
                .ok(service.findById(id))
                .build();

         */

        return Response.ok().build();
    }
}
