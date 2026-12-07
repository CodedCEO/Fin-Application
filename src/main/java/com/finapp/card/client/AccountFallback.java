package com.finapp.card.client;

import com.finapp.card.dto.AccountsDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class AccountFallback  implements AccountsFeignClient{
    @Override
    public ResponseEntity<AccountsDto> fetchAccountDetails(Long accountNumber) {
        return null;
    }

    @Override
    public ResponseEntity<AccountsDto> fetchAccountByEmail(String email) {
        return null;
    }

    @Override
    public ResponseEntity<Void> transfer(Long sourceAccount, Long destinationAccount, BigDecimal amount) {
        return null;
    }

    @Override
    public String getdata() {
        return "Get Data API Not Available At The Moment";
    }
}
