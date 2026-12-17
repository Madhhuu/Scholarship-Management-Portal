
package com.scholarship.scheme.service;

import com.scholarship.scheme.dto.SchemeRequest;
import com.scholarship.scheme.dto.SchemeResponse;
import com.scholarship.scheme.entity.Scheme;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SchemeService {

    private final ConcurrentHashMap<Long, Scheme> schemes =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    public SchemeResponse createScheme(SchemeRequest request) {

        Long id = idGenerator.incrementAndGet();

        Scheme scheme = new Scheme(
                id,
                request.name(),
                request.description(),
                request.annualAmount(),
                request.eligibilityCriteria(),
                request.active()
        );

        schemes.put(id, scheme);

        return toResponse(scheme);
    }

    public List<SchemeResponse> getAllSchemes(String keyword) {

        return schemes.values().stream()
                .filter(s -> keyword == null ||
                        s.name().toLowerCase()
                                .contains(keyword.toLowerCase()) ||
                        s.description().toLowerCase()
                                .contains(keyword.toLowerCase()))
                .map(this::toResponse)
                .toList();
    }

    public SchemeResponse getSchemeById(Long id) {

        Scheme scheme = schemes.get(id);

        return scheme == null ? null : toResponse(scheme);
    }

    public SchemeResponse updateScheme(
            Long id, SchemeRequest request) {

        if (!schemes.containsKey(id)) {
            return null;
        }

        Scheme updated = new Scheme(
                id,
                request.name(),
                request.description(),
                request.annualAmount(),
                request.eligibilityCriteria(),
                request.active()
        );

        schemes.put(id, updated);

        return toResponse(updated);
    }

    public boolean deleteScheme(Long id) {
        return schemes.remove(id) != null;
    }

    private SchemeResponse toResponse(Scheme scheme) {

        return new SchemeResponse(
                scheme.id(),
                scheme.name(),
                scheme.description(),
                scheme.annualAmount(),
                scheme.eligibilityCriteria(),
                scheme.active()
        );
    }
}
