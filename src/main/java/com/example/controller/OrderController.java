package com.example.controller;

import com.example.bean.Order;
import com.example.dto.request.OrderRequestDTO;
import com.example.dto.response.OrderResponseDTO;
import com.example.exception.OrderBusinessException;
import com.example.service.OrderService;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("order")
@Tag(name = "Order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("{orderId}")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable("orderId") Long id) throws Exception {
        OrderResponseDTO orderResponseDTO = orderService.getOrderById(id);
        return ResponseEntity.ok(orderResponseDTO);
    }

    @GetMapping
    public ResponseEntity<PageInfo<OrderResponseDTO>> getAllOrder(@RequestParam("pageNum") int num, @RequestParam("pageSize") int size) {
        PageInfo<OrderResponseDTO> orders = orderService.getAllOrder(num, size);
        return ResponseEntity.ok(orders);
    }

    @PostMapping
    @Transactional(rollbackFor = OrderBusinessException.class)
    public ResponseEntity<OrderResponseDTO> addOrder(@RequestBody @Valid OrderRequestDTO orderRequestDTO) throws Exception {
        OrderResponseDTO orderResponseDTO = orderService.addOrder(orderRequestDTO);
        return ResponseEntity.ok(orderResponseDTO);
    }

    @DeleteMapping("{orderId}")
    @Transactional(rollbackFor = OrderBusinessException.class)
    public ResponseEntity<Object> deleteOrderByIdAndTableName(@PathVariable("orderId") Long id, @RequestParam("tableName") String table ) throws OrderBusinessException {
        orderService.deleteOrderByIdAndTableName(id, table);
        return ResponseEntity.ok(null);
    }

    @GetMapping("sqlDynamicWhereIf")
    public ResponseEntity<List<OrderResponseDTO>> getOrderByIdOrAllOrder(@RequestParam(value = "orderId", required = false) Long id) {
        List<OrderResponseDTO> list = orderService.getOrderByIdOrAllOrder(id);
        return ResponseEntity.ok(list);
    }

    @GetMapping("sqlDynamicForeach")
    public ResponseEntity<List<OrderResponseDTO>> getOrderByListId(@RequestBody List<Integer> ids) {
        List<OrderResponseDTO> list = orderService.getOrderByListId(ids);
        return ResponseEntity.ok(list);
    }


}
