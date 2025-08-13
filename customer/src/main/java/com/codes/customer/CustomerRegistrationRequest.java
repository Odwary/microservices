package com.codes.customer;


public record CustomerRegistrationRequest(String firstName,
                                          String secondName,
                                          String email,
                                          Integer age) {

}
