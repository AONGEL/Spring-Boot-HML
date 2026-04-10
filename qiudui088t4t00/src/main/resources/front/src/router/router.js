import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import AddrList from '../pages/shop-address/list'
import AddrAdd from '../pages/shop-address/addOrUpdate'
import Order from '../pages/shop-order/list'
import OrderConfirm from '../pages/shop-order/confirm'
import Cart from '../pages/shop-cart/list'
import payList from '../pages/pay'

import qiumiList from '../pages/qiumi/list'
import qiumiDetail from '../pages/qiumi/detail'
import qiumiAdd from '../pages/qiumi/add'
import qiuduiguanliyuanList from '../pages/qiuduiguanliyuan/list'
import qiuduiguanliyuanDetail from '../pages/qiuduiguanliyuan/detail'
import qiuduiguanliyuanAdd from '../pages/qiuduiguanliyuan/add'
import huodongleixingList from '../pages/huodongleixing/list'
import huodongleixingDetail from '../pages/huodongleixing/detail'
import huodongleixingAdd from '../pages/huodongleixing/add'
import shebeileixingList from '../pages/shebeileixing/list'
import shebeileixingDetail from '../pages/shebeileixing/detail'
import shebeileixingAdd from '../pages/shebeileixing/add'
import changdixinxiList from '../pages/changdixinxi/list'
import changdixinxiDetail from '../pages/changdixinxi/detail'
import changdixinxiAdd from '../pages/changdixinxi/add'
import shebeixinxiList from '../pages/shebeixinxi/list'
import shebeixinxiDetail from '../pages/shebeixinxi/detail'
import shebeixinxiAdd from '../pages/shebeixinxi/add'
import gongzuorenyuanList from '../pages/gongzuorenyuan/list'
import gongzuorenyuanDetail from '../pages/gongzuorenyuan/detail'
import gongzuorenyuanAdd from '../pages/gongzuorenyuan/add'
import changdiyuyueList from '../pages/changdiyuyue/list'
import changdiyuyueDetail from '../pages/changdiyuyue/detail'
import changdiyuyueAdd from '../pages/changdiyuyue/add'
import changguanxuanchuanList from '../pages/changguanxuanchuan/list'
import changguanxuanchuanDetail from '../pages/changguanxuanchuan/detail'
import changguanxuanchuanAdd from '../pages/changguanxuanchuan/add'
import saishihuodongList from '../pages/saishihuodong/list'
import saishihuodongDetail from '../pages/saishihuodong/detail'
import saishihuodongAdd from '../pages/saishihuodong/add'
import changdijianchaList from '../pages/changdijiancha/list'
import changdijianchaDetail from '../pages/changdijiancha/detail'
import changdijianchaAdd from '../pages/changdijiancha/add'
import anquanshijianList from '../pages/anquanshijian/list'
import anquanshijianDetail from '../pages/anquanshijian/detail'
import anquanshijianAdd from '../pages/anquanshijian/add'
import kaifangrimenpiaoList from '../pages/kaifangrimenpiao/list'
import kaifangrimenpiaoDetail from '../pages/kaifangrimenpiao/detail'
import kaifangrimenpiaoAdd from '../pages/kaifangrimenpiao/add'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import chargerecordList from '../pages/chargerecord/list'
import chargerecordDetail from '../pages/chargerecord/detail'
import chargerecordAdd from '../pages/chargerecord/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
                {
                    path: 'shop-address/list',
                    component: AddrList
                },
                {
                    path: 'shop-address/addOrUpdate',
                    component: AddrAdd
                },
				{
					path: 'shop-order/order',
					component: Order
				},
				{
					path: 'cart',
					component: Cart
				},
				{
					path: 'shop-order/orderConfirm',
					component: OrderConfirm
				},
				{
					path: 'qiumi',
					component: qiumiList
				},
				{
					path: 'qiumiDetail',
					component: qiumiDetail
				},
				{
					path: 'qiumiAdd',
					component: qiumiAdd
				},
				{
					path: 'qiuduiguanliyuan',
					component: qiuduiguanliyuanList
				},
				{
					path: 'qiuduiguanliyuanDetail',
					component: qiuduiguanliyuanDetail
				},
				{
					path: 'qiuduiguanliyuanAdd',
					component: qiuduiguanliyuanAdd
				},
				{
					path: 'huodongleixing',
					component: huodongleixingList
				},
				{
					path: 'huodongleixingDetail',
					component: huodongleixingDetail
				},
				{
					path: 'huodongleixingAdd',
					component: huodongleixingAdd
				},
				{
					path: 'shebeileixing',
					component: shebeileixingList
				},
				{
					path: 'shebeileixingDetail',
					component: shebeileixingDetail
				},
				{
					path: 'shebeileixingAdd',
					component: shebeileixingAdd
				},
				{
					path: 'changdixinxi',
					component: changdixinxiList
				},
				{
					path: 'changdixinxiDetail',
					component: changdixinxiDetail
				},
				{
					path: 'changdixinxiAdd',
					component: changdixinxiAdd
				},
				{
					path: 'shebeixinxi',
					component: shebeixinxiList
				},
				{
					path: 'shebeixinxiDetail',
					component: shebeixinxiDetail
				},
				{
					path: 'shebeixinxiAdd',
					component: shebeixinxiAdd
				},
				{
					path: 'gongzuorenyuan',
					component: gongzuorenyuanList
				},
				{
					path: 'gongzuorenyuanDetail',
					component: gongzuorenyuanDetail
				},
				{
					path: 'gongzuorenyuanAdd',
					component: gongzuorenyuanAdd
				},
				{
					path: 'changdiyuyue',
					component: changdiyuyueList
				},
				{
					path: 'changdiyuyueDetail',
					component: changdiyuyueDetail
				},
				{
					path: 'changdiyuyueAdd',
					component: changdiyuyueAdd
				},
				{
					path: 'changguanxuanchuan',
					component: changguanxuanchuanList
				},
				{
					path: 'changguanxuanchuanDetail',
					component: changguanxuanchuanDetail
				},
				{
					path: 'changguanxuanchuanAdd',
					component: changguanxuanchuanAdd
				},
				{
					path: 'saishihuodong',
					component: saishihuodongList
				},
				{
					path: 'saishihuodongDetail',
					component: saishihuodongDetail
				},
				{
					path: 'saishihuodongAdd',
					component: saishihuodongAdd
				},
				{
					path: 'changdijiancha',
					component: changdijianchaList
				},
				{
					path: 'changdijianchaDetail',
					component: changdijianchaDetail
				},
				{
					path: 'changdijianchaAdd',
					component: changdijianchaAdd
				},
				{
					path: 'anquanshijian',
					component: anquanshijianList
				},
				{
					path: 'anquanshijianDetail',
					component: anquanshijianDetail
				},
				{
					path: 'anquanshijianAdd',
					component: anquanshijianAdd
				},
				{
					path: 'kaifangrimenpiao',
					component: kaifangrimenpiaoList
				},
				{
					path: 'kaifangrimenpiaoDetail',
					component: kaifangrimenpiaoDetail
				},
				{
					path: 'kaifangrimenpiaoAdd',
					component: kaifangrimenpiaoAdd
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'chargerecord',
					component: chargerecordList
				},
				{
					path: 'chargerecordDetail',
					component: chargerecordDetail
				},
				{
					path: 'chargerecordAdd',
					component: chargerecordAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
