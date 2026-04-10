<template>
	<div>
		<div class="breadcrumb-preview">
			<el-breadcrumb :separator="'>>'">
				<el-breadcrumb-item class="item1" to="/"><a>首页</a></el-breadcrumb-item>
				<el-breadcrumb-item class="item2" v-for="(item, index) in breadcrumbItem" :key="index" :to="'/index/kaifangrimenpiao?centerType=' + (centerType?'1':'0')"><a>{{item.name}}</a></el-breadcrumb-item>
				<el-breadcrumb-item class="item3"><a href="javascript:void(0);">详情</a></el-breadcrumb-item>
			</el-breadcrumb>
		</div>
		<div class="back_box">
			<el-button class="backBtn" size="mini" @click="backClick">
				<span class="icon iconfont icon-fanhui12"></span>
				<span class="text">返回</span>
			</el-button>
		</div>
		<div class="detail-preview">
			<div class="attr">
				<div class="info">
					<div class="title-item">
						<div class="detail-title">
							{{detail.saishimingcheng}}
						</div>
					</div>
					<div class="item item-price" v-if="detail.price">
						<div class="lable">价格</div>
						<div class="text"><span style="font-size: 12px">￥</span>{{detail.price}}</div>
					</div>
					<div class="item item-price" v-if="detail.jf">
						<div class="lable">积分</div>
						<div class="text">{{detail.jf}}</div>
					</div>
					<div class="item">
						<div class="lable">活动类型</div>
						<div class="text "  >{{detail.huodongleixing}}</div>
					</div>
					<div class="item">
						<div class="lable">场地名称</div>
						<div class="text "  >{{detail.changdimingcheng}}</div>
					</div>
					<div class="item">
						<div class="lable">开放时间</div>
						<div class="text "  >{{detail.kaifangshijian}}</div>
					</div>
					<div class="item">
						<div class="lable">场地位置</div>
						<div class="text "  >{{detail.changdiweizhi}}</div>
					</div>
					<div class="item">
						<div class="lable">票价类型</div>
						<div class="text "  >{{detail.piaojialeixing}}</div>
					</div>
					<div class="item">
						<div class="lable">购票须知</div>
						<div class="text "  >{{detail.goupiaoxuzhi}}</div>
					</div>
					<div class="item">
						<div class="lable">发布时间</div>
						<div class="text "  >{{detail.fabushijian}}</div>
					</div>
					<div class="item">
						<div class="lable">座位总数</div>
						<div class="text "  >{{detail.number}}</div>
					</div>
					<div class="btn_box">

						<el-button class="reserveBtn" type="warning" size="small" @click="bookClick">立即预订</el-button>
					</div>
					<div class="btn_box">
						<el-button class="editBtn" v-if="btnAuth('kaifangrimenpiao','修改')" @click="editClick">修改</el-button>
						<el-button class="delBtn" v-if="btnAuth('kaifangrimenpiao','删除')" @click="delClick">删除</el-button>
						<el-button class="editBtn" @click="allchapterClick()" type="warning" v-if="btnAuth('kaifangrimenpiao','章节管理')">章节管理</el-button>
					</div>
				</div>
			</div>
		
			<div class="detail-swpier2" v-if="detailBanner.length">
				<div class="swiper21">
					<div class="swiper-container mySwiper21">
						<div class="swiper-wrapper">
							<div class="swiper-slide" v-for="item in detailBanner" :key="item.id">
								<div class="swiper-item">
									<img v-if="item.substr(0,4)=='http'" :src="item" class="image">
									<img v-else :src="baseUrl + item" class="image">
								</div>
							</div>
						</div>
						<div class="swiper-button-prev">
							<span class="icon iconfont icon-jiantou39"></span>
						</div>
						<div class="swiper-button-next">
							<span class="icon iconfont icon-jiantou18"></span>
						</div>
					</div>
				</div>
				<div class="swiper22">
					<div class="swiper-container mySwiper22">
						<div class="swiper-wrapper">
							<div class="swiper-slide" v-for="item in detailBanner" :key="item.id">
								<div class="swiper-item">
									<img v-if="item.substr(0,4)=='http'" :src="item" class="image">
									<img v-else :src="baseUrl + item" class="image">
								</div>
							</div>
						</div>
						<div class="swiper-button-prev">
							<span class="icon iconfont icon-jiantou39"></span>
						</div>
						<div class="swiper-button-next">
							<span class="icon iconfont icon-jiantou18"></span>
						</div>
					</div>
				</div>
			</div>



			<el-tabs class="detail-tabs" v-model="activeName" type="border-card" v-if="tabsNum>0" >
				<el-tab-pane label="票务详情" name="1">
					<div class="ql-snow ql-editor" v-html="detail.piaowuxiangqing"></div>
				</el-tab-pane>
				<el-tab-pane label="选座" name="2">
					<div class="seat-list">
						<div v-for="(item, index) in numberList" v-bind:key="index" class="seat-item">
							<img @click="selectTip()" v-if="item.select" class="seat-icon" src="../../assets/seat/2/selected.png" />
							<img @click="selectSeat(item)" v-else-if="!item.active" class="seat-icon" src="../../assets/seat/2/unselect.png" />
							<img @click="unselectSeat(item)" v-else class="seat-icon" src="../../assets/seat/2/select.png" />
							<span>{{item.name}}</span>
						</div>
					</div>
				</el-tab-pane>
			</el-tabs>

		</div>
	</div>
