<template>
  <div class="page">
    <h2 class="page-title">{{ $t('menu.menuMgmt') }}</h2>
    <div class="card">
      <p class="note">菜单通过数据库直接管理，此页面仅展示当前菜单结构</p>
      <el-tree :data="tree" node-key="id" default-expand-all>
        <template #default="{data}">
          <span class="node">{{ menuName(data) }}</span>
          <el-tag size="small" :type="data.status===1?'success':'info'">{{ data.status===1?$t('common.enabled'):$t('common.disabled') }}</el-tag>
        </template>
      </el-tree>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useAppStore } from '@/stores/app';
import api from '@/api/client';

const appStore = useAppStore();
const tree = ref<any[]>([]);

function menuName(m: any) {
  const l = appStore.language;
  return l === 'en' ? m.name_en : l === 'es' ? m.name_es : m.name_zh;
}

async function fetchTree() {
  const r = await api.get('/menus');
  tree.value = r.data;
}

onMounted(fetchTree);
</script>

<style scoped>
.page { max-width: 1400px; }
.page-title { font-size: 22px; font-weight: 600; color: #1e293b; margin-bottom: 20px; }
.card { background: #fff; border-radius: 12px; padding: 24px; box-shadow: 0 1px 3px rgba(0,0,0,.06),0 1px 2px rgba(0,0,0,.04); }
.note { color: #94a3b8; font-size: 13px; margin-bottom: 16px; }
.node { margin-right: 8px; }
</style>
