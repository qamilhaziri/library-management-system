package com.library.libraryapp.repository;

import com.library.libraryapp.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByTitleContainingIgnoreCase(String title);

    List<Book> findByTitleAndAuthor(String title, String author);

    @Query("Select sum(noOfAvailableCopies) from Book")
    Integer findSumnoOfAvailableCopies();
}
