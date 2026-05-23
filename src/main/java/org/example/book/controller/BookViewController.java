package org.example.book.controller;

import org.example.book.model.Book;
import org.example.book.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookViewController {
    private final BookService bookService;

    public BookViewController(BookService bookService) {
        this.bookService = bookService;
    }
    //Hamma kitoblarni ro'yhatini ko'rsatish sahifasi
    @GetMapping
    public String viewBooks(Model model) {
        model.addAttribute("books",bookService.getAllBooks());
        return "books-list";//HTML fayl-nomi (books-list.html)
    }
    //2.Yangi kitob qo'shish formasini ko'rsatish
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";//HTML -fayl nomi add-book html

    }
    //Formatdan kelgan ma'lumotlarni saqlash va ro'yhatga  qaytish
    @PostMapping("/save")
    public String saveBook (@ModelAttribute("book") Book book) {
        bookService.saveBook(book);
        return "redirect:/books";//Saqlab bo'lingach .ro'yxatga qaytaradi
    }
    //Kitobni o'chirish
    //4.Kitobni o'chirish
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}
