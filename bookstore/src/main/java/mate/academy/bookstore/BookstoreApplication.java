package mate.academy.bookstore;

import java.math.BigDecimal;
import mate.academy.bookstore.model.Book;
import mate.academy.bookstore.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookstoreApplication implements CommandLineRunner {

	private final BookRepository bookRepository;

	public BookstoreApplication(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(BookstoreApplication.class, args);
	}

	@Override
	public void run(String... args) {
		Book book = new Book();

		book.setTitle("Clean Code");
		book.setAuthor("Robert Martin");
		book.setIsbn("123456789");
		book.setPrice(BigDecimal.valueOf(45.99));

		bookRepository.save(book);
	}
}
