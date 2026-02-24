package com.learning.springexceptionvalidation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND,reason = "Alien Not Found")
public class AlienNotFoundException extends RuntimeException {
}
