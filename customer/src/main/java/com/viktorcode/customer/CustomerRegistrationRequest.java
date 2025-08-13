package com.viktorcode.customer;


public record CustomerRegistrationRequest(String firstName,
                                          String secondName,
                                          String email,
                                          Integer age) {

}
