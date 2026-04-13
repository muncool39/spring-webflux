package com.example.my_webflux_server.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public record NotificationCrateDto(
        @NotBlank(message = "senderId는 필수입니다.")
        @Size(max = 3, message = "senderId는 3자 이하여야 합니다.")
        String senderId,

        @NotBlank(message = "title는 필수입니다.")
        @Size(max = 10, message = "title은 10자 이하여야 합니다.")
        String title,

        @NotBlank(message = "msg는 필수입니다.")
        @Size(max = 30, message = "msg는 30자 이하여야 합니다.")
        String msg
) {

}
