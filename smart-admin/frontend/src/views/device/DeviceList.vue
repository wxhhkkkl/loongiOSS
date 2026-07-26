<template>
  <div class="page"><el-card><template #header><span>{{ $t('menu.deviceList') }}</span></template>
    <div class="toolbar"><el-input v-model="keyword" :placeholder="$t('common.search')" style="width:200px" @change="fetchList" /><el-select v-model="orgFilter" :placeholder="$t('device.orgName')" clearable @change="fetchList"><el-option v-for="o in orgs" :key="o.id" :label="o.org_name" :value="o.id" /></el-select></div>
    <el-table :data="list" border v-loading="loading">
      <el-table-column prop="ne_id" :label="$t('device.deviceId')" width="150" />
      <el-table-column prop="device_name" :label="$t('device.deviceName')" />
      <el-table-column prop="ne_model_id" :label="$t('device.model')" width="150" />
      <el-table-column prop="create_date" :label="$t('device.createdAt')" width="160" />
      <el-table-column :label="$t('common.operation')" width="150"><template #default="{row}"><el-button text @click="editDevice(row)">{{ $t('common.edit') }}</el-button><el-button text @click="showLogs(row)">{{ $t('device.changeLog') }}</el-button></template></el-table-column>
    </el-table>
    <el-pagination :total="total" v-model:current-page="page" :page-size="pageSize" layout="total,prev,pager,next" @change="fetchList" />
  </el-card></div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import api from '@/api/client';
const list=ref<any[]>([]);const total=ref(0);const page=ref(1);const pageSize=ref(10);const loading=ref(false);const keyword=ref('');const orgFilter=ref('');const orgs=ref<any[]>([]);
async function fetchList(){loading.value=true;const r=await api.get('/devices',{params:{page:page.value,page_size:pageSize.value,keyword:keyword.value,org_id:orgFilter.value}});list.value=r.data.records;total.value=r.data.total;loading.value=false;}
async function fetchOrgs(){const r=await api.get('/organizations');orgs.value=r.data;}
function editDevice(r:any){}
function showLogs(r:any){}
onMounted(()=>{fetchList();fetchOrgs();});
</script>
<style scoped>.page{padding:20px}.toolbar{display:flex;gap:12px;margin-bottom:16px}</style>
