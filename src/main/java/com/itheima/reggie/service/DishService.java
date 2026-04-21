package com.itheima.reggie.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.reggie.dto.DishDto;
import com.itheima.reggie.entity.Dish;

import java.util.List;

public interface DishService extends IService<Dish> {
    /**
     * 新增菜品，同时需要保存菜品和口味的关联关系
     * @param dishDto
     */
    void saveWithFlavor(DishDto dishDto);

    /**
     * 删除菜品，同时需要删除菜品和口味的关联数据
     * @param ids
     */
    void removeWithChecks(List<Long> ids);

    /**
     * 更新菜品及关联口味
     * @param dishDto
     */
    void updateWithFlavor(DishDto dishDto);

    /**
     * 根据ID获取菜品及关联口味信息
     * @param id
     * @return
     */
    DishDto getByIdWithFlavor(Long id);

    /**
     * 安全地更新菜品状态
     * @param ids
     * @param status
     */
    void updateStatusWithCheck(List<Long> ids, Integer status);
}