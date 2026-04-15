package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DaitixianyongjinEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DaitixianyongjinVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DaitixianyongjinView;


/**
 * 待提现佣金
 *
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface DaitixianyongjinService extends IService<DaitixianyongjinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DaitixianyongjinVO> selectListVO(QueryWrapper<DaitixianyongjinEntity> wrapper);
   	
   	DaitixianyongjinVO selectVO(@Param("ew") QueryWrapper<DaitixianyongjinEntity> wrapper);
   	
   	List<DaitixianyongjinView> selectListView(QueryWrapper<DaitixianyongjinEntity> wrapper);
   	
   	DaitixianyongjinView selectView(@Param("ew") QueryWrapper<DaitixianyongjinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DaitixianyongjinEntity> wrapper);

   	

}

