<template>
  <div id="app">
    <el-container>
      <el-header>
        <h1>图书馆管理系统</h1>
      </el-header>
      <el-container>
        <el-aside width="200px">
          <el-menu :default-active="$route.path" router>
            <el-menu-item index="/books">
              <span>图书管理</span>
            </el-menu-item>
            <el-menu-item index="/borrowers">
              <span>借阅人管理</span>
            </el-menu-item>
            <el-menu-item index="/borrow">
              <span>借阅管理</span>
            </el-menu-item>
          </el-menu>
        </el-aside>
        <el-main>
          <router-view></router-view>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script>
export default {
  name: 'App'
}
</script>

<style>
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  color: #2c3e50;
}

.el-header {
  background-color: #409eff;
  color: white;
  display: flex;
  align-items: center;
}

.el-header h1 {
  margin: 0;
}

.el-aside {
  background-color: #f5f7fa;
}
</style>