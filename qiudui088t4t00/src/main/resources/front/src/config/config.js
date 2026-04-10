export default {
	baseUrl: 'http://localhost:8080/qiudui088t4t00/',
	name: '/qiudui088t4t00',
	indexNav: [
		// changdixinxi
		{
			name: '场地信息',
			url: '/index/changdixinxi',
		},
		// shebeixinxi
		{
			name: '设备信息',
			url: '/index/shebeixinxi',
		},
		// gongzuorenyuan
		{
			name: '工作人员',
			url: '/index/gongzuorenyuan',
		},
		// changguanxuanchuan
		{
			name: '场馆宣传',
			url: '/index/changguanxuanchuan',
		},
		// saishihuodong
		{
			name: '赛事活动',
			url: '/index/saishihuodong',
		},
		// kaifangrimenpiao
		{
			name: '开放日门票',
			url: '/index/kaifangrimenpiao',
		},
		// news
		{
			name: '公告资讯',
			url: '/index/news',
		},
		// {
		// 	name: '公告资讯',
		// 	url: '/index/news'
		// },
	],
	cateList: [
	],
	payList: [
		{
			roleName: 'kaifangrimenpiao',
			tableName: '开放日门票',
		},
	],
}
