package ca.hryshyn.bugtracker.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.NoHandlerFoundException;

@Slf4j
@ControllerAdvice
public class ExceptionalHandler {

  @ResponseStatus(HttpStatus.NOT_FOUND)
  @ExceptionHandler(value = NoHandlerFoundException.class)
  public String handleNotFound() {
    return "/errors/error404";
  }

  @ExceptionHandler(value = Exception.class)
  public String handleException(Exception e) {
    log.error(e.getMessage(), e);
    return "/errors/error";
  }

}
