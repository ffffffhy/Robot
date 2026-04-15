package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscussnewsEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscussnewsVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscussnewsView;


/**
 * 消息通知
 *
 * @author 
 * @email 
 * @date 2026-03-08 21:41:42
 */
public interface DiscussnewsService extends IService<DiscussnewsEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussnewsVO> selectListVO(QueryWrapper<DiscussnewsEntity> wrapper);
   	
   	DiscussnewsVO selectVO(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);
   	
   	List<DiscussnewsView> selectListView(QueryWrapper<DiscussnewsEntity> wrapper);
   	
   	DiscussnewsView selectView(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscussnewsEntity> wrapper);

   	

}

