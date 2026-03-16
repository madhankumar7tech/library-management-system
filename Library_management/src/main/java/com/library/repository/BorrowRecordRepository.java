package com.library.repository;

import com.library.model.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {

    List<BorrowRecord> findByMemberId(Long memberId);

    List<BorrowRecord> findByBookId(Long bookId);

    List<BorrowRecord> findByStatus(String status);

    @Query("SELECT br FROM BorrowRecord br WHERE br.member.id = :memberId AND br.status = 'BORROWED'")
    List<BorrowRecord> findActiveBorrowsByMember(@Param("memberId") Long memberId);

    @Query("SELECT br FROM BorrowRecord br WHERE br.book.id = :bookId AND br.status = 'BORROWED'")
    List<BorrowRecord> findActiveBorrowsByBook(@Param("bookId") Long bookId);

    long countByStatus(String status);

    @Query("SELECT br FROM BorrowRecord br WHERE br.dueDate < CURRENT_DATE AND br.status = 'BORROWED'")
    List<BorrowRecord> findOverdueRecords();
}