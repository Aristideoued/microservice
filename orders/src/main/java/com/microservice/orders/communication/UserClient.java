package com.microservice.orders.communication;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.microservice.orders.dto.UserDto;

@Service
public class UserClient {

    private final RestTemplate rest;

    public UserClient() {
        this.rest = new RestTemplate();
    }

    public UserDto getUser(Long id) {
        return rest.getForObject(
                "http://users:8001/api/users/" + id,
                UserDto.class);
    }
}
