<template>
	<view class="content">
		<form>
			<view v-if="seat!=1 " @tap="onAddressTap" class="cu-form-group">
				<view class="title">地址</view>
				<view v-if="Object.keys(address).length">
					<view>
						{{address.name}} {{address.phone}}
					</view>
					<view>
						{{address.address}}
					</view>
				</view>
			</view>
			<view class="cu-form-group">
				<view class="title">购买清单</view>
			</view>
			<view v-for="(item,index) in orderGoods " v-bind:key="index" class="cu-form-group">
				<image class="avator" :src="baseUrl+item.picture" mode=""></image>
				<view class="title">
					<view>{{item.goodname}}</view>
					<view v-if="seat!=1">
						x{{item.buynumber}}
						<text v-if="type==1||type==3" style="margin-left: 30upx;color: red;">￥{{item.total}}</text>
						<text v-if="type==2" style="margin-left: 30upx;color: red;">{{item.total}}积分</text>
					</view>
					<view v-else>
						{{item.address}}号
						<text v-if="type==1" style="margin-left: 30upx;color: red;">￥{{item.total}}</text>
						<text v-if="type==2" style="margin-left: 30upx;color: red;">{{item.total}}积分</text>
					</view>
				</view>
			</view>
			<view class="cu-form-group">
				<view v-if="type==1||type==3" class="title">总价</view>
				<view v-if="type==2" class="title">总积分</view>
				<view>
					<text v-if="type==1||type==3">￥{{totalPrice}}</text>
					<text v-if="type==2">{{total}}积分</text>
				</view>
			</view>
			<view class="cu-form-group" v-if="type!=2">
				优惠券
				<input @tap="couponClick"  v-model="couponName" name="remark" style="margin-left: 30upx;  height: 60upx; font-size: 28rpx;text-align: right;"></input>
			</view>
			<view class="cu-form-group">
				备注
				<input v-model="remark" name="remark" style="margin-left: 30upx; border-bottom: 1px solid #999999; height: 60upx; font-size: 28rpx;"></input>
			</view>
		</form>
		<view class="padding" style="text-align: center;">
			<button  v-if="type==1" @tap="beforeSubmit()" class="bg-red lg">确认支付</button>
			<button  v-if="type==2" @tap="beforeSubmit()" class="bg-red lg">确认兑换</button>
		</view>
		<uni-popup class="popup-content" ref="couponPopup" type="bottom">
			<view class="couponList">
				<view class="coupon" v-for="(item,index) in couponList" :key="index" :class="!changeStatus(item)?'coupons':''">
					<view class="coupon_left">
						<view class="name">满{{item.fullamount}}减{{item.discountamount}}</view>
						<view class="date">{{item.startime}}-{{item.endtime}}</view>
						<view class="date">{{item.remark}}</view>
						<view class="date1" v-if="item.dianpumingcheng">仅限 {{item.dianpumingcheng}} 商品可使用</view>
						<view class="date1" v-else>全品类商品可使用</view>
					</view>
					<view class="coupon_right">
						<view class="price">￥<span class="num">{{item.discountamount}}</span></view>
						<view class="btn" @click="getCoupon(item)" v-if="item.status=='可使用'">{{changeStatus(item)?'立即使用':'不满条件'}}</view>
					</view>
					<img v-if="item.status=='已过期'" class="no-coupon" src="@/static/coupon/no-coupon.png" alt="">
					<img v-if="item.status=='已使用'" class="no-coupon" src="@/static/coupon/finish-coupon.png" alt="">
				</view>
				<view class="noList" v-if="!couponList.length">
					暂无优惠券
				</view>
				<view @click="clearCoupon" class="clearCoupon">不使用优惠券</view>
			</view>
		</uni-popup>
		<uni-popup class="popup-content" ref="passwordPopup" type="center">
			<view style="width: 80vw;background: #fff;padding: 20px 10px 10px;display: flex;justify-content: center;flex-wrap: wrap;">
				<input type="password" password v-model="paypassword"  placeholder="支付密码" style="width: 100%;height: 40rpx;font-size: 14px;margin: 0 0 10px;" />
				<view @click="submitConfirm" style="width: auto;padding: 0 20px;margin: 0 auto;line-height: 30px" class="bg-green">支付</view>
			</view>
		</uni-popup>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				user: {},
				orderGoods: {},
				address: {},
				total: 0,
				type: 1,
				seat: 0,
				remark:'',
				couponList: [],
				nowCoupon: {},
				rightType:false,
				name: '',
				rightType2: false,
				tablename: '',
				paypassword: ''
			}
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
			totalPrice(){
				let totalPrice = 0;
				if(this.seat == 1){
					totalPrice = this.total
				}else {
					if(this.orderGoods.length){
						this.orderGoods.forEach(item => {
							totalPrice += item.price * item.buynumber;
						});
					}
				}
				if(this.nowCoupon.id){
					totalPrice = totalPrice - this.nowCoupon.discountamount
				}
				return Number(totalPrice).toFixed(2);
			},
			couponName(){
				let name = ''
				if(this.nowCoupon.id){
					name = `满${this.nowCoupon.fullamount}减${this.nowCoupon.discountamount}`
				}
				return name?name: '选择优惠券'
			}
		},
		async onLoad(options) {
			this.type = options.type
			if(options.seat) {
				this.seat = options.seat
			}
			
			// 获取订单信息，座位信息
			this.orderGoods = uni.getStorageSync('orderGoods');
			this.changeShangpin()
			if (this.seat != 1) {
				for (let i = 0; i < this.orderGoods.length; i++) {
					if(this.total==0) {
						this.total = parseFloat(this.orderGoods[i].price) * this.orderGoods[i].buynumber
					} else {
						this.total = parseFloat(this.total) + parseFloat(this.orderGoods[i].price) * this.orderGoods[i].buynumber	
					}
				}
			}else{
				this.total = parseFloat(this.orderGoods[0].total)
				this.address = this.orderGoods[0].address
			}
			this.changePrice()
			this.total= this.total.toFixed(2)
		},
		async onShow() {
			let table = uni.getStorageSync("nowTable");
			let res = await this.$api.session(table)
			this.user = res.data
			if(this.seat!=1){
				let address = uni.getStorageSync('address')
				if(address&&this.user.id==address.userid){
					this.address = uni.getStorageSync('address');
				}else{
					res = await this.$api.defaultAddress(this.user.id);
					if(res.data!=null){
						this.address = res.data
					}else {
						this.address = {}
					}
				}
			}
			
		},
		methods: {
			changeShangpin(){
				if(this.orderGoods.length==1){
					this.rightType = true
				}
				let name = ''
				this.orderGoods.forEach((item,index)=>{
					if(index==0){
						name = item.dianpumingcheng
						this.rightType = true
					}else{
						if(item.dianpumingcheng != name){
							this.rightType = false
						}
					}
				})
				if(this.rightType){
					this.name = name
				}
				let name2 = ''
				this.orderGoods.forEach((item,index)=>{
					if(index==0){
						name2 = item.tablename
						this.rightType2 = true
					}else{
						if(item.tablename != name2){
							this.rightType2 = false
						}
					}
				})
				if(this.rightType2){
					this.tablename = name2
				}
			},
			clearCoupon(){
				this.nowCoupon = {}
				this.changePrice()
				this.$forceUpdate()
				this.$refs.couponPopup.close()
			},
			async couponClick(){
				let res = await this.$api.page('mycoupon')
				for (let x in res.data.list) {
					if (!this.isBetweenTime(this.$utils.getCurDateTime(), [res.data.list[x].startime, res.data.list[x]
							.endtime
						]) && res.data.list[x].status != '已使用' && res.data.list[x].status !=
						'已过期') {
						res.data.list[x].status = '已过期'
						await this.$api.update('mycoupon', res.data.list[x])
					} else if (this.isBetweenTime(this.$utils.getCurDateTime(), [res.data.list[x]
							.startime, res.data.list[x].endtime
						]) && res.data.list[x].status != '已使用' && res.data.list[x].status !=
						'可使用') {
						res.data.list[x].status = '可使用'
						await this.$api.update('mycoupon', res.data.list[x])
					}
				}
				this.couponList = res.data.list
				this.$refs.couponPopup.open()
			},
			isBetweenTime(currentDate, timeQuantum) {
				let isBetween = true;
				let currentTime = new Date(currentDate);
				let startTime = new Date(timeQuantum[0]);
				let endTime = new Date(timeQuantum[1]);
				let t1 = currentTime.getTime() - startTime.getTime();
				let t2 = currentTime.getTime() - endTime.getTime();
				if (t1 < 0 || t2 > 0) {
					isBetween = false;
				}
				return isBetween;
			},
			getCoupon(row){
				if (!this.changeStatus(row)) {
					return false
				}
				this.nowCoupon = row
				this.$refs.couponPopup.close()
				this.changePrice()
			},
			changeStatus(row) {
				let total = JSON.parse(JSON.stringify(this.totalPrice))
				if(this.nowCoupon.id){
					total = Number(total) + Number(this.nowCoupon.discountamount)
				}
				if (row.fullamount <= Number(total)) {
					if (row.status=='可使用') {
						let tableType = true
						let shanghuType = true
						if(row.dianpumingcheng&&row.dianpumingcheng != this.name) {
							shanghuType = false
						}
						if(row.tablename&&row.tablename != this.tablename) {
							tableType = false
						}
						return shanghuType&&tableType
					}
				}
				return false
			},
			changePrice(){
				let totalPrice = 0
				this.orderGoods.forEach(item => {
					if(this.seat==1){
						totalPrice = item.total
					}else {
						totalPrice += item.price * item.buynumber;
					}
				})
				let discountamount = 0
				let price = 0
				this.orderGoods.forEach(item => {
					if(this.seat==1){
						price = item.total
					}else {
						price = item.price * item.buynumber;
						
					}
					if(this.nowCoupon.id){
						discountamount = Number(((Number(Number(price).toFixed(2)) / Number(Number(totalPrice).toFixed(2))) * this.nowCoupon.discountamount).toFixed(2))
					}
					price = price - discountamount
					item.total = (price).toFixed(2)
				})
				this.$forceUpdate()
			},
			beforeSubmit(){
				if(this.seat!=1&&!this.address.address ){
					this.$utils.msg(`请选择地址`);
					return;
				}
				if(uni.getStorageSync('hasPayPassword')&&uni.getStorageSync('hasPayPassword')==1) {
					this.paypassword = ''
					this.$refs.passwordPopup.open()
				}else {
					this.onSubmitTap()
				}
			},
			submitConfirm(){
				if(this.user.paypassword == this.paypassword) {
					this.$utils.msg(`支付密码正确`);
					this.onSubmitTap()
				}else {
					this.$utils.msg(`支付密码错误`);
				}
			},
			async onSubmitTap() {
				let that = this;
				let table = uni.getStorageSync("nowTable");
				let orderno = Number(that.$utils.genTradeNo()) + 1
				
				uni.showModal({
					title: '提示',
					content: '是否确认支付',
					success: async function(res) {
						if (res.confirm) {
							// 订单类型
							let type = that.type;
							let isSuccess = true;
							let orderStatus = '已支付';
							if(type==1){
								if (that.user.money - that.totalPrice < 0) {
									that.$utils.msg('余额不足，请先充值');
									isSuccess = false;
									orderStatus = '未支付';
									setTimeout(()=>{
										uni.switchTab({
											url: '../center/center'
										});
									},1500)
								}
							}else if(type==2){
								if (that.user.jf - that.totalPrice < 0) {
									that.$utils.msg('积分不足，兑换商品失败');
									isSuccess = false;
									return;
								}
							}
							for (let i = 0; i < that.orderGoods.length; i++) {
								// 获取数量 
								let rs2 = await that.$api.info(`${that.orderGoods[i].tablename}`, that.orderGoods[i].goodid);
								// 单次限次
								if(rs2.data.onelimittimes>0){
									// 超过单次限次购买数量
									if(that.orderGoods[i].buynumber>rs2.data.onelimittimes){
										 that.$utils.msg(`${that.orderGoods[i].goodname}超过可购买数量`);
										isSuccess = false
										break;
									}
								}
								// 如果库存小于当前购买数量
								if(rs2.data.alllimittimes<that.orderGoods[i].buynumber){
									that.$utils.msg(`${that.orderGoods[i].goodname}已售罄`);
									isSuccess = false
									break;
								}else{
									if(that.seat!=1){
										rs2.data.alllimittimes = rs2.data.alllimittimes - that.orderGoods[i].buynumber;
										if(rs2.data.alllimittimes==0){
											rs2.data.onshelves = 0
										}
									}
								}
								let order =  {
									orderid: that.$utils.genTradeNo(),
									tablename: that.orderGoods[i].tablename,
									userid: that.user.id,
									goodid: that.orderGoods[i].goodid,
									goodname: that.orderGoods[i].goodname,
									picture: that.orderGoods[i].picture,
									buynumber: that.orderGoods[i].buynumber,
									discountprice: that.orderGoods[i].price,
									price: that.orderGoods[i].price,
									total: that.orderGoods[i].total,
									discounttotal: that.orderGoods[i].total,
									type: type,
									remark: that.remark,
									sfsh: '',
									role: table,
									address:   that.address.address ,
									tel:  that.address.phone ,
									consignee:  that.address.name ,
									dianpumingcheng:that.orderGoods[i].dianpumingcheng,
									goodtype: that.orderGoods[i].goodtype,
									dianpumingcheng:that.orderGoods[i].dianpumingcheng,
									goodtype: that.orderGoods[i].goodtype,
									status: orderStatus,
									orderno: orderno,
								}
								if(that.nowCoupon.id) {
									order.couponnumber = that.nowCoupon.couponnumber
									order.discountamount = that.nowCoupon.discountamount
									that.nowCoupon.status = '已使用'
									await that.$api.update('mycoupon', that.nowCoupon);
								}
								if(that.seat == 1){
									order['address'] = that.address;
									let buynumber = that.address.split(",").length;
									order['buynumber'] = buynumber;
									order['total'] = that.orderGoods[i].total;
									order['discounttotal'] = that.orderGoods[i].total;
									uni.setStorageSync('selectedType',true)
									// 更新座位
									if(rs2.data.selected) {
										rs2.data.selected =  rs2.data.selected  + "," + that.orderGoods[i].activeSeat
									}else {
										rs2.data.selected =  that.orderGoods[i].activeSeat
									}
								}
								await that.$api.update(`${that.orderGoods[i].tablename}`,  rs2.data);
								// 添加订单
								await that.$api.add('orders', order);
								if (that.orderGoods[i].id) {
									// 删除购物车对应的模块
									await that.$api.del('cart', JSON.stringify([that.orderGoods[i].id]))
									uni.removeStorageSync(`cart${that.orderGoods[i].tablename}${that.orderGoods[i].goodid}${that.user.id}`)
								}
							}
							if(isSuccess){
								if(type==1){
									that.$utils.msgBack('支付成功');
									// 减少余额
									that.user.money = Number((Number(that.user.money) - Number(that.totalPrice)).toFixed(2));
									if(that.user.jf||that.user.jf==0){
										that.user.jf = Number((Number(that.user.jf) + Number(that.totalPrice)).toFixed(2));
									}
									await that.$api.update(table, that.user);
									uni.setStorageSync('userSession',JSON.stringify(that.user))
								}else if(type==2){
									that.$utils.msgBack('兑换成功');
									// 减少积分
									that.user.jf = Number((Number(that.user.jf) - Number(that.totalPrice)).toFixed(2));
									await that.$api.update(table, that.user);
									uni.setStorageSync('userSession',JSON.stringify(that.user))
								}
							}
						}
					}
				});
			},
			onAddressTap() {
				this.$utils.jump('../shop-address/shop-address');
			}
		}
	}
