


























<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="200px"
			>
			<el-form-item class="add-item" label="赛事名称" prop="saishimingcheng">
				<el-select  @change="saishimingchengChange" v-model="ruleForm.saishimingcheng" placeholder="请选择赛事名称" :disabled="ro.saishimingcheng" filterable>
					<el-option
						v-for="(item,index) in saishimingchengOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="活动类型" prop="huodongleixing">
				<el-input v-model="ruleForm.huodongleixing" 
					placeholder="活动类型" clearable :readonly="ro.huodongleixing"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="赛事海报" v-if="type!='cross' || (type=='cross' && !ro.saishihaibao)" prop="saishihaibao">
				<file-upload
					tip="点击上传赛事海报"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:disabled="ro.saishihaibao"
					:fileUrls="ruleForm.saishihaibao?ruleForm.saishihaibao:''"
					@change="saishihaibaoUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="赛事海报" prop="saishihaibao">
				<img v-if="ruleForm.saishihaibao.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.saishihaibao.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.saishihaibao.split(',')" :src="baseUrl+item">
			</el-form-item>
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
			<el-form-item class="add-item" label="开放时间" prop="kaifangshijian">
				<el-input v-model="ruleForm.kaifangshijian" 
					placeholder="开放时间" clearable :readonly="ro.kaifangshijian"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="场地位置" prop="changdiweizhi">
				<el-input v-model="ruleForm.changdiweizhi" 
					placeholder="场地位置" clearable :readonly="ro.changdiweizhi"></el-input>
			</el-form-item>
			<el-form-item class="add-item"  label="票价类型" prop="piaojialeixing">
				<el-select v-model="ruleForm.piaojialeixing" placeholder="请选择票价类型" :disabled="ro.piaojialeixing"  filterable>
					<el-option
						v-for="(item,index) in piaojialeixingOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="价格" prop="price">
				<el-input-number v-model="ruleForm.price" placeholder="价格" :disabled="ro.price"></el-input-number>
			</el-form-item>
			<el-form-item class="add-item" label="发布时间" prop="fabushijian">
				<el-date-picker
					:disabled="ro.fabushijian"
					format="yyyy 年 MM 月 dd 日"
					value-format="yyyy-MM-dd"
					v-model="ruleForm.fabushijian" 
					type="date"
					:picker-options="fabushijianPickerOptions"
					placeholder="发布时间">
				</el-date-picker> 
			</el-form-item>
			<el-form-item class="add-item" label="座位总数" prop="number">
				<el-input v-model.number="ruleForm.number" 
					placeholder="座位总数" clearable :readonly="ro.number"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="购票须知" prop="goupiaoxuzhi">
				<el-input
					type="textarea"
					:rows="8"
					:disabled="ro.goupiaoxuzhi"
					placeholder="购票须知"
					v-model="ruleForm.goupiaoxuzhi">
					</el-input>
			</el-form-item>
			<el-form-item class="add-item" label="已选座位[用,号隔开]" prop="selected">
				<el-input
					type="textarea"
					:rows="8"
					:disabled="ro.selected"
					placeholder="已选座位[用,号隔开]"
					v-model="ruleForm.selected">
					</el-input>
			</el-form-item>
			<el-form-item class="add-item" label="票务详情" prop="piaowuxiangqing">
				<editor 
					v-model="ruleForm.piaowuxiangqing" 
					class="editor" 
					myQuillEditor="piaowuxiangqing"
					action="file/upload">
				</editor>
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
					saishimingcheng : false,
					huodongleixing : false,
					saishihaibao : false,
					changdimingcheng : false,
					kaifangshijian : false,
					changdiweizhi : false,
					piaojialeixing : false,
					price : false,
					goupiaoxuzhi : false,
					piaowuxiangqing : false,
					fabushijian : false,
					number : false,
					selected : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					saishimingcheng: '',
					huodongleixing: '',
					saishihaibao: '',
					changdimingcheng: '',
					kaifangshijian: '',
					changdiweizhi: '',
					piaojialeixing: '',
					price: '',
					goupiaoxuzhi: '',
					piaowuxiangqing: '',
					fabushijian: '',
					number: '',
					selected: '',
				},
				saishimingchengOptions: [],
				changdimingchengOptions: [],
				piaojialeixingOptions: [],

				// 只能选择今天和之后日期
				fabushijianPickerOptions: {
					disabledDate(time) {
						return time.getTime() < Date.now() - 8.64e7;
					}
				},
				rules: {
					saishimingcheng: [
					],
					huodongleixing: [
					],
					saishihaibao: [
					],
					changdimingcheng: [
					],
					kaifangshijian: [
					],
					changdiweizhi: [
					],
					piaojialeixing: [
					],
					price: [
						{ required: true, message: '价格不能为空', trigger: 'blur' },
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					goupiaoxuzhi: [
					],
					piaowuxiangqing: [
					],
					fabushijian: [
					],
					number: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					selected: [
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
			this.ruleForm.fabushijian = this.getCurDate()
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
						if(o=='saishimingcheng'){
							this.ruleForm.saishimingcheng = obj[o];
							this.ro.saishimingcheng = true;
							continue;
						}
						if(o=='huodongleixing'){
							this.ruleForm.huodongleixing = obj[o];
							this.ro.huodongleixing = true;
							continue;
						}
						if(o=='saishihaibao'){
							this.ruleForm.saishihaibao = obj[o]?obj[o].split(",")[0]:'';
							this.ro.saishihaibao = true;
							continue;
						}
						if(o=='changdimingcheng'){
							this.ruleForm.changdimingcheng = obj[o];
							this.ro.changdimingcheng = true;
							continue;
						}
						if(o=='kaifangshijian'){
							this.ruleForm.kaifangshijian = obj[o];
							this.ro.kaifangshijian = true;
							continue;
						}
						if(o=='changdiweizhi'){
							this.ruleForm.changdiweizhi = obj[o];
							this.ro.changdiweizhi = true;
							continue;
						}
						if(o=='piaojialeixing'){
							this.ruleForm.piaojialeixing = obj[o];
							this.ro.piaojialeixing = true;
							continue;
						}
						if(o=='price'){
							this.ruleForm.price = obj[o];
							this.ro.price = true;
							continue;
						}
						if(o=='goupiaoxuzhi'){
							this.ruleForm.goupiaoxuzhi = obj[o];
							this.ro.goupiaoxuzhi = true;
							continue;
						}
						if(o=='piaowuxiangqing'){
							this.ruleForm.piaowuxiangqing = obj[o];
							this.ro.piaowuxiangqing = true;
							continue;
						}
						if(o=='fabushijian'){
							this.ruleForm.fabushijian = obj[o];
							this.ro.fabushijian = true;
							continue;
						}
						if(o=='number'){
							this.ruleForm.number = obj[o];
							this.ro.number = true;
							continue;
						}
						if(o=='selected'){
							this.ruleForm.selected = obj[o];
							this.ro.selected = true;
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
					}
				});
				this.$http.get('option/saishihuodong/saishimingcheng', {}).then(res => {
					if (res.data.code == 0) {
						this.saishimingchengOptions = res.data.data;
					}
				});
				this.$http.get('option/changdixinxi/changdimingcheng', {}).then(res => {
					if (res.data.code == 0) {
						this.changdimingchengOptions = res.data.data;
					}
				});
				this.piaojialeixingOptions = "普通票,VIP票,学生票,团队票".split(',')

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit(null)
					}, 300)
				}
			},
			// 下二随
			saishimingchengChange () {
				this.$http.get('follow/saishihuodong/saishimingcheng?columnValue=' + this.ruleForm.saishimingcheng, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						if(res.data.data.huodongleixing){
							this.ruleForm.huodongleixing = res.data.data.huodongleixing
						}
					}
				});
			},
			// 下二随
			changdimingchengChange () {
				this.$http.get('follow/changdixinxi/changdimingcheng?columnValue=' + this.ruleForm.changdimingcheng, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						if(res.data.data.kaifangshijian){
							this.ruleForm.kaifangshijian = res.data.data.kaifangshijian
						}
						if(res.data.data.changdiweizhi){
							this.ruleForm.changdiweizhi = res.data.data.changdiweizhi
						}
					}
				});
			},

			// 多级联动参数
			// 多级联动参数
			async info() {
				await this.$http.get(`kaifangrimenpiao/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit(subMitType=null) {
				if(this.ruleForm.price<0){
					this.$message.error("价格不能输入负数");
					return
				}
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

						await this.$http.post(`kaifangrimenpiao/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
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
			saishihaibaoUploadChange(fileUrls) {
				this.ruleForm.saishihaibao = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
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
