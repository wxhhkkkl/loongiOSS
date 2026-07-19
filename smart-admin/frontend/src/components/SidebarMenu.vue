<template>
  <el-menu :default-active="route.path" router :collapse="appStore.sidebarCollapsed" background-color="#304156" text-color="#bfcbd9" active-text-color="#409EFF">
    <template v-for="menu in authStore.menus" :key="menu.id">
      <el-sub-menu v-if="menu.children?.length" :index="String(menu.id)">
        <template #title><el-icon v-if="menu.icon"><component :is="menu.icon" /></el-icon><span>{{ menuName(menu) }}</span></template>
        <el-menu-item v-for="child in menu.children" :key="child.id" :index="child.route_path">{{ menuName(child) }}</el-menu-item>
      </el-sub-menu>
      <el-menu-item v-else :index="menu.route_path">
        <el-icon v-if="menu.icon"><component :is="menu.icon" /></el-icon><span>{{ menuName(menu) }}</span>
      </el-menu-item>
    </template>
  </el-menu>
</template>

<script setup lang="ts">
import { useAuthStore } from '@/stores/auth';
import { useAppStore } from '@/stores/app';

const authStore = useAuthStore();
const appStore = useAppStore();

function menuName(menu: any): string {
  const lang = appStore.language;
  return lang === 'en' ? menu.name_en : lang === 'es' ? menu.name_es : menu.name_zh;
}
</script>
