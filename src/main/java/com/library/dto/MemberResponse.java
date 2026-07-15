package com.library.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class MemberResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String department;
    private LocalDateTime createdAt;
}
