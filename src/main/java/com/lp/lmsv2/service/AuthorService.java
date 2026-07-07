package com.lp.lmsv2.service;

import com.lp.lmsv2.entity.Author;
import com.lp.lmsv2.exception.ResourceNotFoundException;

import com.lp.lmsv2.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.events.Event;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository){
        this.authorRepository = authorRepository;
    }

    public List<Author> getAllAuthors(){
        return authorRepository.findAll();
    }

    public Author getAuthorById(Long id) {
        return authorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));

    }

    public Author createAuthor(Author author){
        return authorRepository.save(author);
    }

    public Author updateAuthor(Long id, Author updatedAuthor){
        Author existingAuthor = getAuthorById(id);
        existingAuthor.setName(updatedAuthor.getName());
        existingAuthor.setBooks(updatedAuthor.getBooks());
        return authorRepository.save(existingAuthor);
    }

    public void deleteAuthor(Long id){
        Author author = getAuthorById(id);
        authorRepository.delete(author);
    }

}
