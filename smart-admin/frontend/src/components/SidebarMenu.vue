<template>
  <el-menu
    :default-active="route.path"
    router
    background-color="transparent"
    text-color="#a5b4fc"
    active-text-color="#ffffff"
    class="side-menu"
  >
    <template v-for="menu in authStore.menus" :key="menu.id">
      <el-sub-menu v-if="menu.children && menu.children.length" :index="String(menu.id)" popper-class="side-popper">
        <template #title><span class="menu-title">{{ menuName(menu) }}</span></template>
        <el-menu-item v-for="child in menu.children" :key="child.id" :index="child.route_path || ''">
          <span class="sub-title">{{ menuName(child) }}</span>
        </el-menu-item>
      </el-sub-menu>
      <el-menu-item v-else :index="menu.route_path || ''">
        <span class="menu-title">{{ menuName(menu) }}</span>
      </el-menu-item>
    </template>
  </el-menu>
</template>

<script setup lang="ts">
import { useRoute } from 'vue-router';
import { useAuthStore } from '@/stores/auth';
import { useAppStore } from '@/stores/app';

const route = useRoute();
const authStore = useAuthStore();
const appStore = useAppStore();

function menuName(menu: any): string {
  const lang = appStore.language;
  return lang === 'en' ? menu.name_en : lang === 'es' ? menu.name_es : menu.name_zh;
}
</script>

<style>
.side-menu { border-right: none !important; padding: 8px 0; flex: 1; overflow-y: auto; }
.side-menu .el-menu-item,
.side-menu .el-sub-menu__title { height: 44px; line-height: 44px; margin: 2px 12px; border-radius: 8px; font-size: 14px; padding-left: 20px !important; }
.side-menu .el-menu-item:hover,
.side-menu .el-sub-menu__title:hover { background: rgba(255,255,255,.08) !important; }
.side-menu .el-menu-item.is-active { background: var(--sidebar-active) !important; color: #fff !important; }
.side-menu .el-menu { background: transparent !important; }
.side-menu .el-menu .el-menu-item { padding-left: 52px !important; font-size: 13px; }
.menu-title, .sub-title { display: inline-block; }
.side-popper { background: #312e81 !important; border: none !important; }
.side-popper .el-menu-item { background: transparent !important; color: #c7d2fe !important; }
.side-popper .el-menu-item:hover { background: rgba(255,255,255,.1) !important; color: #fff !important; }
</style>
