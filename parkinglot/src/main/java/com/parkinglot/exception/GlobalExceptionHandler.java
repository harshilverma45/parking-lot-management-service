package com.parkinglot.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<ApiError> buildError(
            Exception ex, HttpServletRequest req,
            HttpStatus status, ErrorCode code
    ) {
        log.error("Exception occurred: {}", ex.getMessage());

        ApiError error = new ApiError(
                status.value(),
                status.getReasonPhrase(),
                code,
                ex.getMessage(),
                req.getRequestURI()
        );

        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(ParkingFullException.class)
    public ResponseEntity<ApiError> parkingFull(ParkingFullException ex, HttpServletRequest req) {
        return buildError(ex, req, HttpStatus.CONFLICT, ErrorCode.PARKING_FULL);
    }

    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<ApiError> ticketError(TicketNotFoundException ex, HttpServletRequest req) {
        return buildError(ex, req, HttpStatus.NOT_FOUND, ErrorCode.TICKET_NOT_FOUND);
    }

    @ExceptionHandler(VehicleNotAllowedException.class)
    public ResponseEntity<ApiError> vehicleError(VehicleNotAllowedException ex, HttpServletRequest req) {
        return buildError(ex, req, HttpStatus.BAD_REQUEST, ErrorCode.VEHICLE_NOT_ALLOWED);
    }

    @ExceptionHandler(InvalidGateException.class)
    public ResponseEntity<ApiError> invalidGate(InvalidGateException ex, HttpServletRequest req) {
        return buildError(ex, req, HttpStatus.BAD_REQUEST, ErrorCode.INVALID_GATE);
    }

    @ExceptionHandler(TicketAlreadyClosedException.class)
    public ResponseEntity<ApiError> ticketAlreadyClosed(TicketAlreadyClosedException ex, HttpServletRequest req) {
        return buildError(ex, req, HttpStatus.BAD_REQUEST, ErrorCode.TICKET_ALREADY_CLOSED);
    }

    @ExceptionHandler(PaymentFailedException.class)
    public ResponseEntity<ApiError> paymentFailed(PaymentFailedException ex, HttpServletRequest req) {
        return buildError(ex, req, HttpStatus.PAYMENT_REQUIRED, ErrorCode.PAYMENT_FAILED);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> genericError(Exception ex, HttpServletRequest req) {
        return buildError(ex, req, HttpStatus.INTERNAL_SERVER_ERROR, ErrorCode.INTERNAL_ERROR);
    }
}
