package com.library.config;

import com.library.model.Book;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Override
    public void run(String... args) {
        // Sample Books
        if (bookRepository.count() == 0) {
            createBook("Clean Code", "Robert C. Martin", "978-0132350884", "Programming", "Prentice Hall", 2008, 5, "A handbook of agile software craftsmanship");
            createBook("The Pragmatic Programmer", "Andrew Hunt", "978-0135957059", "Programming", "Addison-Wesley", 2019, 3, "Journey to mastery");
            createBook("Design Patterns", "Gang of Four", "978-0201633610", "Software Engineering", "Addison-Wesley", 1994, 4, "Elements of reusable object-oriented software");
            createBook("Introduction to Algorithms", "Thomas Cormen", "978-0262033848", "Computer Science", "MIT Press", 2009, 6, "Comprehensive introduction to algorithms");
            createBook("The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565", "Fiction", "Scribner", 1925, 8, "A story of the fabulously wealthy Jay Gatsby");
            createBook("To Kill a Mockingbird", "Harper Lee", "978-0061935466", "Fiction", "HarperCollins", 1960, 7, "Pulitzer Prize winning novel");
            createBook("1984", "George Orwell", "978-0451524935", "Fiction", "Signet Classic", 1949, 6, "Dystopian social science fiction novel");
            createBook("Sapiens", "Yuval Noah Harari", "978-0062316097", "History", "Harper", 2011, 4, "A brief history of humankind");
        }

        // Sample Members
        if (memberRepository.count() == 0) {
            createMember("Alice Johnson", "alice@example.com", "9876543210", "123 Main St", "STUDENT", "ACTIVE");
            createMember("Bob Smith", "bob@example.com", "9876543211", "456 Oak Ave", "FACULTY", "ACTIVE");
            createMember("Carol White", "carol@example.com", "9876543212", "789 Pine Rd", "STUDENT", "ACTIVE");
            createMember("David Brown", "david@example.com", "9876543213", "321 Elm St", "PUBLIC", "ACTIVE");
            createMember("Eve Davis", "eve@example.com", "9876543214", "654 Maple Dr", "STUDENT", "INACTIVE");
        }
    }

    private void createBook(String title, String author, String isbn, String category,
                             String publisher, int year, int copies, String description) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setCategory(category);
        book.setPublisher(publisher);
        book.setPublishedYear(year);
        book.setTotalCopies(copies);
        book.setAvailableCopies(copies);
        book.setDescription(description);
        bookRepository.save(book);
    }

    private void createMember(String name, String email, String phone, String address,
                               String type, String status) {
        Member member = new Member();
        member.setName(name);
        member.setEmail(email);
        member.setPhone(phone);
        member.setAddress(address);
        member.setMemberType(type);
        member.setMembershipStatus(status);
        memberRepository.save(member);
    }
}