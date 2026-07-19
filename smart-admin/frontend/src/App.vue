<template>
  <router-view />
</template>

<script setup lang="ts">
import { useAppStore } from '@/stores/app';
import { watch } from 'vue';
import { useI18n } from 'vue-i18n';

const appStore = useAppStore();
const { locale } = useI18n();

watch(() => appStore.language, (lang) => {
  locale.value = lang;
  localStorage.setItem('lang', lang);
});
</script>
