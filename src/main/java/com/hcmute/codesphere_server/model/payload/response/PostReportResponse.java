package com.hcmute.codesphere_server.model.payload.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostReportResponse {
    private Long id;
    private Long reporterId;
    private String reporterUsername;
    private String reporterAvatar;
    private String reasonCode;
    private String reasonDetail;
    private Instant createdAt;
}
