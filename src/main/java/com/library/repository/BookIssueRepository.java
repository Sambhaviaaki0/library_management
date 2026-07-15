package com.library.repository;

import com.library.entity.BookIssue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookIssueRepository extends JpaRepository<BookIssue, Long> {

    List<BookIssue> findByMemberId(Long memberId);

    boolean existsByBookIdAndMemberIdAndStatus(Long bookId, Long memberId, String status);

    long countByStatus(String status);
}
