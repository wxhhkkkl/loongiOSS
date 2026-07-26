<template>
  <div class="login-page">
    <div class="bg-animation">
      <div class="blob blob-1"></div>
      <div class="blob blob-2"></div>
      <div class="blob blob-3"></div>
      <div class="blob blob-4"></div>
    </div>
    <div class="login-card">
      <div class="brand">
        <span class="brand-icon">◆</span>
        <h1>LOONGQIAdmin</h1>
        <p>{{ $t('login.title') }}</p>
      </div>
      <el-form @submit.prevent="handleLogin" class="login-form">
        <el-input v-model="form.username" :placeholder="$t('login.username')" size="large" prefix-icon="User" />
        <el-input v-model="form.password" type="password" :placeholder="$t('login.password')" size="large" prefix-icon="Lock" show-password style="margin-top:16px" @keyup.enter="handleLogin" />
        <div class="lang-row"><LangSwitcher /></div>
        <el-button type="primary" native-type="submit" :loading="loading" size="large" class="login-btn">{{ $t('login.login') }}</el-button>
      </el-form>
      <p v-if="error" class="error">{{ error }}</p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue';
import { useRouter } from 'vue-router';
import { useAuthStore } from '@/stores/auth';
import { useAppStore } from '@/stores/app';
import LangSwitcher from '@/components/LangSwitcher.vue';

const router = useRouter();
const authStore = useAuthStore();
const appStore = useAppStore();
const form = reactive({ username: '', password: '' });
const loading = ref(false);
const error = ref('');

async function handleLogin() {
  loading.value = true; error.value = '';
  try {
    const data = await authStore.login(form.username, form.password, appStore.language);
    router.push(data.must_change_pwd ? '/change-password' : '/dashboard');
  } catch (e: any) { error.value = e.message || 'Login failed'; }
  finally { loading.value = false; }
}
</script>

<style scoped>
.login-page { display: flex; justify-content: center; align-items: center; height: 100vh; background: linear-gradient(135deg, #1e1b4b 0%, #312e81 40%, #4338ca 70%, #6366f1 100%); position: relative; overflow: hidden; }
.bg-animation { position: absolute; inset: 0; pointer-events: none; }
.blob { position: absolute; border-radius: 50%; opacity: .12; animation: float 12s ease-in-out infinite; }
.blob-1 { width: 400px; height: 400px; background: #818cf8; top: -100px; left: -80px; animation-delay: 0s; }
.blob-2 { width: 300px; height: 300px; background: #c084fc; bottom: -80px; right: -60px; animation-delay: -4s; }
.blob-3 { width: 200px; height: 200px; background: #6366f1; top: 40%; left: 60%; animation-delay: -7s; }
.blob-4 { width: 250px; height: 250px; background: #a5b4fc; bottom: 20%; left: -100px; animation-delay: -10s; }
@keyframes float {
  0%, 100% { transform: translate(0, 0) scale(1); }
  25% { transform: translate(30px, -40px) scale(1.15); }
  50% { transform: translate(-20px, 20px) scale(.95); }
  75% { transform: translate(-40px, -10px) scale(1.08); }
}
.login-card { width: 400px; background: rgba(255,255,255,.95); backdrop-filter: blur(12px); border-radius: 16px; padding: 48px 40px; box-shadow: 0 20px 60px rgba(0,0,0,.25); position: relative; z-index: 1; }
.brand { text-align: center; margin-bottom: 32px; }
.brand-icon { font-size: 36px; color: #6366f1; }
.brand h1 { font-size: 24px; color: #1e1b4b; margin: 8px 0 4px; }
.brand p { color: #64748b; font-size: 14px; }
.login-form { display: flex; flex-direction: column; gap: 4px; }
.lang-row { display: flex; justify-content: center; margin: 8px 0; }
.login-btn { width: 100%; height: 44px; font-size: 16px; margin-top: 8px; background: #6366f1; border-color: #6366f1; }
.login-btn:hover { background: #4f46e5; border-color: #4f46e5; }
.error { color: #ef4444; text-align: center; margin-top: 12px; font-size: 13px; }
</style>
