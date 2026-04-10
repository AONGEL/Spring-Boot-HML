package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ChangdijianchaEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ChangdijianchaVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ChangdijianchaView;


/**
 * 场地检查
 *
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
public interface ChangdijianchaService extends IService<ChangdijianchaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChangdijianchaVO> selectListVO(Wrapper<ChangdijianchaEntity> wrapper);
   	
   	ChangdijianchaVO selectVO(@Param("ew") Wrapper<ChangdijianchaEntity> wrapper);
   	
   	List<ChangdijianchaView> selectListView(Wrapper<ChangdijianchaEntity> wrapper);
   	
   	ChangdijianchaView selectView(@Param("ew") Wrapper<ChangdijianchaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChangdijianchaEntity> wrapper);

   	

}

