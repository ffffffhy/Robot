package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.CuxiaohuodongDao;
import com.yb.entity.CuxiaohuodongEntity;
import com.yb.service.CuxiaohuodongService;
import com.yb.entity.vo.CuxiaohuodongVO;
import com.yb.entity.view.CuxiaohuodongView;

@Service("cuxiaohuodongService")
public class CuxiaohuodongServiceImpl extends ServiceImpl<CuxiaohuodongDao, CuxiaohuodongEntity> implements CuxiaohuodongService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CuxiaohuodongEntity> page = baseMapper.selectPage(new Query<CuxiaohuodongEntity>(params).getPage(),new QueryWrapper<CuxiaohuodongEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CuxiaohuodongEntity> wrapper) {
        Page<CuxiaohuodongEntity> page = baseMapper.selectPage(new Query<CuxiaohuodongEntity>(params).getPage(),wrapper);
        Page<CuxiaohuodongView> pageVo = (Page<CuxiaohuodongView>)page.convert(CuxiaohuodongView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<CuxiaohuodongVO> selectListVO(QueryWrapper<CuxiaohuodongEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CuxiaohuodongVO selectVO(QueryWrapper<CuxiaohuodongEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CuxiaohuodongView> selectListView(QueryWrapper<CuxiaohuodongEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CuxiaohuodongView selectView(QueryWrapper<CuxiaohuodongEntity> wrapper) {
        CuxiaohuodongEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new CuxiaohuodongView(entity);
        } else {
            return null;
        }
	}


}
