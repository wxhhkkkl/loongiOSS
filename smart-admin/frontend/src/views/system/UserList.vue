<template>
  <div class="page">
    <h2 class="page-title">{{ $t('menu.userMgmt') }}</h2>
    <div class="card">
      <div class="tb">
        <el-input v-model="kw" placeholder="搜索..." style="width:240px" clearable @input="fetchList" />
        <el-button type="primary" @click="openCreate">新增用户</el-button>
      </div>
      <el-table :data="list" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="username" :label="$t('user.username')" />
        <el-table-column prop="real_name" :label="$t('user.realName')" />
        <el-table-column prop="status" :label="$t('common.status')" width="100">
          <template #default="{row}">
            <el-tag :type="row.status===1?'success':'danger'" size="small">{{ row.status===1?$t('common.enabled'):$t('common.disabled') }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column :label="$t('common.operation')" width="180">
          <template #default="{row}">
            <el-button text type="primary" size="small" @click="openEdit(row)">编辑</el-button>
            <el-popconfirm title="确定删除该用户?" @confirm="handleDelete(row.id)">
              <template #reference>
                <el-button text type="danger" size="small">删除</el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>
      <div class="pager">
        <el-pagination :total="total" v-model:current-page="page" :page-size="pageSize" layout="total,prev,pager,next" @change="fetchList" background />
      </div>
    </div>
    <!-- Edit Dialog -->
    <el-dialog v-model="dialogVisible" :title="editingId?'编辑用户':'新增用户'" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="用户名">
          <el-input v-model="form.username" :disabled="!!editingId" />
        </el-form-item>
        <el-form-item label="真实姓名">
          <el-input v-model="form.real_name" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" type="password" :placeholder="editingId?'留空则不修改':'请输入密码'" show-password />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible=false">取消</el-button>
        <el-button type="primary" @click="handleSave" :loading="saving">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import api from '@/api/client';

const list = ref<any[]>([]);
const total = ref(0);
const page = ref(1);
const pageSize = ref(10);
const loading = ref(false);
const kw = ref('');
const dialogVisible = ref(false);
const editingId = ref<number | null>(null);
const saving = ref(false);
const form = ref({ username: '', real_name: '', password: '' });

async function fetchList() {
  loading.value = true;
  try {
    const r = await api.get('/users', { params: { page: page.value, page_size: pageSize.value, keyword: kw.value } });
    list.value = r.data.records;
    total.value = r.data.total;
  } finally { loading.value = false; }
}

function openCreate() {
  editingId.value = null;
  form.value = { username: '', real_name: '', password: '' };
  dialogVisible.value = true;
}

function openEdit(row: any) {
  editingId.value = row.id;
  form.value = { username: row.username, real_name: row.real_name, password: '' };
  dialogVisible.value = true;
}

async function handleSave() {
  saving.value = true;
  try {
    const payload: any = { real_name: form.value.real_name };
    if (form.value.password) payload.password = form.value.password;
    if (editingId.value) {
      await api.put(`/users/${editingId.value}`, payload);
      ElMessage.success('保存成功');
    } else {
      // Create user — orgs and roles would need org/role selectors; simplified for now
      await api.post('/users', {
        username: form.value.username,
        real_name: form.value.real_name,
        password: form.value.password || 'Temp12345',
        org_ids: [1],
        role_ids: [1],
      });
      ElMessage.success('创建成功');
    }
    dialogVisible.value = false;
    fetchList();
  } catch (e: any) {
    ElMessage.error(e.message || '操作失败');
  } finally { saving.value = false; }
}

async function handleDelete(id: number) {
  try {
    await api.delete(`/users/${id}`);
    ElMessage.success('删除成功');
    fetchList();
  } catch (e: any) {
    ElMessage.error(e.message || '删除失败');
  }
}

onMounted(fetchList);
</script>

<style scoped>
.page { max-width: 1400px; }
.page-title { font-size: 22px; font-weight: 600; color: #1e293b; margin-bottom: 20px; }
.card { background: #fff; border-radius: 12px; padding: 24px; box-shadow: 0 1px 3px rgba(0,0,0,.06),0 1px 2px rgba(0,0,0,.04); }
.tb { display: flex; justify-content: space-between; margin-bottom: 16px; }
.pager { margin-top: 16px; display: flex; justify-content: flex-end; }
</style>
