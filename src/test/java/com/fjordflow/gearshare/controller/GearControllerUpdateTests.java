package com.fjordflow.gearshare.controller;

import com.fjordflow.gearshare.dto.GearItemRequest;
import com.fjordflow.gearshare.dto.GearItemResponse;
import com.fjordflow.gearshare.model.Category;
import com.fjordflow.gearshare.model.Condition;
import com.fjordflow.gearshare.service.GearService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GearController.class)
@Import(GearService.class)
class GearControllerUpdateTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private GearService gearService;

    private GearItemResponse tent;

    @BeforeEach
    void addTent() {
        tent = gearService.create(new GearItemRequest("2-person tent", Category.TENT, Condition.GOOD, true));
    }

    @Test
    void updateWithBlankNameIsRejectedAndItemIsUnchanged() throws Exception {
        mockMvc.perform(put("/api/gear/{id}", tent.id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "", "category": "TENT", "condition": "WORN", "available": false}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").value("Name is required"));

        assertThat(gearService.findById(tent.id())).contains(tent);
    }

    @Test
    void updateWithMissingCategoryAndConditionIsRejectedAndItemIsUnchanged() throws Exception {
        mockMvc.perform(put("/api/gear/{id}", tent.id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "2-person tent", "available": true}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.category").value("Category is required"))
                .andExpect(jsonPath("$.condition").value("Condition is required"));

        assertThat(gearService.findById(tent.id())).contains(tent);
    }

    @Test
    void validUpdateIsSaved() throws Exception {
        mockMvc.perform(put("/api/gear/{id}", tent.id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "2-person tent", "category": "TENT", "condition": "WORN", "available": false}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.condition").value("WORN"))
                .andExpect(jsonPath("$.available").value(false));
    }
}
