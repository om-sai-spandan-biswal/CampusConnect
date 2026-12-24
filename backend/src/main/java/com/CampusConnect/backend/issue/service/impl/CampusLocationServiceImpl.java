package com.CampusConnect.backend.issue.service.impl;

import com.CampusConnect.backend.issue.dto.CampusLocationRequest;
import com.CampusConnect.backend.issue.dto.CampusLocationResponse;
import com.CampusConnect.backend.issue.entity.CampusLocation;
import com.CampusConnect.backend.issue.repository.CampusLocationRepository;
import com.CampusConnect.backend.issue.service.CampusLocationService;
import com.CampusConnect.backend.shared.exceptions.ResourceNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CampusLocationServiceImpl implements CampusLocationService {
    private final CampusLocationRepository repository;

    public CampusLocationServiceImpl(CampusLocationRepository repository) {
        this.repository = repository;
    }

    public List<CampusLocationResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public CampusLocationResponse findById(Long id) {
        return toResponse(get(id));
    }

    public CampusLocationResponse create(CampusLocationRequest request) {
        return toResponse(repository.save(apply(new CampusLocation(), request)));
    }

    public CampusLocationResponse update(Long id, CampusLocationRequest request) {
        return toResponse(repository.save(apply(get(id), request)));
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }

    private CampusLocation apply(CampusLocation location, CampusLocationRequest request) {
        location.setName(request.name());
        location.setDescription(request.description());
        location.setActive(request.active());
        return location;
    }

    private CampusLocation get(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Campus location not found: " + id));
    }

    private CampusLocationResponse toResponse(CampusLocation l) {
        return new CampusLocationResponse(l.getId(), l.getName(), l.getDescription(), l.isActive());
    }
}
