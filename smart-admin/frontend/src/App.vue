<template>
  <div v-if="route.path === '/login' || route.path === '/change-password'">
    <router-view />
  </div>
  <div v-else class="layout">
    <aside class="sidebar">
      <div class="logo">
        <span class="logo-icon">◆</span>
        <span>LOONGQIAdmin</span>
      </div>
      <SidebarMenu />
    </aside>
    <div class="right">
      <header class="topbar">
        <LangSwitcher />
        <el-dropdown trigger="click">
          <span class="user-name">{{ authStore.user?.realName || authStore.user?.username }}</span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </header>
      <main class="content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { useAppStore } from '@/stores/app';
import { useAuthStore } from '@/stores/auth';
import SidebarMenu from '@/components/SidebarMenu.vue';
import LangSwitcher from '@/components/LangSwitcher.vue';

const route = useRoute();
const router = useRouter();
const appStore = useAppStore();
const authStore = useAuthStore();
const { locale } = useI18n();

watch(() => appStore.language, (lang) => { locale.value = lang; });
locale.value = appStore.language; // sync on init in case defaults differ

onMounted(async () => {
  if (authStore.token && !authStore.user) {
    try { await authStore.fetchUserInfo(); } catch { /* token expired — handled by 401 interceptor */ }
  }
});

function logout() { authStore.logout(); router.push('/login'); }
</script>

<style>
:root {
  --primary: #6366f1;
  --primary-light: #818cf8;
  --sidebar-bg: #1e1b4b;
  --sidebar-hover: #312e81;
  --sidebar-text: #a5b4fc;
  --sidebar-active: #6366f1;
  --topbar-bg: #ffffff;
  --content-bg: #f5f3ff;
  --card-shadow: 0 1px 3px rgba(0,0,0,.06), 0 1px 2px rgba(0,0,0,.04);
}
* { margin: 0; padding: 0; box-sizing: border-box; }
body { font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'PingFang SC', 'Microsoft YaHei', sans-serif; background: var(--content-bg); color: #1e293b; }
.layout { display: flex; height: 100vh; }
.sidebar { width: 240px; background: var(--sidebar-bg); display: flex; flex-direction: column; flex-shrink: 0; overflow: hidden; }
.sidebar .logo { padding: 20px 24px; color: #fff; font-size: 18px; font-weight: 700; letter-spacing: 0.5px; display: flex; align-items: center; gap: 10px; }
.sidebar .logo .logo-icon { color: var(--primary-light); font-size: 22px; }
.right { flex: 1; display: flex; flex-direction: column; overflow: hidden; }
.topbar { height: 56px; display: flex; align-items: center; justify-content: flex-end; padding: 0 24px; background: var(--topbar-bg); box-shadow: 0 1px 2px rgba(0,0,0,.05); gap: 16px; flex-shrink: 0; }
.topbar .user-name { cursor: pointer; color: #475569; font-size: 14px; }
.content { flex: 1; overflow-y: auto; padding: 24px; }
</style>
