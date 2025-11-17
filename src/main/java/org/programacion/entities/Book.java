package org.programacion.entities;

import com.fasterxml.jackson.annotation.JsonAlias;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.wildfly.common.annotation.NotNull;

@Entity
@Getter
@Setter
public class Book extends PanacheEntity {

    //@Id
    @GeneratedValue
    public Long id;

    @NotBlank
    @Column(nullable = false, unique = true)
    public String isbn;

    @NotBlank
    @Column(nullable = false)
    public String title;

    @NotBlank
    @Column(nullable = false)
    public String author;

    @Min(0)
    @Column(name = "copies_total",nullable = false)
    @JsonAlias({"copiesTotal"})
    public Integer copiesTotal;

    @Min(0)
    @Column(name = "copies_aviable",nullable = false)
    @JsonAlias({"copiesAviable"})
    public Integer copiesAviable;

    @PrePersist @PreUpdate
    void validateCopies(){
        if(copiesAviable == null || copiesTotal == null)
            throw new IllegalArgumentException("Copias no pueden estar vacias, boludo!!!");
        if(copiesAviable < 0 || copiesAviable > copiesTotal)
            throw new IllegalArgumentException("el numero de copias disponibles no es congruente, pelotudo!!!!");
    }
}
