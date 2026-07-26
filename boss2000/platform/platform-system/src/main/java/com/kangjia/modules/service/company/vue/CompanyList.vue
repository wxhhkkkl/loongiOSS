<template>
  <a-card :bordered="false">

    <!-- 查询区域 -->
    <div class="table-page-search-wrapper">
      <a-form layout="inline">
        <a-row :gutter="24">

          <a-col :md="6" :sm="8">
            <a-form-item label="companyId">
              <a-input placeholder="请输入companyId" v-model="queryParam.companyId"></a-input>
            </a-form-item>
          </a-col>
          <a-col :md="6" :sm="8">
            <a-form-item label="companyName">
              <a-input placeholder="请输入companyName" v-model="queryParam.companyName"></a-input>
            </a-form-item>
          </a-col>
        <template v-if="toggleSearchStatus">
        <a-col :md="6" :sm="8">
            <a-form-item label="companyCode">
              <a-input placeholder="请输入companyCode" v-model="queryParam.companyCode"></a-input>
            </a-form-item>
          </a-col>
          <a-col :md="6" :sm="8">
            <a-form-item label="保险公司编码">
              <a-input placeholder="请输入保险公司编码" v-model="queryParam.insuranceCompanyNo"></a-input>
            </a-form-item>
          </a-col>
          <a-col :md="6" :sm="8">
            <a-form-item label="机构类型：0：缺省  1：保险">
              <a-input placeholder="请输入机构类型：0：缺省  1：保险" v-model="queryParam.companyType"></a-input>
            </a-form-item>
          </a-col>
          </template>
          <a-col :md="6" :sm="8" >
            <span style="float: left;overflow: hidden;" class="table-page-search-submitButtons">
              <a-button type="primary" @click="searchQuery" icon="search">查询</a-button>
              <a-button type="primary" @click="searchReset" icon="reload" style="margin-left: 8px">重置</a-button>
              <a @click="handleToggleSearch" style="margin-left: 8px">
                {{ toggleSearchStatus ? '收起' : '展开' }}
                <a-icon :type="toggleSearchStatus ? 'up' : 'down'"/>
              </a>
            </span>
          </a-col>

        </a-row>
      </a-form>
    </div>

    <!-- 操作按钮区域 -->
    <div class="table-operator">
      <a-button @click="handleAdd" type="primary" icon="plus">新增</a-button>
      <a-button type="primary" icon="download" @click="handleExportXls('机构')">导出</a-button>
      <a-upload name="file" :showUploadList="false" :multiple="false" :headers="tokenHeader" :action="importExcelUrl" @change="handleImportExcel">
        <a-button type="primary" icon="import">导入</a-button>
      </a-upload>
      <a-dropdown v-if="selectedRowKeys.length > 0">
        <a-menu slot="overlay">
          <a-menu-item key="1" @click="batchDel"><a-icon type="delete"/>删除</a-menu-item>
        </a-menu>
        <a-button style="margin-left: 8px"> 批量操作 <a-icon type="down" /></a-button>
      </a-dropdown>
    </div>

    <!-- table区域-begin -->
    <div>
      <div class="ant-alert ant-alert-info" style="margin-bottom: 16px;">
        <i class="anticon anticon-info-circle ant-alert-icon"></i> 已选择 <a style="font-weight: 600">{{ selectedRowKeys.length }}</a>项
        <a style="margin-left: 24px" @click="onClearSelected">清空</a>
      </div>

      <a-table
        ref="table"
        size="middle"
        bordered
        rowKey="id"
        :columns="columns"
        :dataSource="dataSource"
        :pagination="ipagination"
        :loading="loading"
        :rowSelection="{selectedRowKeys: selectedRowKeys, onChange: onSelectChange}"
        @change="handleTableChange">

        <span slot="action" slot-scope="text, record">
          <a @click="handleEdit(record)">编辑</a>

          <a-divider type="vertical" />
          <a-dropdown>
            <a class="ant-dropdown-link">更多 <a-icon type="down" /></a>
            <a-menu slot="overlay">
              <a-menu-item>
                <a-popconfirm title="确定删除吗?" @confirm="() => handleDelete(record.id)">
                  <a>删除</a>
                </a-popconfirm>
              </a-menu-item>
            </a-menu>
          </a-dropdown>
        </span>

      </a-table>
    </div>
    <!-- table区域-end -->

    <!-- 表单区域 -->
    <company-modal ref="modalForm" @ok="modalFormOk"></company-modal>
  </a-card>
</template>

