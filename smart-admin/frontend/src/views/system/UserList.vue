<template>
  <div class="page">
    <el-card>
      <template #header><div class="header"><span>{{ $t('menu.userMgmt') }}</span><el-button type="primary" @click="openDialog()">{{ $t('user.createUser') }}</el-button></div></template>
      <el-table :data="list" border v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="username" :label="$t('user.username')" />
        <el-table-column prop="real_name" :label="$t('user.realName')" />
        <el-table-column prop="status" :label="$t('common.status')" width="100"><template #default="{row}"><el-tag :type="row.status===1?'success':'danger'">{{ row.status===1?$t('common.enabled'):$t('common.disabled') }}</el-tag></template></el-table-column>
        <el-table-column :label="$t('common.operation')" width="200">
          <template #default="{row}"><el-button text @click="openDialog(row)">{{ $t('common.edit') }}</el-button><el-button text type="danger" @click="unlock(row)">{{ $t('common.edit') }}</el-button></template>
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

async function fetchList() {
  loading.value = true;
  const res = await api.get('/users', { params: { page: page.value, page_size: pageSize.value } });
  list.value = res.data.records; total.value = res.data.total;
  loading.value = false;
}

function openDialog(row?: any) { /* TODO: dialog */ }
async function unlock(row: any) { await api.put(`/users/${row.id}/unlock`); fetchList(); }

onMounted(fetchList);
</script>
<style scoped>.page{padding:20px}.header{display:flex;justify-content:space-between;align-items:center}</style>
