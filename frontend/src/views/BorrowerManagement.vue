<template>
  <div class="borrower-management">
    <h2>借阅人管理</h2>
    
    <div class="toolbar">
      <el-button type="primary" @click="showAddDialog">添加借阅人</el-button>
    </div>
    
    <el-table :data="borrowers" style="width: 100%" border>
      <el-table-column prop="borrowerNumber" label="借阅编号" width="120"></el-table-column>
      <el-table-column prop="name" label="姓名" width="100"></el-table-column>
      <el-table-column prop="applyType" label="申请类型" width="100"></el-table-column>
      <el-table-column prop="deposit" label="押金" width="80"></el-table-column>
      <el-table-column prop="borrowLimit" label="借阅上限" width="80"></el-table-column>
      <el-table-column prop="contactInfo" label="联系方式" width="120"></el-table-column>
      <el-table-column prop="status" label="状态" width="80">
        <template #default="scope">
          <el-tag :type="scope.row.status === 'active' ? 'success' : 'danger'">
            {{ scope.row.status === 'active' ? '正常' : '注销' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="scope">
          <el-button size="small" @click="showEditDialog(scope.row)">编辑</el-button>
          <el-button size="small" type="info" @click="showBorrowRecords(scope.row)">借阅记录</el-button>
          <el-button size="small" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑借阅人' : '添加借阅人'">
      <el-form :model="form" label-width="80px">
        <el-form-item label="借阅编号">
          <el-input v-model="form.borrowerNumber"></el-input>
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="form.name"></el-input>
        </el-form-item>
        <el-form-item label="申请类型">
          <el-select v-model="form.applyType" placeholder="请选择申请类型">
            <el-option label="普通" value="普通"></el-option>
            <el-option label="学生" value="学生"></el-option>
            <el-option label="教师" value="教师"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="押金">
          <el-input-number v-model="form.deposit" :min="0"></el-input-number>
        </el-form-item>
        <el-form-item label="借阅上限">
          <el-input-number v-model="form.borrowLimit" :min="1" :max="20"></el-input-number>
        </el-form-item>
        <el-form-item label="联系方式">
          <el-input v-model="form.contactInfo"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
    
    <el-dialog v-model="recordsDialogVisible" title="借阅记录">
      <el-table :data="borrowRecords" style="width: 100%" border>
        <el-table-column prop="book.bookNumber" label="图书编号" width="120"></el-table-column>
        <el-table-column prop="book.name" label="书名" width="150"></el-table-column>
        <el-table-column prop="borrowTime" label="借阅时间" width="150">
          <template #default="scope">
            {{ formatDate(scope.row.borrowTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="dueTime" label="到期时间" width="150">
          <template #default="scope">
            {{ formatDate(scope.row.dueTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="returnTime" label="归还时间" width="150">
          <template #default="scope">
            {{ scope.row.returnTime ? formatDate(scope.row.returnTime) : '未归还' }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="80">
          <template #default="scope">
            <el-tag :type="scope.row.status === 'borrowed' ? 'warning' : 'success'">
              {{ scope.row.status === 'borrowed' ? '借阅中' : '已归还' }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
  </div>
</template>

<script>
import { borrowerApi } from '../api'

export default {
  name: 'BorrowerManagement',
  data() {
    return {
      borrowers: [],
      dialogVisible: false,
      recordsDialogVisible: false,
      isEdit: false,
      form: {
        id: null,
        borrowerNumber: '',
        name: '',
        applyType: '',
        deposit: 0,
        borrowLimit: 5,
        contactInfo: '',
        status: 'active'
      },
      borrowRecords: []
    }
  },
  mounted() {
    this.loadBorrowers()
  },
  methods: {
    async loadBorrowers() {
      try {
        const response = await borrowerApi.getAllBorrowers()
        this.borrowers = response.data
      } catch (error) {
        this.$message.error('加载借阅人列表失败')
      }
    },
    showAddDialog() {
      this.isEdit = false
      this.form = {
        id: null,
        borrowerNumber: '',
        name: '',
        applyType: '',
        deposit: 0,
        borrowLimit: 5,
        contactInfo: '',
        status: 'active'
      }
      this.dialogVisible = true
    },
    showEditDialog(borrower) {
      this.isEdit = true
      this.form = { ...borrower }
      this.dialogVisible = true
    },
    async handleSubmit() {
      try {
        if (this.isEdit) {
          await borrowerApi.updateBorrower(this.form.id, this.form)
          this.$message.success('更新成功')
        } else {
          await borrowerApi.addBorrower(this.form)
          this.$message.success('添加成功')
        }
        this.dialogVisible = false
        this.loadBorrowers()
      } catch (error) {
        this.$message.error('操作失败')
      }
    },
    async handleDelete(id) {
      try {
        await this.$confirm('确定要删除这个借阅人吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await borrowerApi.deleteBorrower(id)
        this.$message.success('删除成功')
        this.loadBorrowers()
      } catch (error) {
        if (error !== 'cancel') {
          this.$message.error('删除失败')
        }
      }
    },
    async showBorrowRecords(borrower) {
      try {
        const response = await borrowerApi.getBorrowRecords(borrower.id)
        this.borrowRecords = response.data
        this.recordsDialogVisible = true
      } catch (error) {
        this.$message.error('加载借阅记录失败')
      }
    },
    formatDate(date) {
      if (!date) return ''
      return new Date(date).toLocaleString('zh-CN')
    }
  }
}
</script>

<style scoped>
.borrower-management {
  padding: 20px;
}

.toolbar {
  margin-bottom: 20px;
}

h2 {
  margin-bottom: 20px;
}
</style>