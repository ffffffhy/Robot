package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DigitalaccessoriesDao;
import com.yb.entity.DigitalaccessoriesEntity;
import com.yb.service.DigitalaccessoriesService;
import com.yb.entity.vo.DigitalaccessoriesVO;
import com.yb.entity.view.DigitalaccessoriesView;

@Service("digitalaccessoriesService")
public class DigitalaccessoriesServiceImpl extends ServiceImpl<DigitalaccessoriesDao, DigitalaccessoriesEntity> implements DigitalaccessoriesService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DigitalaccessoriesEntity> page = baseMapper.selectPage(new Query<DigitalaccessoriesEntity>(params).getPage(),new QueryWrapper<DigitalaccessoriesEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DigitalaccessoriesEntity> wrapper) {
        Page<DigitalaccessoriesEntity> page = baseMapper.selectPage(new Query<DigitalaccessoriesEntity>(params).getPage(),wrapper);
        Page<DigitalaccessoriesView> pageVo = (Page<DigitalaccessoriesView>)page.convert(DigitalaccessoriesView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DigitalaccessoriesVO> selectListVO(QueryWrapper<DigitalaccessoriesEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DigitalaccessoriesVO selectVO(QueryWrapper<DigitalaccessoriesEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DigitalaccessoriesView> selectListView(QueryWrapper<DigitalaccessoriesEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DigitalaccessoriesView selectView(QueryWrapper<DigitalaccessoriesEntity> wrapper) {
        DigitalaccessoriesEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DigitalaccessoriesView(entity);
        } else {
            return null;
        }
	}


}
