package com.training.controllers;

import com.training.dto.BookDTO;
import com.training.model.Book;
import com.training.service.BookService;
import com.training.utility.BookUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/bookapp")
public class BookController {

    @Autowired
    private BookService bookService;
    //HTTP Get Method will be handled by loadBookFormPage method
    //http://localhost:8080/springwebmvcannotationexample/bookapp/bookdetailsform
    // Load Book Details form
    @RequestMapping(value = "/bookdetailsform", method = RequestMethod.GET)
    public ModelAndView loadBookFormPage(){
        ModelAndView mav = new ModelAndView();
        mav.setViewName("bookform");
        return mav;
    }

    // Create
    @RequestMapping(value = "/createbook", method = RequestMethod.POST)
    public ModelAndView addBook(@ModelAttribute Book book) {
        // converting book model to dto
        BookDTO bookDTO = BookUtility.convertBookToBookDTO(book);
        // Sending data to DB
        BookDTO bokDTO = bookService.addBook(bookDTO);

        ModelAndView mv = new ModelAndView();
        //// converting book dto to model and setting model in ModelAndView
        mv.addObject("bookModel", BookUtility.convertBookDTOToBook(bokDTO));
        mv.setViewName("bookdetails"); // setting view name or jsp name
        return mv;
    }
    @RequestMapping(value = "/boo" , method = RequestMethod.GET)
    public ModelAndView retrieveBook(@ModelAttribute Book book){

    }


}