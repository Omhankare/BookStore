package com.fullStack.bookStore.service;

import com.fullStack.bookStore.entity.Book;
import com.fullStack.bookStore.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bRepo;

    public void save(Book b) {
        bRepo.save(b);
    }

    public List<Book> getAllBook() {
        return bRepo.findAll();
    }

    public Book getBookById(Integer id) {
        return bRepo.findById(id).get();
    }

    public void deleteById(Integer id) {
        bRepo.deleteById(id);
    }
}