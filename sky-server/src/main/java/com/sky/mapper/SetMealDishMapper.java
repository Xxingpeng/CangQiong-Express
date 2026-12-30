package com.sky.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author xingpeng
 * @since 2026/12/30 16:40
 */
@Mapper
public interface SetMealDishMapper {
    /**
     * 根据菜品ID列表查询对应的套餐ID列表
     * @param dishIds 菜品ID列表
     * @return 套餐ID列表
     */

    List<Long> getSetmealIdsByDishIds(List<Long> dishIds);
}
