  

<template>
<view class="content">
	<view :style='{"width":"100%","padding":"48rpx 24rpx 48rpx 24rpx","position":"relative","background":"#e8f1ed","height":"100%"}' v-if="showType==1">
		<form :style='{"width":"100%","padding":"40rpx","background":"#fff","display":"block","height":"auto"}' class="app-update-pv">












			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">订单编号</view>
				<view :style='{"padding":"0px 24rpx 0 24rpx","margin":"0px","lineHeight":"80rpx","fontSize":"28rpx","color":"#000","flex":"1"}' class="right-input">
					{{ruleForm.dingdanbianhao}}
				</view>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class=" select">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">店铺名称</view>
				<picker :disabled="ro.dianpumingcheng" :style='{"width":"100%","flex":"1","height":"auto"}' @change="dianpumingchengChange" :value="dianpumingchengIndex" :range="dianpumingchengOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"30rpx","color":"#1ccb96"}' class="uni-input">{{ruleForm.dianpumingcheng?ruleForm.dianpumingcheng:"请选择店铺名称"}}</view>
				</picker>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">收益金额</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.shouyijine" v-model="ruleForm.shouyijine" placeholder="收益金额" type="digit" @input="numberChange"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">平台抽成</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.pingtaichoucheng" v-model="ruleForm.pingtaichoucheng" placeholder="平台抽成" type="digit" @input="numberChange"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">佣金金额</view>
				<view :style='{"padding":"0px 24rpx 0 24rpx","margin":"0px","lineHeight":"80rpx","fontSize":"28rpx","color":"#000","flex":"1"}' class="right-input">
					{{yongjinjine}}
				</view>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">创建时间</view>
				<input :disabled="ro.chuangjianshijian" :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' v-model="ruleForm.chuangjianshijian" placeholder="创建时间" @tap="toggleTab('chuangjianshijian')"></input>
			</view>
      
			
			<view :style='{"width":"100%","padding":"0","margin":"40rpx 0 40rpx 0","justifyContent":"center","display":"flex","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0","margin":"0 40rpx 0 0","color":"#fff","borderRadius":"0px","background":"#1ccb96","width":"250rpx","lineHeight":"80rpx","fontSize":"30rpx","height":"80rpx"}' @tap="onSubmitTap(null)" class="bg-red">提交</button>
			</view>
		</form>
		<w-picker  mode="dateTime" step="1" :current="false" :hasSecond="false" @confirm="chuangjianshijianConfirm" ref="chuangjianshijian" themeColor="#333333"></w-picker>
	</view>
</view>
</template>

