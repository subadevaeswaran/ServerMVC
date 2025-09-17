package com.training.service;

import com.training.dao.BookDAO;
import com.training.dto.BookDTO;
import com.training.exceptions.BookNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookDAO bookDAO;

    @Override
    public BookDTO addBook(BookDTO bookDTO) {

        return bookDAO.addBook(bookDTO);
    }

    @Override
    public BookDTO bookById(Integer bookId) throws BookNotFoundException {
        return bookDAO.bookById(bookId);
    }

    @Override
    public BookDTO bookByName(String bookName) throws BookNotFoundException {
        return bookDAO.bookByName(bookName);
    }

    @Override
    public List<BookDTO> bookByPublisher(String publisher) throws BookNotFoundException {
        return bookDAO.bookByPublisher(publisher);
    }

    @Override
    public List<BookDTO> books() throws BookNotFoundException{
        return bookDAO.books();
    }

    @Override
    public String deleteById(Integer bookId) throws BookNotFoundException {
        return bookDAO.deleteById(bookId);
    }

    @Override
    public String deleteByBookName(String bookName) throws BookNotFoundException {
        return bookDAO.deleteByBookName(bookName);
    }

    @Override
    public BookDTO updateBook(BookDTO bookDTO) {
        // TODO Auto-generated method stub
        return null;
    }



}








