package com.library.libraryapp.controller;

import com.library.libraryapp.dto.BookDTO;
import com.library.libraryapp.entity.Book;
import com.library.libraryapp.service.BookService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/books")
@AllArgsConstructor
public class BookController {

    private static final Logger logger = LoggerFactory.getLogger(BookController.class);

    private BookService bookService;

    @PostMapping("addBook")
    public ResponseEntity<BookDTO> addBook(@RequestBody @Valid BookDTO bookDTO){
        logger.info("Adding a book...");
        BookDTO savedBookDTO = bookService.addBook(bookDTO);
        logger.info("Returning ResponseEntity");
        return new ResponseEntity<>(savedBookDTO, HttpStatus.CREATED);
    }

    @GetMapping("listAll")
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        logger.info("Listing all Books");
        List<BookDTO> allBooks = bookService.getAllBooks();

        return new ResponseEntity<>(allBooks,HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable("id") Long bookId){
        logger.info("Getting Book by Id: {}" ,bookId);
        BookDTO bookDTO = bookService.getBookById(bookId);

        return new ResponseEntity<>(bookDTO, HttpStatus.OK);
    }

    @PatchMapping("updateBook/{id}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable Long id,@RequestBody BookDTO bookDTO) {
        logger.info("Setting id to the book");
        bookDTO.setId(id);
        logger.info("Updating the book {}",id);
        BookDTO updateBook = bookService.updateBook(bookDTO);

        return new ResponseEntity<>(updateBook, HttpStatus.OK);
    }

    @DeleteMapping("deleteBook/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id,@RequestHeader(value = "Authorization") String token) {
        if(token != null && !token.equals("qamil"))
            return new ResponseEntity<>("Unauthorized: invalid token",HttpStatus.UNAUTHORIZED);

        logger.info("Request to delete book: {}" ,id);
        bookService.deleteBook(id);

        return new ResponseEntity<>("Book successfully deleted.", HttpStatus.OK);
    }

    @GetMapping("search-title")
    public ResponseEntity<List<BookDTO>> searchBooksByTitle(@RequestParam String title) {
        logger.info("Searching book by title");
        List<BookDTO> books = bookService.findBooksByTitle(title);

        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @GetMapping("search-title-author")
    public ResponseEntity<List<BookDTO>> searchBooksByTitleAndAuthor(@RequestParam String title,
                                                                     @RequestParam String author) {
        logger.info("Searching book by title and author");
        List<BookDTO> books = bookService.findBooksByTitleAndAuthor(title, author);

        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @GetMapping("search")
    public ResponseEntity<List<BookDTO>> searchBooks(@RequestParam(required = false) String title,
                                                     @RequestParam(required = false) String author,
                                                     @RequestParam(required = false) String isbn,
                                                     @RequestParam(required = false) String barcodeNumber){
        logger.info("Searching for a book");
        List<BookDTO> books = bookService.findBooksByCriteria(title, author, isbn, barcodeNumber);

        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @GetMapping("totalNoOfCopies")
    public ResponseEntity<Integer> searchTotalNoOfCopies(){
        Integer total = bookService.selectTotalNoOfCopies();

        return new ResponseEntity<>(total,HttpStatus.OK);
    }
}
