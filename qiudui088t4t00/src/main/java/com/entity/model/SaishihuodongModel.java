package com.entity.model;

import com.entity.SaishihuodongEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 赛事活动
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
public class SaishihuodongModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 赛事名称
	 */
	
	private String saishimingcheng;
		
	/**
	 * 赛事海报
	 */
	
	private String saishihaibao;
		
	/**
	 * 活动类型
	 */
	
	private String huodongleixing;
		
	/**
	 * 日程开始日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date richengkaishiriqi;
		
	/**
	 * 日程结束日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date richengjieshuriqi;
		
	/**
	 * 开始时段
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date kaishishiduan;
		
	/**
	 * 结束时段
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date jieshushiduan;
		
	/**
	 * 可容人数
	 */
	
	private Integer kerongrenshu;
		
	/**
	 * 活动简介
	 */
	
	private String huodongjianjie;
		
	/**
	 * 活动详情
	 */
	
	private String huodongxiangqing;
		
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
	 * 设置：赛事名称
	 */
	 
	public void setSaishimingcheng(String saishimingcheng) {
		this.saishimingcheng = saishimingcheng;
	}
	
	/**
	 * 获取：赛事名称
	 */
	public String getSaishimingcheng() {
		return saishimingcheng;
	}
				
	
	/**
	 * 设置：赛事海报
	 */
	 
	public void setSaishihaibao(String saishihaibao) {
		this.saishihaibao = saishihaibao;
	}
	
	/**
	 * 获取：赛事海报
	 */
	public String getSaishihaibao() {
		return saishihaibao;
	}
				
	
	/**
	 * 设置：活动类型
	 */
	 
	public void setHuodongleixing(String huodongleixing) {
		this.huodongleixing = huodongleixing;
	}
	
	/**
	 * 获取：活动类型
	 */
	public String getHuodongleixing() {
		return huodongleixing;
	}
				
	
	/**
	 * 设置：日程开始日期
	 */
	 
	public void setRichengkaishiriqi(Date richengkaishiriqi) {
		this.richengkaishiriqi = richengkaishiriqi;
	}
	
	/**
	 * 获取：日程开始日期
	 */
	public Date getRichengkaishiriqi() {
		return richengkaishiriqi;
	}
				
	
	/**
	 * 设置：日程结束日期
	 */
	 
	public void setRichengjieshuriqi(Date richengjieshuriqi) {
		this.richengjieshuriqi = richengjieshuriqi;
	}
	
	/**
	 * 获取：日程结束日期
	 */
	public Date getRichengjieshuriqi() {
		return richengjieshuriqi;
	}
				
	
	/**
	 * 设置：开始时段
	 */
	 
	public void setKaishishiduan(Date kaishishiduan) {
		this.kaishishiduan = kaishishiduan;
	}
	
	/**
	 * 获取：开始时段
	 */
	public Date getKaishishiduan() {
		return kaishishiduan;
	}
				
	
	/**
	 * 设置：结束时段
	 */
	 
	public void setJieshushiduan(Date jieshushiduan) {
		this.jieshushiduan = jieshushiduan;
	}
	
	/**
	 * 获取：结束时段
	 */
	public Date getJieshushiduan() {
		return jieshushiduan;
	}
				
	
	/**
	 * 设置：可容人数
	 */
	 
	public void setKerongrenshu(Integer kerongrenshu) {
		this.kerongrenshu = kerongrenshu;
	}
	
	/**
	 * 获取：可容人数
	 */
	public Integer getKerongrenshu() {
		return kerongrenshu;
	}
				
	
	/**
	 * 设置：活动简介
	 */
	 
	public void setHuodongjianjie(String huodongjianjie) {
		this.huodongjianjie = huodongjianjie;
	}
	
	/**
	 * 获取：活动简介
	 */
	public String getHuodongjianjie() {
		return huodongjianjie;
	}
				
	
	/**
	 * 设置：活动详情
	 */
	 
	public void setHuodongxiangqing(String huodongxiangqing) {
		this.huodongxiangqing = huodongxiangqing;
	}
	
	/**
	 * 获取：活动详情
	 */
	public String getHuodongxiangqing() {
		return huodongxiangqing;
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
