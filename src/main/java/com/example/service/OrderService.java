package com.example.service;

import com.example.bean.Order;
import com.example.dto.request.OrderRequestDTO;
import com.example.dto.response.OrderResponseDTO;
import com.example.exception.OrderBusinessException;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface OrderService {

    OrderResponseDTO getOrderById(Long id) throws OrderBusinessException;

    PageInfo<OrderResponseDTO> getAllOrder(int num, int size);

    OrderResponseDTO addOrder(OrderRequestDTO orderRequestDTO) throws OrderBusinessException;

    void deleteOrderByIdAndTableName(Long id, String table) throws OrderBusinessException;

    List<OrderResponseDTO> getOrderByIdOrAllOrder(Long id);

    List<OrderResponseDTO> getOrderByListId(List<Integer> ids);
}
