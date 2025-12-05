package com.amr.lab4backend.service;

import org.springframework.stereotype.Service;

@Service
public class AreaCheckService {

    public boolean checkHit(double x, double y, double r) {
        if (r <= 0) return false;

        if (x >= 0 && y >= 0) {
            return (x * x + y * y) <= (r * r);
        }

        if (x <= 0 && y >= 0) {
            return y <= (0.5 * x + r / 2.0);
        }

        if (x <= 0 && y <= 0) {
            return (x >= -r) && (y >= -r / 2.0);
        }

        return false;
    }
}