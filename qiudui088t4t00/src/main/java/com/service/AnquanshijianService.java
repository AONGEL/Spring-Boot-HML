package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.AnquanshijianEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.AnquanshijianVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.AnquanshijianView;


/**
 * 安全事件
 *
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
public interface AnquanshijianService extends IService<AnquanshijianEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<AnquanshijianVO> selectListVO(Wrapper<AnquanshijianEntity> wrapper);
   	
   	AnquanshijianVO selectVO(@Param("ew") Wrapper<AnquanshijianEntity> wrapper);
   	
   	List<AnquanshijianView> selectListView(Wrapper<AnquanshijianEntity> wrapper);
   	
   	AnquanshijianView selectView(@Param("ew") Wrapper<AnquanshijianEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<AnquanshijianEntity> wrapper);

   	

}

