package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.service.ShoppingCartService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *
 * </p>
 *
 * @author xingpeng
 * @since 2026/12/31 14:38
 */

@RestController("adminShopController")
@RequestMapping("/admin/shop")
@Api(tags = "店铺管理")
@Slf4j
public class ShopController {
    @Autowired
    private RedisTemplate redisTemplate;


    @PutMapping("/{status}")
    @ApiOperation("设置店铺的营业状态")
    public Result setStatus(@PathVariable Integer status){
        log.info("更新店铺状态为：{}", status);
        redisTemplate.opsForValue().set("SHOP_STATUS",status);
        return Result.success();

    }

    @GetMapping("/status")
    @ApiOperation("获取店铺的营业状态")
    public Result<Integer>getStatus(){
        Integer shop_status = (Integer) redisTemplate.opsForValue().get("SHOP_STATUS");
        log.info("获取店铺状态{}", shop_status);
        return Result.success(shop_status);

    }




}
