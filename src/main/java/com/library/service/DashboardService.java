package com.library.service;

import com.library.dto.DashboardResponse;
import com.library.repository.BookIssueRepository;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.util.AppConstants;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BookIssueRepository bookIssueRepository;

    public DashboardService(BookRepository bookRepository,
                            MemberRepository memberRepository,
                            BookIssueRepository bookIssueRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.bookIssueRepository = bookIssueRepository;
    }

    public DashboardResponse getStats() {
        long totalBooks = bookRepository.count();
        long issuedBooks = bookIssueRepository.countByStatus(AppConstants.STATUS_ISSUED);
        long totalMembers = memberRepository.count();

        return DashboardResponse.builder()
                .totalBooks(totalBooks)
                .availableBooks(totalBooks - issuedBooks)
                .issuedBooks(issuedBooks)
                .totalMembers(totalMembers)
                .build();
    }
}
