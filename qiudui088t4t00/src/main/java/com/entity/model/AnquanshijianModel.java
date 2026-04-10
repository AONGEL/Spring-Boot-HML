package com.entity.model;

import com.entity.AnquanshijianEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 安全事件
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
public class AnquanshijianModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 场地封面
	 */
	
	private String changdifengmian;
		
	/**
	 * 事件类型
	 */
	
	private String shijianleixing;
		
	/**
	 * 发生日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date fashengriqi;
		
	/**
	 * 发生时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date fashengshijian;
		
	/**
	 * 影响范围
	 */
	
	private String yingxiangfanwei;
		
	/**
	 * 事件描述
	 */
	
	private String shijianmiaoshu;
		
	/**
	 * 处理措施
	 */
	
	private String chulicuoshi;
		
	/**
	 * 登记时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date dengjishijian;
		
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
	 * 设置：事件类型
	 */
	 
	public void setShijianleixing(String shijianleixing) {
		this.shijianleixing = shijianleixing;
	}
	
	/**
	 * 获取：事件类型
	 */
	public String getShijianleixing() {
		return shijianleixing;
	}
				
	
	/**
	 * 设置：发生日期
	 */
	 
	public void setFashengriqi(Date fashengriqi) {
		this.fashengriqi = fashengriqi;
	}
	
	/**
	 * 获取：发生日期
	 */
	public Date getFashengriqi() {
		return fashengriqi;
	}
				
	
	/**
	 * 设置：发生时间
	 */
	 
	public void setFashengshijian(Date fashengshijian) {
		this.fashengshijian = fashengshijian;
	}
	
	/**
	 * 获取：发生时间
	 */
	public Date getFashengshijian() {
		return fashengshijian;
	}
				
	
	/**
	 * 设置：影响范围
	 */
	 
	public void setYingxiangfanwei(String yingxiangfanwei) {
		this.yingxiangfanwei = yingxiangfanwei;
	}
	
	/**
	 * 获取：影响范围
	 */
	public String getYingxiangfanwei() {
		return yingxiangfanwei;
	}
				
	
	/**
	 * 设置：事件描述
	 */
	 
	public void setShijianmiaoshu(String shijianmiaoshu) {
		this.shijianmiaoshu = shijianmiaoshu;
	}
	
	/**
	 * 获取：事件描述
	 */
	public String getShijianmiaoshu() {
		return shijianmiaoshu;
	}
				
	
	/**
	 * 设置：处理措施
	 */
	 
	public void setChulicuoshi(String chulicuoshi) {
		this.chulicuoshi = chulicuoshi;
	}
	
	/**
	 * 获取：处理措施
	 */
	public String getChulicuoshi() {
		return chulicuoshi;
	}
				
	
	/**
	 * 设置：登记时间
	 */
	 
	public void setDengjishijian(Date dengjishijian) {
		this.dengjishijian = dengjishijian;
	}
	
	/**
	 * 获取：登记时间
	 */
	public Date getDengjishijian() {
		return dengjishijian;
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
