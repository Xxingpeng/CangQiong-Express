package com.sky.mapper;

import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author xingpeng
 * @since 2026/12/30 15:28
 */

@Mapper
public interface DishFlavorMapper {

    void insertBatch(List<DishFlavor> flavors);
    @Delete("delete from dish_flavor where dish_id=#{dishid}")
    void deleteByDishId(Long dishid);

    void deleteByDishIds(List<Long> dishids);
    @Select("select * from dish_flavor where dish_id=#{dishid}")
    List<DishFlavor> getByDishId(Long dishid);
}
