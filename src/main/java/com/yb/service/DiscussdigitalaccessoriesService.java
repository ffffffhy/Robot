package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscussdigitalaccessoriesEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscussdigitalaccessoriesVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscussdigitalaccessoriesView;


/**
 * 数码配件
 *
 * @author 
 * @email 
 * @date 2026-03-08 21:41:42
 */
public interface DiscussdigitalaccessoriesService extends IService<DiscussdigitalaccessoriesEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussdigitalaccessoriesVO> selectListVO(QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper);
   	
   	DiscussdigitalaccessoriesVO selectVO(@Param("ew") QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper);
   	
   	List<DiscussdigitalaccessoriesView> selectListView(QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper);
   	
   	DiscussdigitalaccessoriesView selectView(@Param("ew") QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper);

   	

}

