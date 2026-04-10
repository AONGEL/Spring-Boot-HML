package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.QiumiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.QiumiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.QiumiView;


/**
 * 球迷
 *
 * @author 
 * @email 
 * @date 2026-03-17 16:37:41
 */
public interface QiumiService extends IService<QiumiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QiumiVO> selectListVO(Wrapper<QiumiEntity> wrapper);
   	
   	QiumiVO selectVO(@Param("ew") Wrapper<QiumiEntity> wrapper);
   	
   	List<QiumiView> selectListView(Wrapper<QiumiEntity> wrapper);
   	
   	QiumiView selectView(@Param("ew") Wrapper<QiumiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QiumiEntity> wrapper);

   	

}