<script>
  import CompanyModal from './modules/CompanyModal'
  import { JeecgListMixin } from '@/mixins/JeecgListMixin'

  export default {
    name: "CompanyList",
    mixins:[JeecgListMixin],
    components: {
      CompanyModal
    },
    data () {
      return {
        description: '机构管理页面',
        // 表头
        columns: [
          {
            title: '#',
            dataIndex: '',
            key:'rowIndex',
            width:60,
            align:"center",
            customRender:function (t,r,index) {
              return parseInt(index)+1;
            }
           },
		   {
            title: 'companyId',
            align:"center",
            dataIndex: 'companyId'
           },
		   {
            title: 'companyName',
            align:"center",
            dataIndex: 'companyName'
           },
		   {
            title: 'companyCode',
            align:"center",
            dataIndex: 'companyCode'
           },
		   {
            title: '保险公司编码',
            align:"center",
            dataIndex: 'insuranceCompanyNo'
           },
		   {
            title: '机构类型：0：缺省  1：保险',
            align:"center",
            dataIndex: 'companyType'
           },
		   {
            title: '企业用户查找',
            align:"center",
            dataIndex: 'companySeachcode'
           },
		   {
            title: 'pCompanyId',
            align:"center",
            dataIndex: 'pCompanyId'
           },
		   {
            title: '用户体系分组ID 1：权品',
            align:"center",
            dataIndex: 'userplatId'
           },
		   {
            title: 'companyAddress',
            align:"center",
            dataIndex: 'companyAddress'
           },
		   {
            title: 'companyLogo',
            align:"center",
            dataIndex: 'companyLogo'
           },
		   {
            title: 'connectUser',
            align:"center",
            dataIndex: 'connectUser'
           },
		   {
            title: 'hierarchy',
            align:"center",
            dataIndex: 'hierarchy'
           },
		   {
            title: 'domainName',
            align:"center",
            dataIndex: 'domainName'
           },
		   {
            title: 'selfmanageId',
            align:"center",
            dataIndex: 'selfmanageId'
           },
		   {
            title: '是否区域代理商 0：否 1：是',
            align:"center",
            dataIndex: 'isManageArea'
           },
		   {
            title: '缺省套餐',
            align:"center",
            dataIndex: 'defaultTariffPackageId'
           },
		   {
            title: '缺省报告版本',
            align:"center",
            dataIndex: 'defaultDeviceReport'
           },
		   {
            title: '是否开启用户统计 1：开启 ;0：关闭',
            align:"center",
            dataIndex: 'isCustomerStatis'
           },
		   {
            title: '是否自动创建企业客户关联关系 1：是；0：否',
            align:"center",
            dataIndex: 'isAutoCreateCc'
           },
		   {
            title: '报告推送地址',
            align:"center",
            dataIndex: 'reportPushUrl'
           },
		   {
            title: '报告接口回调方式 1:普通  2:需要秘钥 3:报告数据推送 4：权品两接口推送 5：权品一接口推送',
            align:"center",
            dataIndex: 'ifReportType'
           },
		   {
            title: '报告接口推送地址',
            align:"center",
            dataIndex: 'ifReportSendUrl'
           },
		   {
            title: '健康建议跳转地址',
            align:"center",
            dataIndex: 'ifHealthSuggestUrl'
           },
		   {
            title: 'remark',
            align:"center",
            dataIndex: 'remark'
           },
		   {
            title: '设备总数',
            align:"center",
            dataIndex: 'neCount'
           },
		   {
            title: '在线设备数量',
            align:"center",
            dataIndex: 'neOnlineCount'
           },
		   {
            title: '离线设备数量',
            align:"center",
            dataIndex: 'neRemoveCount'
           },
		   {
            title: '设备总数,含子企业',
            align:"center",
            dataIndex: 'totalNeCount'
           },
		   {
            title: '在线设备数量,含子企业',
            align:"center",
            dataIndex: 'totalNeOnlineCount'
           },
		   {
            title: '离线设备数量,含子企业',
            align:"center",
            dataIndex: 'totalNeRemoveCount'
           },
		   {
            title: '当天检测数',
            align:"center",
            dataIndex: 'todayInspectCount'
           },
		   {
            title: '当天支付数',
            align:"center",
            dataIndex: 'todayPayCount'
           },
		   {
            title: '当天支付金额',
            align:"center",
            dataIndex: 'todayPaySum'
           },
		   {
            title: '总报告数',
            align:"center",
            dataIndex: 'totalInspectCount'
           },
		   {
            title: '总支付数',
            align:"center",
            dataIndex: 'totalPayCount'
           },
		   {
            title: '总支付金额',
            align:"center",
            dataIndex: 'totalPaySum'
           },
		   {
            title: 'createUser',
            align:"center",
            dataIndex: 'createUser'
           },
		   {
            title: 'createTime',
            align:"center",
            dataIndex: 'createTime'
           },
		   {
            title: '删除标识：1：删除，0：正常使用',
            align:"center",
            dataIndex: 'delStatus'
           },
          {
            title: '操作',
            dataIndex: 'action',
            align:"center",
            scopedSlots: { customRender: 'action' },
          }
        ],
		url: {
          list: "/company/company/list",
          delete: "/company/company/delete",
          deleteBatch: "/company/company/deleteBatch",
          exportXlsUrl: "company/company/exportXls",
          importExcelUrl: "company/company/importExcel",
       },
    }
  },
  computed: {
    importExcelUrl: function(){
      return `${window._CONFIG['domianURL']}/${this.url.importExcelUrl}`;
    }
  },
    methods: {
     
    }
  }
</script>
<style scoped>
  @import '~@assets/less/common.less'
</style>