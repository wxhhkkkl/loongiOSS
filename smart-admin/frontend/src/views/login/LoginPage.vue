<template>
  <div class="login-container">
    <el-card class="login-card">
      <h2>{{ $t('login.title') }}</h2>
      <el-form @submit.prevent="handleLogin">
        <el-form-item>
          <el-input v-model="form.username" :placeholder="$t('login.username')" />
        </el-form-item>
        <el-form-item>
          <el-input v-model="form.password" type="password" :placeholder="$t('login.password')" show-password />
        </el-form-item>
        <el-form-item>
          <LangSwitcher />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" native-type="submit" :loading="loading" style="width:100%">
            {{ $t('login.login') }}
          </el-button>
        </el-form-item>
      </el-form>
      <p v-if="error" class="error">{{ error }}</p>
    </el-card>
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
  loading.value = true;
  error.value = '';
  try {
    const data = await authStore.login(form.username, form.password, appStore.language);
    if (data.must_change_pwd) {
      router.push('/change-password');
    } else {
      router.push('/dashboard');
    }
  } catch (e: any) {
    error.value = e.message || 'Login failed';
  } finally {
    loading.value = false;
  }
}
</script>

<style scoped>
.login-container { display: flex; justify-content: center; align-items: center; height: 100vh; background: #f0f2f5; }
.login-card { width: 400px; }
.login-card h2 { text-align: center; margin-bottom: 24px; }
.error { color: #f56c6c; text-align: center; }
</style>
