  

<template>
<view class="content">
	<view :style='{"width":"100%","padding":"48rpx 24rpx 48rpx 24rpx","position":"relative","background":"#e8f1ed","height":"100%"}' v-if="showType==1">
		<form :style='{"width":"100%","padding":"40rpx","background":"#fff","display":"block","height":"auto"}' class="app-update-pv">














































			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">配件名称</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.accessoryname" v-model="ruleForm.accessoryname" placeholder="配件名称"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class=" select">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">配件类型</view>
				<picker :disabled="ro.accessorytype" :style='{"width":"100%","flex":"1","height":"auto"}' @change="accessorytypeChange" :value="accessorytypeIndex" :range="accessorytypeOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"30rpx","color":"#1ccb96"}' class="uni-input">{{ruleForm.accessorytype?ruleForm.accessorytype:"请选择配件类型"}}</view>
				</picker>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">品牌</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.brand" v-model="ruleForm.brand" placeholder="品牌"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">型号</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.model" v-model="ruleForm.model" placeholder="型号"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">材质</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.material" v-model="ruleForm.material" placeholder="材质"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="" @tap="peijiantupianTap">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">配件图片</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-if="ruleForm.peijiantupian" :src="baseUrl+ruleForm.peijiantupian.split(',')[0]" mode="aspectFill"></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">店铺名称</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.dianpumingcheng" v-model="ruleForm.dianpumingcheng" placeholder="店铺名称"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">单限</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.onelimittimes" v-model="ruleForm.onelimittimes" placeholder="单限" type="number" @input="numberChange"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">库存</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.alllimittimes" v-model="ruleForm.alllimittimes" placeholder="库存" type="number" @input="numberChange"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">价格</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.price" v-model="ruleForm.price" placeholder="价格" type="digit" @input="numberChange"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb9690","alignItems":"center","borderRadius":"0","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"padding":"0 20rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","minWidth":"200rpx","fontWeight":"500"}' class="title">倒计结束时间</view>
				<input :disabled="ro.reversetime" :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"8rpx","flex":"1","background":"none","fontSize":"30rpx","height":"80rpx"}' v-model="ruleForm.reversetime" placeholder="倒计结束时间" @tap="toggleTab('reversetime')"></input>
			</view>
                       
			<view :style='{"padding":"10rpx 20rpx","margin":"0","borderColor":"#1ccb9690","borderRadius":"0","borderWidth":"2rpx","background":"#fff","width":"100%","borderStyle":"dotted","height":"auto"}' class="">
				<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"30rpx","color":"#666","fontWeight":"500"}' class="title">配件描述</view>
				<xia-editor ref="accessorydescription" :style='{"minHeight":"300rpx","border":"0px solid #efefef","width":"100%","fontSize":"30rpx","height":"auto"}' v-model="ruleForm.accessorydescription" placeholder="配件描述" @editorChange="accessorydescriptionChange"></xia-editor>
			</view>
			
			<view :style='{"width":"100%","padding":"0","margin":"40rpx 0 40rpx 0","justifyContent":"center","display":"flex","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0","margin":"0 40rpx 0 0","color":"#fff","borderRadius":"0px","background":"#1ccb96","width":"250rpx","lineHeight":"80rpx","fontSize":"30rpx","height":"80rpx"}' @tap="onSubmitTap(null)" class="bg-red">提交</button>
			</view>
		</form>
		<w-picker  mode="dateTime" step="1" :current="false" :hasSecond="false" @confirm="clicktimeConfirm" ref="clicktime" themeColor="#333333"></w-picker>
		<w-picker :starttime="reversetimestarttime" mode="dateTime" step="1" :current="false" :hasSecond="false" @confirm="reversetimeConfirm" ref="reversetime" themeColor="#333333"></w-picker>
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
				accessoryname: '',
				accessorytype: '',
				brand: '',
				model: '',
				material: '',
				sales: Number('0') ,
				accessorydescription: '',
				peijiantupian: '',
				dianpumingcheng: '',
				onelimittimes: '',
				alllimittimes: '',
				price: '',
				shhf: '',
				reversetime: '',
				discussnum: '',
				totalscore: '',
				onshelves: '',
				storeupnum: '',
				},
				accessorytypeOptions: [],
				accessorytypeIndex: 0,
				reversetimestarttime: '',
				// 登录用户信息
				user: {},
				ro:{
				   accessoryname : false,
				   accessorytype : false,
				   brand : false,
				   model : false,
				   material : false,
				   sales : false,
				   accessorydescription : false,
				   peijiantupian : false,
				   dianpumingcheng : false,
				   onelimittimes : false,
				   alllimittimes : false,
				   price : false,
				   sfsh : false,
				   shhf : false,
				   thumbsupnum : false,
				   crazilynum : false,
				   clicktime : false,
				   reversetime : false,
				   clicknum : false,
				   discussnum : false,
				   totalscore : false,
				   onshelves : false,
				   storeupnum : false,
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



		},
		async onLoad(options) {
			if(options.virtualPay){
				this.virtualPay = true
			}
			this.reversetimestarttime = this.$utils.getCurDate()
			let table = uni.getStorageSync("nowTable");
			// 获取用户信息
			let res = await this.$api.session(table);
			this.user = res.data;
			
			// ss读取
			this.ruleForm.dianpumingcheng = this.user.dianpumingcheng
			this.ro.dianpumingcheng = true;

			this.ro.sales = true;
			// 跨表
			this.cross = options.cross;
			if(options.cross){
				var obj = uni.getStorageSync('crossObj');
				for (var o in obj){
					if(o=='accessoryname'){
						this.ruleForm.accessoryname = obj[o];
						this.ro.accessoryname = true;
						continue;
					}
					if(o=='accessorytype'){
						this.ruleForm.accessorytype = obj[o];
						for(let x in this.accessorytypeOptions) {
							if(this.accessorytypeOptions[x] == this.ruleForm.accessorytype) {
								this.accessorytypeIndex = Number(x)
							}
						}
						this.ro.accessorytype = true;
						continue;
					}
					if(o=='brand'){
						this.ruleForm.brand = obj[o];
						this.ro.brand = true;
						continue;
					}
					if(o=='model'){
						this.ruleForm.model = obj[o];
						this.ro.model = true;
						continue;
					}
					if(o=='material'){
						this.ruleForm.material = obj[o];
						this.ro.material = true;
						continue;
					}
					if(o=='sales'){
						this.ruleForm.sales = obj[o];
						this.ro.sales = true;
						continue;
					}
					if(o=='accessorydescription'){
						this.ruleForm.accessorydescription = obj[o];
						this.ro.accessorydescription = true;
						continue;
					}
					if(o=='peijiantupian'){
						this.ruleForm.peijiantupian = obj[o].split(",")[0];
						this.ro.peijiantupian = true;
						continue;
					}
					if(o=='dianpumingcheng'){
						this.ruleForm.dianpumingcheng = obj[o];
						this.ro.dianpumingcheng = true;
						continue;
					}
					if(o=='onelimittimes'){
						this.ruleForm.onelimittimes = obj[o];
						this.ro.onelimittimes = true;
						continue;
					}
					if(o=='alllimittimes'){
						this.ruleForm.alllimittimes = obj[o];
						this.ro.alllimittimes = true;
						continue;
					}
					if(o=='price'){
						this.ruleForm.price = obj[o];
						this.ro.price = true;
						continue;
					}
					if(o=='thumbsupnum'){
						this.ruleForm.thumbsupnum = obj[o];
						this.ro.thumbsupnum = true;
						continue;
					}
					if(o=='crazilynum'){
						this.ruleForm.crazilynum = obj[o];
						this.ro.crazilynum = true;
						continue;
					}
					if(o=='clicktime'){
						this.ruleForm.clicktime = obj[o];
						this.ro.clicktime = true;
						continue;
					}
					if(o=='reversetime'){
						this.ruleForm.reversetime = obj[o];
						this.ro.reversetime = true;
						continue;
					}
					if(o=='clicknum'){
						this.ruleForm.clicknum = obj[o];
						this.ro.clicknum = true;
						continue;
					}
					if(o=='discussnum'){
						this.ruleForm.discussnum = obj[o];
						this.ro.discussnum = true;
						continue;
					}
					if(o=='totalscore'){
						this.ruleForm.totalscore = obj[o];
						this.ro.totalscore = true;
						continue;
					}
					if(o=='onshelves'){
						this.ruleForm.onshelves = obj[o];
						this.ro.onshelves = true;
						continue;
					}
					if(o=='storeupnum'){
						this.ruleForm.storeupnum = obj[o];
						this.ro.storeupnum = true;
						continue;
					}
				}
			}

			var accessorytypeRefParams = {}
			// 下拉框
			res = await this.$api.option(`peijianleixing`,`accessorytype`,accessorytypeRefParams);
			this.accessorytypeOptions = res.data;
			this.accessorytypeOptions.unshift("请选择配件类型");
			if(this.ruleForm.accessorytype) {
				for(let x in this.accessorytypeOptions) {
					if(this.accessorytypeOptions[x] == this.ruleForm.accessorytype) {
						this.accessorytypeIndex = Number(x)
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
				res = await this.$api.info(`cuxiaohuodong`, this.ruleForm.id);
				if(res.data.accessorytype) {
					for(let x in this.accessorytypeOptions) {
						if(this.accessorytypeOptions[x] == res.data.accessorytype) {
							this.accessorytypeIndex = Number(x)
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
			accessorydescriptionChange(e) {
				this.ruleForm.accessorydescription = e
			},

			// 多级联动参数


			// 日长控件选择日期时间
			clicktimeConfirm(val) {
				this.ruleForm.clicktime = val.result;
				this.$forceUpdate();
			},
			// 日长控件选择日期时间
			reversetimeConfirm(val) {
				this.ruleForm.reversetime = val.result;
				this.$forceUpdate();
			},

			// 下拉变化
			accessorytypeChange(e) {
				this.accessorytypeIndex = e.target.value
				this.ruleForm.accessorytype = this.accessorytypeOptions[this.accessorytypeIndex]
			},

			peijiantupianTap() {
				if(this.ro.peijiantupian){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.peijiantupian = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},

			getUUID () {
				return new Date().getTime();
			},
			async onSubmitTap(subMitType=null) {
				let that = this
				//跨表计算判断
				var obj;
				if((!this.ruleForm.accessoryname)){
					this.$utils.msg(`配件名称不能为空`);
					return
				}
				if((!this.ruleForm.accessorytype)){
					this.$utils.msg(`配件类型不能为空`);
					return
				}
				if((!this.ruleForm.brand)){
					this.$utils.msg(`品牌不能为空`);
					return
				}
				if((!this.ruleForm.model)){
					this.$utils.msg(`型号不能为空`);
					return
				}
				if((!this.ruleForm.material)){
					this.$utils.msg(`材质不能为空`);
					return
				}
				if(this.ruleForm.sales&&(!this.$validate.isIntNumer(this.ruleForm.sales))){
					this.$utils.msg(`销量应输入整数`);
					return
				}
				if((!this.ruleForm.accessorydescription)){
					this.$utils.msg(`配件描述不能为空`);
					return
				}
				if(this.ruleForm.onelimittimes&&(!this.$validate.isIntNumer(this.ruleForm.onelimittimes))){
					this.$utils.msg(`单限应输入整数`);
					return
				}
				if(this.ruleForm.alllimittimes&&(!this.$validate.isIntNumer(this.ruleForm.alllimittimes))){
					this.$utils.msg(`库存应输入整数`);
					return
				}
				if((!this.ruleForm.price)){
					this.$utils.msg(`价格不能为空`);
					return
				}
				if(this.ruleForm.price&&(!this.$validate.isNumber(this.ruleForm.price))){
					this.$utils.msg(`价格应输入数字`);
					return
				}
				if(this.ruleForm.thumbsupnum&&(!this.$validate.isIntNumer(this.ruleForm.thumbsupnum))){
					this.$utils.msg(`赞应输入整数`);
					return
				}
				if(this.ruleForm.crazilynum&&(!this.$validate.isIntNumer(this.ruleForm.crazilynum))){
					this.$utils.msg(`踩应输入整数`);
					return
				}
				if(this.ruleForm.clicknum&&(!this.$validate.isIntNumer(this.ruleForm.clicknum))){
					this.$utils.msg(`点击次数应输入整数`);
					return
				}
				if(this.ruleForm.discussnum&&(!this.$validate.isIntNumer(this.ruleForm.discussnum))){
					this.$utils.msg(`评论数应输入整数`);
					return
				}
				if(this.ruleForm.totalscore&&(!this.$validate.isNumber(this.ruleForm.totalscore))){
					this.$utils.msg(`评分应输入数字`);
					return
				}
				if(this.ruleForm.onshelves&&(!this.$validate.isIntNumer(this.ruleForm.onshelves))){
					this.$utils.msg(`是否上架(1:上架，0:下架)应输入整数`);
					return
				}
				if(this.ruleForm.storeupnum&&(!this.$validate.isIntNumer(this.ruleForm.storeupnum))){
					this.$utils.msg(`收藏数应输入整数`);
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
						let res = await this.$api.list(`cuxiaohuodong`, params);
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
					await this.$api.update(`cuxiaohuodong`, this.ruleForm);
				}else{
					oet = await this.$api.add(`cuxiaohuodong`, this.ruleForm);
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
