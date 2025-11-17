package org.programacion.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.programacion.entities.Book;
import org.programacion.repositories.BookRepository;

@ApplicationScoped
public class BookService {

    private final BookRepository repo;

    public BookService (BookRepository repo){
        this.repo = repo;
    }

    @Transactional
    public Book create(Book b){
        if(repo.findByIsnb(b.isbn).isPresent()){
            throw new WebApplicationException("ISBN duplicado", Response.Status.CONFLICT);
        }
        if(b.copiesAviable == null)b.copiesAviable = b.copiesTotal;
        repo.persist(b);
        return b;
    }

    public Book getOr404(Long id){
        return repo.findByIdOptional(id).orElseThrow(()-> new WebApplicationException("Libro no encontrado", Response.Status.NOT_FOUND));
    }

    @Transactional
    public Book update(Long id, Book p){
        Book b = getOr404(id);
        if (p.title != null)b.title = p.title;
        if (p.author != null)b.author = p.author;
        if (p.copiesTotal != null){
            b.copiesTotal = p.copiesTotal;
            if(b.copiesAviable > b.copiesTotal){
                throw new WebApplicationException("Copias disponibles supera el numero de copias totales, PELOTUDOOOO!!!", Response.Status.BAD_REQUEST);
            }
        }
        if (p.copiesAviable != null)b.copiesAviable = p.copiesAviable;
        return b;
    }

    @Transactional
    public void delete(Long id){
        Book b = getOr404(id);
        repo.delete(b);
    }

    @Transactional
    public Book reserve (Long id){
        Book b = getOr404(id);
        if(b.copiesAviable <= 0){
            throw new WebApplicationException("Sin stock disponible", Response.Status.CONFLICT);
        }
        b.copiesAviable-=1;
        return b;
    }

    @Transactional
    public Book release(Long id){
        Book b = getOr404(id);
        if(b.copiesAviable >= b.copiesTotal){
            throw new WebApplicationException("Devolucion invalida, pelotudo (excede el total)", Response.Status.CONFLICT);
        }
        b.copiesAviable+=1;
        return b;

    }
}
