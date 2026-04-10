package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.QiuduiguanliyuanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.QiuduiguanliyuanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.QiuduiguanliyuanView;


/**
 * 球队管理员
 *
 * @author 
 * @email 
 * @date 2026-03-17 16:37:41
 */
public interface QiuduiguanliyuanService extends IService<QiuduiguanliyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QiuduiguanliyuanVO> selectListVO(Wrapper<QiuduiguanliyuanEntity> wrapper);
   	
   	QiuduiguanliyuanVO selectVO(@Param("ew") Wrapper<QiuduiguanliyuanEntity> wrapper);
   	
   	List<QiuduiguanliyuanView> selectListView(Wrapper<QiuduiguanliyuanEntity> wrapper);
   	
   	QiuduiguanliyuanView selectView(@Param("ew") Wrapper<QiuduiguanliyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QiuduiguanliyuanEntity> wrapper);

   	

}

