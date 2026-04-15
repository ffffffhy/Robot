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
	import yonghu from '@/views/modules/yonghu/list'
	import shangjia from '@/views/modules/shangjia/list'
	import peijianleixing from '@/views/modules/peijianleixing/list'
	import digitalaccessories from '@/views/modules/digitalaccessories/list'
	import cuxiaohuodong from '@/views/modules/cuxiaohuodong/list'
	import shouhoushenqing from '@/views/modules/shouhoushenqing/list'
	import daitixianyongjin from '@/views/modules/daitixianyongjin/list'
	import tixianjilu from '@/views/modules/tixianjilu/list'
	import digitalaccessoriesforecast from '@/views/modules/digitalaccessoriesforecast/list'
	import news from '@/views/modules/news/list'
	import chatmessage from '@/views/modules/chatmessage/list'
	import friend from '@/views/modules/friend/list'
	import chat from '@/views/modules/chat/list'
	import cart from '@/views/modules/cart/list'
	import orders from '@/views/modules/orders/list'
	import address from '@/views/modules/address/list'
	import coupon from '@/views/modules/coupon/list'
	import mycoupon from '@/views/modules/mycoupon/list'
	import chargerecord from '@/views/modules/chargerecord/list'
	import smsregistercode from '@/views/modules/smsregistercode/list'
	import users from '@/views/modules/users/list'
	import discussdigitalaccessories from '@/views/modules/discussdigitalaccessories/list'
	import discusscuxiaohuodong from '@/views/modules/discusscuxiaohuodong/list'
	import discussnews from '@/views/modules/discussnews/list'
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
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/shangjia',
		name: '商家',
		component: shangjia
	}
	,{
		path: '/peijianleixing',
		name: '配件类型',
		component: peijianleixing
	}
	,{
		path: '/digitalaccessories',
		name: '数码配件',
		component: digitalaccessories
	}
	,{
		path: '/cuxiaohuodong',
		name: '促销活动',
		component: cuxiaohuodong
	}
	,{
		path: '/shouhoushenqing',
		name: '售后申请',
		component: shouhoushenqing
	}
	,{
		path: '/daitixianyongjin',
		name: '待提现佣金',
		component: daitixianyongjin
	}
	,{
		path: '/tixianjilu',
		name: '提现记录',
		component: tixianjilu
	}
	,{
		path: '/digitalaccessoriesforecast',
		name: '销量预测',
		component: digitalaccessoriesforecast
	}
	,{
		path: '/news',
		name: '消息通知',
		component: news
	}
	,{
		path: '/chatmessage',
		name: '消息表',
		component: chatmessage
	}
	,{
		path: '/friend',
		name: '好友表',
		component: friend
	}
	,{
		path: '/chat',
		name: 'AI咨询',
		component: chat
	}
	,{
		path: '/cart',
		name: '购物车表',
		component: cart
	}
	,{
		path: '/orders/:status',
		name: '订单',
		component: orders
	}
	,{
		path: '/address',
		name: '地址',
		component: address
	}
	,{
		path: '/coupon',
		name: '优惠券',
		component: coupon
	}
	,{
		path: '/mycoupon',
		name: '我的优惠券',
		component: mycoupon
	}
	,{
		path: '/chargerecord',
		name: '充值记录表',
		component: chargerecord
	}
	,{
		path: '/smsregistercode',
		name: '短信验证码',
		component: smsregistercode
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/discussdigitalaccessories',
		name: '数码配件',
		component: discussdigitalaccessories
	}
	,{
		path: '/discusscuxiaohuodong',
		name: '促销活动评论',
		component: discusscuxiaohuodong
	}
	,{
		path: '/discussnews',
		name: '消息通知',
		component: discussnews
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
