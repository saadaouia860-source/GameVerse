package com.gameverse.exception;
import java.util.*;import java.util.stream.Collectors;import org.springframework.dao.DataIntegrityViolationException;import org.springframework.http.*;import org.springframework.security.authentication.BadCredentialsException;import org.springframework.web.bind.MethodArgumentNotValidException;import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;import jakarta.servlet.http.HttpServletRequest;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<?> validation(MethodArgumentNotValidException ex){var errors=ex.getBindingResult().getFieldErrors().stream().collect(Collectors.toMap(e->e.getField(),e->e.getDefaultMessage(),(a,b)->a));return ResponseEntity.badRequest().body(Map.of("error","Validation failed","details",errors));}
 @ExceptionHandler(BadCredentialsException.class) ResponseEntity<?> credentials(){return ResponseEntity.status(401).body(Map.of("error","Invalid email or password"));}
 @ExceptionHandler(ResponseStatusException.class) ResponseEntity<?> status(ResponseStatusException ex){return ResponseEntity.status(ex.getStatusCode()).body(Map.of("error",ex.getReason()==null?"Request failed":ex.getReason()));}
 @ExceptionHandler(DataIntegrityViolationException.class) ResponseEntity<?> conflict(){return ResponseEntity.status(409).body(Map.of("error","A record with the same unique value already exists"));}
 @ExceptionHandler(Exception.class) ResponseEntity<?> unexpected(Exception ex,HttpServletRequest req){return ResponseEntity.status(500).body(Map.of("error","An unexpected server error occurred","path",req.getRequestURI()));}
}