<template>
  <div class="dashboard">
    <h2 class="page-title">{{ $t('menu.dashboard') }}</h2>
    <el-row :gutter="20" class="stats">
      <el-col :span="8">
        <div class="stat-card" @click="$router.push('/device/list')">
          <div class="stat-value">{{ deviceTotal.toLocaleString() }}</div>
          <div class="stat-label">{{ $t('dashboard.totalDevices') }}</div>
          <div class="stat-icon dev">◆</div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="stat-card" @click="$router.push('/report/list')">
          <div class="stat-value">{{ inspectTotal.toLocaleString() }}</div>
          <div class="stat-label">{{ $t('dashboard.totalInspections') }}</div>
          <div class="stat-icon ins">◈</div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="stat-card">
          <div class="stat-value">{{ avgScore }}</div>
          <div class="stat-label">{{ $t('dashboard.avgScore') }}</div>
          <div class="stat-icon score">◇</div>
        </div>
      </el-col>
    </el-row>
    <div class="filter-bar">
      <el-radio-group v-model="period" @change="fetchData" size="small">
        <el-radio-button value="today">{{ $t('dashboard.today') }}</el-radio-button>
        <el-radio-button value="week">{{ $t('dashboard.thisWeek') }}</el-radio-button>
        <el-radio-button value="month">{{ $t('dashboard.thisMonth') }}</el-radio-button>
      </el-radio-group>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'; import api from '@/api/client';
const deviceTotal=ref(0); const inspectTotal=ref(0); const avgScore=ref(0); const period=ref('today');
async function fetchData(){
  const [ds, de] = await Promise.all([
    api.get('/dashboard/device-summary', { params: { period: period.value } }),
    api.get('/dashboard/detection-summary', { params: { period: period.value } })
  ]);
  deviceTotal.value = ds.data.total_devices;
  inspectTotal.value = de.data.total_inspections;
  avgScore.value = de.data.avg_score;
}
onMounted(fetchData);
</script>

<style scoped>
.dashboard { max-width: 1200px; }
.page-title { font-size: 22px; font-weight: 600; color: #1e293b; margin-bottom: 24px; }
.stats { margin-bottom: 24px; }
.stat-card { background: #fff; border-radius: 12px; padding: 24px; position: relative; cursor: pointer; transition: transform .15s, box-shadow .15s; box-shadow: var(--card-shadow); }
.stat-card:hover { transform: translateY(-2px); box-shadow: 0 4px 12px rgba(0,0,0,.1); }
.stat-value { font-size: 32px; font-weight: 700; color: #1e293b; }
.stat-label { font-size: 14px; color: #64748b; margin-top: 4px; }
.stat-icon { position: absolute; right: 16px; top: 16px; font-size: 28px; opacity: .15; }
.stat-icon.dev { color: #6366f1; }
.stat-icon.ins { color: #06b6d4; }
.stat-icon.score { color: #f59e0b; }
.filter-bar { background: #fff; border-radius: 12px; padding: 16px 24px; box-shadow: var(--card-shadow); }
</style>
