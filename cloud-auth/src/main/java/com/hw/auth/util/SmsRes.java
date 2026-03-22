package com.hw.auth.util;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class SmsRes {

    @JsonProperty("status")
    private String status;

    @JsonProperty("send_id")
    private String sendId;

    @JsonProperty("fee")
    private Integer fee;

}
