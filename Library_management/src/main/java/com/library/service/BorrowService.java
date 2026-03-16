package com.library.service;

import com.library.model.Book;
import com.library.model.BorrowRecord;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.BorrowRecordRepository;
import com.library.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BorrowService {

    private static final double FINE_PER_DAY = 2.0;

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    public List<BorrowRecord> getAllBorrowRecords() {
        return borrowRecordRepository.findAll();
    }

    public List<BorrowRecord> getBorrowRecordsByMember(Long memberId) {
        return borrowRecordRepository.findByMemberId(memberId);
    }

    public List<BorrowRecord> getBorrowRecordsByStatus(String status) {
        return borrowRecordRepository.findByStatus(status);
    }

    public List<BorrowRecord> getOverdueRecords() {
        List<BorrowRecord> records = borrowRecordRepository.findOverdueRecords();
        records.forEach(r -> r.setStatus("OVERDUE"));
        borrowRecordRepository.saveAll(records);
        return records;
    }

    @Transactional
    public BorrowRecord borrowBook(Long bookId, Long memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + bookId));

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + memberId));

        if (!"ACTIVE".equals(member.getMembershipStatus())) {
            throw new RuntimeException("Member account is not active");
        }

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No copies available for this book");
        }

        // Check if member already borrowed this book
        List<BorrowRecord> existing = borrowRecordRepository.findActiveBorrowsByMember(memberId);
        boolean alreadyBorrowed = existing.stream()
                .anyMatch(r -> r.getBook().getId().equals(bookId));
        if (alreadyBorrowed) {
            throw new RuntimeException("Member has already borrowed this book");
        }

        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setMember(member);
        record.setBorrowDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(14));
        record.setStatus("BORROWED");
        record.setFineAmount(0.0);

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        return borrowRecordRepository.save(record);
    }

    @Transactional
    public BorrowRecord returnBook(Long recordId) {
        BorrowRecord record = borrowRecordRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Borrow record not found with id: " + recordId));

        if ("RETURNED".equals(record.getStatus())) {
            throw new RuntimeException("Book has already been returned");
        }

        LocalDate returnDate = LocalDate.now();
        record.setReturnDate(returnDate);
        record.setStatus("RETURNED");

        // Calculate fine if overdue
        if (returnDate.isAfter(record.getDueDate())) {
            long daysLate = ChronoUnit.DAYS.between(record.getDueDate(), returnDate);
            record.setFineAmount(daysLate * FINE_PER_DAY);
        }

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return borrowRecordRepository.save(record);
    }

    public long getActiveBorrowsCount() {
        return borrowRecordRepository.countByStatus("BORROWED");
    }

    public long getOverdueBorrowsCount() {
        return borrowRecordRepository.findOverdueRecords().size();
    }
}