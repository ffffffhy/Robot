<template>
<view class="content">
	<view class="register-box" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
		<view :style='{"border":"0px solid #ffffff","padding":"48rpx 48rpx 24rpx 48rpx","margin":"0","borderRadius":"20rpx","textAlign":"center","background":"none","display":"block","width":"100%","position":"relative","height":"auto"}'>
			<image :style='{"margin":"0 auto 24rpx auto","borderRadius":"8rpx","top":"-220rpx","left":"40%","display":"none","width":"160rpx","position":"absolute","height":"160rpx"}' :src="indexLogoUrl?($base.url + indexLogoUrl):'http://codegen.caihongy.cn/20241110/fb3701a50e5b4b859d96f84453ffd375.jpg'" mode="aspectFill"></image>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">用户账号：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yonghuzhanghao" v-model="ruleForm.yonghuzhanghao"  type="text"  class="uni-input" name="" placeholder="用户账号" />
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">密码：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.mima" v-model="ruleForm.mima" type="password"  class="uni-input" name="" placeholder="密码" />
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">确认密码：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-model="ruleForm.mima2" type="password" class="uni-input" name="" placeholder="确认密码" />
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">用户姓名：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yonghuxingming" v-model="ruleForm.yonghuxingming"  type="text"  class="uni-input" name="" placeholder="用户姓名" />
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='yonghu'" class="">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">性别：</view>
				<picker :style='{"border":"0px solid #1ccb96","margin":"0","borderRadius":"20rpx","alignItems":"center","background":"none","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='yonghu'" :disabled="ro.xingbie" @change="yonghuxingbieChange" :value="yonghuxingbieIndex" :range="yonghuxingbieOptions">
					<view>
						<view :style='{"border":"0px solid #23baf7","padding":"0 20rpx","color":"#666","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' class="uni-input">{{ruleForm.xingbie?ruleForm.xingbie:"请选择性别"}}</view>
					</view>
				</picker>
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='yonghu'" @tap="yonghutouxiangTap" class="">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">头像：</view>
				<image :style='{"width":"120rpx","margin":"0px 0 0 10rpx","borderRadius":"8rpx","objectFit":"cover","display":"block","height":"80rpx"}' v-if="ruleForm.touxiang" class="avator" :src="baseUrl+ruleForm.touxiang" mode=""></image>
				<image :style='{"width":"120rpx","margin":"0px 0 0 10rpx","borderRadius":"8rpx","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">手机：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-model="ruleForm.mobile" type="text" class="uni-input" name="" placeholder="手机号码" />
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='yonghu' && true" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">验证码：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0 24rpx 0 24rpx","margin":"0","color":"#333","borderRadius":"20rpx 0 0 20rpx","textAlign":"left","background":"none","flex":"1","width":"65%","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-model="smscode" type="text" class="uni-input" name="" placeholder="请输入短信验证码" />
				<button :style='{"border":"0px solid #dddddd","padding":"0px","margin":"0px","whiteSpace":"nowrap","alignItems":"center","color":"#fff","display":"flex","justifyContent":"center","borderRadius":"20rpx","background":"#1ccb96","borderWidth":"0px 0px 0px 0","width":"180rpx","lineHeight":"80rpx","fontSize":"26rpx","height":"80rpx"}' type="primary" v-if="isEndFlag" @tap="sendsmscode" class="bg-red">发送验证码</button>
				<button :style='{"border":"0px solid #dddddd","padding":"0px","margin":"0px","whiteSpace":"nowrap","alignItems":"center","color":"#fff","display":"flex","justifyContent":"center","borderRadius":"20rpx","background":"#1ccb96","borderWidth":"0px 0px 0px 0","width":"180rpx","lineHeight":"80rpx","fontSize":"26rpx","height":"80rpx"}' type="primary" v-if="!isEndFlag" disabled="disabled" class="bg-red">{{SecondToDate}}</button>
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">店铺名称：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.dianpumingcheng" v-model="ruleForm.dianpumingcheng"  type="text"  class="uni-input" name="" placeholder="店铺名称" />
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">密码：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.mima" v-model="ruleForm.mima" type="password"  class="uni-input" name="" placeholder="密码" />
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">确认密码：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-model="ruleForm.mima2" type="password" class="uni-input" name="" placeholder="确认密码" />
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">店铺地址：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.dianpudizhi" v-model="ruleForm.dianpudizhi"  type="text"  class="uni-input" name="" placeholder="店铺地址" />
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">营业时间：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yingyeshijian" v-model="ruleForm.yingyeshijian"  type="text"  class="uni-input" name="" placeholder="营业时间" />
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">联系电话：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.lianxidianhua" v-model="ruleForm.lianxidianhua"  type="text"  class="uni-input" name="" placeholder="联系电话" />
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='shangjia'" @tap="shangjiayingyezhizhaoTap" class="">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">营业执照：</view>
				<input :style='{"border":"0px solid #23baf7","padding":"0px 24rpx","margin":"0px","color":"#333","borderRadius":"20rpx","textAlign":"left","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-if="ruleForm.yingyezhizhao"  v-model="baseUrl+ruleForm.yingyezhizhao" placeholder="营业执照"></input>
				<image :style='{"width":"120rpx","margin":"0px 0 0 10rpx","borderRadius":"8rpx","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"border":"2rpx solid #1ccb96","margin":"0 0 40rpx 0","borderRadius":"20rpx","alignItems":"center","background":"#ffffff80","display":"flex","width":"100%","height":"auto"}' v-if="tableName=='shangjia'" @tap="shangjiatouxiangTap" class="">
				<view :style='{"color":"#1ccb96","borderRadius":"20rpx","textAlign":"center","background":"none","width":"auto","lineHeight":"60rpx","fontSize":"28rpx","minWidth":"160rpx"}' class="label">头像：</view>
				<image :style='{"width":"120rpx","margin":"0px 0 0 10rpx","borderRadius":"8rpx","objectFit":"cover","display":"block","height":"80rpx"}' v-if="ruleForm.touxiang" class="avator" :src="baseUrl+ruleForm.touxiang" mode=""></image>
				<image :style='{"width":"120rpx","margin":"0px 0 0 10rpx","borderRadius":"8rpx","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<button :style='{"border":"0","padding":"0 40rpx","margin":"24rpx 0 24rpx 0","color":"#fff","borderRadius":"20rpx","background":"#1ccb96","display":"inline-block","width":"100%","lineHeight":"88rpx","fontSize":"36rpx","minWidth":"200rpx","height":"88rpx"}' class="btn-submit" @tap="register" type="primary">注册</button>
			
			<view class="idea1" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea1</view>
			<view class="idea2" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea2</view>
			<view class="idea3" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea3</view>
		</view>
	</view>
