<template>
  <div class="page"><el-card><template #header><div class="header"><span>{{ $t('menu.menuMgmt') }}</span><el-button type="primary" @click="openDialog()">{{ $t('menu.createMenu') }}</el-button></div></template>
    <el-tree :data="tree" node-key="id" default-expand-all><template #default="{data}"><span>{{ menuName(data) }}</span><el-tag size="small" :type="data.status===1?'success':'info'">{{ data.status===1?$t('common.enabled'):$t('common.disabled') }}</el-tag>
      <el-button text size="small" @click="openDialog(data)">{{ $t('common.edit') }}</el-button>
      <el-button text size="small" @click="toggle(data)">{{ data.status===1?$t('common.disabled'):$t('common.enabled') }}</el-button></template></el-tree>
  </el-card></div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useAppStore } from '@/stores/app';
import api from '@/api/client';
const appStore = useAppStore(); const tree = ref<any[]>([]);
function menuName(m:any){ const l=appStore.language; return l==='en'?m.name_en:l==='es'?m.name_es:m.name_zh; }
async function fetchTree(){ const r=await api.get('/menus'); tree.value=r.data; }
function openDialog(d?:any){}
async function toggle(d:any){ await api.put(`/menus/${d.id}/toggle`); fetchTree(); }
onMounted(fetchTree);
</script>
<style scoped>.page{padding:20px}.header{display:flex;justify-content:space-between}</style>
