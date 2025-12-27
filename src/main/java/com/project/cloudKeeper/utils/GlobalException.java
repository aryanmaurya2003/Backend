package com.project.cloudKeeper.utils;
import com.project.cloudKeeper.customException.AccountAlreadyExistException;
import com.project.cloudKeeper.customException.UserAlreadyExistException;
import com.project.cloudKeeper.record.ErrorDTO;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.ServletException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleUsernameNotFound(UsernameNotFoundException e) {
        return new ResponseEntity<>(new ErrorDTO("User not found: " + e.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorDTO> handleBadCredentials(BadCredentialsException e) {
        return new ResponseEntity<>(new ErrorDTO("Invalid username or password"), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorDTO> handleAuthentication(AuthenticationException e) {
        return new ResponseEntity<>(new ErrorDTO("Authentication failed: " + e.getMessage()), HttpStatus.UNAUTHORIZED);
    }

    // JWT Exceptions
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<ErrorDTO> handleExpiredJwt(ExpiredJwtException e) {
        return new ResponseEntity<>(new ErrorDTO("JWT token has expired"), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(MalformedJwtException.class)
    public ResponseEntity<ErrorDTO> handleMalformedJwt(MalformedJwtException e) {
        return new ResponseEntity<>(new ErrorDTO("Invalid JWT token format"), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(SignatureException.class)
    public ResponseEntity<ErrorDTO> handleJwtSignature(SignatureException e) {
        return new ResponseEntity<>(new ErrorDTO("Invalid JWT signature"), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ErrorDTO> handleJwt(JwtException e) {
        return new ResponseEntity<>(new ErrorDTO("JWT processing error: " + e.getMessage()), HttpStatus.UNAUTHORIZED);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleValidation(MethodArgumentNotValidException e) {
        return new ResponseEntity<>(new ErrorDTO( e.getBindingResult().getFieldError().getDefaultMessage()), HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(ServletException.class)
    public ResponseEntity<ErrorDTO> ServletException(ServletException e){
        return new ResponseEntity<>(new ErrorDTO(e.getMessage()), HttpStatus.BAD_REQUEST);

    }
    @ExceptionHandler(UserAlreadyExistException.class)
    public ResponseEntity<ErrorDTO> userAlreadyExistException(UserAlreadyExistException e){
        return new ResponseEntity<>(new ErrorDTO(e.getMessage()),HttpStatus.CONFLICT);
    }
    @ExceptionHandler(AccountAlreadyExistException.class)
    public ResponseEntity<ErrorDTO> accountAlreadyExistException(AccountAlreadyExistException e){
        return new ResponseEntity<>(new ErrorDTO(e.getMessage()),HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> handleGeneral(Exception e) {
        System.out.println("something went wrong "+e);
        return new ResponseEntity<>(new ErrorDTO("An unexpected error occurred: " + e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
