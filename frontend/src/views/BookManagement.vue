<template>
  <div class="book-management">
    <h2>图书管理</h2>
    
    <div class="toolbar">
      <el-input
        v-model="searchKeyword"
        placeholder="搜索图书..."
        style="width: 300px; margin-right: 10px"
        @keyup.enter="handleSearch"
      >
        <template #append>
          <el-button @click="handleSearch">搜索</el-button>
        </template>
      </el-input>
      <el-button type="primary" @click="showAddDialog">添加图书</el-button>
    </div>
    
    <el-table :data="books" style="width: 100%" border>
      <el-table-column prop="bookNumber" label="图书编号" width="120"></el-table-column>
      <el-table-column prop="name" label="书名" width="150"></el-table-column>
      <el-table-column prop="category" label="分类" width="100"></el-table-column>
      <el-table-column prop="description" label="简介" min-width="200"></el-table-column>
      <el-table-column prop="status" label="状态" width="80">
        <template #default="scope">
          <el-tag :type="scope.row.status === 'available' ? 'success' : 'danger'">
            {{ scope.row.status === 'available' ? '可借' : '已借' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button size="small" @click="showEditDialog(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑图书' : '添加图书'">
      <el-form :model="form" label-width="80px">
        <el-form-item label="图书编号">
          <el-input v-model="form.bookNumber"></el-input>
        </el-form-item>
        <el-form-item label="书名">
          <el-input v-model="form.name"></el-input>
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="form.category" placeholder="请选择分类">
            <el-option label="文学" value="文学"></el-option>
            <el-option label="科学" value="科学"></el-option>
            <el-option label="历史" value="历史"></el-option>
            <el-option label="艺术" value="艺术"></el-option>
            <el-option label="技术" value="技术"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="简介">
          <el-input v-model="form.description" type="textarea"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { bookApi } from '../api'

export default {
  name: 'BookManagement',
  data() {
    return {
      books: [],
      searchKeyword: '',
      dialogVisible: false,
      isEdit: false,
      form: {
        id: null,
        bookNumber: '',
        name: '',
        category: '',
        description: '',
        status: 'available'
      }
    }
  },
  mounted() {
    this.loadBooks()
  },
  methods: {
    async loadBooks() {
      try {
        const response = await bookApi.getAllBooks()
        this.books = response.data
      } catch (error) {
        this.$message.error('加载图书列表失败')
      }
    },
    async handleSearch() {
      if (!this.searchKeyword) {
        this.loadBooks()
        return
      }
      try {
        const response = await bookApi.searchBooks(this.searchKeyword)
        this.books = response.data
      } catch (error) {
        this.$message.error('搜索失败')
      }
    },
    showAddDialog() {
      this.isEdit = false
      this.form = {
        id: null,
        bookNumber: '',
        name: '',
        category: '',
        description: '',
        status: 'available'
      }
      this.dialogVisible = true
    },
    showEditDialog(book) {
      this.isEdit = true
      this.form = { ...book }
      this.dialogVisible = true
    },
    async handleSubmit() {
      try {
        if (this.isEdit) {
          await bookApi.updateBook(this.form.id, this.form)
          this.$message.success('更新成功')
        } else {
          await bookApi.addBook(this.form)
          this.$message.success('添加成功')
        }
        this.dialogVisible = false
        this.loadBooks()
      } catch (error) {
        this.$message.error('操作失败')
      }
    },
    async handleDelete(id) {
      try {
        await this.$confirm('确定要删除这本书吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await bookApi.deleteBook(id)
        this.$message.success('删除成功')
        this.loadBooks()
      } catch (error) {
        if (error !== 'cancel') {
          this.$message.error('删除失败')
        }
      }
    }
  }
}
</script>

<style scoped>
.book-management {
  padding: 20px;
}

.toolbar {
  margin-bottom: 20px;
  display: flex;
  align-items: center;
}

h2 {
  margin-bottom: 20px;
}
</style>