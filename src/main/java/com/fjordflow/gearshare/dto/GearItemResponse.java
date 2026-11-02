package com.fjordflow.gearshare.dto;

import com.fjordflow.gearshare.model.Category;
import com.fjordflow.gearshare.model.Condition;

public record GearItemResponse(Long id, String name, Category category, Condition condition, boolean available){

}