package com.training.controllers;

import com.training.dto.BookDTO;
import com.training.exceptions.BookNotFoundException;
import com.training.model.Book;
import com.training.service.BookService;
import com.training.utility.BookUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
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
//    @RequestMapping(value = "/getbook" , method = RequestMethod.GET)
//    public ModelAndView bookById(@RequestParam("id") Integer bookId) throws BookNotFoundException {
//        BookDTO bookDTO = bookService.bookById(bookId);
//
//        ModelAndView mv = new ModelAndView();
//
//        mv.addObject("bookModel" , BookUtility.convertBookDTOToBook(bookDTO));
//        mv.setViewName("bookdetails");
//        return mv;
//
//    }
    // Load book form to pass book id as http post method
    // http://localhost:8080/<appname>/bookapp/getbookform
    @GetMapping("/getbookform")
    public ModelAndView showBookForm() {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("getbookform"); // name of the JSP page to display
        return mv;
    }

    // This method will be called when getbookform form will be submitted
    @RequestMapping(value = "/getbook", method = RequestMethod.POST)
    public ModelAndView bookByIdUsingForm(@ModelAttribute("bookId") Integer bookId) {
        BookDTO bdto = null;
        Book bok = null;
        String errorMsg = null;
        try {
            bdto = bookService.bookById(bookId);
            bok = BookUtility.convertBookDTOToBook(bdto);// Utility methods to convert dto Book to model
        } catch (BookNotFoundException e) {
            errorMsg = e.getMessage();
        }

        ModelAndView mv = new ModelAndView();
        if (bdto != null) {
            mv.addObject("book", bok);// setting data model
            mv.setViewName("getbookform"); // name of the jsp is greeting.jsp
        } else {
            mv.addObject("errorMsg", errorMsg);
            mv.setViewName("errormsg"); // name of the jsp is errormsg.jsp
        }
        return mv;
    }


}