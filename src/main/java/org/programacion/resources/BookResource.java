package org.programacion.resources;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;


import jakarta.ws.rs.core.Response;
import org.programacion.entities.Book;
import org.programacion.repositories.BookRepository;
import org.programacion.services.BookService;

import java.util.List;
import java.util.Optional;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookResource {

    @Inject
    BookService svc;

    @Inject
    BookRepository repo;


    @GET
    public List<Book> list(){
        return repo.listAll();
    }

    @POST
    public Book create(@Valid Book b){
        return svc.create(b);
    }

    @GET
    @Path("/{id:\\d+}")
    public Book get(@PathParam("id") Long id){
        return svc.getOr404(id);
    }

    @PUT
    @Path("/{id:\\d+}")
    public Book update(@PathParam("id") Long id, Book p){
        return svc.update(id, p);
    }

    @DELETE
    @Path("/{id:\\d+}")
    public void delete(@PathParam("id") Long id){
        svc.delete(id);
    }

    @POST
    @Path("/{id:\\d+}/reserve")
    public Book reserve(@PathParam("id") Long id){
        return svc.reserve(id);
    }

    @POST
    @Path("/{id:\\d+}/release")
    public Book release(@PathParam("id") Long id){
        return svc.release(id);
    }

    @GET
    @Path("/search")
    public List<Book> searchByTittle(@QueryParam("title") String title){
        if(title == null || title.isBlank()){
            throw new WebApplicationException("Pelotudo!!!, Parametro titulo es requerido", Response.Status.BAD_REQUEST);
                    }
        return repo.findByTitleContainsIgnoreCase(title);
    }

    @GET
    @Path("/{isbn}")
    public Book getByIsbn(@PathParam("isbn") String isbn){
        return repo.findByIsnb(isbn).orElseThrow(
                ()-> new WebApplicationException("Boludo!!!, Libro no encontrado", Response.Status.NOT_FOUND)
        );
    }

}
