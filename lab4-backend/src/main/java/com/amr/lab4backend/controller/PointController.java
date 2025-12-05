package com.amr.lab4backend.controller;

import com.amr.lab4backend.dto.PointRequest;
import com.amr.lab4backend.dto.PointResponse;
import com.amr.lab4backend.entity.User;
import com.amr.lab4backend.service.PointService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/points")
@RequiredArgsConstructor
public class PointController {

    private final PointService pointService;

    @GetMapping
    public Page<PointResponse> getAllPoints(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable paging = PageRequest.of(page, size, Sort.by("attemptTime").descending());
        return pointService.getAllPoints(paging);
    }

    @PostMapping
    public ResponseEntity<PointResponse> addPoint(
            @RequestBody @Valid PointRequest request,
            @AuthenticationPrincipal User user
    ) {
        PointResponse result = pointService.addPoint(request, user);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping
    public ResponseEntity<?> clearMyPoints(@AuthenticationPrincipal User user) {
        pointService.clearPoints(user);
        return ResponseEntity.ok("Points cleared");
    }
}