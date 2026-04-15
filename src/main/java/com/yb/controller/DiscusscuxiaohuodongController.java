package com.yb.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.yb.utils.*;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.yb.annotation.IgnoreAuth;

import com.yb.entity.DiscusscuxiaohuodongEntity;
import com.yb.entity.view.DiscusscuxiaohuodongView;

import com.yb.service.DiscusscuxiaohuodongService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 促销活动评论
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-08 21:41:42
 */
@RestController
@RequestMapping("/discusscuxiaohuodong")
public class DiscusscuxiaohuodongController {
    @Autowired
    private DiscusscuxiaohuodongService discusscuxiaohuodongService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscusscuxiaohuodongEntity discusscuxiaohuodong,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiscusscuxiaohuodongEntity> ew = new QueryWrapper<DiscusscuxiaohuodongEntity>();


        //查询结果
		PageUtils page = discusscuxiaohuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusscuxiaohuodong), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscusscuxiaohuodongEntity discusscuxiaohuodong,
                @RequestParam(required = false) Double scorestart,
                @RequestParam(required = false) Double scoreend,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double istopstart,
                @RequestParam(required = false) Double istopend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiscusscuxiaohuodongEntity> ew = new QueryWrapper<DiscusscuxiaohuodongEntity>();
        if(scorestart!=null) ew.ge("score", scorestart);
        if(scoreend!=null) ew.le("score", scoreend);
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(istopstart!=null) ew.ge("istop", istopstart);
        if(istopend!=null) ew.le("istop", istopend);

        //查询结果
		PageUtils page = discusscuxiaohuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusscuxiaohuodong), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscusscuxiaohuodongEntity discusscuxiaohuodong){
       	QueryWrapper<DiscusscuxiaohuodongEntity> ew = new QueryWrapper<DiscusscuxiaohuodongEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discusscuxiaohuodong, "discusscuxiaohuodong"));
        return R.ok().put("data", discusscuxiaohuodongService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscusscuxiaohuodongEntity discusscuxiaohuodong){
        QueryWrapper< DiscusscuxiaohuodongEntity> ew = new QueryWrapper< DiscusscuxiaohuodongEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discusscuxiaohuodong, "discusscuxiaohuodong"));
		DiscusscuxiaohuodongView discusscuxiaohuodongView =  discusscuxiaohuodongService.selectView(ew);
		return R.ok("查询促销活动评论成功").put("data", discusscuxiaohuodongView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscusscuxiaohuodongEntity discusscuxiaohuodong = discusscuxiaohuodongService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discusscuxiaohuodong,deSens);
        return R.ok().put("data", discusscuxiaohuodong);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscusscuxiaohuodongEntity discusscuxiaohuodong = discusscuxiaohuodongService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discusscuxiaohuodong,deSens);
        return R.ok().put("data", discusscuxiaohuodong);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscusscuxiaohuodongEntity discusscuxiaohuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusscuxiaohuodong);
        discusscuxiaohuodongService.save(discusscuxiaohuodong);
        return R.ok().put("data",discusscuxiaohuodong.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscusscuxiaohuodongEntity discusscuxiaohuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusscuxiaohuodong);
        discusscuxiaohuodongService.save(discusscuxiaohuodong);
        return R.ok().put("data",discusscuxiaohuodong.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscusscuxiaohuodongEntity discusscuxiaohuodong = discusscuxiaohuodongService.getOne(new QueryWrapper<DiscusscuxiaohuodongEntity>().eq("", username));
        return R.ok().put("data", discusscuxiaohuodong);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscusscuxiaohuodongEntity discusscuxiaohuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusscuxiaohuodong);
        //全部更新
        discusscuxiaohuodongService.updateById(discusscuxiaohuodong);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discusscuxiaohuodongService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscusscuxiaohuodongEntity discusscuxiaohuodong, HttpServletRequest request,String pre){
        QueryWrapper<DiscusscuxiaohuodongEntity> ew = new QueryWrapper<DiscusscuxiaohuodongEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = discusscuxiaohuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusscuxiaohuodong), params), params));
        return R.ok().put("data", page);
    }




    // hasAlipay:$hasAlipay




}
