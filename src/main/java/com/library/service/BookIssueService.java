package com.library.service;

import com.library.dto.BookIssueRequest;
import com.library.dto.BookIssueResponse;
import com.library.entity.Book;
import com.library.entity.BookIssue;
import com.library.entity.Member;
import com.library.exception.BadRequestException;
import com.library.exception.ResourceNotFoundException;
import com.library.repository.BookIssueRepository;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.util.AppConstants;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookIssueService {

    private final BookIssueRepository bookIssueRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public BookIssueService(BookIssueRepository bookIssueRepository,
                            BookRepository bookRepository,
                            MemberRepository memberRepository) {
        this.bookIssueRepository = bookIssueRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    @Transactional
    public BookIssueResponse issueBook(BookIssueRequest request) {
        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + request.getBookId()));

        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + request.getMemberId()));

        if (book.getAvailableCopies() <= 0) {
            throw new BadRequestException("No copies available for book: " + book.getTitle());
        }

        boolean alreadyIssued = bookIssueRepository.existsByBookIdAndMemberIdAndStatus(
                book.getId(), member.getId(), AppConstants.STATUS_ISSUED);
        if (alreadyIssued) {
            throw new BadRequestException("This book is already issued to this member and not returned yet");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        BookIssue issue = new BookIssue();
        issue.setBook(book);
        issue.setMember(member);
        issue.setIssueDate(LocalDate.now());
        issue.setDueDate(LocalDate.now().plusDays(AppConstants.ISSUE_DURATION_DAYS));
        issue.setStatus(AppConstants.STATUS_ISSUED);

        BookIssue saved = bookIssueRepository.save(issue);
        return mapToResponse(saved);
    }

    @Transactional
    public BookIssueResponse returnBook(Long issueId) {
        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new ResourceNotFoundException("Issue record not found with id: " + issueId));

        if (AppConstants.STATUS_RETURNED.equals(issue.getStatus())) {
            throw new BadRequestException("This book has already been returned");
        }

        issue.setReturnDate(LocalDate.now());
        issue.setStatus(AppConstants.STATUS_RETURNED);

        Book book = issue.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        BookIssue updated = bookIssueRepository.save(issue);
        return mapToResponse(updated);
    }

    public List<BookIssueResponse> getAllIssues() {
        return bookIssueRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<BookIssueResponse> getIssuesByMember(Long memberId) {
        if (!memberRepository.existsById(memberId)) {
            throw new ResourceNotFoundException("Member not found with id: " + memberId);
        }
        return bookIssueRepository.findByMemberId(memberId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private BookIssueResponse mapToResponse(BookIssue issue) {
        return BookIssueResponse.builder()
                .id(issue.getId())
                .bookId(issue.getBook().getId())
                .bookTitle(issue.getBook().getTitle())
                .memberId(issue.getMember().getId())
                .memberName(issue.getMember().getName())
                .issueDate(issue.getIssueDate())
                .dueDate(issue.getDueDate())
                .returnDate(issue.getReturnDate())
                .status(issue.getStatus())
                .build();
    }
}
