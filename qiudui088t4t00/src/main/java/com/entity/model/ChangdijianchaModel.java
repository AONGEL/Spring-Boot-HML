package com.entity.model;

import com.entity.ChangdijianchaEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 场地检查
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
public class ChangdijianchaModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 场地封面
	 */
	
	private String changdifengmian;
		
	/**
	 * 场地类型
	 */
	
	private String changdileixing;
		
	/**
	 * 检查项目
	 */
	
	private String jianchaxiangmu;
		
	/**
	 * 检查结果
	 */
	
	private String jianchajieguo;
		
	/**
	 * 隐患描述
	 */
	
	private String yinhuanmiaoshu;
		
	/**
	 * 检查时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date jianchashijian;
		
	/**
	 * 检查详情
	 */
	
	private String jianchaxiangqing;
		
	/**
	 * 账号
	 */
	
	private String zhanghao;
		
	/**
	 * 负责人
	 */
	
	private String fuzeren;
				
	
	/**
	 * 设置：场地封面
	 */
	 
	public void setChangdifengmian(String changdifengmian) {
		this.changdifengmian = changdifengmian;
	}
	
	/**
	 * 获取：场地封面
	 */
	public String getChangdifengmian() {
		return changdifengmian;
	}
				
	
	/**
	 * 设置：场地类型
	 */
	 
	public void setChangdileixing(String changdileixing) {
		this.changdileixing = changdileixing;
	}
	
	/**
	 * 获取：场地类型
	 */
	public String getChangdileixing() {
		return changdileixing;
	}
				
	
	/**
	 * 设置：检查项目
	 */
	 
	public void setJianchaxiangmu(String jianchaxiangmu) {
		this.jianchaxiangmu = jianchaxiangmu;
	}
	
	/**
	 * 获取：检查项目
	 */
	public String getJianchaxiangmu() {
		return jianchaxiangmu;
	}
				
	
	/**
	 * 设置：检查结果
	 */
	 
	public void setJianchajieguo(String jianchajieguo) {
		this.jianchajieguo = jianchajieguo;
	}
	
	/**
	 * 获取：检查结果
	 */
	public String getJianchajieguo() {
		return jianchajieguo;
	}
				
	
	/**
	 * 设置：隐患描述
	 */
	 
	public void setYinhuanmiaoshu(String yinhuanmiaoshu) {
		this.yinhuanmiaoshu = yinhuanmiaoshu;
	}
	
	/**
	 * 获取：隐患描述
	 */
	public String getYinhuanmiaoshu() {
		return yinhuanmiaoshu;
	}
				
	
	/**
	 * 设置：检查时间
	 */
	 
	public void setJianchashijian(Date jianchashijian) {
		this.jianchashijian = jianchashijian;
	}
	
	/**
	 * 获取：检查时间
	 */
	public Date getJianchashijian() {
		return jianchashijian;
	}
				
	
	/**
	 * 设置：检查详情
	 */
	 
	public void setJianchaxiangqing(String jianchaxiangqing) {
		this.jianchaxiangqing = jianchaxiangqing;
	}
	
	/**
	 * 获取：检查详情
	 */
	public String getJianchaxiangqing() {
		return jianchaxiangqing;
	}
				
	
	/**
	 * 设置：账号
	 */
	 
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	
	/**
	 * 获取：账号
	 */
	public String getZhanghao() {
		return zhanghao;
	}
				
	
	/**
	 * 设置：负责人
	 */
	 
	public void setFuzeren(String fuzeren) {
		this.fuzeren = fuzeren;
	}
	
	/**
	 * 获取：负责人
	 */
	public String getFuzeren() {
		return fuzeren;
	}
			
}
