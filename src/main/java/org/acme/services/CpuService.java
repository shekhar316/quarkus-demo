package org.acme.services;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CpuService {

    public double calculateP90(java.util.List<Double> values) {

        java.util.Collections.sort(values);

        int n = values.size();
        int index = (int) Math.ceil(0.9 * n) - 1;

        return values.get(Math.max(index, 0));
    }
}