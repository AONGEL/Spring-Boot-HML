package com.entity.model;

import com.entity.ChangdiyuyueEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 场地预约
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-17 16:37:42
 */
public class ChangdiyuyueModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 场地类型
	 */
	
	private String changdileixing;
		
	/**
	 * 场地封面
	 */
	
	private String changdifengmian;
		
	/**
	 * 预约类型
	 */
	
	private String yuyueleixing;
		
	/**
	 * 使用开始时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date shiyongkaishishijian;
		
	/**
	 * 使用结束时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date shiyongjieshushijian;
		
	/**
	 * 参与人数
	 */
	
	private Integer canyurenshu;
		
	/**
	 * 预约原因
	 */
	
	private String yuyueyuanyin;
		
	/**
	 * 账号
	 */
	
	private String zhanghao;
		
	/**
	 * 负责人
	 */
	
	private String fuzeren;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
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
	 * 设置：预约类型
	 */
	 
	public void setYuyueleixing(String yuyueleixing) {
		this.yuyueleixing = yuyueleixing;
	}
	
	/**
	 * 获取：预约类型
	 */
	public String getYuyueleixing() {
		return yuyueleixing;
	}
				
	
	/**
	 * 设置：使用开始时间
	 */
	 
	public void setShiyongkaishishijian(Date shiyongkaishishijian) {
		this.shiyongkaishishijian = shiyongkaishishijian;
	}
	
	/**
	 * 获取：使用开始时间
	 */
	public Date getShiyongkaishishijian() {
		return shiyongkaishishijian;
	}
				
	
	/**
	 * 设置：使用结束时间
	 */
	 
	public void setShiyongjieshushijian(Date shiyongjieshushijian) {
		this.shiyongjieshushijian = shiyongjieshushijian;
	}
	
	/**
	 * 获取：使用结束时间
	 */
	public Date getShiyongjieshushijian() {
		return shiyongjieshushijian;
	}
				
	
	/**
	 * 设置：参与人数
	 */
	 
	public void setCanyurenshu(Integer canyurenshu) {
		this.canyurenshu = canyurenshu;
	}
	
	/**
	 * 获取：参与人数
	 */
	public Integer getCanyurenshu() {
		return canyurenshu;
	}
				
	
	/**
	 * 设置：预约原因
	 */
	 
	public void setYuyueyuanyin(String yuyueyuanyin) {
		this.yuyueyuanyin = yuyueyuanyin;
	}
	
	/**
	 * 获取：预约原因
	 */
	public String getYuyueyuanyin() {
		return yuyueyuanyin;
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
				
	
	/**
	 * 设置：是否审核
	 */
	 
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
				
	
	/**
	 * 设置：审核回复
	 */
	 
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}
			
}
