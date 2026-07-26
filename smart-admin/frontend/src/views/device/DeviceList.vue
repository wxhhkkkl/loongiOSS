<template>
  <div class="page">
    <h2 class="page-title">{{ $t('menu.deviceList') }}</h2>
    <div class="toolbar">
      <el-input v-model="keyword" :placeholder="$t('common.search')" style="width:240px" clearable @change="fetchList" />
      <el-select v-model="orgFilter" :placeholder="$t('device.orgName')" clearable @change="fetchList" style="width:200px">
        <el-option v-for="o in orgs" :key="o.id" :label="o.org_name" :value="o.id" />
      </el-select>
    </div>
    <div class="card">
      <el-table :data="list" v-loading="loading" stripe>
        <el-table-column prop="ne_id" label="ID" width="100" />
        <el-table-column prop="ne_no" :label="$t('device.serialNo')" width="150" />
        <el-table-column prop="device_name" :label="$t('device.deviceName')" min-width="160" />
        <el-table-column prop="hierarchy" :label="$t('device.orgName')" width="120" />
        <el-table-column :label="$t('common.operation')" width="120">
          <template #default>
            <el-button text type="primary" size="small">{{ $t('common.edit') }}</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="pager"><el-pagination :total="total" v-model:current-page="page" :page-size="pageSize" layout="total, prev, pager, next" @change="fetchList" background /></div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'; import api from '@/api/client';
const list=ref<any[]>([]); const total=ref(0); const page=ref(1); const pageSize=ref(10); const loading=ref(false); const keyword=ref(''); const orgFilter=ref(''); const orgs=ref<any[]>([]);
async function fetchList(){loading.value=true;const r=await api.get('/devices',{params:{page:page.value,page_size:pageSize.value,keyword:keyword.value,org_id:orgFilter.value}});list.value=r.data.records;total.value=r.data.total;loading.value=false;}
async function fetchOrgs(){const r=await api.get('/organizations');orgs.value=r.data;}
onMounted(()=>{fetchList();fetchOrgs();});
</script>

<style scoped>
.page { max-width: 1400px; }
.page-title { font-size: 22px; font-weight: 600; color: #1e293b; margin-bottom: 20px; }
.toolbar { display: flex; gap: 12px; margin-bottom: 16px; }
.card { background: #fff; border-radius: 12px; padding: 24px; box-shadow: 0 1px 3px rgba(0,0,0,.06), 0 1px 2px rgba(0,0,0,.04); }
.pager { margin-top: 16px; display: flex; justify-content: flex-end; }
</style>