</template>

<script>
	import axios from 'axios'
	import Swiper from "swiper";
	export default {
		//数据集合
		data() {
			return {
				tablename: 'kaifangrimenpiao',
				baseUrl: '',
				breadcrumbItem: [
					{
						name: '开放日门票'
					}
				],
				title: '',
				detailBanner: [],
				userid: Number(localStorage.getItem('frontUserid')),
				id: 0,
				detail: {},
				tabsNum: 2,
				activeName: '1',
				buynumber: 1,
				numberList: [],
				centerType: false,
				storeupType: false,
			}
		},
		created() {
			if(this.$route.query.centerType&&this.$route.query.centerType!=0) {
				this.centerType = true
			}
			if(this.$route.query.storeupType&&this.$route.query.storeupType!=0) {
				this.storeupType = true
			}
			
			this.init();
		},
		mounted() {
			setTimeout(()=>{
				let mySwiper22 = new Swiper(".mySwiper22", {"navigation":{"nextEl":".swiper-button-next","prevEl":".swiper-button-prev"},"freeMode":true,"watchSlidesVisibility":true,"watchSlidesProgress":true,"loopedSlides":6,"slidesPerView":3,"spaceBetween":10})
				let option21 = {...{"navigation":{"nextEl":".swiper-button-next","prevEl":".swiper-button-prev"},"loopedSlides":5,"spaceBetween":10}}
				option21.thumbs = {
					swiper: mySwiper22
				}
				new Swiper(".mySwiper21", option21)
			},100)
		},
		computed: {
			username() {
				return localStorage.getItem('username')
			}
		},
		//方法集合
		methods: {
			init() {
				this.id = this.$route.query.id
				this.baseUrl = this.$config.baseUrl;
				this.$http.get(this.tablename + '/detail/'  + this.id, {}).then(async res => {
					if (res.data.code == 0) {
						this.detail = res.data.data;
						this.title = this.detail.saishimingcheng;
						if(this.detail.saishihaibao) {
							this.detailBanner = this.detail.saishihaibao.split(",w").length>1?[this.detail.saishihaibao]:this.detail.saishihaibao.split(',');
						}
						this.$forceUpdate();
						if(localStorage.getItem('frontToken')){
						}

						let selectArray = this.detail.selected?this.detail.selected.split(','):[];
						for (let i = 1; i <= this.detail.number; i++) {
							this.numberList.push({
								name: `${i}号`,
								select: false,
								active: false
							});
						}
						if(selectArray.length){
							for (let i = 0; i < selectArray.length; i++) {
								this.numberList[selectArray[i]-1].select = true;
							}
						}
			
					}
				});
			},
			createOrder() {
				let order = '';
				let now = new Date();
				order += now.getFullYear();
				order += now.getMonth() + 1;
				order += now.getDate();
				order += now.getHours();
				order += now.getMinutes();
				order += now.getSeconds();
				order += now.getMilliseconds();
				return order;
			},
			bookClick() {
				let activeSeat = [];
				for(let i=0;i<this.numberList.length;i++){
					if(this.numberList[i].active){
						activeSeat.push(this.numberList[i].name.replace('号',''));
					}
				}
				if (activeSeat.length==0) {
					this.$message({
					  type: 'error',
					  message: '请选择要预定的位置!',
					  duration: 1500
					});
					return
				}
				let data = {
					orderid: this.createOrder(),
					tablename: this.tablename,
					userid: Number(localStorage.getItem('frontUserid')),
					goodid: this.detail.id,
					goodname: this.title,
					picture:this.detailBanner[0],
					buynumber: activeSeat.length,
					total: 0,
					discounttotal: 0,
					address: activeSeat.join(','),
					activeSeat: activeSeat.join(','),
					status: '已支付',
					discountprice: this.detail.vipprice?this.detail.vipprice :this.detail.price 
				}
				if (this.detail.price) {
					data['status'] = '未支付'
					data['price'] = this.detail.price
					data['total'] = parseFloat(data['price'] * activeSeat.length).toFixed(2)
					localStorage.setItem('orderGoods', JSON.stringify([data]));
					// 跳转到确认下单页面
					let query = {
						type: 1,
						seat: 1
					}
					this.$confirm('是否确认预定？').then(_ => {
						this.$router.push({path: '/index/shop-order/orderConfirm', query: query});
					}).catch(_ => {});
				} else {
					data['status'] = '已支付'
					data['price'] = 0
					data['total'] = parseFloat(data['price'] * activeSeat.length).toFixed(2)
					localStorage.setItem('orderGoods', JSON.stringify([data]));
					// 跳转到确认下单页面
					let query = {
						type: 1,
						seat: 1
					}
					this.$confirm('是否确认预定？').then(_ => {
						this.$router.push({path: '/index/shop-order/orderConfirm', query: query});
					}).catch(_ => {});
				}
			},
			selectTip() {
				this.$message({
					type: 'error',
					message: '该座位已被预定!',
					duration: 1500
				});
			},
			selectSeat(item) {
				item.active = true;
			},
			unselectSeat(item) {
				item.active = false;
			},
			curChange(page) {
				this.getDiscussList(page);
			},
			prevClick(page) {
				this.getDiscussList(page);
			},
			nextClick(page) {
				this.getDiscussList(page);
			},
			sizeChange(size){
				this.pageSize = size
				this.getDiscussList(1);
			},
			// 返回按钮
			backClick(){
				if(this.storeupType){
					history.back()
				}else{
					let params = {}
					if(this.centerType){
						params.centerType = 1
					}
					this.$router.push({path: '/index/kaifangrimenpiao', query: params});
				}
			},
			// 下载
			download(file ){
				if(!file) {
					this.$message({
						type: 'error',
						message: '文件不存在',
						duration: 1500,
					});
					return;
				}
				let arr = file.replace(new RegExp('upload/', "g"), "")
				axios.get(this.baseUrl + 'file/download?fileName=' + arr, {
					headers: {
						token: localStorage.getItem("frontToken")
					},
					responseType: "blob"
				}).then(({
					data
				}) => {
					const binaryData = [];
					binaryData.push(data);
					const objectUrl = window.URL.createObjectURL(new Blob(binaryData, {
						type: 'application/pdf;chartset=UTF-8'
					}))
					const a = document.createElement('a')
					a.href = objectUrl
					a.download = arr
					// a.click()
					// 下面这个写法兼容火狐
					a.dispatchEvent(new MouseEvent('click', {
						bubbles: true,
						cancelable: true,
						view: window
					}))
					window.URL.revokeObjectURL(data)
				},err=>{
					axios.get((location.href.split(this.$config.name).length>1 ? location.href.split(this.$config.name)[0] :'') + this.$config.name + 'file/download?fileName=' + arr, {
						headers: {
							token: localStorage.getItem("frontToken")
						},
						responseType: "blob"
					}).then(({
						data
					}) => {
						const binaryData = [];
						binaryData.push(data);
						const objectUrl = window.URL.createObjectURL(new Blob(binaryData, {
							type: 'application/pdf;chartset=UTF-8'
						}))
						const a = document.createElement('a')
						a.href = objectUrl
						a.download = arr
						// a.click()
						// 下面这个写法兼容火狐
						a.dispatchEvent(new MouseEvent('click', {
							bubbles: true,
							cancelable: true,
							view: window
						}))
						window.URL.revokeObjectURL(data)
					})
				})
			},
			//立即购买
			buyNow() {
				// 保存到storage中，在确认下单页面中获取要购买的商品
				localStorage.setItem('orderGoods', JSON.stringify([{
					tablename: this.tablename,
					goodid: this.detail.id,
					goodname: this.title,

					picture:this.detailBanner[0],
					buynumber: this.buynumber,
					userid: Number(localStorage.getItem('frontUserid')),
					price: this.detail.price,
					discountprice: this.detail.vipprice ? this.detail.vipprice : this.detail.price
				}]));
				// 跳转到确认下单页面
				let query = {
					type: 1,
				}
				this.$router.push({path: '/index/shop-order/orderConfirm', query: query});
			},


			// 权限判断
			btnAuth(tableName,key){
				if(this.centerType){
					return this.isBackAuth(tableName,key)
				}else{
					return this.isAuth(tableName,key)
				}
			},
			// 修改
			editClick(){
				this.$router.push(`/index/kaifangrimenpiaoAdd?type=edit&&id=${this.detail.id}`);
			},
			// 删除
			async delClick(){
				await this.$confirm('是否删除此开放日门票？') .then(_ => {
					this.$http.post('kaifangrimenpiao/delete', [this.detail.id]).then(async res => {
						if (res.data.code == 0) {
							this.$message({
								type: 'success',
								message: '删除成功!',
								duration: 1500,
								onClose: () => {
									history.back()
								}
							});
						}
					});
				}).catch(_ => {});
			},
			allchapterClick (){
				let params = {
					refid: this.detail.id
				}
				if(this.centerType){
					params.centerType = 1
				}
				this.$router.push({path: '/index/chapterkaifangrimenpiao', query: params});
			},
			// 获取uuid
			getUUID() {
				return new Date().getTime();
			},
		},
		components: {
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.detail-preview {
		padding: 0 7%;
		margin: 10px auto;
		display: flex;
		width: 100%;
		position: relative;
		flex-wrap: wrap;
		.attr {
			padding: 0px;
			margin: 0 0 20px;
			background: none;
			flex: 1;
			display: flex;
			position: relative;
			order: 2;
			.info {
				border-radius: 8px;
				padding: 10px;
				margin: 0;
				background: #fff;
				flex: 1;
				.title-item {
					padding: 10px;
					margin: 0 0 0px 0;
					background: none;
					display: flex;
					border-color: #ddd;
					border-width: 0 0 1px;
					justify-content: space-between;
					align-items: center;
					border-style: solid;
					.detail-title {
						padding: 0;
						color: #333;
						font-weight: 600;
						font-size: 18px;
						border-color: #009899;
						border-width: 0 0 0 0px;
						line-height: 1;
						border-style: solid;
					}
				}
				.item {
					padding: 0 10px;
					margin: 0 0 0px 0;
					background: none;
					display: flex;
					justify-content: spaceBetween;
					.lable {
						padding: 0 10px 0 0;
						color: #333;
						white-space: nowrap;
						font-weight: 500;
						width: auto;
						font-size: 16px;
						line-height: 24px;
						text-align: right;
						height: auto;
					}
					.count-down {
						padding: 0 10px;
						color: #666;
						word-break: break-all;
						flex: 1;
						font-size: 14px;
						line-height: 24px;
						height: auto;
					}
					.text {
						padding: 0 10px;
						color: #666;
						word-break: break-all;
						flex: 1;
						font-size: 14px;
						line-height: 24px;
						height: auto;
					}
					.bold {
						font-weight: bold;
					}
					.link {
						cursor: pointer;
						text-decoration: underline;
					}
				}
				.item-price {
					.lable {
					}
					.text {
					}
				}
				.btn_box {
					padding: 10px 0;
					display: flex;
					flex-wrap: wrap;
				}
				.reserveBtn {
					border: 0;
					cursor: pointer;
					border-radius: 4px;
					padding: 0 10px;
					margin: 0 5px 0 0;
					outline: none;
					color: #fff;
					background: #46c594;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
				}
				.reserveBtn:hover {
					opacity: 0.7;
				}
				.editBtn {
					border: 0;
					cursor: pointer;
					border-radius: 4px;
					padding: 0 10px;
					margin: 0 5px 0 0;
					outline: none;
					color: #fff;
					background: rgba(64, 158, 255, 1);
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
				}
				.editBtn:hover {
					opacity: 0.7;
				}
				.delBtn {
					border: 0;
					cursor: pointer;
					border-radius: 4px;
					padding: 0 10px;
					margin: 0 5px 0 0;
					outline: none;
					color: #fff;
					background: rgba(255, 0, 0, 1.0);
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
				}
				.delBtn:hover {
					opacity: 0.7;
				}
			}
		}
		.detail-swpier2 {
			margin: 0 20px 20px 0;
			width: 480px;
			height: 480px;
			order: 1;
			.swiper21 {
				width: 100%;
				height: auto;
				.swiper-button-prev:after {
					display:none;
				}
				.swiper-button-next:after {
					display:none;
				}
				.swiper-item {
					width: 100%;
					height: auto;
					img {
						border: 1px solid #eee;
						background: #fff;
						object-fit: contain;
						width: calc(100% - 2px);
						height: 400px;
					}
				}
				.swiper-button-prev {
					margin: -12px 0 0;
					top: 50%;
					width: 24px;
					height: 24px;
					.icon {
						color: #fff;
						width: 24px;
						font-size: 24px;
						height: 24px;
					}
				}
				.swiper-button-next {
					margin: -12px 0 0;
					top: 50%;
					width: 24px;
					height: 24px;
					.icon {
						color: #fff;
						width: 24px;
						font-size: 24px;
						height: 24px;
					}
				}
			}
			.swiper22 {
				display: none;
				width: 100%;
				height: auto;
				
				.swiper-button-prev:after {
					display:none;
				}
				.swiper-button-next:after {
					display:none;
				}
				
				.swiper-item {
					width: 100%;
					opacity: 0.4;
					height: auto;
					img {
						object-fit: cover;
						width: 100%;
						height: 100px;
					}
				}
				.swiper-slide.swiper-slide-thumb-active div {
					opacity: 1;
				}
				.swiper-button-prev {
					margin: -7px 0 0;
					top: 50%;
					width: 14px;
					height: 14px;
					.icon {
						color: #fff;
						width: 14px;
						font-size: 14px;
						height: 14px;
					}
				}
				.swiper-button-next {
					margin: -7px 0 0;
					top: 50%;
					width: 14px;
					height: 14px;
					.icon {
						color: #fff;
						width: 14px;
						font-size: 14px;
						height: 14px;
					}
				}
			}
		}
		.detail-tabs {
			border: 0px solid #DCDFE6;
			box-shadow: none;
			padding: 0;
			margin: 20px auto;
			background: none;
			width: 100%;
			order: 5;
			& /deep/ .el-tabs__header .el-tabs__nav-wrap {
				margin-bottom: 0;
			}
			/deep/ .el-tabs__header {
				padding: 8px 0;
				background: #fff;
				display: block;
				width: 100%;
				border-color: #ddd;
				border-width: 0 0 1px;
				line-height: 1.5;
				border-style: solid;
				text-align: center;
			}
			
			/deep/ .el-tabs__header .el-tabs__item {
				border: 0;
				padding: 0 20px;
				margin: 0 10px 0 0;
				color: #333;
				background: none;
				font-weight: 500;
				display: inline-block;
				font-size: 18px;
				line-height: 40px;
				position: relative;
				list-style: none;
				height: 40px;
			}
			
			/deep/ .el-tabs__header .el-tabs__item:hover {
				color: #fff;
				background: #6aac5a;
				border-color: #6aac5a;
			}
			
			/deep/ .el-tabs__header .el-tabs__item.is-active {
				margin: 0 10px 0 0;
				color: #fff;
				background: #6aac5a;
				font-size: 18px;
				border-color: #6aac5a;
			}
			
			/deep/ .el-tabs__content {
				padding: 15px 0;
				background: #fff;
				width: 100%;
				font-size: 16px;
			}
		}
	}
	.seat-list{
		margin: 0 0 0 -10px;
		display: flex;
		width: calc(100% + 20px);
		align-items: center;
		flex-wrap: wrap;
		.seat-item{
			border: 1px dashed #ddd;
			margin: 0 10px 20px;
			flex-direction: column;
			display: flex;
			width: calc(20% - 20px);
			align-items: center;
			img {
				margin: 10px 0 0;
				width: 60px;
			}
			span{
				line-height: 30px;
			}
		}
	}
</style>
