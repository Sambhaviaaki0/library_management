package com.library.controller;

import com.library.dto.BookIssueRequest;
import com.library.dto.BookIssueResponse;
import com.library.service.BookIssueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/issues")
public class BookIssueController {

    private final BookIssueService bookIssueService;

    public BookIssueController(BookIssueService bookIssueService) {
        this.bookIssueService = bookIssueService;
    }

    @PostMapping
    public ResponseEntity<BookIssueResponse> issueBook(@Valid @RequestBody BookIssueRequest request) {
        return new ResponseEntity<>(bookIssueService.issueBook(request), HttpStatus.CREATED);
    }

    @PutMapping("/return/{issueId}")
    public ResponseEntity<BookIssueResponse> returnBook(@PathVariable Long issueId) {
        return ResponseEntity.ok(bookIssueService.returnBook(issueId));
    }

    @GetMapping
    public ResponseEntity<List<BookIssueResponse>> getAllIssues() {
        return ResponseEntity.ok(bookIssueService.getAllIssues());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<BookIssueResponse>> getIssuesByMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(bookIssueService.getIssuesByMember(memberId));
    }
}
