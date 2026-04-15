package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DigitalaccessoriesforecastEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DigitalaccessoriesforecastVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DigitalaccessoriesforecastView;


/**
 * 销量预测
 *
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface DigitalaccessoriesforecastService extends IService<DigitalaccessoriesforecastEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DigitalaccessoriesforecastVO> selectListVO(QueryWrapper<DigitalaccessoriesforecastEntity> wrapper);
   	
   	DigitalaccessoriesforecastVO selectVO(@Param("ew") QueryWrapper<DigitalaccessoriesforecastEntity> wrapper);
   	
   	List<DigitalaccessoriesforecastView> selectListView(QueryWrapper<DigitalaccessoriesforecastEntity> wrapper);
   	
   	DigitalaccessoriesforecastView selectView(@Param("ew") QueryWrapper<DigitalaccessoriesforecastEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DigitalaccessoriesforecastEntity> wrapper);

   	

}

