package com.example.homework.order.application;

import com.example.homework.order.application.dto.OrderCommand;
import com.example.homework.order.application.dto.OrderInfo;
import com.example.homework.common.ResponseEntity;
import com.example.homework.order.domain.OrderNotFoundException;
import com.example.homework.order.domain.OrderRepository;
import com.example.homework.order.domain.PurchaseOrder;
import com.example.homework.order.domain.PurchaseOrderStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public ResponseEntity<OrderInfo> create(OrderCommand command) {
        // MemberId가 존재하는지 체크

        PurchaseOrder order = PurchaseOrder.create(
                command.productId(),
                command.sellerId(),
                command.memberId(),
                command.amount(),
                command.status()
        );
        PurchaseOrder saved = orderRepository.save(order);

        return new ResponseEntity<>(HttpStatus.OK.value(), OrderInfo.from(saved), 1);
    }

    public ResponseEntity<List<OrderInfo>> findAll(Pageable pageable) {
        Page<PurchaseOrder> page = orderRepository.findAll(pageable);
        List<OrderInfo> orderInfos = page.stream()
                .map(OrderInfo::from)
                .toList();
        return new ResponseEntity<>(HttpStatus.OK.value(), orderInfos, page.getTotalElements());
    }

    // 결제 성공/실패
    public ResponseEntity<OrderInfo> statusChange(String id, PurchaseOrderStatus status) {
        UUID uuid = UUID.fromString(id);
        PurchaseOrder order = orderRepository.findById(uuid)
                .orElseThrow(() -> new OrderNotFoundException(uuid));
        order.updateStatus(status);

        PurchaseOrder updated = orderRepository.save(order);
        return new ResponseEntity<>(HttpStatus.OK.value(), OrderInfo.from(updated), 1);
    }
}
