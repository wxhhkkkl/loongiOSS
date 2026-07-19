<template>
  <div class="page"><h2>{{ $t('menu.dashboard') }}</h2>
    <el-row :gutter="16" class="stats">
      <el-col :span="8"><el-card shadow="hover" class="stat-card" @click="$router.push('/device/list')"><el-statistic :value="deviceTotal" :title="$t('dashboard.totalDevices')" /></el-card></el-col>
      <el-col :span="8"><el-card shadow="hover" class="stat-card" @click="$router.push('/report/list')"><el-statistic :value="inspectTotal" :title="$t('dashboard.totalInspections')" /></el-card></el-col>
      <el-col :span="8"><el-card shadow="hover" class="stat-card"><el-statistic :value="avgScore" :title="$t('dashboard.avgScore')" :precision="1" /></el-card></el-col>
    </el-row>
    <el-card style="margin-top:16px"><template #header><span>{{ $t('dashboard.dateRange') }}</span><el-radio-group v-model="period" @change="fetchData"><el-radio-button value="today">{{ $t('dashboard.today') }}</el-radio-button><el-radio-button value="week">{{ $t('dashboard.thisWeek') }}</el-radio-button><el-radio-button value="month">{{ $t('dashboard.thisMonth') }}</el-radio-button></el-radio-group></template>
      <el-empty v-if="!deviceTotal && !inspectTotal" :description="$t('common.noData')" />
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'; import api from '@/api/client';
const deviceTotal=ref(0);const inspectTotal=ref(0);const avgScore=ref(0);const period=ref('today');
async function fetchData(){const[ds,de]=await Promise.all([api.get('/dashboard/device-summary',{params:{period:period.value}}),api.get('/dashboard/detection-summary',{params:{period:period.value}})]);deviceTotal.value=ds.data.total_devices;inspectTotal.value=de.data.total_inspections;avgScore.value=de.data.avg_score;}
onMounted(fetchData);
</script>
<style scoped>.page{padding:20px}.stats .stat-card{cursor:pointer}</style>
