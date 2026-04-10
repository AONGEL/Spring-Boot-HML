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

import com.entity.AnquanshijianEntity;
import com.entity.view.AnquanshijianView;

import com.service.AnquanshijianService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 安全事件
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
@RestController
@RequestMapping("/anquanshijian")
public class AnquanshijianController {
    @Autowired
    private AnquanshijianService anquanshijianService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,AnquanshijianEntity anquanshijian,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("qiuduiguanliyuan")) {
			anquanshijian.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<AnquanshijianEntity> ew = new EntityWrapper<AnquanshijianEntity>();


        //查询结果
		PageUtils page = anquanshijianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, anquanshijian), params), params));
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
    public R list(@RequestParam Map<String, Object> params,AnquanshijianEntity anquanshijian,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fashengriqistart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fashengriqiend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fashengshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fashengshijianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date dengjishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date dengjishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<AnquanshijianEntity> ew = new EntityWrapper<AnquanshijianEntity>();
        if(fashengriqistart!=null) ew.ge("fashengriqi", fashengriqistart);
        if(fashengriqiend!=null) ew.le("fashengriqi", fashengriqiend);
        if(fashengshijianstart!=null) ew.ge("fashengshijian", fashengshijianstart);
        if(fashengshijianend!=null) ew.le("fashengshijian", fashengshijianend);
        if(dengjishijianstart!=null) ew.ge("dengjishijian", dengjishijianstart);
        if(dengjishijianend!=null) ew.le("dengjishijian", dengjishijianend);

        //查询结果
		PageUtils page = anquanshijianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, anquanshijian), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( AnquanshijianEntity anquanshijian){
       	EntityWrapper<AnquanshijianEntity> ew = new EntityWrapper<AnquanshijianEntity>();
      	ew.allEq(MPUtil.allEQMapPre( anquanshijian, "anquanshijian"));
        return R.ok().put("data", anquanshijianService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(AnquanshijianEntity anquanshijian){
        EntityWrapper< AnquanshijianEntity> ew = new EntityWrapper< AnquanshijianEntity>();
 		ew.allEq(MPUtil.allEQMapPre( anquanshijian, "anquanshijian"));
		AnquanshijianView anquanshijianView =  anquanshijianService.selectView(ew);
		return R.ok("查询安全事件成功").put("data", anquanshijianView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        AnquanshijianEntity anquanshijian = anquanshijianService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(anquanshijian,deSens);
        return R.ok().put("data", anquanshijian);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        AnquanshijianEntity anquanshijian = anquanshijianService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(anquanshijian,deSens);
        return R.ok().put("data", anquanshijian);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增安全事件")
    public R save(@RequestBody AnquanshijianEntity anquanshijian, HttpServletRequest request){
        //ValidatorUtils.validateEntity(anquanshijian);
        anquanshijianService.insert(anquanshijian);
        return R.ok().put("data",anquanshijian.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增安全事件")
    @RequestMapping("/add")
    public R add(@RequestBody AnquanshijianEntity anquanshijian, HttpServletRequest request){
        //ValidatorUtils.validateEntity(anquanshijian);
        anquanshijianService.insert(anquanshijian);
        return R.ok().put("data",anquanshijian.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改安全事件")
    public R update(@RequestBody AnquanshijianEntity anquanshijian, HttpServletRequest request){
        //ValidatorUtils.validateEntity(anquanshijian);
        //全部更新
        anquanshijianService.updateById(anquanshijian);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除安全事件")
    public R delete(@RequestBody Long[] ids){
        anquanshijianService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
