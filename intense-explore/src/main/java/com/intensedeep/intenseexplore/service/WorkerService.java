package com.intensedeep.intenseexplore.service;

import com.intensedeep.intenseexplore.model.Worker;
import com.intensedeep.intenseexplore.repository.WorkerRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class WorkerService {
    private final WorkerRepository dao;

    public WorkerService(WorkerRepository dao) {
        this.dao = dao;
    }

    public Map<String, Object> getPaginatedEmployees(int page, int size) {
        List<Worker> employees = dao.getEmployees(page, size);
        long total = dao.getTotalCount();

        Map<String, Object> response = new HashMap<>();
        response.put("content", employees);
        response.put("currentPage", page);
        response.put("pageSize", size);
        response.put("totalElements", total);
        response.put("totalPages", (int) Math.ceil((double) total / size));
        return response;
    }
}
