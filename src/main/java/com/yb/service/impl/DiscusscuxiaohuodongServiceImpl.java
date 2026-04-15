package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscusscuxiaohuodongDao;
import com.yb.entity.DiscusscuxiaohuodongEntity;
import com.yb.service.DiscusscuxiaohuodongService;
import com.yb.entity.vo.DiscusscuxiaohuodongVO;
import com.yb.entity.view.DiscusscuxiaohuodongView;

@Service("discusscuxiaohuodongService")
public class DiscusscuxiaohuodongServiceImpl extends ServiceImpl<DiscusscuxiaohuodongDao, DiscusscuxiaohuodongEntity> implements DiscusscuxiaohuodongService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusscuxiaohuodongEntity> page = baseMapper.selectPage(new Query<DiscusscuxiaohuodongEntity>(params).getPage(),new QueryWrapper<DiscusscuxiaohuodongEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscusscuxiaohuodongEntity> wrapper) {
        Page<DiscusscuxiaohuodongEntity> page = baseMapper.selectPage(new Query<DiscusscuxiaohuodongEntity>(params).getPage(),wrapper);
        Page<DiscusscuxiaohuodongView> pageVo = (Page<DiscusscuxiaohuodongView>)page.convert(DiscusscuxiaohuodongView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscusscuxiaohuodongVO> selectListVO(QueryWrapper<DiscusscuxiaohuodongEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusscuxiaohuodongVO selectVO(QueryWrapper<DiscusscuxiaohuodongEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusscuxiaohuodongView> selectListView(QueryWrapper<DiscusscuxiaohuodongEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusscuxiaohuodongView selectView(QueryWrapper<DiscusscuxiaohuodongEntity> wrapper) {
        DiscusscuxiaohuodongEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscusscuxiaohuodongView(entity);
        } else {
            return null;
        }
	}


}
