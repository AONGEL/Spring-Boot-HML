package com.entity.view;

import com.entity.AnquanshijianEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 安全事件
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
@TableName("anquanshijian")
public class AnquanshijianView  extends AnquanshijianEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public AnquanshijianView(){
	}
 
 	public AnquanshijianView(AnquanshijianEntity anquanshijianEntity){
 	try {
			BeanUtils.copyProperties(this, anquanshijianEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
