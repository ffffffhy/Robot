package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.PeijianleixingEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.PeijianleixingVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.PeijianleixingView;


/**
 * 配件类型
 *
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface PeijianleixingService extends IService<PeijianleixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PeijianleixingVO> selectListVO(QueryWrapper<PeijianleixingEntity> wrapper);
   	
   	PeijianleixingVO selectVO(@Param("ew") QueryWrapper<PeijianleixingEntity> wrapper);
   	
   	List<PeijianleixingView> selectListView(QueryWrapper<PeijianleixingEntity> wrapper);
   	
   	PeijianleixingView selectView(@Param("ew") QueryWrapper<PeijianleixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<PeijianleixingEntity> wrapper);

   	

}

