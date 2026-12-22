package com.alessandromelo.exceptionhandler;

import com.alessandromelo.exception.customer.CpfAlreadyExistsException;
import com.alessandromelo.exception.customer.CustomerNotFoundException;
import com.alessandromelo.exception.customer.PhoneNumberAlreadyExistsException;
import com.alessandromelo.exception.global.EntityInUseException;
import com.alessandromelo.exception.product.*;
import com.alessandromelo.exception.sale.*;
import com.alessandromelo.exception.saleproduct.QuantityNotValidException;
import com.alessandromelo.exception.user.EmailAlreadyExistsException;
import com.alessandromelo.exception.user.EmailNotFoundException;
import com.alessandromelo.security.exception.InvalidRefreshTokenException;
import com.alessandromelo.security.exception.InvalidRoleException;
import com.alessandromelo.security.exception.JwtTokenWithInvalidFormatException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.stream.Collectors;


@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

//CUSTOMER:
    @ExceptionHandler(CustomerNotFoundException.class) //404
    public ResponseEntity<ApiError> handleCustomerNotFoundException(CustomerNotFoundException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.NOT_FOUND, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(CpfAlreadyExistsException.class) //409
    public ResponseEntity<ApiError> handleCpfAlreadyExistsException(CpfAlreadyExistsException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.CONFLICT, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(PhoneNumberAlreadyExistsException.class) //409
    public ResponseEntity<ApiError> handlePhoneNumberAlreadyExistsException(PhoneNumberAlreadyExistsException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.CONFLICT, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

//PRODUCT:
    @ExceptionHandler(ProductNotFoundException.class) //404
    public ResponseEntity<ApiError> handleProductNotFoundException(ProductNotFoundException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.NOT_FOUND, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(InvalidStockEntryValueException.class) //422 regra de negocio
    public ResponseEntity<ApiError> handleInvalidStockEntryValueException(InvalidStockEntryValueException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(ProductPriceInvalidException.class) //422 regra de negocio
    public ResponseEntity<ApiError> handleProductPriceInvalidException(ProductPriceInvalidException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(ProductQuantityExceedsStock.class) //422 regra de negocio
    public ResponseEntity<ApiError> handleProductQuantityExceedsStock(ProductQuantityExceedsStock exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(ProductStockInvalidException.class) //422 regra de negocio
    public ResponseEntity<ApiError> handleProductStockInvalidException(ProductStockInvalidException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(StockEntryLimitExceededException.class) //422 regra de negocio
    public ResponseEntity<ApiError> handleStockEntryLimitExceededException(StockEntryLimitExceededException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

//USER:
    @ExceptionHandler(EmailNotFoundException.class) //404
    public ResponseEntity<ApiError> handleEmailNotFoundException(EmailNotFoundException exception,
                                                                 HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.NOT_FOUND, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class) //409
    public ResponseEntity<ApiError> handleEmailAlreadyExistsException(EmailAlreadyExistsException exception,
                                                                 HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.CONFLICT, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }


//SALE:
    @ExceptionHandler(SaleNotFoundException.class)//404
    public ResponseEntity<ApiError> handleSaleNotFoundException(SaleNotFoundException exception,
                                                                HttpServletRequest request){
        ApiError error = new ApiError(HttpStatus.NOT_FOUND, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(SaleAlreadyCanceledException.class) //409
    public ResponseEntity<ApiError> handleSaleAlreadyCanceledException (SaleAlreadyCanceledException exception,
                                                                        HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.CONFLICT, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(InstallmentNotValidException.class) //422 regra de negocio
    public ResponseEntity<ApiError> handleInstallmentNotValidException (InstallmentNotValidException exception,
                                                                        HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    //getBySaleDate sem os request param
    @ExceptionHandler(MissingServletRequestParameterException.class) //422 campos obrigatorios ausentes
    public ResponseEntity<ApiError> handleMissingServletRequestParameterException (MissingServletRequestParameterException exception,
                                                                        HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(StartDateInvalidException.class) //422 regra de negocio
    public ResponseEntity<ApiError> handleStartDateInvalidException (StartDateInvalidException exception,
                                                              HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }


//SALEPRODUCT:
    @ExceptionHandler(QuantityNotValidException.class) //422 regra de negocio
    public ResponseEntity<ApiError> handleQuantityNotValidException (QuantityNotValidException exception,
                                                                        HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }


//GLOBAL:
    @ExceptionHandler(EntityInUseException.class) //409
    public ResponseEntity<ApiError> handleEntityInUseException(EntityInUseException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.CONFLICT, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

//SECURITY:
    @ExceptionHandler(InvalidRefreshTokenException.class) //401
    public ResponseEntity<ApiError> handleInvalidRefreshTokenException(InvalidRefreshTokenException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNAUTHORIZED, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }

    @ExceptionHandler(JwtTokenWithInvalidFormatException.class) //401
    public ResponseEntity<ApiError> handleJwtTokenWithInvalidFormatException(JwtTokenWithInvalidFormatException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNAUTHORIZED, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }

    @ExceptionHandler(InvalidRoleException.class) //422
    public ResponseEntity<ApiError> handleInvalidRoleException(InvalidRoleException exception, HttpServletRequest request){

        ApiError error = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

//BEAN VALIDATION:
    @ExceptionHandler(MethodArgumentNotValidException.class) //422 violação de restrições
    public ResponseEntity<ApiError> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception,
                                                                                HttpServletRequest request){

        String errorsMessages = exception.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .collect(Collectors.joining("||"));

        ApiError apiError = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY,errorsMessages, request.getRequestURI());

        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(apiError);
    }

//MVC:
    @ExceptionHandler(MethodArgumentTypeMismatchException.class) //422 tipo de dado incorreto passado na URL
    public ResponseEntity<ApiError> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException exception,
                                                                              HttpServletRequest request){

        String errorMessage = String.format("Value '%s' is not valid for field '%s' expected type: '%s'",
                exception.getValue(), exception.getName(), exception.getRequiredType().getSimpleName());

        ApiError apiError = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, errorMessage, request.getRequestURI());

        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(apiError);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class) //422 tipo de dado incorreto passado no corpo da requisição
    public ResponseEntity<ApiError> handleHttpMessageNotReadableException(HttpMessageNotReadableException exception,
                                                                              HttpServletRequest request){

        log.warn("Invalid body at {}: {}", request.getRequestURI(), exception.getMessage());

        String errorMessage = "Request body contains invalid value(s)!";

        ApiError apiError = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY, errorMessage, request.getRequestURI());

        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(apiError);
    }
}
