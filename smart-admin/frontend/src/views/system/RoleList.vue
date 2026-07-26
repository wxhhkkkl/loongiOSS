<template>
  <div class="page">
    <el-card>
      <template #header><div class="header"><span>{{ $t('menu.roleMgmt') }}</span><el-button type="primary" @click="openDialog()">{{ $t('role.createRole') }}</el-button></div></template>
      <el-table :data="list" border v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="role_name" :label="$t('role.roleName')" />
        <el-table-column prop="role_code" :label="$t('role.roleCode')" />
        <el-table-column :label="$t('common.operation')" width="250">
          <template #default="{row}"><el-button text @click="openDialog(row)">{{ $t('common.edit') }}</el-button><el-button text @click="assignPermissions(row)">{{ $t('role.assignPermissions') }}</el-button><el-button text type="danger" @click="del(row)">{{ $t('common.delete') }}</el-button></template>
        </el-table-column>
      </el-table>
      <el-pagination :total="total" v-model:current-page="page" :page-size="pageSize" layout="total,prev,pager,next" @change="fetchList" />
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import api from '@/api/client';
const list = ref<any[]>([]); const total = ref(0); const page = ref(1); const pageSize = ref(10); const loading = ref(false);
async function fetchList() { loading.value=true;const r=await api.get('/roles',{params:{page:page.value,page_size:pageSize.value}});list.value=r.data.records;total.value=r.data.total;loading.value=false; }
function openDialog(row?:any){}
function assignPermissions(row:any){}
async function del(row:any){await api.delete(`/roles/${row.id}`);fetchList();}
onMounted(fetchList);
</script>
<style scoped>.page{padding:20px}.header{display:flex;justify-content:space-between}</style>
