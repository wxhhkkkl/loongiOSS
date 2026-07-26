<template>
  <a-drawer
      :title="title"
      :width="800"
      placement="right"
      :closable="false"
      @close="close"
      :visible="visible"
  >

    <a-spin :spinning="confirmLoading">
      <a-form :form="form">
      
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="companyId">
          <a-input-number v-decorator="[ 'companyId', validatorRules.companyId ]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="companyName">
          <a-input placeholder="请输入companyName" v-decorator="['companyName', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="companyCode">
          <a-input placeholder="请输入companyCode" v-decorator="['companyCode', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="保险公司编码">
          <a-input placeholder="请输入保险公司编码" v-decorator="['insuranceCompanyNo', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="机构类型：0：缺省  1：保险">
          <a-input placeholder="请输入机构类型：0：缺省  1：保险" v-decorator="['companyType', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="企业用户查找">
          <a-input placeholder="请输入企业用户查找" v-decorator="['companySeachcode', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="pCompanyId">
          <a-input-number v-decorator="[ 'pCompanyId', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="用户体系分组ID 1：权品">
          <a-input-number v-decorator="[ 'userplatId', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="companyAddress">
          <a-input placeholder="请输入companyAddress" v-decorator="['companyAddress', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="companyLogo">
          <a-input placeholder="请输入companyLogo" v-decorator="['companyLogo', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="connectUser">
          <a-input placeholder="请输入connectUser" v-decorator="['connectUser', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="hierarchy">
          <a-input placeholder="请输入hierarchy" v-decorator="['hierarchy', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="domainName">
          <a-input placeholder="请输入domainName" v-decorator="['domainName', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="selfmanageId">
          <a-input-number v-decorator="[ 'selfmanageId', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="是否区域代理商 0：否 1：是">
          <a-input placeholder="请输入是否区域代理商 0：否 1：是" v-decorator="['isManageArea', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="缺省套餐">
          <a-input-number v-decorator="[ 'defaultTariffPackageId', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="缺省报告版本">
          <a-input-number v-decorator="[ 'defaultDeviceReport', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="是否开启用户统计 1：开启 ;0：关闭">
          <a-input placeholder="请输入是否开启用户统计 1：开启 ;0：关闭" v-decorator="['isCustomerStatis', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="是否自动创建企业客户关联关系 1：是；0：否">
          <a-input placeholder="请输入是否自动创建企业客户关联关系 1：是；0：否" v-decorator="['isAutoCreateCc', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="报告推送地址">
          <a-input placeholder="请输入报告推送地址" v-decorator="['reportPushUrl', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="报告接口回调方式 1:普通  2:需要秘钥 3:报告数据推送 4：权品两接口推送 5：权品一接口推送">
          <a-input placeholder="请输入报告接口回调方式 1:普通  2:需要秘钥 3:报告数据推送 4：权品两接口推送 5：权品一接口推送" v-decorator="['ifReportType', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="报告接口推送地址">
          <a-input placeholder="请输入报告接口推送地址" v-decorator="['ifReportSendUrl', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="健康建议跳转地址">
          <a-input placeholder="请输入健康建议跳转地址" v-decorator="['ifHealthSuggestUrl', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="remark">
          <a-input placeholder="请输入remark" v-decorator="['remark', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="设备总数">
          <a-input-number v-decorator="[ 'neCount', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="在线设备数量">
          <a-input-number v-decorator="[ 'neOnlineCount', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="离线设备数量">
          <a-input-number v-decorator="[ 'neRemoveCount', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="设备总数,含子企业">
          <a-input-number v-decorator="[ 'totalNeCount', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="在线设备数量,含子企业">
          <a-input-number v-decorator="[ 'totalNeOnlineCount', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="离线设备数量,含子企业">
          <a-input-number v-decorator="[ 'totalNeRemoveCount', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="当天检测数">
          <a-input-number v-decorator="[ 'todayInspectCount', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="当天支付数">
          <a-input-number v-decorator="[ 'todayPayCount', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="当天支付金额">
          <a-input-number v-decorator="[ 'todayPaySum', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="总报告数">
          <a-input-number v-decorator="[ 'totalInspectCount', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="总支付数">
          <a-input-number v-decorator="[ 'totalPayCount', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="总支付金额">
          <a-input-number v-decorator="[ 'totalPaySum', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="createUser">
          <a-input placeholder="请输入createUser" v-decorator="['createUser', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="createTime">
          <a-input placeholder="请输入createTime" v-decorator="['createTime', {}]" />
        </a-form-item>
        <a-form-item
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          label="删除标识：1：删除，0：正常使用">
          <a-input-number v-decorator="[ 'delStatus', {}]" />
        </a-form-item>
		
      </a-form>
    </a-spin>
    <a-button type="primary" @click="handleOk">确定</a-button>
    <a-button type="primary" @click="handleCancel">取消</a-button>
  </a-drawer>
</template>

<script>
  import { httpAction } from '@/api/manage'
  import pick from 'lodash.pick'
  import moment from "moment"

  export default {
    name: "CompanyModal",
    data () {
      return {
        title:"操作",
        visible: false,
        model: {},
        labelCol: {
          xs: { span: 24 },
          sm: { span: 5 },
        },
        wrapperCol: {
          xs: { span: 24 },
          sm: { span: 16 },
        },

        confirmLoading: false,
        form: this.$form.createForm(this),
        validatorRules:{
        companyId:{rules: [{ required: true, message: '请输入companyId!' }]},
        },
        url: {
          add: "/company/company/add",
          edit: "/company/company/edit",
        },
      }
    },
    created () {
    },
    methods: {
      add () {
        this.edit({});
      },
      edit (record) {
        this.form.resetFields();
        this.model = Object.assign({}, record);
        this.visible = true;
        this.$nextTick(() => {
          this.form.setFieldsValue(pick(this.model,'companyId','companyName','companyCode','insuranceCompanyNo','companyType','companySeachcode','pCompanyId','userplatId','companyAddress','companyLogo','connectUser','hierarchy','domainName','selfmanageId','isManageArea','defaultTariffPackageId','defaultDeviceReport','isCustomerStatis','isAutoCreateCc','reportPushUrl','ifReportType','ifReportSendUrl','ifHealthSuggestUrl','remark','neCount','neOnlineCount','neRemoveCount','totalNeCount','totalNeOnlineCount','totalNeRemoveCount','todayInspectCount','todayPayCount','todayPaySum','totalInspectCount','totalPayCount','totalPaySum','createUser','createTime','delStatus'))
		  //时间格式化
        });

      },
      close () {
        this.$emit('close');
        this.visible = false;
      },
      handleOk () {
        const that = this;
        // 触发表单验证
        this.form.validateFields((err, values) => {
          if (!err) {
            that.confirmLoading = true;
            let httpurl = '';
            let method = '';
            if(!this.model.id){
              httpurl+=this.url.add;
              method = 'post';
            }else{
              httpurl+=this.url.edit;
               method = 'put';
            }
            let formData = Object.assign(this.model, values);
            //时间格式化
            
            console.log(formData)
            httpAction(httpurl,formData,method).then((res)=>{
              if(res.success){
                that.$message.success(res.message);
                that.$emit('ok');
              }else{
                that.$message.warning(res.message);
              }
            }).finally(() => {
              that.confirmLoading = false;
              that.close();
            })



          }
        })
      },
      handleCancel () {
        this.close()
      },


    }
  }
</script>

<style lang="less" scoped>
/** Button按钮间距 */
  .ant-btn {
    margin-left: 30px;
    margin-bottom: 30px;
    float: right;
  }
</style>