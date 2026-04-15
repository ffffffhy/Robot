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

import com.yb.entity.DigitalaccessoriesforecastEntity;
import com.yb.entity.view.DigitalaccessoriesforecastView;

import com.yb.service.DigitalaccessoriesforecastService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;
import com.yb.service.DigitalaccessoriesService;
import com.yb.entity.DigitalaccessoriesEntity;
import com.yb.algorithm.AlgorithmFactory;
import java.util.stream.Stream;
import org.springframework.util.ResourceUtils;
import java.io.File;

/**
 * 销量预测
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
@RestController
@RequestMapping("/digitalaccessoriesforecast")
public class DigitalaccessoriesforecastController {
    @Autowired
    private DigitalaccessoriesforecastService digitalaccessoriesforecastService;
    @Autowired
    private DigitalaccessoriesService digitalaccessoriesService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DigitalaccessoriesforecastEntity digitalaccessoriesforecast,
		HttpServletRequest request){
        if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
            digitalaccessoriesforecast.setUserid((Long)request.getSession().getAttribute("userId"));
        }
        //设置查询条件
        QueryWrapper<DigitalaccessoriesforecastEntity> ew = new QueryWrapper<DigitalaccessoriesforecastEntity>();


        //查询结果
		PageUtils page = digitalaccessoriesforecastService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, digitalaccessoriesforecast), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DigitalaccessoriesforecastEntity digitalaccessoriesforecast,
                @RequestParam(required = false) Double pricestart,
                @RequestParam(required = false) Double priceend,
                @RequestParam(required = false) Double salesstart,
                @RequestParam(required = false) Double salesend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DigitalaccessoriesforecastEntity> ew = new QueryWrapper<DigitalaccessoriesforecastEntity>();
        if(pricestart!=null) ew.ge("price", pricestart);
        if(priceend!=null) ew.le("price", priceend);
        if(salesstart!=null) ew.ge("sales", salesstart);
        if(salesend!=null) ew.le("sales", salesend);

        //查询结果
		PageUtils page = digitalaccessoriesforecastService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, digitalaccessoriesforecast), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DigitalaccessoriesforecastEntity digitalaccessoriesforecast){
       	QueryWrapper<DigitalaccessoriesforecastEntity> ew = new QueryWrapper<DigitalaccessoriesforecastEntity>();
      	ew.allEq(MPUtil.allEQMapPre( digitalaccessoriesforecast, "digitalaccessoriesforecast"));
        return R.ok().put("data", digitalaccessoriesforecastService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DigitalaccessoriesforecastEntity digitalaccessoriesforecast){
        QueryWrapper< DigitalaccessoriesforecastEntity> ew = new QueryWrapper< DigitalaccessoriesforecastEntity>();
 		ew.allEq(MPUtil.allEQMapPre( digitalaccessoriesforecast, "digitalaccessoriesforecast"));
		DigitalaccessoriesforecastView digitalaccessoriesforecastView =  digitalaccessoriesforecastService.selectView(ew);
		return R.ok("查询销量预测成功").put("data", digitalaccessoriesforecastView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DigitalaccessoriesforecastEntity digitalaccessoriesforecast = digitalaccessoriesforecastService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(digitalaccessoriesforecast,deSens);
        return R.ok().put("data", digitalaccessoriesforecast);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DigitalaccessoriesforecastEntity digitalaccessoriesforecast = digitalaccessoriesforecastService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(digitalaccessoriesforecast,deSens);
        return R.ok().put("data", digitalaccessoriesforecast);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DigitalaccessoriesforecastEntity digitalaccessoriesforecast, HttpServletRequest request){
        //ValidatorUtils.validateEntity(digitalaccessoriesforecast);
        if(digitalaccessoriesforecast.getUserid()==null){
            digitalaccessoriesforecast.setUserid((Long) request.getSession().getAttribute("userId"));
        }
        digitalaccessoriesforecastService.save(digitalaccessoriesforecast);
        return R.ok().put("data",digitalaccessoriesforecast.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DigitalaccessoriesforecastEntity digitalaccessoriesforecast, HttpServletRequest request){
        //ValidatorUtils.validateEntity(digitalaccessoriesforecast);
        digitalaccessoriesforecastService.save(digitalaccessoriesforecast);
        return R.ok().put("data",digitalaccessoriesforecast.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DigitalaccessoriesforecastEntity digitalaccessoriesforecast, HttpServletRequest request){
        //ValidatorUtils.validateEntity(digitalaccessoriesforecast);
        //全部更新
        digitalaccessoriesforecastService.updateById(digitalaccessoriesforecast);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        digitalaccessoriesforecastService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




    /**
     * 获取预测图片
     *
     * @return
     */
    @RequestMapping("/forecastimgs")
    public R forecastimgs() {
        try {
            File uploadDir = new File(ResourceUtils.getURL("classpath:static").getPath(), "upload");

            if (!uploadDir.exists() || !uploadDir.isDirectory()) {
                return R.error("指定的目录不存在或不是一个有效文件夹");
            }
            Set<String> modelNames = new HashSet<>();
            modelNames.add("Digitalaccessoriesforecast_随机森林回归".replace("回归","").replace("分类",""));
            // 使用 Files.list 遍历目录，筛选符合条件的 .png 文件
            List<String> list = java.nio.file.Files.list(uploadDir.toPath())
                    .filter(path -> path.toString().endsWith(".png") &&
                            modelNames.stream().anyMatch(name -> path.getFileName().toString().contains(name)))
                    .map(path -> "upload/" + path.getFileName().toString()) // 构建相对路径
                    .collect(Collectors.toList());
            if (list.isEmpty()) {
                return R.error("请先完成预测");
            }
            return R.ok().put("data", list);
        } catch (IOException e) {
            e.printStackTrace();
            return R.error("服务器内部错误，请稍后再试");
        }
    }

    /**
      * 随机森林回归 预测算法
      */
    @RequestMapping("/forecast")
    public R forecast(HttpServletRequest request) throws Exception {
        // 创建查询包装器，设置SQL查询字段，并确保字段不为空
        QueryWrapper<DigitalaccessoriesEntity> wrapper = new QueryWrapper<>();
        // 预测特征值字段
        String[] featureNames = "accessoryname,brand,price".split(",");
        // 预测目标字段
        String[] targetNames = "sales".split(",");
        // 分类特征字段
        String[] categoricalFeaturesNames = new String[0];
        // 合并特征值和目标值数组，用于SQL查询
        String[] allFields = Stream.of(featureNames, targetNames, categoricalFeaturesNames).flatMap(Arrays::stream).toArray(String[]::new);
        wrapper.select(allFields);
        for (String arr : allFields) {
            wrapper.isNotNull(arr).ne(arr, "");
        }
        // 1. 获取请求数据列表
        Map<String, Object> params = CommonUtil.parseRequest(request);
        // 2. 获取数据列表
        List<Map<String, Object>> dataList =digitalaccessoriesService.listMaps(wrapper);
        // 3. 使用指定模型进行预测，并返回预测结果
        List<Map<String, Object>> result = AlgorithmFactory.getAlgorithm("随机森林回归").train("Digitalaccessoriesforecast", dataList, Arrays.asList(featureNames), Arrays.asList(targetNames), Arrays.asList(categoricalFeaturesNames)).predict(params).generateVisualization().getPredictResult();
        // 4. 更新数据库
        for (Map<String, Object> forecastRes : result) {
            UpdateWrapper<DigitalaccessoriesforecastEntity> ew = new UpdateWrapper<>();
            ew.eq("id", params.get("id"));
            for (Map.Entry<String, Object> entry : forecastRes.entrySet()) {
                ew.set(entry.getKey(),entry.getValue());
                digitalaccessoriesforecastService.update(ew);
            }
        }
        return R.ok();
    }
}
