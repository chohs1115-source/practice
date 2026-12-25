package com.office.library.book.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("book/admin")
public class BookController {

	final private String CLASS_NAME = "[BookController] ";
	
	final private BookService bookService;
	
	@Autowired
	public BookController(BookService bookService) {
		this.bookService = bookService;
	}
	
	@GetMapping("/registerBookForm")
	public String registerBookForm() {
		System.out.println(CLASS_NAME.concat("registerBookForm()"));
		
		String nextPage = "admin/book/register_book_form";
		
		return nextPage;
		
	}
}
