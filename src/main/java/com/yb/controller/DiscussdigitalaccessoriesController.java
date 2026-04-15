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

import com.yb.entity.DiscussdigitalaccessoriesEntity;
import com.yb.entity.view.DiscussdigitalaccessoriesView;

import com.yb.service.DiscussdigitalaccessoriesService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 数码配件
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-08 21:41:42
 */
@RestController
@RequestMapping("/discussdigitalaccessories")
public class DiscussdigitalaccessoriesController {
    @Autowired
    private DiscussdigitalaccessoriesService discussdigitalaccessoriesService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussdigitalaccessoriesEntity discussdigitalaccessories,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiscussdigitalaccessoriesEntity> ew = new QueryWrapper<DiscussdigitalaccessoriesEntity>();


        //查询结果
		PageUtils page = discussdigitalaccessoriesService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussdigitalaccessories), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DiscussdigitalaccessoriesEntity discussdigitalaccessories,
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
        QueryWrapper<DiscussdigitalaccessoriesEntity> ew = new QueryWrapper<DiscussdigitalaccessoriesEntity>();
        if(scorestart!=null) ew.ge("score", scorestart);
        if(scoreend!=null) ew.le("score", scoreend);
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(istopstart!=null) ew.ge("istop", istopstart);
        if(istopend!=null) ew.le("istop", istopend);

        //查询结果
		PageUtils page = discussdigitalaccessoriesService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussdigitalaccessories), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussdigitalaccessoriesEntity discussdigitalaccessories){
       	QueryWrapper<DiscussdigitalaccessoriesEntity> ew = new QueryWrapper<DiscussdigitalaccessoriesEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussdigitalaccessories, "discussdigitalaccessories"));
        return R.ok().put("data", discussdigitalaccessoriesService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussdigitalaccessoriesEntity discussdigitalaccessories){
        QueryWrapper< DiscussdigitalaccessoriesEntity> ew = new QueryWrapper< DiscussdigitalaccessoriesEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussdigitalaccessories, "discussdigitalaccessories"));
		DiscussdigitalaccessoriesView discussdigitalaccessoriesView =  discussdigitalaccessoriesService.selectView(ew);
		return R.ok("查询数码配件成功").put("data", discussdigitalaccessoriesView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussdigitalaccessoriesEntity discussdigitalaccessories = discussdigitalaccessoriesService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussdigitalaccessories,deSens);
        return R.ok().put("data", discussdigitalaccessories);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussdigitalaccessoriesEntity discussdigitalaccessories = discussdigitalaccessoriesService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussdigitalaccessories,deSens);
        return R.ok().put("data", discussdigitalaccessories);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussdigitalaccessoriesEntity discussdigitalaccessories, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussdigitalaccessories);
        discussdigitalaccessoriesService.save(discussdigitalaccessories);
        return R.ok().put("data",discussdigitalaccessories.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussdigitalaccessoriesEntity discussdigitalaccessories, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussdigitalaccessories);
        discussdigitalaccessoriesService.save(discussdigitalaccessories);
        return R.ok().put("data",discussdigitalaccessories.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussdigitalaccessoriesEntity discussdigitalaccessories = discussdigitalaccessoriesService.getOne(new QueryWrapper<DiscussdigitalaccessoriesEntity>().eq("", username));
        return R.ok().put("data", discussdigitalaccessories);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussdigitalaccessoriesEntity discussdigitalaccessories, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussdigitalaccessories);
        //全部更新
        discussdigitalaccessoriesService.updateById(discussdigitalaccessories);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussdigitalaccessoriesService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussdigitalaccessoriesEntity discussdigitalaccessories, HttpServletRequest request,String pre){
        QueryWrapper<DiscussdigitalaccessoriesEntity> ew = new QueryWrapper<DiscussdigitalaccessoriesEntity>();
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

		PageUtils page = discussdigitalaccessoriesService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussdigitalaccessories), params), params));
        return R.ok().put("data", page);
    }




    // hasAlipay:$hasAlipay




}
