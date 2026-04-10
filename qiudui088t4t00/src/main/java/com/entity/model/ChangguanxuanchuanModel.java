package com.entity.model;

import com.entity.ChangguanxuanchuanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 场馆宣传
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-17 16:37:42
 */
public class ChangguanxuanchuanModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 宣传海报
	 */
	
	private String xuanchuanhaibao;
		
	/**
	 * 宣传标题
	 */
	
	private String xuanchuanbiaoti;
		
	/**
	 * 宣传类型
	 */
	
	private String xuanchuanleixing;
		
	/**
	 * 开放日期
	 */
	
	private String kaifangriqi;
		
	/**
	 * 开放时段
	 */
	
	private String kaifangshiduan;
		
	/**
	 * 视频素材
	 */
	
	private String shipinsucai;
		
	/**
	 * 宣传内容
	 */
	
	private String xuanchuanneirong;
		
	/**
	 * 宣传简介
	 */
	
	private String xuanchuanjianjie;
		
	/**
	 * 发布时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date fabushijian;
		
	/**
	 * 账号
	 */
	
	private String zhanghao;
		
	/**
	 * 负责人
	 */
	
	private String fuzeren;
				
	
	/**
	 * 设置：宣传海报
	 */
	 
	public void setXuanchuanhaibao(String xuanchuanhaibao) {
		this.xuanchuanhaibao = xuanchuanhaibao;
	}
	
	/**
	 * 获取：宣传海报
	 */
	public String getXuanchuanhaibao() {
		return xuanchuanhaibao;
	}
				
	
	/**
	 * 设置：宣传标题
	 */
	 
	public void setXuanchuanbiaoti(String xuanchuanbiaoti) {
		this.xuanchuanbiaoti = xuanchuanbiaoti;
	}
	
	/**
	 * 获取：宣传标题
	 */
	public String getXuanchuanbiaoti() {
		return xuanchuanbiaoti;
	}
				
	
	/**
	 * 设置：宣传类型
	 */
	 
	public void setXuanchuanleixing(String xuanchuanleixing) {
		this.xuanchuanleixing = xuanchuanleixing;
	}
	
	/**
	 * 获取：宣传类型
	 */
	public String getXuanchuanleixing() {
		return xuanchuanleixing;
	}
				
	
	/**
	 * 设置：开放日期
	 */
	 
	public void setKaifangriqi(String kaifangriqi) {
		this.kaifangriqi = kaifangriqi;
	}
	
	/**
	 * 获取：开放日期
	 */
	public String getKaifangriqi() {
		return kaifangriqi;
	}
				
	
	/**
	 * 设置：开放时段
	 */
	 
	public void setKaifangshiduan(String kaifangshiduan) {
		this.kaifangshiduan = kaifangshiduan;
	}
	
	/**
	 * 获取：开放时段
	 */
	public String getKaifangshiduan() {
		return kaifangshiduan;
	}
				
	
	/**
	 * 设置：视频素材
	 */
	 
	public void setShipinsucai(String shipinsucai) {
		this.shipinsucai = shipinsucai;
	}
	
	/**
	 * 获取：视频素材
	 */
	public String getShipinsucai() {
		return shipinsucai;
	}
				
	
	/**
	 * 设置：宣传内容
	 */
	 
	public void setXuanchuanneirong(String xuanchuanneirong) {
		this.xuanchuanneirong = xuanchuanneirong;
	}
	
	/**
	 * 获取：宣传内容
	 */
	public String getXuanchuanneirong() {
		return xuanchuanneirong;
	}
				
	
	/**
	 * 设置：宣传简介
	 */
	 
	public void setXuanchuanjianjie(String xuanchuanjianjie) {
		this.xuanchuanjianjie = xuanchuanjianjie;
	}
	
	/**
	 * 获取：宣传简介
	 */
	public String getXuanchuanjianjie() {
		return xuanchuanjianjie;
	}
				
	
	/**
	 * 设置：发布时间
	 */
	 
	public void setFabushijian(Date fabushijian) {
		this.fabushijian = fabushijian;
	}
	
	/**
	 * 获取：发布时间
	 */
	public Date getFabushijian() {
		return fabushijian;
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
