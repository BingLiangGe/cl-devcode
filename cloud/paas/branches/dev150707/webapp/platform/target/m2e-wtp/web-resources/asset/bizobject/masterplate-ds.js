define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	
	// 定义数据集对象
	var DataSet = {};
	
	// pub_ordertype - 订单类型 - 是与否下拉框数据集
	DataSet.dsYesOrNo = jslet.data.createEnumDataset('dsYesOrNo', {'1':'是','0':'否'});
	
	// pub_position - 职位 - 职位等级下拉框数据集
	DataSet.dsPositionLevel = jslet.data.createEnumDataset('dsPositionLevel', {'0':'一级','1':'二级','2':'三级','3':'四级','4':'五级','5':'六级','6':'七级','7':'八级','8':'九级','9':'十级'});
	
	// pub_position - 职位 - 是否有效下拉框数据集
	DataSet.dsIsValid = jslet.data.createEnumDataset('dsIsValid', {'1':'有效','0':'无效'});
	
	// pub_fee - 费用定义 - 费用类型下拉框数据集
	DataSet.dsFeeType = jslet.data.createEnumDataset('dsFeeType', {'1':'应收','2':'应付'});
	
	// pub_fee - 费用定义 - 业务环节下拉框数据集,'1':'订单', '2':'接货','3':'运单','4':'短驳','5':'干线','6':'中转','7':'送货','8':'自提'
	DataSet.dsStage = jslet.data.createEnumDataset('dsStage', {'1':'订单', '2':'接货','3':'运单','4':'短驳','5':'干线','6':'中转','7':'送货','8':'自提'});
	
	// d_pub_fee - 费用定义 - 业务环节下拉框数据集,'1':'订单'
	DataSet.dsDbmsStage = jslet.data.createEnumDataset('dsDbmsStage', {'1':'订单'});
	
	// pub_fee - 费用定义 - 是否默认值下拉框数据集
	DataSet.dsIsDefault = jslet.data.createEnumDataset('dsIsDefault', {'1':'是','0':'否'});
	
	// pub_fee - 费用定义 - 是否系统自定义下拉框数据集
	DataSet.dsSysDefined = jslet.data.createEnumDataset('dsSysDefined', {'1':'系统数据','0':'用户数据'});
	
	// pub_fee - 费用定义 - 是否启用下拉框数据集
	DataSet.dsIsEnabled = jslet.data.createEnumDataset('dsIsEnabled', {'1':'启用','0':'未启用'});
	
	// pub_pickupmethod - 收货方式 - 是否需要接货下拉框数据集
	DataSet.dsNeedPickup = jslet.data.createEnumDataset('dsNeedPickup', {'1':'需要接货','0':'无需接货'});
	
	// pub_shippingmethod - 送货方式 - 送货方式下拉框数据集
	DataSet.dsShippingType = jslet.data.createEnumDataset('dsShippingType', {'1':'自提','2':'送货'});
	
	// pub_user - 用户 - 是否管理员下拉框数据集
	DataSet.dsIsAdmin = jslet.data.createEnumDataset('dsIsAdmin', {'0':'普通用户','1':'管理员'});
	
	// pub_user - 用户类别
	DataSet.dsUserType = jslet.data.createEnumDataset('dsUserType', {'0':'租户内部用户','1':'租户客户用户'});
	
	// pub_tenantsetting - 业务字段配置表 - 设备下拉框数据集
	DataSet.dsManageDevice = jslet.data.createEnumDataset('dsManageDevice','1:启用,0:禁用');
	
	// pub_tenantsetting - 业务字段配置表 - 子单扫描设置
	DataSet.dsScanChildBillType = jslet.data.createEnumDataset('dsScanChildBillType','0:无需扫描子单,1:需扫描子单');
	
	// pub_tenantsetting - 业务字段配置表 - 先到货确认
	DataSet.dsGoodsArrivalType = jslet.data.createEnumDataset('dsGoodsArrivalType','0:不需要,1:需要');
	
	// pub_tenantsetting - 业务字段配置表 - 主单作为子单
	DataSet.dsAsChildBill = jslet.data.createEnumDataset('dsAsChildBill','1:是,0:否');
	
	// pub_staff - 员工 - 性别下拉框数据集
	DataSet.dsSex = jslet.data.createEnumDataset('dsSex', {'1':'男','2':'女','0':'未知'});
	
	// pub_staff - 员工 - 状态下拉框数据集
	DataSet.dsState = jslet.data.createEnumDataset('dsState', {'1':'在职','0':'离职','2':'休假'});
	
	// pub_branch - 网点 - 网点类型下拉框数据集 - 查询部
	DataSet.dsQueryBranchType = jslet.data.createEnumDataset('dsQueryBranchType', {'1':'总部','2':'中心','3':'一级网点','4':'二级网点','9':'同行'});
	
	// pub_branch - 网点 - 网点类型下拉框数据集
	DataSet.dsBranchType = jslet.data.createEnumDataset('dsBranchType', {'1':'总部','2':'中心','3':'一级网点','4':'二级网点','9':'同行'});
	
	// pub_branch - 网点 - 管理方式下拉框数据集
	DataSet.dsManageMode = jslet.data.createEnumDataset('dsManageMode', {'1':'直营','2':'加盟'});
	
	// pub_branchsetting - 网点业务字段配置 - 配载权限下拉框数据集
	DataSet.dsStowageRights = jslet.data.createEnumDataset('dsStowageRights', {'1':'短驳','2':'干线'});
	
	// pub_branchsetting - 网点业务字段配置 - 是否到付下拉框数据集
	DataSet.dsIsFreightCollect = jslet.data.createEnumDataset('dsIsFreightCollect', {'1':'支持到付','0':'不支持'});
	
	// pub_branchsetting - 网点业务字段配置 - 是否代收货款下拉框数据集
	DataSet.dsIsPaymentCollect = jslet.data.createEnumDataset('dsIsPaymentCollect', {'1':'是','0':'否'});
	
	// pub_branch - 网点 - 是否财务中心下拉框数据集
	DataSet.dsIsSettlementCenter = jslet.data.createEnumDataset('dsIsSettlementCenter', {'1':'是','0':'否'});
	
	// pub_branch - 网点 - 上级网点下拉框数据集
	var branchFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
                      { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
                      { name: 'branchType', type: 'N', length: 10, label: '网点类型',visible : false},
                      { name: 'branchName', type: 'S', length: 15, label: '网点名称'}
	];
	DataSet.dsParentBranch = jslet.data.createDataset('dsParentBranch',branchFldCfg, {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',  autoRefreshHostDataset: true});
	
	//pub_staff - 员工下拉框数据集
	var staffFldCfg =[{ name: 'staffId', type: 'N', length: 11, displayWidth:10, visible:false},
                     { name: 'staffName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff', staffFldCfg, {keyField: 'staffId', codeField: 'staffName', nameField: 'staffName', autoRefreshHostDataset:true});
		
	// pub_companyarea - 公司区域 - 区域等级下拉框数据集
	DataSet.dsAreaLevel = jslet.data.createEnumDataset('dsAreaLevel', {'10':'国家','15':'大区','20':'省/直辖市/自治区/州（国外）','25':'片区','30':'地级市/自治州','40':'区/县','50':'乡/镇/街道'});
	
	// pub_servicefee - 手续费名称
	DataSet.dsServicefee = jslet.data.createEnumDataset('dsServicefee', {'CL4':'保费','CL5':'到付手续费','CL6':'货款手续费'});  
	
	// pub_goods - 货物
	DataSet.dsType = jslet.data.createEnumDataset('dsType', {'1':'鞋子','2':'其他'}); 
	
	// pub_packagetype - 包装等级
	DataSet.dsPackageTypeLevel = jslet.data.createEnumDataset('dsPackageTypeLevel', {'1':'1','2':'2','3':'3','4':'4'}); 
	
	// pub_material - 物料维护状态 
	DataSet.dsMaterialState = jslet.data.createEnumDataset('dsMaterialState', {'1':'启用','0':'停用'});
	
	// pub_material 物料名称
	var materialFldCfg=[{ name: 'materialName', type: 'S', length: 10, label: '物料名称'}];
	DataSet.dsMaterial = jslet.data.createDataset('dsMaterial',materialFldCfg, {keyField: 'materialName',codeField: 'materialName', nameField: 'materialName',  autoRefreshHostDataset: true});
	
	// sys_vendorapp - 第三方应用配置 - 应用类型下拉框数据集
	DataSet.dsAppType = jslet.data.createEnumDataset('dsAppType', {'0':'浏览器APP','1':'手机APP','2':'平板APP'});
	
	// sys_vendorapp - 第三方应用配置- 状态下拉框数据集
	DataSet.dsStatus = jslet.data.createEnumDataset('dsStatus', {'1':'有效','0':'无效'});
	
	// 财务中心网点数据集
	var branchFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
                  { name: 'isSettlementCenter', type: 'N', length: 10, label: '是否财务中心',visible : false},
                  { name: 'branchName', type: 'S', length: 15, label: '网点名称'}
	];
	DataSet.dsCenterBranch = jslet.data.createDataset('dsCenterBranch',branchFldCfg, {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',  autoRefreshHostDataset: true});
	
	// 物料种类
	var materialTypeFldCfg=[{ name: 'materialTypeId', type: 'N', length: 11, label: '物料种类Id', visible:false},
                  { name: 'materialTypeCode', type: 'S', length: 30, label: '物料种类编码'},
                  { name: 'materialTypeName', type: 'S', length: 30, label: '物料种类名称'}
	];
	DataSet.dsMaterialType = jslet.data.createDataset('dsMaterialType',materialTypeFldCfg, {keyField: 'materialTypeId',codeField: 'materialTypeCode', nameField: 'materialTypeName',  autoRefreshHostDataset: true});
	
	// 物料包装
	var materialPackUnitFldCfg=[{ name: 'materialPackUnitId', type: 'N', length: 11, label: '物料包装单位Id', visible:false},
	              { name: 'materialPackUnitCode', type: 'S', length: 30, label: '物料包装单位编码'},
	              { name: 'materialPackUnitName', type: 'S', length: 30, label: '物料包装单位名称'}
	];
	DataSet.dsMaterialPackUnit = jslet.data.createDataset('dsMaterialPackUnit',materialPackUnitFldCfg, {keyField: 'materialPackUnitId',codeField: 'materialPackUnitCode', nameField: 'materialPackUnitName',  autoRefreshHostDataset: true});
	
	// 物料单位
	var materialUnitFldCfg=[{ name: 'materialUnitId', type: 'N', length: 11, label: '物料单位Id', visible:false},
  	              { name: 'materialUnitCode', type: 'S', length: 30, label: '物料单位编码'},
  	              { name: 'materialUnitName', type: 'S', length: 30, label: '物料单位名称'}
  	];
  	DataSet.dsMaterialUnit = jslet.data.createDataset('dsMaterialUnit',materialUnitFldCfg, {keyField: 'materialUnitId',codeField: 'materialUnitCode', nameField: 'materialUnitName',  autoRefreshHostDataset: true});
	
	module.exports = DataSet;
});