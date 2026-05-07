package com.example.service;

import com.example.model.BorrowRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BorrowService {

    private final List<BorrowRequest> requests = new ArrayList<>();

    public void save(BorrowRequest request) {
        requests.add(request);
    }

    public List<BorrowRequest> getAll() {
        return requests;
    }
}