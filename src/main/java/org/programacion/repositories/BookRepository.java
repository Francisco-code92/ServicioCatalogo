package org.programacion.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.programacion.entities.Book;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class BookRepository implements PanacheRepository<Book> {

    public List<Book> findByTitleContainsIgnoreCase(String tilte){
        return list("LOWER(title) LIKE ?1", "%" + tilte.toLowerCase() + "%");
    }

    public Optional<Book> findByIsnb(String isbn){
        return find("isbn", isbn).firstResultOptional();
    }
}
