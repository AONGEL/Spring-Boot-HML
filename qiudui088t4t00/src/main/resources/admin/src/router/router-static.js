	import Vue from 'vue';
//配置路由
	import VueRouter from 'vue-router'
	Vue.use(VueRouter);
//1.创建组件
	import Index from '@/views/index'
	import Home from '@/views/home'
	import Login from '@/views/login'
	import NotFound from '@/views/404'
	import UpdatePassword from '@/views/update-password'
	import pay from '@/views/pay'
	import register from '@/views/register'
	import center from '@/views/center'
	import qiumi from '@/views/modules/qiumi/list'
	import qiuduiguanliyuan from '@/views/modules/qiuduiguanliyuan/list'
	import huodongleixing from '@/views/modules/huodongleixing/list'
	import shebeileixing from '@/views/modules/shebeileixing/list'
	import changdixinxi from '@/views/modules/changdixinxi/list'
	import shebeixinxi from '@/views/modules/shebeixinxi/list'
	import gongzuorenyuan from '@/views/modules/gongzuorenyuan/list'
	import changdiyuyue from '@/views/modules/changdiyuyue/list'
	import changguanxuanchuan from '@/views/modules/changguanxuanchuan/list'
	import saishihuodong from '@/views/modules/saishihuodong/list'
	import changdijiancha from '@/views/modules/changdijiancha/list'
	import anquanshijian from '@/views/modules/anquanshijian/list'
	import kaifangrimenpiao from '@/views/modules/kaifangrimenpiao/list'
	import orders from '@/views/modules/orders/list'
	import news from '@/views/modules/news/list'
	import syslog from '@/views/modules/syslog/list'
	import chargerecord from '@/views/modules/chargerecord/list'
	import users from '@/views/modules/users/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/qiumi',
		name: '球迷',
		component: qiumi
	}
	,{
		path: '/qiuduiguanliyuan',
		name: '球队管理员',
		component: qiuduiguanliyuan
	}
	,{
		path: '/huodongleixing',
		name: '活动类型',
		component: huodongleixing
	}
	,{
		path: '/shebeileixing',
		name: '设备类型',
		component: shebeileixing
	}
	,{
		path: '/changdixinxi',
		name: '场地信息',
		component: changdixinxi
	}
	,{
		path: '/shebeixinxi',
		name: '设备信息',
		component: shebeixinxi
	}
	,{
		path: '/gongzuorenyuan',
		name: '工作人员',
		component: gongzuorenyuan
	}
	,{
		path: '/changdiyuyue',
		name: '场地预约',
		component: changdiyuyue
	}
	,{
		path: '/changguanxuanchuan',
		name: '场馆宣传',
		component: changguanxuanchuan
	}
	,{
		path: '/saishihuodong',
		name: '赛事活动',
		component: saishihuodong
	}
	,{
		path: '/changdijiancha',
		name: '场地检查',
		component: changdijiancha
	}
	,{
		path: '/anquanshijian',
		name: '安全事件',
		component: anquanshijian
	}
	,{
		path: '/kaifangrimenpiao',
		name: '开放日门票',
		component: kaifangrimenpiao
	}
	,{
		path: '/orders/:status',
		name: '订单',
		component: orders
	}
	,{
		path: '/news',
		name: '公告资讯',
		component: news
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/chargerecord',
		name: '充值记录表',
		component: chargerecord
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
