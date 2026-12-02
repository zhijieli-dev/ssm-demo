package com.example.mapper;

import com.example.bean.Order;
import com.example.dto.response.OrderResponseDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrderMapper {

    OrderResponseDTO getOrderById(Long id);

    List<OrderResponseDTO> getAllOrder();

    int addOrder(Order order);

    int deleteOrderByIdAndTableName(Long id, String table);

    List<OrderResponseDTO> getOrderByIdOrAllOrder(@Param("id") Long id);

    List<OrderResponseDTO> getOrderByListId(@Param("ids") List<Integer> ids);
}
