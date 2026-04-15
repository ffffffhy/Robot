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

import com.yb.entity.ShouhoushenqingEntity;
import com.yb.entity.view.ShouhoushenqingView;

import com.yb.service.ShouhoushenqingService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 售后申请
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
@RestController
@RequestMapping("/shouhoushenqing")
public class ShouhoushenqingController {
    @Autowired
    private ShouhoushenqingService shouhoushenqingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShouhoushenqingEntity shouhoushenqing,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date shenqingshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date shenqingshijianend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			shouhoushenqing.setDianpumingcheng((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			shouhoushenqing.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<ShouhoushenqingEntity> ew = new QueryWrapper<ShouhoushenqingEntity>();
        if(shenqingshijianstart!=null) ew.ge("shenqingshijian", shenqingshijianstart);
        if(shenqingshijianend!=null) ew.le("shenqingshijian", shenqingshijianend);


        //查询结果
		PageUtils page = shouhoushenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shouhoushenqing), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ShouhoushenqingEntity shouhoushenqing,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date shenqingshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date shenqingshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ShouhoushenqingEntity> ew = new QueryWrapper<ShouhoushenqingEntity>();
        if(shenqingshijianstart!=null) ew.ge("shenqingshijian", shenqingshijianstart);
        if(shenqingshijianend!=null) ew.le("shenqingshijian", shenqingshijianend);

        //查询结果
		PageUtils page = shouhoushenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shouhoushenqing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShouhoushenqingEntity shouhoushenqing){
       	QueryWrapper<ShouhoushenqingEntity> ew = new QueryWrapper<ShouhoushenqingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shouhoushenqing, "shouhoushenqing"));
        return R.ok().put("data", shouhoushenqingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShouhoushenqingEntity shouhoushenqing){
        QueryWrapper< ShouhoushenqingEntity> ew = new QueryWrapper< ShouhoushenqingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shouhoushenqing, "shouhoushenqing"));
		ShouhoushenqingView shouhoushenqingView =  shouhoushenqingService.selectView(ew);
		return R.ok("查询售后申请成功").put("data", shouhoushenqingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShouhoushenqingEntity shouhoushenqing = shouhoushenqingService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shouhoushenqing,deSens);
        return R.ok().put("data", shouhoushenqing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShouhoushenqingEntity shouhoushenqing = shouhoushenqingService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shouhoushenqing,deSens);
        return R.ok().put("data", shouhoushenqing);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShouhoushenqingEntity shouhoushenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shouhoushenqing);
        shouhoushenqingService.save(shouhoushenqing);
        return R.ok().put("data",shouhoushenqing.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShouhoushenqingEntity shouhoushenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shouhoushenqing);
        shouhoushenqingService.save(shouhoushenqing);
        return R.ok().put("data",shouhoushenqing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShouhoushenqingEntity shouhoushenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shouhoushenqing);
        //全部更新
        shouhoushenqingService.updateById(shouhoushenqing);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ShouhoushenqingEntity> list = new ArrayList<ShouhoushenqingEntity>();
        for(Long id : ids) {
            ShouhoushenqingEntity shouhoushenqing = shouhoushenqingService.getById(id);
            shouhoushenqing.setSfsh(sfsh);
            shouhoushenqing.setShhf(shhf);
            list.add(shouhoushenqing);
        }
        shouhoushenqingService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shouhoushenqingService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
