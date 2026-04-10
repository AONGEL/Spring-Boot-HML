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

import com.entity.ChangdijianchaEntity;
import com.entity.view.ChangdijianchaView;

import com.service.ChangdijianchaService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 场地检查
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
@RestController
@RequestMapping("/changdijiancha")
public class ChangdijianchaController {
    @Autowired
    private ChangdijianchaService changdijianchaService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChangdijianchaEntity changdijiancha,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("qiuduiguanliyuan")) {
			changdijiancha.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ChangdijianchaEntity> ew = new EntityWrapper<ChangdijianchaEntity>();


        //查询结果
		PageUtils page = changdijianchaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changdijiancha), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ChangdijianchaEntity changdijiancha,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date jianchashijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date jianchashijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ChangdijianchaEntity> ew = new EntityWrapper<ChangdijianchaEntity>();
        if(jianchashijianstart!=null) ew.ge("jianchashijian", jianchashijianstart);
        if(jianchashijianend!=null) ew.le("jianchashijian", jianchashijianend);

        //查询结果
		PageUtils page = changdijianchaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changdijiancha), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChangdijianchaEntity changdijiancha){
       	EntityWrapper<ChangdijianchaEntity> ew = new EntityWrapper<ChangdijianchaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( changdijiancha, "changdijiancha"));
        return R.ok().put("data", changdijianchaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChangdijianchaEntity changdijiancha){
        EntityWrapper< ChangdijianchaEntity> ew = new EntityWrapper< ChangdijianchaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( changdijiancha, "changdijiancha"));
		ChangdijianchaView changdijianchaView =  changdijianchaService.selectView(ew);
		return R.ok("查询场地检查成功").put("data", changdijianchaView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChangdijianchaEntity changdijiancha = changdijianchaService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changdijiancha,deSens);
        return R.ok().put("data", changdijiancha);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChangdijianchaEntity changdijiancha = changdijianchaService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changdijiancha,deSens);
        return R.ok().put("data", changdijiancha);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增场地检查")
    public R save(@RequestBody ChangdijianchaEntity changdijiancha, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changdijiancha);
        changdijianchaService.insert(changdijiancha);
        return R.ok().put("data",changdijiancha.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增场地检查")
    @RequestMapping("/add")
    public R add(@RequestBody ChangdijianchaEntity changdijiancha, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changdijiancha);
        changdijianchaService.insert(changdijiancha);
        return R.ok().put("data",changdijiancha.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改场地检查")
    public R update(@RequestBody ChangdijianchaEntity changdijiancha, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changdijiancha);
        //全部更新
        changdijianchaService.updateById(changdijiancha);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除场地检查")
    public R delete(@RequestBody Long[] ids){
        changdijianchaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
