package com.ep.payments.api;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface Payment {
	    Long getId();
	    String getReference();
	    BigDecimal getAmount();
	    String getCurrency();
	    LocalDateTime getPaymentDate();
	    String getStatus();
}
