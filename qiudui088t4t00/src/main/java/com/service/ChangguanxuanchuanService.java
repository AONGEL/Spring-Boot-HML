package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ChangguanxuanchuanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ChangguanxuanchuanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ChangguanxuanchuanView;


/**
 * 场馆宣传
 *
 * @author 
 * @email 
 * @date 2026-03-17 16:37:42
 */
public interface ChangguanxuanchuanService extends IService<ChangguanxuanchuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChangguanxuanchuanVO> selectListVO(Wrapper<ChangguanxuanchuanEntity> wrapper);
   	
   	ChangguanxuanchuanVO selectVO(@Param("ew") Wrapper<ChangguanxuanchuanEntity> wrapper);
   	
   	List<ChangguanxuanchuanView> selectListView(Wrapper<ChangguanxuanchuanEntity> wrapper);
   	
   	ChangguanxuanchuanView selectView(@Param("ew") Wrapper<ChangguanxuanchuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChangguanxuanchuanEntity> wrapper);

   	

}

