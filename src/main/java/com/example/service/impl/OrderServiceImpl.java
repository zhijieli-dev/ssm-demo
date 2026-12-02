package com.example.service.impl;

import com.example.bean.Order;
import com.example.dto.request.OrderRequestDTO;
import com.example.dto.response.OrderResponseDTO;
import com.example.exception.OrderBusinessException;
import com.example.exception.OrderTypeExceptionEnum;
import com.example.mapper.OrderMapper;
import com.example.service.OrderService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrderMapper orderMapper;

    @Override
    public OrderResponseDTO getOrderById(Long id) throws OrderBusinessException {
        OrderResponseDTO orderById = orderMapper.getOrderById(id);
        if(orderById == null) {
            throw new OrderBusinessException(OrderTypeExceptionEnum.ORDER_SEARCH_ERROR);
        }
        return orderById;
    }

    @Override
    public PageInfo<OrderResponseDTO> getAllOrder(int num, int size) {
        PageHelper.startPage(num, size);
        List<OrderResponseDTO> allOrder = orderMapper.getAllOrder();
        return new PageInfo<>(allOrder);
    }

    @Override
    public OrderResponseDTO addOrder(OrderRequestDTO orderRequestDTO) throws OrderBusinessException {
        Order order = new Order();
        order.setOrderNumber(orderRequestDTO.getOrderNumber());
        order.setOrderPrice(orderRequestDTO.getOrderPrice());
        order.setOrderUserId(orderRequestDTO.getOrderUserId());

        int row = orderMapper.addOrder(order);
        if(row != 1) {
            throw new OrderBusinessException(OrderTypeExceptionEnum.ORDER_ADD_ERROR);
        }

        OrderResponseDTO result = new OrderResponseDTO();
        result.setOrderId(order.getOrderId());
        result.setOrderNumber(order.getOrderNumber());
        result.setOrderPrice(order.getOrderPrice());
        result.setOrderUserId(order.getOrderUserId());
        result.setUser(null);
        return result;
    }

    @Override
    public void deleteOrderByIdAndTableName(@Param("id") Long id, @Param("table") String table) throws OrderBusinessException {
        int row = orderMapper.deleteOrderByIdAndTableName(id, table);
        if(row != 1) {
            throw new OrderBusinessException(OrderTypeExceptionEnum.ORDER_DELETE_ERROR);
        }
    }

    @Override
    public List<OrderResponseDTO> getOrderByIdOrAllOrder(Long id) {
        return orderMapper.getOrderByIdOrAllOrder(id);
    }

    @Override
    public List<OrderResponseDTO> getOrderByListId(List<Integer> ids) {
        return orderMapper.getOrderByListId(ids);
    }
}
