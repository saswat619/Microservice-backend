package com.example.travel360.dto.response;

public class BookingCheckoutResponse {
    private Long bookingId;
    private Long reservationId;
    private Long invoiceId;
    private Long paymentId;
    private String status;

    public BookingCheckoutResponse() {}

    public BookingCheckoutResponse(Long bookingId, Long reservationId, Long invoiceId, Long paymentId, String status) {
        this.bookingId = bookingId;
        this.reservationId = reservationId;
        this.invoiceId = invoiceId;
        this.paymentId = paymentId;
        this.status = status;
    }

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public Long getReservationId() { return reservationId; }
    public void setReservationId(Long reservationId) { this.reservationId = reservationId; }
    public Long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(Long invoiceId) { this.invoiceId = invoiceId; }
    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

