package com.library.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DashboardResponse {

    private long totalBooks;
    private long availableBooks;
    private long issuedBooks;
    private long totalMembers;
}
