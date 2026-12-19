package com.example.inventory.common;
import com.example.inventory.product.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.Map;
@RestControllerAdvice
public class ApiExceptionHandler {
  @ExceptionHandler(ProductNotFoundException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
  public Map<String,Object> notFound(ProductNotFoundException e){return body(404,"Not Found",e.getMessage());}
  @ExceptionHandler(DuplicateSkuException.class) @ResponseStatus(HttpStatus.CONFLICT)
  public Map<String,Object> duplicate(DuplicateSkuException e){return body(409,"Conflict",e.getMessage());}
  @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
  public Map<String,Object> invalid(MethodArgumentNotValidException e){
    String message=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).findFirst().orElse("Invalid request");
    return body(400,"Bad Request",message);
  }
  @ExceptionHandler(IllegalArgumentException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
  public Map<String,Object> illegal(IllegalArgumentException e){return body(400,"Bad Request",e.getMessage());}
  private Map<String,Object> body(int status,String error,String message){return Map.of("timestamp",Instant.now().toString(),"status",status,"error",error,"message",message);}
}
