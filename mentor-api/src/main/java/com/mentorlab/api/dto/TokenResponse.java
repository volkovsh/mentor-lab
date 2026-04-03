package com.mentorlab.api.dto;

import lombok.Value;

@Value
public class TokenResponse {
    String token;
    String type;
}
