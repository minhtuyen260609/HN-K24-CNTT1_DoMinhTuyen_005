package com.example.hnk24cntt1_dominhtuyen_005.service;

import com.example.hnk24cntt1_dominhtuyen_005.model.Hotwheel;
import com.example.hnk24cntt1_dominhtuyen_005.repository.IHotwheelRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotwheelService {
    @Autowired
    private IHotwheelRepository repo;
    public List<Hotwheel> findAll() {
        return repo.findAll();
    }
    public Hotwheel findById(Long id) {
        return repo.findById(id).orElse(null);
    }
    public Hotwheel save(Hotwheel hotwheel) {
        return repo.save(hotwheel);
    }
    public Object deleteById(Long id) {
        repo.deleteById(id);
        return null;
    }
}
