package com.entity.view;

import com.entity.ChangdixinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 场地信息
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-17 16:37:42
 */
@TableName("changdixinxi")
public class ChangdixinxiView  extends ChangdixinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ChangdixinxiView(){
	}
 
 	public ChangdixinxiView(ChangdixinxiEntity changdixinxiEntity){
 	try {
			BeanUtils.copyProperties(this, changdixinxiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
