package com.fjordflow.gearshare.dto;

import com.fjordflow.gearshare.model.Category;
import com.fjordflow.gearshare.model.Condition;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record GearItemRequest(
        @NotBlank(message = "Name is required")
        String name,
        @NotNull(message = "Category is required")
        Category category,
        @NotNull(message = "Condition is required")
        Condition condition,
        boolean available
) {

}
