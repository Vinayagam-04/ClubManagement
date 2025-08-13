package com.student.clubportal.controller;

import com.student.clubportal.entity.Club;
import com.student.clubportal.service.ClubService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClubController.class)
public class ClubControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClubService clubService;

    @Test
    void testListClubs() throws Exception {
        Club club = new Club();
        club.setId(1L);
        club.setName("Test Club");
        club.setDescription("A test club");

        Mockito.when(clubService.listClubs(any(PageRequest.class)))
                .thenReturn(new PageImpl<>(List.of(club)));

        mockMvc.perform(get("/api/clubs").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Test Club"));
    }
}
