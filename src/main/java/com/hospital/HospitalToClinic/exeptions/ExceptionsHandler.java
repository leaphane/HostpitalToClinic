package com.hospital.HospitalToClinic.exeptions;
import com.hospital.HospitalToClinic.response.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ExceptionsHandler {

    @ExceptionHandler(NotFoundException.class)
    public Response<String> categoryNotFound(NotFoundException ex){

        return Response.error(404, ex.getMessage());

    }
    @ExceptionHandler(ConflictException.class)
    public Response<String> conflictingCategory(ConflictException ex){
        return Response.error(409, ex.getMessage());
    }

}