package com.amr.lab4backend.service;

import com.amr.lab4backend.dto.PointRequest;
import com.amr.lab4backend.dto.PointResponse;
import com.amr.lab4backend.entity.Result;
import com.amr.lab4backend.entity.User;
import com.amr.lab4backend.repository.ResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PointService {

    private final ResultRepository resultRepository;
    private final AreaCheckService areaCheckService;

    @Transactional(readOnly = true)
    public Page<PointResponse> getAllPoints(Pageable pageable) {
        return resultRepository.findAll(pageable)
                .map(this::convertToDto);
    }

    @Transactional
    public PointResponse addPoint(PointRequest req, User user) {
        long startTime = System.nanoTime();

        boolean isHit = areaCheckService.checkHit(req.getX(), req.getY(), req.getR());

        Result result = Result.builder()
                .x(req.getX())
                .y(req.getY())
                .r(req.getR())
                .isHit(isHit)
                .attemptTime(LocalDateTime.now())
                .executionTime((System.nanoTime() - startTime) / 1000)
                .user(user)
                .build();

        Result saved = resultRepository.save(result);
        return convertToDto(saved);
    }

    @Transactional
    public void clearPoints(User user) {
        resultRepository.deleteByUser(user);
    }

    private PointResponse convertToDto(Result result) {
        return PointResponse.builder()
                .id(result.getId())
                .x(result.getX())
                .y(result.getY())
                .r(result.getR())
                .isHit(result.isHit())
                .attemptTime(result.getAttemptTime())
                .executionTime(result.getExecutionTime())
                .username(result.getUser().getUsername())
                .build();
    }
}