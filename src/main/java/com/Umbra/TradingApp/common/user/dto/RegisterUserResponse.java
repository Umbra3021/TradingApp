package com.Umbra.TradingApp.common.user.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterUserResponse {

    private String id;
    private String username;
    private String email;

}
