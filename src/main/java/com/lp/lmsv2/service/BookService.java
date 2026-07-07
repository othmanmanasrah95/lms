package com.lp.lmsv2.service;


import com.lp.lmsv2.entity.Author;
import com.lp.lmsv2.entity.Book;
import com.lp.lmsv2.entity.Category;
import com.lp.lmsv2.exception.ResourceNotFoundException;
import com.lp.lmsv2.repository.AuthorRepository;
import com.lp.lmsv2.repository.BookRepository;
import com.lp.lmsv2.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;

    public BookService(BookRepository bookRepository,
                       AuthorRepository authorRepository,
                       CategoryRepository categoryRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
    }

    public Book createBook(Book book) {
        Author author = getAuthorFromBook(book);
        Category category = getCategoryFromBook(book);

        book.setAuthor(author);
        book.setCategory(category);

        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    public Book updateBook(Long id, Book bookDetails) {
        Book existingBook = getBookById(id);

        existingBook.setTitle(bookDetails.getTitle());
        existingBook.setIsbn(bookDetails.getIsbn());

        if (bookDetails.getAuthor() != null && bookDetails.getAuthor().getId() != null) {
            Author author = authorRepository.findById(bookDetails.getAuthor().getId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Author not found with id: " + bookDetails.getAuthor().getId()
                    ));

            existingBook.setAuthor(author);
        }

        if (bookDetails.getCategory() != null && bookDetails.getCategory().getId() != null) {
            Category category = categoryRepository.findById(bookDetails.getCategory().getId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Category not found with id: " + bookDetails.getCategory().getId()
                    ));

            existingBook.setCategory(category);
        }

        return bookRepository.save(existingBook);
    }

    public void deleteBook(Long id) {
        Book existingBook = getBookById(id);
        bookRepository.delete(existingBook);
    }

    private Author getAuthorFromBook(Book book) {
        if (book.getAuthor() == null || book.getAuthor().getId() == null) {
            throw new ResourceNotFoundException("Author id is required");
        }

        return authorRepository.findById(book.getAuthor().getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Author not found with id: " + book.getAuthor().getId()
                ));
    }

    private Category getCategoryFromBook(Book book) {
        if (book.getCategory() == null || book.getCategory().getId() == null) {
            throw new ResourceNotFoundException("Category id is required");
        }

        return categoryRepository.findById(book.getCategory().getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + book.getCategory().getId()
                ));
    }

}