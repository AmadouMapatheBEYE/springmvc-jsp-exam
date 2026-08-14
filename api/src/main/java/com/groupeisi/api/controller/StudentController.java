package com.groupeisi.api.controller;


import com.groupeisi.common.dto.Student;
import com.groupeisi.metier.service.IStudentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/students")
public class StudentController {

    private final IStudentService studentService;

    public StudentController() {
        ApplicationContext context = new AnnotationConfigApplicationContext(
                "com.groupeisi.metier", "com.groupeisi.repository");
        this.studentService = context.getBean(IStudentService.class);
    }

    @POST
    @Path("/save")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response save(Student student) {

        studentService.save(student);
        return Response.status(201).entity(student).build();
    }

    @PUT
    @Path("/update/{matricule}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(Student student,@PathParam("matricule") String matricule) {
        student.setMatricule(matricule);
        studentService.save(student);
        return Response.status(200).entity(student).build();
    }

    @GET
    @Path("/{matricule}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response get(@PathParam("matricule") String matricule) {

        Student student = studentService.get(matricule);
        return Response.status(200).entity(student).build();
    }

    @GET
    @Path("/all")
    @Produces(MediaType.APPLICATION_JSON)
    public Response all() {

        return Response.status(200).entity(studentService.getAll()).build();
    }
}
