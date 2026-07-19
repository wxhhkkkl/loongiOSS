<template>
  <div class="page"><el-card><template #header><div class="header"><span>{{ $t('menu.orgMgmt') }}</span><el-button type="primary" @click="openDialog()">{{ $t('org.createOrg') }}</el-button></div></template>
    <el-tree :data="tree" node-key="id" default-expand-all><template #default="{data}"><span>{{ data.org_name }}</span><el-tag size="small">{{ data.org_code }}</el-tag>
      <el-button text size="small" @click="openDialog(data)">{{ $t('common.edit') }}</el-button>
      <el-button text size="small" type="danger" @click="del(data)">{{ $t('common.delete') }}</el-button></template></el-tree>
  </el-card></div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import api from '@/api/client';
const tree = ref<any[]>([]);
async function fetchTree(){ const r=await api.get('/organizations'); tree.value=r.data; }
function openDialog(d?:any){}
async function del(d:any){ try{await api.delete(`/organizations/${d.id}`);fetchTree();}catch(e:any){alert(e.message);} }
onMounted(fetchTree);
</script>
<style scoped>.page{padding:20px}.header{display:flex;justify-content:space-between}</style>
