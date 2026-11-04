package com.fjordflow.gearshare.controller;


import com.fjordflow.gearshare.dto.GearItemRequest;
import com.fjordflow.gearshare.dto.GearItemResponse;
import com.fjordflow.gearshare.model.GearItem;
import com.fjordflow.gearshare.service.GearService;
import jakarta.validation.Valid;
import jdk.jfr.Label;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // answers HTTP requests with JSON
@RequestMapping("/api/gear") // every path below starts with /api/gear
public class GearController {
    private final GearService gearService;

    public GearController(GearService gearService){
        this.gearService = gearService;
    }

    // GET /api/gear
    @GetMapping
    public List<GearItemResponse> getAll(){
        return gearService.findAll();
    }

    // GET /api/gear/{id}
    @GetMapping("/{id}")
    public ResponseEntity<GearItemResponse> getById(@PathVariable Long id){
        return gearService.findById(id)
                .map(ResponseEntity :: ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //POST /api/gear
    @PostMapping
    public ResponseEntity<GearItemResponse> create(@Valid @RequestBody GearItemRequest request){
        GearItemResponse saved = gearService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    //PUT /api/gear/{id}
    @PutMapping("/{id}")
    public ResponseEntity<GearItemResponse> update(@Valid @PathVariable Long id, @RequestBody GearItemRequest request){
        return gearService.update(id, request)
                .map(ResponseEntity :: ok)
                .orElse(ResponseEntity.notFound().build());

    }
    //DELETE /api/gear/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(gearService.delete(id)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
