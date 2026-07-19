<template>
  <div class="page"><el-card><template #header><span>{{ $t('menu.inspectionReport') }}</span></template>
    <el-table :data="list" border v-loading="loading">
      <el-table-column prop="report_name" :label="$t('report.reportNo')" />
      <el-table-column prop="detect_time" :label="$t('report.detectTime')" width="180" />
      <el-table-column prop="total_score" :label="$t('report.totalScore')" width="120" />
      <el-table-column :label="$t('common.operation')" width="120"><template #default="{row}"><el-button text @click="$router.push(`/report/${row.reportver_id}`)">{{ $t('common.edit') }}</el-button></template></el-table-column>
    </el-table>
    <el-pagination :total="total" v-model:current-page="page" :page-size="pageSize" layout="total,prev,pager,next" @change="fetchList" />
  </el-card></div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import api from '@/api/client';
const list=ref<any[]>([]);const total=ref(0);const page=ref(1);const pageSize=ref(10);const loading=ref(false);
async function fetchList(){loading.value=true;const r=await api.get('/reports',{params:{page:page.value,page_size:pageSize.value}});list.value=r.data.records;total.value=r.data.total;loading.value=false;}
onMounted(fetchList);
</script>
<style scoped>.page{padding:20px}</style>
