package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.ChangdijianchaDao;
import com.entity.ChangdijianchaEntity;
import com.service.ChangdijianchaService;
import com.entity.vo.ChangdijianchaVO;
import com.entity.view.ChangdijianchaView;

@Service("changdijianchaService")
public class ChangdijianchaServiceImpl extends ServiceImpl<ChangdijianchaDao, ChangdijianchaEntity> implements ChangdijianchaService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChangdijianchaEntity> page = this.selectPage(
                new Query<ChangdijianchaEntity>(params).getPage(),
                new EntityWrapper<ChangdijianchaEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChangdijianchaEntity> wrapper) {
		  Page<ChangdijianchaView> page =new Query<ChangdijianchaView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ChangdijianchaVO> selectListVO(Wrapper<ChangdijianchaEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChangdijianchaVO selectVO(Wrapper<ChangdijianchaEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChangdijianchaView> selectListView(Wrapper<ChangdijianchaEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChangdijianchaView selectView(Wrapper<ChangdijianchaEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
