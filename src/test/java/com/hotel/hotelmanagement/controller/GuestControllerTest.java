package com.hotel.hotelmanagement.controller;

import com.hotel.hotelmanagement.dto.GuestDto;
import com.hotel.hotelmanagement.service.GuestService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import com.hotel.hotelmanagement.security.JwtTokenProvider;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityFilterAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
    controllers = GuestController.class,
    excludeAutoConfiguration = {
      SecurityAutoConfiguration.class,
      SecurityFilterAutoConfiguration.class,
      UserDetailsServiceAutoConfiguration.class
    })
class GuestControllerTest {

  @Autowired private MockMvc mockMvc;
  @MockitoBean private GuestService service;
  @MockitoBean private JwtTokenProvider jwtTokenProvider;

  @Test
  @WithMockUser
  void findAll_returns200() throws Exception {
    when(service.findAll(any(Pageable.class))).thenReturn(Page.empty());
    mockMvc.perform(get("/api/guests"))
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"));
  }
}