</script>

<style lang="scss">
	.avator {
		width: 150upx;
		height: 150upx;
		margin: 20upx 0;
	}
	.couponList {
		display: flex;
		flex-wrap: wrap;
		width: 100%;
		background: #fff;
		padding: 20px 20px 120px;
		max-height: 60vh;
		overflow-y: scroll;
		.coupon {
			width: 100%;
			background: url('../../static/coupon/coupon.png');
			background-repeat: no-repeat;
			background-position: center center;
			background-size: cover;
			padding: 60px 30px;
			display: flex;
			align-items: center;
			position: relative;
			.no-coupon {
				position: absolute;
				width: 80px;
				height: 80px;
				right: 20px;
				top: 20px;
			}
			.coupon_left {
				flex: 1;
				color: #000;
	
				.name {
					font-size: 22px;
					line-height: 1.5;
				}
	
				.date {
					font-size: 14px;
					line-height: 1.5;
				}
				.date1 {
					font-size: 12px;
					line-height: 1.5;
				}
			}
	
			.coupon_right {
				display: flex;
				flex-direction: column;
				align-items: center;
	
				.price {
					color: #FF0800;
					font-size: 20px;
					padding: 0 0 10px;
	
					.num {
						font-size: 28px;
					}
				}
	
				.btn {
					width: 100px;
					height: 30px;
					line-height: 30px;
					border-radius: 30px;
					background: #FF0800;
					text-align: center;
					color: #fff;
					font-size: 18px;
					cursor: pointer;
				}
			}
		}
		.coupons {
			filter: grayscale(100%);
		}
		  
		.noList {
			color: #9e9e9e;
			width: 100%;
			text-align: center;
			padding: 60px 0;
		}
		.clearCoupon {
			margin: 0 auto;
			color: #666;
			font-size: 12px;
			
		}
	}
</style>
