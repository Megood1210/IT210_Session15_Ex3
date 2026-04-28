package com.session15.bai3;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public Page<Order> getOrders(Long userId, int page, int size, String status, String sortBy, String direction) {
        if (page < 0) page = 0;

        List<String> allowedSort = List.of("createdAt", "totalAmount");
        if (!allowedSort.contains(sortBy)) {
            sortBy = "createdAt";
        }

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Order> result;

        if (status == null || status.equalsIgnoreCase("ALL")) {
            result = repo.findByUserId(userId, pageable);
        } else {
            result = repo.findByUserIdAndStatus(userId, status, pageable);
        }

        if (page >= result.getTotalPages() && result.getTotalPages() > 0) {
            pageable = PageRequest.of(result.getTotalPages() - 1, size, sort);

            result = (status == null || status.equalsIgnoreCase("ALL"))
                    ? repo.findByUserId(userId, pageable)
                    : repo.findByUserIdAndStatus(userId, status, pageable);
        }

        return result;
    }
}