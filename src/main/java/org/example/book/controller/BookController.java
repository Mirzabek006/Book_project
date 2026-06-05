package org.example.book.controller;

import org.example.book.model.Book;
import org.example.book.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    @GetMapping("registeruser")
    public String registerUser(){
        return "registeruser";
    }
        @GetMapping("/register")
        public String registerPage(){
        return "register";
        }
    //Hamma kitoblarni olish
    @GetMapping
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }
    //Id bo'yicha kitobni topish
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id){
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    //Yangi Kitob qo'shish
    @PostMapping
    public Book createBook(@RequestBody Book book){
        return  bookService.saveBook(book);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
