
























<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="200px"
			>
			<el-form-item class="add-item" label="场地名称" prop="changdimingcheng">
				<el-select  @change="changdimingchengChange" v-model="ruleForm.changdimingcheng" placeholder="请选择场地名称" :disabled="ro.changdimingcheng" filterable>
					<el-option
						v-for="(item,index) in changdimingchengOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="场地类型" prop="changdileixing">
				<el-input v-model="ruleForm.changdileixing" 
					placeholder="场地类型" clearable :readonly="ro.changdileixing"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="场地封面" v-if="type!='cross' || (type=='cross' && !ro.changdifengmian)" prop="changdifengmian">
				<file-upload
					tip="点击上传场地封面"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:disabled="ro.changdifengmian"
					:fileUrls="ruleForm.changdifengmian?ruleForm.changdifengmian:''"
					@change="changdifengmianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="场地封面" prop="changdifengmian">
				<img v-if="ruleForm.changdifengmian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.changdifengmian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.changdifengmian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item"  label="预约类型" prop="yuyueleixing">
				<el-select v-model="ruleForm.yuyueleixing" placeholder="请选择预约类型" :disabled="ro.yuyueleixing"  filterable>
					<el-option
						v-for="(item,index) in yuyueleixingOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="使用开始时间" prop="shiyongkaishishijian">
				<el-date-picker
					:disabled="ro.shiyongkaishishijian"
					format="yyyy 年 MM 月 dd 日"
					value-format="yyyy-MM-dd"
					v-model="ruleForm.shiyongkaishishijian" 
					type="date"
					:picker-options="shiyongkaishishijianPickerOptions"
					placeholder="使用开始时间">
				</el-date-picker> 
			</el-form-item>
			<el-form-item class="add-item" label="使用结束时间" prop="shiyongjieshushijian">
				<el-date-picker
					:disabled="ro.shiyongjieshushijian"
					format="yyyy 年 MM 月 dd 日"
					value-format="yyyy-MM-dd"
					v-model="ruleForm.shiyongjieshushijian" 
					type="date"
					:picker-options="shiyongjieshushijianPickerOptions"
					placeholder="使用结束时间">
				</el-date-picker> 
			</el-form-item>
			<el-form-item class="add-item" label="参与人数" prop="canyurenshu">
				<el-input v-model.number="ruleForm.canyurenshu" 
					placeholder="参与人数" clearable :readonly="ro.canyurenshu"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="账号" prop="zhanghao">
				<el-input v-model="ruleForm.zhanghao" 
					placeholder="账号" clearable :readonly="ro.zhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="负责人" prop="fuzeren">
				<el-input v-model="ruleForm.fuzeren" 
					placeholder="负责人" clearable :readonly="ro.fuzeren"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="预约原因" prop="yuyueyuanyin">
				<el-input
					type="textarea"
					:rows="8"
					:disabled="ro.yuyueyuanyin"
					placeholder="预约原因"
					v-model="ruleForm.yuyueyuanyin">
					</el-input>
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit(null)">
					<span class="icon iconfont icon-xiugai13"></span>
					<span class="text">确认</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont icon-shanchu8"></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					changdimingcheng : false,
					changdileixing : false,
					changdifengmian : false,
					yuyueleixing : false,
					shiyongkaishishijian : false,
					shiyongjieshushijian : false,
					canyurenshu : false,
					yuyueyuanyin : false,
					zhanghao : false,
					fuzeren : false,
					sfsh : false,
					shhf : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					changdimingcheng: '',
					changdileixing: '',
					changdifengmian: '',
					yuyueleixing: '',
					shiyongkaishishijian: '',
					shiyongjieshushijian: '',
					canyurenshu: '',
					yuyueyuanyin: '',
					zhanghao: '',
					fuzeren: '',
				},
				changdimingchengOptions: [],
				yuyueleixingOptions: [],

				// 只能选择今天和之后日期
				shiyongkaishishijianPickerOptions: {
					disabledDate(time) {
						return time.getTime() < Date.now() - 8.64e7;
					}
				},
				// 只能选择今天和之后日期
				shiyongjieshushijianPickerOptions: {
					disabledDate(time) {
						return time.getTime() < Date.now() - 8.64e7;
					}
				},
				rules: {
					changdimingcheng: [
					],
					changdileixing: [
					],
					changdifengmian: [
					],
					yuyueleixing: [
						{ required: true, message: '预约类型不能为空', trigger: 'blur' },
					],
					shiyongkaishishijian: [
					],
					shiyongjieshushijian: [
					],
					canyurenshu: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					yuyueyuanyin: [
					],
					zhanghao: [
					],
					fuzeren: [
					],
					sfsh: [
					],
					shhf: [
					],
				},
				centerType: false,
			};
		},
		computed: {
			sessionForm() {
				return JSON.parse(localStorage.getItem('sessionForm'))
			},



		},
		components: {
		},
		created() {
			if(this.$route.query.centerType){
				this.centerType = true
			}
			//this.bg();
			let type = this.$route.query.type ? this.$route.query.type : '';
			this.init(type);
			this.baseUrl = this.$config.baseUrl;
		},
		methods: {
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			// 下载
			download(file ){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='changdimingcheng'){
							this.ruleForm.changdimingcheng = obj[o];
							this.ro.changdimingcheng = true;
							continue;
						}
						if(o=='changdileixing'){
							this.ruleForm.changdileixing = obj[o];
							this.ro.changdileixing = true;
							continue;
						}
						if(o=='changdifengmian'){
							this.ruleForm.changdifengmian = obj[o]?obj[o].split(",")[0]:'';
							this.ro.changdifengmian = true;
							continue;
						}
						if(o=='yuyueleixing'){
							this.ruleForm.yuyueleixing = obj[o];
							this.ro.yuyueleixing = true;
							continue;
						}
						if(o=='shiyongkaishishijian'){
							this.ruleForm.shiyongkaishishijian = obj[o];
							this.ro.shiyongkaishishijian = true;
							continue;
						}
						if(o=='shiyongjieshushijian'){
							this.ruleForm.shiyongjieshushijian = obj[o];
							this.ro.shiyongjieshushijian = true;
							continue;
						}
						if(o=='canyurenshu'){
							this.ruleForm.canyurenshu = obj[o];
							this.ro.canyurenshu = true;
							continue;
						}
						if(o=='yuyueyuanyin'){
							this.ruleForm.yuyueyuanyin = obj[o];
							this.ro.yuyueyuanyin = true;
							continue;
						}
						if(o=='zhanghao'){
							this.ruleForm.zhanghao = obj[o];
							this.ro.zhanghao = true;
							continue;
						}
						if(o=='fuzeren'){
							this.ruleForm.fuzeren = obj[o];
							this.ro.fuzeren = true;
							continue;
						}
					}
				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
						if((json.zhanghao!=''&&json.zhanghao) || json.zhanghao==0){
							this.ruleForm.zhanghao = json.zhanghao;
							this.ro.zhanghao = true;
						}
						if((json.fuzeren!=''&&json.fuzeren) || json.fuzeren==0){
							this.ruleForm.fuzeren = json.fuzeren;
							this.ro.fuzeren = true;
						}
					}
				});
				this.$http.get('option/changdixinxi/changdimingcheng', {}).then(res => {
					if (res.data.code == 0) {
						this.changdimingchengOptions = res.data.data;
					}
				});
				this.yuyueleixingOptions = "内部训练,球队活动,设备调试".split(',')

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit(null)
					}, 300)
				}
			},
			// 下二随
			changdimingchengChange () {
				this.$http.get('follow/changdixinxi/changdimingcheng?columnValue=' + this.ruleForm.changdimingcheng, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						if(res.data.data.changdileixing){
							this.ruleForm.changdileixing = res.data.data.changdileixing
						}
					}
				});
			},

			// 多级联动参数
			// 多级联动参数
			async info() {
				await this.$http.get(`changdiyuyue/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit(subMitType=null) {
				if(!this.ruleForm.id) {
					delete this.ruleForm.userid
				}
				await this.$refs["ruleForm"].validate(async valid => {
					if(valid) {
						if(this.type=='cross'){
							var statusColumnName = localStorage.getItem('statusColumnName');
							var statusColumnValue = localStorage.getItem('statusColumnValue');
							if(statusColumnName && statusColumnName!='') {
								var obj = JSON.parse(localStorage.getItem('crossObj'));
								if(!statusColumnName.startsWith("[")) {
									for (var o in obj){
										if(o==statusColumnName){
											obj[o] = statusColumnValue;
										}
									}
									var table = localStorage.getItem('crossTable');
									await this.$http.post(table+'/update', obj).then(res => {});
								}
							}
						}

						await this.$http.post(`changdiyuyue/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								await this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										this.$router.go(-1);
										
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.$router.go(-1);
			},
			changdifengmianUploadChange(fileUrls) {
				this.ruleForm.changdifengmian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 20px 7% 40px;
		margin: 10px auto;
		background: none;
		width: 100%;
		position: relative;
		.add-update-form {
			border: 2px dashed #eee;
			border-radius: 0;
			padding: 40px 20% 20px 10%;
			background: #fff;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				padding: 0;
				margin: 0 0 24px;
				background: none;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					color: #333;
					white-space: nowrap;
					font-weight: 500;
					width: 200px;
					font-size: 16px;
					line-height: 40px;
					text-align: right;
				}
				/deep/ .el-form-item__content {
					margin-left: 200px;
				}
				.el-input {
					width: 100%;
				}
				.el-input /deep/ .el-input__inner {
					border: 0px dashed #ddd;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					border-width: 0 0 1px;
					height: 40px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: rgba(85, 85, 127, 1.0);
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 0px dashed #ddd;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					border-width: 0 0 1px;
					height: 40px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: rgba(85, 85, 127, 1.0);
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input-number__decrease {
					display: none;
				}
				.el-input-number /deep/ .el-input-number__increase {
					display: none;
				}
				.el-select {
					width: 100%;
				}
				.el-select /deep/ .el-input__inner {
					border: 0px dashed #ddd;
					border-radius: 0px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: rgba(64, 158, 255, 1);
					width: 100%;
					font-size: 14px;
					border-width: 0 0 1px;
					height: 40px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: rgba(85, 85, 127, 1.0);
					background: #eee;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-date-editor {
					width: 100%;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 0px dashed #ddd;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					border-width: 0 0 1px;
					height: 40px;
				}
				.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #666;
					background: #eee;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				/deep/ .el-upload--picture-card {
					background: transparent;
					border: 0;
					border-radius: 0;
					width: auto;
					height: auto;
					line-height: initial;
					vertical-align: middle;
				}
				/deep/ .upload .upload-img {
					border: 1px dashed #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload-list .el-upload-list__item {
					border: 1px dashed #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
					font-size: 14px;
					line-height: 1.8;
				}
				/deep/ .el-upload .el-icon-plus {
					border: 1px dashed #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload__tip {
					color: #666;
					font-size: 16px;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 1px dashed #ddd;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: rgba(85, 85, 127, 1.0);
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				/deep/ .el-input__inner::placeholder {
					color: #123;
					font-size: 16px;
				}
				/deep/ textarea::placeholder {
					color: #123;
					font-size: 16px;
				}
				.editor {
					background-color: #fff;
					border-radius: 0;
					padding: 0;
					box-shadow: none;
					margin: 0;
					width: 100%;
					border-color: #ccc;
					border-width: 0;
					border-style: solid;
					height: auto;
				}
				.editor /deep/.ql-toolbar {
					border: 0px dashed #ddd;
					background: none;
					border-width: 1px 1px 0;
				}
				.editor /deep/.ql-container {
					border: 1px dashed #ddd;
					background: none;
					min-height: 180px;
				}
				.editor /deep/.ql-container .ql-blank::before {
					color: #999;
				}
				.upload-img {
					object-fit: cover;
					width: 120px;
					height: 120px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #6aac5a;
					width: auto;
					height: 34px;
				}
				.viewBtn:hover {
					opacity: 0.7;
				}
				.unviewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #999;
					width: auto;
					height: 34px;
				}
				.unviewBtn:hover {
					opacity: 0.8;
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 20px auto;
				width: 100%;
				text-align: center;
				.submitBtn {
					border: 0;
					cursor: pointer;
					border-radius: 0px;
					padding: 0 25px;
					margin: 0 20px 0 0;
					outline: none;
					background: #6aac5a;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						color: rgba(255, 255, 255, 1);
					}
					.text {
						color: rgba(255, 255, 255, 1);
						font-size: 16px;
					}
				}
				.submitBtn:hover {
					opacity: 0.7;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
					}
				}
				.closeBtn {
					border: 0;
					cursor: pointer;
					padding: 0 15px;
					margin: 0 20px 0 0;
					display: inline-block;
					font-size: 16px;
					line-height: 40px;
					border-radius: 0px;
					outline: none;
					background: #cb515120;
					width: auto;
					min-width: 100px;
					height: 40px;
					.icon {
						color: #cb5151;
						font-size: 18px;
					}
					.text {
						color: #cb5151;
						font-size: 16px;
					}
				}
				.closeBtn:hover {
					opacity: 0.7;
					.icon {
					}
					.text {
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
