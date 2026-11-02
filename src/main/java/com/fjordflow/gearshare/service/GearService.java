package com.fjordflow.gearshare.service;


import com.fjordflow.gearshare.dto.GearItemResponse;
import com.fjordflow.gearshare.model.GearItem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class GearService {
    // Final on both fields so that the map and counter cant be accidentally reassigned
    private final Map<Long, GearItem> gearItems = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public List<GearItem> findAll(){
        return new ArrayList<>(gearItems.values());
    }

    public Optional<GearItem> findById(Long id){
        return Optional.ofNullable(gearItems.get(id));           // returns an empty "box" if null
    }

    public GearItem create(GearItem gearItem){
        Long id = idCounter.incrementAndGet();
        gearItem.setId(id);
        gearItems.put(id, gearItem);
        return gearItem;
    }

    public Optional<GearItem> update(Long id, GearItem gearItem){
        gearItem.setId(id);
        GearItem previous = gearItems.replace(id, gearItem);
        return previous == null ? Optional.empty() : Optional.of(gearItem);
    }

    public boolean delete(Long id){
        GearItem removed = gearItems.remove(id);
        return removed != null;
    }

    private GearItemResponse toResponse(GearItem gearItem){
        return new GearItemResponse(gearItem.getId(), gearItem.getName(), gearItem.getCategory(),gearItem.getCondition(),gearItem.isAvailable());
    }
}
