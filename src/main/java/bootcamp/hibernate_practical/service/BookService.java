package bootcamp.hibernate_practical.service;

import bootcamp.hibernate_practical.dto.BookResponse;
import bootcamp.hibernate_practical.dto.CreateBookRequest;
import bootcamp.hibernate_practical.dto.UpdateBookRequest;
import bootcamp.hibernate_practical.entity.Book;
import bootcamp.hibernate_practical.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookResponse createBook(CreateBookRequest request) {
        Book book = new Book(
                request.getTitle(),
                request.getAuthor(),
                request.getGenre(),
                request.getPublicationYear(),
                true
        );
        Book savedBook = bookRepository.save(book);
        // convert book object to BookResponse DTO
        return mapToResponse(savedBook);
    }

    public List<BookResponse> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        List<BookResponse> responses = new ArrayList<>();
        for (Book i : books) {
            responses.add(mapToResponse(i));
        }
        return responses;
    }

    public BookResponse getBookById(Long id) {
        Optional<Book> bookOptional = bookRepository.findById(id);
        if (!(bookOptional.isPresent())) {
            throw new RuntimeException("Book not found");
        } else {
            return mapToResponse(bookOptional.get());
        }
    }

    public BookResponse updateBook(Long id, UpdateBookRequest request) {
        Optional<Book> bookOptional = bookRepository.findById(id);
        if (!(bookOptional.isPresent())) {
            throw new RuntimeException("Book not found");
        } else {
            Book book = bookOptional.get();
            book.setTitle(request.getTitle());
            book.setAuthor(request.getAuthor());
            book.setGenre(request.getGenre());
            book.setPublicationYear(request.getPublicationYear());
            book.setAvailable(request.isAvailable());
            Book savedBook = bookRepository.save(book);
            return mapToResponse(savedBook);
        }
    }

    public void deleteBook(Long id) {
        Optional <Book> bookOptional = bookRepository.findById(id);
        if (!(bookOptional.isPresent())) {
            throw new RuntimeException("Book not found");
        } else {
            bookRepository.deleteById(id);
        }
    }

    public List<BookResponse> findByAuthor(String author) {
        List<Book> books = bookRepository.findByAuthor(author);
        List<BookResponse> responses = new ArrayList<>();
        for (Book i : books) {
            responses.add(mapToResponse(i));
        }
        return responses;
    }

    public List<BookResponse> findAvailableBooks(){
        List<Book> books = bookRepository.findByAvailableTrue();
        List<BookResponse> responses = new ArrayList<>();
        for (Book i : books) {
            responses.add(mapToResponse(i));
        }
        return responses;
    }

    private BookResponse mapToResponse(Book book) {
        BookResponse response = new BookResponse(book.getId(), book.getTitle(), book.getAuthor(), book.getGenre(), book.getPublicationYear(), book.isAvailable());
        return response;
    }
}
