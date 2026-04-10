package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.ChangguanxuanchuanEntity;
import com.entity.view.ChangguanxuanchuanView;

import com.service.ChangguanxuanchuanService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 场馆宣传
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-17 16:37:42
 */
@RestController
@RequestMapping("/changguanxuanchuan")
public class ChangguanxuanchuanController {
    @Autowired
    private ChangguanxuanchuanService changguanxuanchuanService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChangguanxuanchuanEntity changguanxuanchuan,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("qiuduiguanliyuan")) {
			changguanxuanchuan.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ChangguanxuanchuanEntity> ew = new EntityWrapper<ChangguanxuanchuanEntity>();


        //查询结果
		PageUtils page = changguanxuanchuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changguanxuanchuan), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ChangguanxuanchuanEntity changguanxuanchuan,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ChangguanxuanchuanEntity> ew = new EntityWrapper<ChangguanxuanchuanEntity>();
        if(fabushijianstart!=null) ew.ge("fabushijian", fabushijianstart);
        if(fabushijianend!=null) ew.le("fabushijian", fabushijianend);

        //查询结果
		PageUtils page = changguanxuanchuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changguanxuanchuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChangguanxuanchuanEntity changguanxuanchuan){
       	EntityWrapper<ChangguanxuanchuanEntity> ew = new EntityWrapper<ChangguanxuanchuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( changguanxuanchuan, "changguanxuanchuan"));
        return R.ok().put("data", changguanxuanchuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChangguanxuanchuanEntity changguanxuanchuan){
        EntityWrapper< ChangguanxuanchuanEntity> ew = new EntityWrapper< ChangguanxuanchuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( changguanxuanchuan, "changguanxuanchuan"));
		ChangguanxuanchuanView changguanxuanchuanView =  changguanxuanchuanService.selectView(ew);
		return R.ok("查询场馆宣传成功").put("data", changguanxuanchuanView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChangguanxuanchuanEntity changguanxuanchuan = changguanxuanchuanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changguanxuanchuan,deSens);
        return R.ok().put("data", changguanxuanchuan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChangguanxuanchuanEntity changguanxuanchuan = changguanxuanchuanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changguanxuanchuan,deSens);
        return R.ok().put("data", changguanxuanchuan);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增场馆宣传")
    public R save(@RequestBody ChangguanxuanchuanEntity changguanxuanchuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changguanxuanchuan);
        changguanxuanchuanService.insert(changguanxuanchuan);
        return R.ok().put("data",changguanxuanchuan.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增场馆宣传")
    @RequestMapping("/add")
    public R add(@RequestBody ChangguanxuanchuanEntity changguanxuanchuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changguanxuanchuan);
        changguanxuanchuanService.insert(changguanxuanchuan);
        return R.ok().put("data",changguanxuanchuan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改场馆宣传")
    public R update(@RequestBody ChangguanxuanchuanEntity changguanxuanchuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changguanxuanchuan);
        //全部更新
        changguanxuanchuanService.updateById(changguanxuanchuan);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除场馆宣传")
    public R delete(@RequestBody Long[] ids){
        changguanxuanchuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
