package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DigitalaccessoriesEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DigitalaccessoriesVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DigitalaccessoriesView;


/**
 * 数码配件
 *
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface DigitalaccessoriesService extends IService<DigitalaccessoriesEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DigitalaccessoriesVO> selectListVO(QueryWrapper<DigitalaccessoriesEntity> wrapper);
   	
   	DigitalaccessoriesVO selectVO(@Param("ew") QueryWrapper<DigitalaccessoriesEntity> wrapper);
   	
   	List<DigitalaccessoriesView> selectListView(QueryWrapper<DigitalaccessoriesEntity> wrapper);
   	
   	DigitalaccessoriesView selectView(@Param("ew") QueryWrapper<DigitalaccessoriesEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DigitalaccessoriesEntity> wrapper);

   	

}

