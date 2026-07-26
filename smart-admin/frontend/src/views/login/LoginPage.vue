<template>
  <div class="login-page">
    <div class="login-card">
      <div class="brand">
        <span class="brand-icon">◆</span>
        <h1>SmartAdmin</h1>
        <p>{{ $t('login.title') }}</p>
      </div>
      <el-form @submit.prevent="handleLogin" class="login-form">
        <el-input v-model="form.username" :placeholder="$t('login.username')" size="large" prefix-icon="User" />
        <el-input v-model="form.password" type="password" :placeholder="$t('login.password')" size="large" show-password style="margin-top:16px" @keyup.enter="handleLogin" />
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
.login-page { display: flex; justify-content: center; align-items: center; height: 100vh; background: linear-gradient(135deg, #312e81 0%, #4338ca 50%, #6366f1 100%); }
.login-card { width: 400px; background: #fff; border-radius: 16px; padding: 48px 40px; box-shadow: 0 20px 60px rgba(0,0,0,.2); }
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
