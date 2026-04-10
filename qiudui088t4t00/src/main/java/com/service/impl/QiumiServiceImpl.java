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


import com.dao.QiumiDao;
import com.entity.QiumiEntity;
import com.service.QiumiService;
import com.entity.vo.QiumiVO;
import com.entity.view.QiumiView;

@Service("qiumiService")
public class QiumiServiceImpl extends ServiceImpl<QiumiDao, QiumiEntity> implements QiumiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QiumiEntity> page = this.selectPage(
                new Query<QiumiEntity>(params).getPage(),
                new EntityWrapper<QiumiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<QiumiEntity> wrapper) {
		  Page<QiumiView> page =new Query<QiumiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<QiumiVO> selectListVO(Wrapper<QiumiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public QiumiVO selectVO(Wrapper<QiumiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<QiumiView> selectListView(Wrapper<QiumiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QiumiView selectView(Wrapper<QiumiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
