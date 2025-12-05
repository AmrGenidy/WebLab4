package com.amr.lab4backend.repository;

import com.amr.lab4backend.entity.Result;
import com.amr.lab4backend.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {

    Page<Result> findAllByUser(User user, Pageable pageable);

    Page<Result> findAll(Pageable pageable);

    @Transactional
    void deleteByUser(User user);
}