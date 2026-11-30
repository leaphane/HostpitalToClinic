package com.hospital.HospitalToClinic.exeptions;
import com.hospital.HospitalToClinic.Alerts.NotificationService;
import com.hospital.HospitalToClinic.response.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.io.IOException;

@RestControllerAdvice
public class ExceptionsHandler {

    @Autowired
    private NotificationService notif;

    @ExceptionHandler(UserNotFoundException.class)
    public Response<String> categoryNotFound(UserNotFoundException ex){

        return Response.error(404, ex.getMessage());

    }
    @ExceptionHandler(UserConflictException.class)
    public ResponseEntity<Response<String>> conflictingCategory(UserConflictException ex){
        return ResponseEntity.status(409).body(Response.error(409, ex.getMessage()));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Response<Void>> handleBadCredentials(BadCredentialsException ex) {

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Response.error(401, ex.getMessage()));
    }
    @ExceptionHandler(IOException.class)
    public ResponseEntity<Response<Void>> handleIOException(IOException ex){
        return ResponseEntity.status(503).body(Response.error(503, ex.getMessage()));
        //send to queue
    }
    @ExceptionHandler(HttpClientErrorException.Forbidden.class)
    public Response<Void> handle(HttpClientErrorException.Forbidden ex){
        notif.sendNotification("Errors", ex.getMessage());
        return Response.error(403, ex.getMessage());

    }

}