<script>
	import wPicker from "@/components/w-picker/w-picker.vue";
	import xiaEditor from '@/components/xia-editor/xia-editor';
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	export default {
		data() {
			return {
				cross:'',
				ruleForm: {
				dingdanbianhao: this.getUUID(),
				dianpumingcheng: '',
				shouyijine: '',
				pingtaichoucheng: Number('0.8') ,
				yongjinjine: '',
				chuangjianshijian: '',
				},
				dianpumingchengOptions: [],
				dianpumingchengIndex: 0,
				// 登录用户信息
				user: {},
				ro:{
				   dingdanbianhao : false,
				   dianpumingcheng : false,
				   shouyijine : false,
				   pingtaichoucheng : false,
				   yongjinjine : false,
				   chuangjianshijian : false,
				},
				virtualPay: false,
				showType: 1,
			}
		},
		components: {
			wPicker,
			xiaEditor,
			multipleSelect,
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
			sessionForm() {
				return uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
			},


			yongjinjine:{
				get: function () {
					return 1*this.ruleForm.shouyijine*this.ruleForm.pingtaichoucheng
				}
			},

		},
		async onLoad(options) {
			if(options.virtualPay){
				this.virtualPay = true
			}
			this.ruleForm.chuangjianshijian =  this.$utils.getCurDateTime();
			let table = uni.getStorageSync("nowTable");
			// 获取用户信息
			let res = await this.$api.session(table);
			this.user = res.data;
			
			// ss读取

			this.ro.chuangjianshijian = true;
			// 跨表
			this.cross = options.cross;
			if(options.cross){
				var obj = uni.getStorageSync('crossObj');
				for (var o in obj){
					if(o=='dingdanbianhao'){
						this.ruleForm.dingdanbianhao = obj[o];
						this.ro.dingdanbianhao = true;
						continue;
					}
					if(o=='dianpumingcheng'){
						this.ruleForm.dianpumingcheng = obj[o];
						for(let x in this.dianpumingchengOptions) {
							if(this.dianpumingchengOptions[x] == this.ruleForm.dianpumingcheng) {
								this.dianpumingchengIndex = Number(x)
							}
						}
						this.ro.dianpumingcheng = true;
						continue;
					}
					if(o=='shouyijine'){
						this.ruleForm.shouyijine = obj[o];
						this.ro.shouyijine = true;
						continue;
					}
					if(o=='pingtaichoucheng'){
						this.ruleForm.pingtaichoucheng = obj[o];
						this.ro.pingtaichoucheng = true;
						continue;
					}
					if(o=='yongjinjine'){
						this.ruleForm.yongjinjine = obj[o];
						this.ro.yongjinjine = true;
						continue;
					}
					if(o=='chuangjianshijian'){
						this.ruleForm.chuangjianshijian = obj[o];
						this.ro.chuangjianshijian = true;
						continue;
					}
				}
			}

			var dianpumingchengRefParams = {}
			// 下拉框
			res = await this.$api.option(`shangjia`,`dianpumingcheng`,dianpumingchengRefParams);
			this.dianpumingchengOptions = res.data;
			this.dianpumingchengOptions.unshift("请选择店铺名称");
			if(this.ruleForm.dianpumingcheng) {
				for(let x in this.dianpumingchengOptions) {
					if(this.dianpumingchengOptions[x] == this.ruleForm.dianpumingcheng) {
						this.dianpumingchengIndex = Number(x)
					}
				}
			}

			// 如果有登录，获取登录后保存的userid
			this.ruleForm.userid = uni.getStorageSync("appUserid")
			if (options.refid) {
				// 如果上一级页面传递了refid，获取改refid数据信息
				this.ruleForm.refid = Number(options.refid);
				this.ruleForm.nickname = uni.getStorageSync("nickname");
			}
			// 如果是更新操作
			if (options.id) {
				this.ruleForm.id = options.id;
				// 获取信息
				res = await this.$api.info(`daitixianyongjin`, this.ruleForm.id);
				if(res.data.dianpumingcheng) {
					for(let x in this.dianpumingchengOptions) {
						if(this.dianpumingchengOptions[x] == res.data.dianpumingcheng) {
							this.dianpumingchengIndex = Number(x)
						}
					}
				}
				this.ruleForm = res.data;
			}
			this.$forceUpdate()
			if (uni.getStorageSync('raffleType') && uni.getStorageSync('raffleType') != null) {
				uni.removeStorageSync('raffleType')
				setTimeout(() => {
					this.onSubmitTap(null)
				}, 300)
			}
		},
		methods: {
			numberChange(e) {
				e = Number(e)
			},

			// 多级联动参数


			// 日长控件选择日期时间
			chuangjianshijianConfirm(val) {
				this.ruleForm.chuangjianshijian = val.result;
				this.$forceUpdate();
			},

			// 下拉变化
			dianpumingchengChange(e) {
				this.dianpumingchengIndex = e.target.value
				this.ruleForm.dianpumingcheng = this.dianpumingchengOptions[this.dianpumingchengIndex]
			},


			getUUID () {
				return new Date().getTime();
			},
			async onSubmitTap(subMitType=null) {
				let that = this
				if(this.ruleForm.dingdanbianhao){
					this.ruleForm.dingdanbianhao = String(this.ruleForm.dingdanbianhao)
				}
				this.ruleForm.yongjinjine = this.yongjinjine
				//跨表计算判断
				var obj;
				if(this.ruleForm.shouyijine&&(!this.$validate.isNumber(this.ruleForm.shouyijine))){
					this.$utils.msg(`收益金额应输入数字`);
					return
				}
				if(this.ruleForm.pingtaichoucheng&&(!this.$validate.isNumber(this.ruleForm.pingtaichoucheng))){
					this.$utils.msg(`平台抽成应输入数字`);
					return
				}
				if(this.ruleForm.yongjinjine&&(!this.$validate.isNumber(this.ruleForm.yongjinjine))){
					this.$utils.msg(`佣金金额应输入数字`);
					return
				}
				//更新跨表属性
				var crossuserid;
				var crossrefid;
				var crossoptnum;
				if(this.cross){
					var statusColumnName = uni.getStorageSync('statusColumnName');
					var statusColumnValue = uni.getStorageSync('statusColumnValue');
					if(statusColumnName!='') {
						if(!obj) {
							obj = uni.getStorageSync('crossObj');
						}
						if(!statusColumnName.startsWith("[")) {
							for (var o in obj){
								if(o==statusColumnName){
									obj[o] = statusColumnValue;
								}
							}
							var table = uni.getStorageSync('crossTable');
							await this.$api.update(`${table}`, obj);
						} else {
								crossuserid=Number(uni.getStorageSync('appUserid'));
								crossrefid=obj['id'];
								crossoptnum=uni.getStorageSync('statusColumnName');
								crossoptnum=crossoptnum.replace(/\[/,"").replace(/\]/,"");
						}
					}
					if(crossrefid && crossuserid) {
						this.ruleForm.crossuserid=crossuserid;
						this.ruleForm.crossrefid=crossrefid;
						let params = {
							page: 1,
							limit:10,
							crossuserid:crossuserid,
							crossrefid:crossrefid,
						}
						let res = await this.$api.list(`daitixianyongjin`, params);
						if (res.data.total >= crossoptnum) {
							this.$utils.msg(uni.getStorageSync('tips'));
							uni.removeStorageSync('crossCleanType');
							return false;
						}
					}
					//跨表计算
				}
				let oet = {}
				if(this.ruleForm.id){
					await this.$api.update(`daitixianyongjin`, this.ruleForm);
				}else{
					oet = await this.$api.add(`daitixianyongjin`, this.ruleForm);
				}
				if(this.cross){
					uni.setStorageSync('crossCleanType',true);
				}
				that.$utils.msgBack('提交成功');
			},
			optionsChange(e) {
				this.index = e.target.value
			},
			bindDateChange(e) {
				this.date = e.target.value
			},
			getDate(type) {
				const date = new Date();
				let year = date.getFullYear();
				let month = date.getMonth() + 1;
				let day = date.getDate();
				if (type === 'start') {
					year = year - 60;
				} else if (type === 'end') {
					year = year + 2;
				}
				month = month > 9 ? month : '0' + month;;
				day = day > 9 ? day : '0' + day;
				return `${year}-${month}-${day}`;
			},
			toggleTab(str) {
				if(this.ro[str]){
					return false
				}
				this.$refs[str].show();
			},
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
</style>
