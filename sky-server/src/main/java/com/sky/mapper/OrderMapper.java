package com.sky.mapper;

import com.sky.entity.Orders;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *
 * </p>
 *
 * @author xingpeng
 * @since 2027/1/1 17:17
 */
@Mapper
public interface OrderMapper {

    void insert(Orders orders);
}
