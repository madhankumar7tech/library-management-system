package com.library.controller;

import com.library.model.BorrowRecord;
import com.library.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/borrows")
@CrossOrigin(origins = "*")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @GetMapping
    public ResponseEntity<List<BorrowRecord>> getAllBorrowRecords() {
        return ResponseEntity.ok(borrowService.getAllBorrowRecords());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<BorrowRecord>> getBorrowsByMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(borrowService.getBorrowRecordsByMember(memberId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<BorrowRecord>> getBorrowsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(borrowService.getBorrowRecordsByStatus(status));
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<BorrowRecord>> getOverdueRecords() {
        return ResponseEntity.ok(borrowService.getOverdueRecords());
    }

    @PostMapping("/borrow")
    public ResponseEntity<?> borrowBook(@RequestParam Long bookId, @RequestParam Long memberId) {
        try {
            BorrowRecord record = borrowService.borrowBook(bookId, memberId);
            return ResponseEntity.ok(record);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/return/{recordId}")
    public ResponseEntity<?> returnBook(@PathVariable Long recordId) {
        try {
            BorrowRecord record = borrowService.returnBook(recordId);
            return ResponseEntity.ok(record);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("active", borrowService.getActiveBorrowsCount());
        stats.put("overdue", borrowService.getOverdueBorrowsCount());
        return ResponseEntity.ok(stats);
    }
}