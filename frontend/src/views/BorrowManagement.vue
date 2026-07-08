<template>
  <div class="borrow-management">
    <h2>借阅管理</h2>
    
    <div class="toolbar">
      <el-button type="primary" @click="showBorrowDialog">借书</el-button>
      <el-button @click="loadBorrowRecords">刷新</el-button>
    </div>
    
    <el-table :data="borrowRecords" style="width: 100%" border>
      <el-table-column prop="book.bookNumber" label="图书编号" width="120"></el-table-column>
      <el-table-column prop="book.name" label="书名" width="150"></el-table-column>
      <el-table-column prop="borrower.borrowerNumber" label="借阅人编号" width="120"></el-table-column>
      <el-table-column prop="borrower.name" label="借阅人姓名" width="100"></el-table-column>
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
          {{ scope.row.returnTime ? formatDate(scope.row.returnTime) : '-' }}
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="80">
        <template #default="scope">
          <el-tag :type="scope.row.status === 'borrowed' ? 'warning' : 'success'">
            {{ scope.row.status === 'borrowed' ? '借阅中' : '已归还' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="100">
        <template #default="scope">
          <el-button 
            v-if="scope.row.status === 'borrowed'" 
            size="small" 
            type="success" 
            @click="handleReturn(scope.row.id)"
          >
            还书
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-dialog v-model="borrowDialogVisible" title="借书">
      <el-form :model="borrowForm" label-width="100px">
        <el-form-item label="图书编号">
          <el-input v-model="borrowForm.bookNumber" placeholder="请输入图书编号"></el-input>
        </el-form-item>
        <el-form-item label="借阅人编号">
          <el-input v-model="borrowForm.borrowerNumber" placeholder="请输入借阅人编号"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="borrowDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleBorrow">确定借书</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { borrowApi } from '../api'

export default {
  name: 'BorrowManagement',
  data() {
    return {
      borrowRecords: [],
      borrowDialogVisible: false,
      borrowForm: {
        bookNumber: '',
        borrowerNumber: ''
      }
    }
  },
  mounted() {
    this.loadBorrowRecords()
  },
  methods: {
    async loadBorrowRecords() {
      try {
        const response = await borrowApi.getAllBorrowRecords()
        this.borrowRecords = response.data
      } catch (error) {
        this.$message.error('加载借阅记录失败')
      }
    },
    showBorrowDialog() {
      this.borrowForm = {
        bookNumber: '',
        borrowerNumber: ''
      }
      this.borrowDialogVisible = true
    },
    async handleBorrow() {
      if (!this.borrowForm.bookNumber || !this.borrowForm.borrowerNumber) {
        this.$message.warning('请填写完整信息')
        return
      }
      try {
        await borrowApi.borrowBook(this.borrowForm.bookNumber, this.borrowForm.borrowerNumber)
        this.$message.success('借书成功')
        this.borrowDialogVisible = false
        this.loadBorrowRecords()
      } catch (error) {
        this.$message.error('借书失败，请检查图书或借阅人信息')
      }
    },
    async handleReturn(recordId) {
      try {
        await this.$confirm('确定要还这本书吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await borrowApi.returnBook(recordId)
        this.$message.success('还书成功')
        this.loadBorrowRecords()
      } catch (error) {
        if (error !== 'cancel') {
          this.$message.error('还书失败')
        }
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
.borrow-management {
  padding: 20px;
}

.toolbar {
  margin-bottom: 20px;
}

h2 {
  margin-bottom: 20px;
}
</style>