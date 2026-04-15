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

import com.yb.entity.PeijianleixingEntity;
import com.yb.entity.view.PeijianleixingView;

import com.yb.service.PeijianleixingService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 配件类型
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
@RestController
@RequestMapping("/peijianleixing")
public class PeijianleixingController {
    @Autowired
    private PeijianleixingService peijianleixingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,PeijianleixingEntity peijianleixing,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<PeijianleixingEntity> ew = new QueryWrapper<PeijianleixingEntity>();


        //查询结果
		PageUtils page = peijianleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, peijianleixing), params), params));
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
    public R list(@RequestParam Map<String, Object> params,PeijianleixingEntity peijianleixing,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<PeijianleixingEntity> ew = new QueryWrapper<PeijianleixingEntity>();

        //查询结果
		PageUtils page = peijianleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, peijianleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( PeijianleixingEntity peijianleixing){
       	QueryWrapper<PeijianleixingEntity> ew = new QueryWrapper<PeijianleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( peijianleixing, "peijianleixing"));
        return R.ok().put("data", peijianleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(PeijianleixingEntity peijianleixing){
        QueryWrapper< PeijianleixingEntity> ew = new QueryWrapper< PeijianleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( peijianleixing, "peijianleixing"));
		PeijianleixingView peijianleixingView =  peijianleixingService.selectView(ew);
		return R.ok("查询配件类型成功").put("data", peijianleixingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        PeijianleixingEntity peijianleixing = peijianleixingService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(peijianleixing,deSens);
        return R.ok().put("data", peijianleixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        PeijianleixingEntity peijianleixing = peijianleixingService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(peijianleixing,deSens);
        return R.ok().put("data", peijianleixing);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody PeijianleixingEntity peijianleixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(peijianleixingService.count(new QueryWrapper<PeijianleixingEntity>().eq("accessorytype", peijianleixing.getAccessorytype()))>0) {
            return R.error("配件类型已存在");
        }
        //ValidatorUtils.validateEntity(peijianleixing);
        peijianleixingService.save(peijianleixing);
        return R.ok().put("data",peijianleixing.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody PeijianleixingEntity peijianleixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(peijianleixingService.count(new QueryWrapper<PeijianleixingEntity>().eq("accessorytype", peijianleixing.getAccessorytype()))>0) {
            return R.error("配件类型已存在");
        }
        //ValidatorUtils.validateEntity(peijianleixing);
        peijianleixingService.save(peijianleixing);
        return R.ok().put("data",peijianleixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody PeijianleixingEntity peijianleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(peijianleixing);
        //验证字段唯一性，否则返回错误信息
        if(peijianleixingService.count(new QueryWrapper<PeijianleixingEntity>().ne("id", peijianleixing.getId()).eq("accessorytype", peijianleixing.getAccessorytype()))>0) {
            return R.error("配件类型已存在");
        }
        //全部更新
        peijianleixingService.updateById(peijianleixing);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        peijianleixingService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
