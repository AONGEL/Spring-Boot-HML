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
import com.service.TokenService;
import com.entity.TokenEntity;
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

import com.entity.QiumiEntity;
import com.entity.view.QiumiView;

import com.service.QiumiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 球迷
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-17 16:37:41
 */
@RestController
@RequestMapping("/qiumi")
public class QiumiController {
    @Autowired
    private QiumiService qiumiService;







	@Autowired
	private TokenService tokenService;

	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		// 根据登录查询用户信息
        QiumiEntity u = qiumiService.selectOne(new EntityWrapper<QiumiEntity>().eq("qiumizhanghao", username));
        if(u==null || !u.getMima().equals(password)) {
            //账号或密码不正确提示
			return R.error("账号或密码不正确");
		}
        // 获取登录token
        String token = tokenService.generateToken(u.getId(), username,"qiumi",  "球迷" );
        //返回token
		return R.ok().put("token", token);
	}



	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody QiumiEntity qiumi){
    	//ValidatorUtils.validateEntity(qiumi);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	QiumiEntity u = qiumiService.selectOne(new EntityWrapper<QiumiEntity>().eq("qiumizhanghao", qiumi.getQiumizhanghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
        //判断是否存在相同球迷账号，否则返回错误信息
        if(qiumiService.selectCount(new EntityWrapper<QiumiEntity>().eq("qiumizhanghao", qiumi.getQiumizhanghao()))>0) {
            return R.error("球迷账号已存在");
        }
		Long uId = new Date().getTime();
		qiumi.setId(uId);
        //保存用户
        qiumiService.insert(qiumi);
        return R.ok();
    }



	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}

	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        QiumiEntity u = qiumiService.selectById(id);
        return R.ok().put("data", u);
    }

    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	//根据登录账号判断是否存在用户信息，否则返回错误信息
        QiumiEntity u = qiumiService.selectOne(new EntityWrapper<QiumiEntity>().eq("qiumizhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        //重置密码为123456
        u.setMima("123456");
        qiumiService.updateById(u);
        return R.ok("密码已重置为：123456");
    }

    /**
     * 获取账号列表
     */
    @RequestMapping("/accountList")
    public R getAccountList(@RequestParam Map<String, Object> params,QiumiEntity qiumi){
        EntityWrapper<QiumiEntity> ew = new EntityWrapper<QiumiEntity>();
        Wrapper<QiumiEntity> wrapper =MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiumi), params), params);
        List<Map> list = qiumiService.selectList(wrapper).stream().map(v -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", v.getId());
            map.put("account", v.getQiumizhanghao());
            return map;
        }).collect(Collectors.toList());
        return R.ok().put("data", list);
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QiumiEntity qiumi,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QiumiEntity> ew = new EntityWrapper<QiumiEntity>();


        //查询结果
		PageUtils page = qiumiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiumi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,QiumiEntity qiumi,
                @RequestParam(required = false) Double moneystart,
                @RequestParam(required = false) Double moneyend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QiumiEntity> ew = new EntityWrapper<QiumiEntity>();
        if(moneystart!=null) ew.ge("money", moneystart);
        if(moneyend!=null) ew.le("money", moneyend);

        //查询结果
		PageUtils page = qiumiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiumi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QiumiEntity qiumi){
       	EntityWrapper<QiumiEntity> ew = new EntityWrapper<QiumiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( qiumi, "qiumi"));
        return R.ok().put("data", qiumiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QiumiEntity qiumi){
        EntityWrapper< QiumiEntity> ew = new EntityWrapper< QiumiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( qiumi, "qiumi"));
		QiumiView qiumiView =  qiumiService.selectView(ew);
		return R.ok("查询球迷成功").put("data", qiumiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QiumiEntity qiumi = qiumiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(qiumi,deSens);
        return R.ok().put("data", qiumi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QiumiEntity qiumi = qiumiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(qiumi,deSens);
        return R.ok().put("data", qiumi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增球迷")
    public R save(@RequestBody QiumiEntity qiumi, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(qiumiService.selectCount(new EntityWrapper<QiumiEntity>().eq("qiumizhanghao", qiumi.getQiumizhanghao()))>0) {
            return R.error("球迷账号已存在");
        }
        //ValidatorUtils.validateEntity(qiumi);
        //验证账号唯一性，否则返回错误信息
        QiumiEntity u = qiumiService.selectOne(new EntityWrapper<QiumiEntity>().eq("qiumizhanghao", qiumi.getQiumizhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	qiumi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		qiumi.setId(new Date().getTime());
        qiumiService.insert(qiumi);
        return R.ok().put("data",qiumi.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增球迷")
    @RequestMapping("/add")
    public R add(@RequestBody QiumiEntity qiumi, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(qiumiService.selectCount(new EntityWrapper<QiumiEntity>().eq("qiumizhanghao", qiumi.getQiumizhanghao()))>0) {
            return R.error("球迷账号已存在");
        }
        //ValidatorUtils.validateEntity(qiumi);
        //验证账号唯一性，否则返回错误信息
        QiumiEntity u = qiumiService.selectOne(new EntityWrapper<QiumiEntity>().eq("qiumizhanghao", qiumi.getQiumizhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	qiumi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		qiumi.setId(new Date().getTime());
        qiumiService.insert(qiumi);
        return R.ok().put("data",qiumi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改球迷")
    public R update(@RequestBody QiumiEntity qiumi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qiumi);
        //验证字段唯一性，否则返回错误信息
        if(qiumiService.selectCount(new EntityWrapper<QiumiEntity>().ne("id", qiumi.getId()).eq("qiumizhanghao", qiumi.getQiumizhanghao()))>0) {
            return R.error("球迷账号已存在");
        }
        //全部更新
        qiumiService.updateById(qiumi);
        if(null!=qiumi.getQiumizhanghao())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(qiumi.getQiumizhanghao());
            tokenService.update(tokenEntity, new EntityWrapper<TokenEntity>().eq("userid", qiumi.getId()));
        }
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除球迷")
    public R delete(@RequestBody Long[] ids){
        qiumiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
