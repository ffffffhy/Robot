package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DaitixianyongjinDao;
import com.yb.entity.DaitixianyongjinEntity;
import com.yb.service.DaitixianyongjinService;
import com.yb.entity.vo.DaitixianyongjinVO;
import com.yb.entity.view.DaitixianyongjinView;

@Service("daitixianyongjinService")
public class DaitixianyongjinServiceImpl extends ServiceImpl<DaitixianyongjinDao, DaitixianyongjinEntity> implements DaitixianyongjinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DaitixianyongjinEntity> page = baseMapper.selectPage(new Query<DaitixianyongjinEntity>(params).getPage(),new QueryWrapper<DaitixianyongjinEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DaitixianyongjinEntity> wrapper) {
        Page<DaitixianyongjinEntity> page = baseMapper.selectPage(new Query<DaitixianyongjinEntity>(params).getPage(),wrapper);
        Page<DaitixianyongjinView> pageVo = (Page<DaitixianyongjinView>)page.convert(DaitixianyongjinView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DaitixianyongjinVO> selectListVO(QueryWrapper<DaitixianyongjinEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DaitixianyongjinVO selectVO(QueryWrapper<DaitixianyongjinEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DaitixianyongjinView> selectListView(QueryWrapper<DaitixianyongjinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DaitixianyongjinView selectView(QueryWrapper<DaitixianyongjinEntity> wrapper) {
        DaitixianyongjinEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DaitixianyongjinView(entity);
        } else {
            return null;
        }
	}


}