</view>
</template>

<script>
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	export default {
		data() {
			return {
				yonghuxingbieOptions: [],
				yonghuxingbieIndex: 0,
				ruleForm: {
				yonghuzhanghao: '',
				mima: '',
				yonghuxingming: '',
				xingbie: '',
				touxiang: '',
				mobile: '',
				money: 0,
				dianpumingcheng: '',
				mima: '',
				dianpudizhi: '',
				yingyeshijian: '8:00-18:00',
				lianxidianhua: '',
				yingyezhizhao: '',
				touxiang: '',
				shhf: '',
				money: 0,
				},
				ro: {},
				smscode: "",
				// 倒计时定时器
				inter: null,
				// 倒计时
				count: 10,
				//倒计时结束标识
				isEndFlag: true,
				tableName:"",
				indexBgUrl: '',
				indexLogoUrl: '',
			}
		},
		components: {
			multipleSelect
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
			SecondToDate: function() {
				var time = this.count;
				time = parseInt(time) + "秒后重发";
				return time;
			}
		},
		async onLoad() {
			let res = [];
			let table = uni.getStorageSync("loginTable");
			this.tableName = table;

			if(this.tableName=='yonghu'){
				// 自定义下拉框值
				this.yonghuxingbieOptions = "男,女".split(',');
				this.ruleForm.xingbie=this.yonghuxingbieOptions[0]
				this.ro = {
					yonghuzhanghao: false,
					mima: false,
					yonghuxingming: false,
					xingbie: false,
					touxiang: false,
					mobile: false,
					money: false,
				}
			}
			if(this.tableName=='shangjia'){
                this.ruleForm.yingyeshijian='8:00-18:00'
				this.ro = {
					dianpumingcheng: false,
					mima: false,
					dianpudizhi: false,
					yingyeshijian: false,
					lianxidianhua: false,
					yingyezhizhao: false,
					touxiang: false,
					sfsh: false,
					shhf: false,
					money: false,
				}
			}
			
			this.styleChange()
		},
		methods: {
			// 发送邮箱验证码
			async sendsmscode(){
				if(!this.ruleForm.mobile){
					this.$utils.msg(`手机号码不能为空`);
					return
				}
				if(this.ruleForm.mobile&&(!this.$validate.isMobile(this.ruleForm.mobile))){
					this.$utils.msg(`请输入正常的手机格式`);
					return
				}
				if (this.count > 0) {
					this.isEndFlag = false;
					var _this = this;
					this.inter = setInterval(function() {
						_this.count = _this.count - 1;
						if (_this.count <= 0) {
							clearInterval(_this.inter);
							_this.count=60;
							_this.isEndFlag = true;
						}
					}, 1000);
				}
				let res = await this.$api.sendsms(`${this.tableName}`, this.ruleForm.mobile);
				if (res.code == 0) {
					this.$utils.msg(`发送成功`);
				} else {
					this.$utils.errMsg(`服务器异常，请稍后重试`);
					return;
				}
			},

			// 下拉变化
			yonghuxingbieChange(e) {
					this.yonghuxingbieIndex = e.target.value
					this.ruleForm.xingbie = this.yonghuxingbieOptions[this.yonghuxingbieIndex]
			},
			yonghutouxiangTap() {
				if(this.ro.touxiang) {
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.touxiang = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			shangjiayingyezhizhaoTap() {
				if(this.ro.yingyezhizhao) {
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.yingyezhizhao = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			shangjiatouxiangTap() {
				if(this.ro.touxiang) {
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.touxiang = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			toggleTab(str,str1) {
				if(this.ro[str1]){
					return false
				}
				this.$refs[str + str1].show();
			},

			async styleChange() {
				let rs = await this.$api.getPublic('config/info?name=appRegisterBackgroudImg')
				this.indexBgUrl = rs.data?rs.data.value:''
				rs = await this.$api.getPublic('config/info?name=appRegLogo')
				this.indexLogoUrl = rs.data?rs.data.value:''
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 注册
			async register() {
				
				if((!this.ruleForm.yonghuzhanghao) && `yonghu` == this.tableName){
					this.$utils.msg(`用户账号不能为空`);
					return
				}
				if((!this.ruleForm.mima) && `yonghu` == this.tableName){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`yonghu` == this.tableName && (this.ruleForm.mima!=this.ruleForm.mima2)){
					this.$utils.msg(`两次密码输入不一致`);
					return
				}
				if((!this.ruleForm.yonghuxingming) && `yonghu` == this.tableName){
					this.$utils.msg(`用户姓名不能为空`);
					return
				}
				if((!this.ruleForm.xingbie) && `yonghu` == this.tableName){
					this.$utils.msg(`性别不能为空`);
					return
				}
				if(`yonghu` == this.tableName && this.ruleForm.mobile&&(!this.$validate.isMobile(this.ruleForm.mobile))){
					this.$utils.msg(`手机号应输入手机格式`);
					return
				}
				if(`yonghu` == this.tableName && this.ruleForm.money&&(!this.$validate.isNumber(this.ruleForm.money))){
					this.$utils.msg(`余额应输入数字`);
					return
				}
				if((!this.ruleForm.dianpumingcheng) && `shangjia` == this.tableName){
					this.$utils.msg(`店铺名称不能为空`);
					return
				}
				if((!this.ruleForm.mima) && `shangjia` == this.tableName){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`shangjia` == this.tableName && (this.ruleForm.mima!=this.ruleForm.mima2)){
					this.$utils.msg(`两次密码输入不一致`);
					return
				}
				if((!this.ruleForm.dianpudizhi) && `shangjia` == this.tableName){
					this.$utils.msg(`店铺地址不能为空`);
					return
				}
				if((!this.ruleForm.yingyeshijian) && `shangjia` == this.tableName){
					this.$utils.msg(`营业时间不能为空`);
					return
				}
				if((!this.ruleForm.lianxidianhua) && `shangjia` == this.tableName){
					this.$utils.msg(`联系电话不能为空`);
					return
				}
				if(`shangjia` == this.tableName && this.ruleForm.lianxidianhua&&(!this.$validate.isMobile(this.ruleForm.lianxidianhua))){
					this.$utils.msg(`联系电话应输入手机格式`);
					return
				}
				if((!this.ruleForm.yingyezhizhao) && `shangjia` == this.tableName){
					this.$utils.msg(`营业执照不能为空`);
					return
				}
				if(`shangjia` == this.tableName && this.ruleForm.money&&(!this.$validate.isNumber(this.ruleForm.money))){
					this.$utils.msg(`余额应输入数字`);
					return
				}
				await this.$api.registerSms(`${this.tableName}`, this.ruleForm, this.smscode);
				this.$utils.msgBack('注册成功');;
			}
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
	.register-box{
		padding: 24rpx;
		align-content: center;
		background: url(http://codegen.caihongy.cn/20251205/35b6d7e2066e4b9c943670d1e29b86d6.jpg) no-repeat center top / 100% 100%,#fff;
		display: flex;
		width: 100%;
		min-height: 100vh;
		align-items: center;
		flex-wrap: wrap;
		height: auto;
	}
</style>
