package com.fjordflow.gearshare.controller;


import com.fjordflow.gearshare.model.GearItem;
import com.fjordflow.gearshare.service.GearService;
import jdk.jfr.Label;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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
    public List<GearItem> getAll(){
        return gearService.findAll();
    }

    // GET /api/gear/{id}
    @GetMapping("/{id}")
    public ResponseEntity<GearItem> getById(@PathVariable Long id){
        return gearService.findById(id)
                .map(ResponseEntity :: ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //POST /api/gear
    @PostMapping
    public ResponseEntity<GearItem> create(@RequestBody GearItem gearItem){
        GearItem saved = gearService.create(gearItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }


}
