package com.lp.lmsv2.service;


import com.lp.lmsv2.entity.Book;
import com.lp.lmsv2.entity.Borrower;
import com.lp.lmsv2.exception.ResourceNotFoundException;
import com.lp.lmsv2.repository.BookRepository;
import com.lp.lmsv2.repository.BorrowerRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BorrowerService {

    private final BorrowerRepository borrowerRepository;
    private final BookRepository bookRepository;

    public BorrowerService(
            BorrowerRepository borrowerRepository,
            BookRepository bookRepository
    ) {
        this.borrowerRepository = borrowerRepository;
        this.bookRepository = bookRepository;
    }

    public Borrower createBorrower(Borrower borrower) {
        List<Book> books = getBooksFromBorrower(borrower);
        borrower.setBorrowedBooks(books);

        return borrowerRepository.save(borrower);
    }

    public List<Borrower> getAllBorrowers() {
        return borrowerRepository.findAll();
    }

    public Borrower getBorrowerById(Long id) {
        return borrowerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Borrower not found with id: " + id));
    }

    public Borrower updateBorrower(Long id, Borrower borrowerDetails) {
        Borrower existingBorrower = getBorrowerById(id);

        existingBorrower.setName(borrowerDetails.getName());
        existingBorrower.setEmail(borrowerDetails.getEmail());

        if (borrowerDetails.getBorrowedBooks() != null) {
            List<Book> books = getBooksFromBorrower(borrowerDetails);
            existingBorrower.setBorrowedBooks(books);
        }

        return borrowerRepository.save(existingBorrower);
    }

    public void deleteBorrower(Long id) {
        Borrower existingBorrower = getBorrowerById(id);
        borrowerRepository.delete(existingBorrower);
    }

    private List<Book> getBooksFromBorrower(Borrower borrower) {
        List<Book> borrowedBooks = borrower.getBorrowedBooks();

        if (borrowedBooks == null || borrowedBooks.isEmpty()) {
            return new ArrayList<>();
        }

        List<Book> booksFromDatabase = new ArrayList<>();

        for (Book book : borrowedBooks) {
            if (book.getId() == null) {
                throw new ResourceNotFoundException("Book id is required");
            }

            Book existingBook = bookRepository.findById(book.getId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Book not found with id: " + book.getId()
                    ));

            booksFromDatabase.add(existingBook);
        }

        return booksFromDatabase;
    }
}
