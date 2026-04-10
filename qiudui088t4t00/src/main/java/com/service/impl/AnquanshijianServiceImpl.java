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


import com.dao.AnquanshijianDao;
import com.entity.AnquanshijianEntity;
import com.service.AnquanshijianService;
import com.entity.vo.AnquanshijianVO;
import com.entity.view.AnquanshijianView;

@Service("anquanshijianService")
public class AnquanshijianServiceImpl extends ServiceImpl<AnquanshijianDao, AnquanshijianEntity> implements AnquanshijianService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<AnquanshijianEntity> page = this.selectPage(
                new Query<AnquanshijianEntity>(params).getPage(),
                new EntityWrapper<AnquanshijianEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<AnquanshijianEntity> wrapper) {
		  Page<AnquanshijianView> page =new Query<AnquanshijianView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<AnquanshijianVO> selectListVO(Wrapper<AnquanshijianEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public AnquanshijianVO selectVO(Wrapper<AnquanshijianEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<AnquanshijianView> selectListView(Wrapper<AnquanshijianEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public AnquanshijianView selectView(Wrapper<AnquanshijianEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
