package com.training.service;

import com.training.dto.BookDTO;
import com.training.exceptions.BookNotFoundException;

import java.util.List;

public interface BookService {
    // Create
    public BookDTO addBook(BookDTO bookDTO);

    // Retrieve by Id
    public BookDTO bookById(Integer bookId)  throws BookNotFoundException;

    // Retrieve by bookName
    public BookDTO bookByName(String bookName) throws BookNotFoundException;

    // Retrieve By publisher
    public List<BookDTO> bookByPublisher(String publisher) throws BookNotFoundException;

    // All Books
    public List<BookDTO> books() throws BookNotFoundException;

    // Delete by bookId
    public String deleteById(Integer bookId) throws BookNotFoundException;

    // Delete by name
    public String deleteByBookName(String bookName) throws BookNotFoundException;

    // Update Book
    public BookDTO updateBook(BookDTO bookDTO);
}
