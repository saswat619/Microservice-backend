package com.example.travel360.service;

import com.example.travel360.dto.request.BookingCheckoutRequest;
import com.example.travel360.dto.response.BookingCheckoutResponse;

public interface CheckoutService {
    BookingCheckoutResponse checkout(BookingCheckoutRequest request, String userEmail);
}

