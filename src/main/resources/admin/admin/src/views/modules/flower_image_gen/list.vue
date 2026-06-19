<template>
  <div class="main-content">
    <div v-if="showFlag">
      <el-form :inline="true" :model="searchForm" class="form-content">
        <el-row :gutter="20" class="slt">
          <el-form-item label="用户名"><el-input v-model="searchForm.userName" placeholder="请输入用户名" clearable></el-input></el-form-item>
          <el-form-item><el-button type="success" @click="search">查询</el-button></el-form-item>
        </el-row>
        <el-row class="ad">
          <el-form-item>
            <el-button v-if="isAuth('flower_image_gen','新增')" type="success" icon="el-icon-plus" @click="addOrUpdateHandler()">新增</el-button>
            <el-button v-if="isAuth('flower_image_gen','删除')" :disabled="dataListSelections.length <= 0" type="danger" icon="el-icon-delete" @click="deleteHandler()">删除</el-button>
          </el-form-item>
        </el-row>
      </el-form>
      <div class="table-content">
        <el-table v-if="isAuth('flower_image_gen','查看')" :data="dataList" v-loading="dataListLoading" border stripe @selection-change="selectionChangeHandler">
          <el-table-column type="selection" width="50"></el-table-column>
          <el-table-column type="index" label="序号" width="60"></el-table-column>
          <el-table-column prop="userId" label="用户ID" min-width="100"></el-table-column>
          <el-table-column prop="userName" label="用户名" min-width="120"></el-table-column>
          <el-table-column prop="prompt" label="提示词" min-width="220" show-overflow-tooltip></el-table-column>
          <el-table-column prop="style" label="风格" min-width="100"></el-table-column>
          <el-table-column label="图片" min-width="180">
            <template slot-scope="scope">
              <img v-if="scope.row.imageUrl" :src="scope.row.imageUrl" style="width: 100px; height: 100px; object-fit: cover; border-radius: 8px;" />
              <span v-else>无图片</span>
            </template>
          </el-table-column>
          <el-table-column prop="imageSize" label="尺寸" min-width="100"></el-table-column>
          <el-table-column prop="status" label="状态" min-width="100"></el-table-column>
          <el-table-column prop="addtime" label="创建时间" min-width="160"></el-table-column>
          <el-table-column label="操作" width="260">
            <template slot-scope="scope">
              <el-button type="success" size="mini" @click="addOrUpdateHandler(scope.row.id, 'info')">详情</el-button>
              <el-button v-if="isAuth('flower_image_gen','修改')" type="primary" size="mini" @click="addOrUpdateHandler(scope.row.id)">修改</el-button>
              <el-button v-if="isAuth('flower_image_gen','删除')" type="danger" size="mini" @click="deleteHandler(scope.row.id)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-pagination class="pagination-content" background layout="total, sizes, prev, pager, next, jumper" :current-page="pageIndex" :page-sizes="[10,20,50,100]" :page-size="pageSize" :total="totalPage" @size-change="sizeChangeHandle" @current-change="currentChangeHandle"></el-pagination>
      </div>
    </div>
    <add-or-update v-if="addOrUpdateFlag" :parent="this" ref="addOrUpdate"></add-or-update>
  </div>
</template>

<script>
import AddOrUpdate from './add-or-update'
export default {
  components: { AddOrUpdate },
  data() {
    return {
      searchForm: { userName: '' },
      dataList: [],
      pageIndex: 1,
      pageSize: 10,
      totalPage: 0,
      dataListLoading: false,
      dataListSelections: [],
      showFlag: true,
      addOrUpdateFlag: false
    }
  },
  created() { this.getDataList() },
  methods: {
    search() { this.pageIndex = 1; this.getDataList() },
    getDataList() {
      this.dataListLoading = true
      const params = { page: this.pageIndex, limit: this.pageSize, sort: 'id' }
      if (this.searchForm.userName) params.userName = '%' + this.searchForm.userName + '%'
      this.$http({ url: 'flower_image_gen/page', method: 'get', params }).then(({ data }) => {
        if (data && data.code === 0) {
          this.dataList = data.data.list || []
          this.totalPage = data.data.total || 0
        } else {
          this.dataList = []
          this.totalPage = 0
        }
        this.dataListLoading = false
      })
    },
    sizeChangeHandle(val) { this.pageSize = val; this.pageIndex = 1; this.getDataList() },
    currentChangeHandle(val) { this.pageIndex = val; this.getDataList() },
    selectionChangeHandler(val) { this.dataListSelections = val },
    addOrUpdateHandler(id, type) { this.showFlag = false; this.addOrUpdateFlag = true; this.$nextTick(() => this.$refs.addOrUpdate.init(id, type === 'info' ? 'info' : 'else')) },
    deleteHandler(id) {
      const ids = id ? [Number(id)] : this.dataListSelections.map(item => Number(item.id))
      this.$confirm(`确定进行[${id ? '删除' : '批量删除'}]操作吗？`, '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }).then(() => {
        this.$http({ url: 'flower_image_gen/delete', method: 'post', data: ids }).then(({ data }) => {
          if (data && data.code === 0) this.$message({ message: '操作成功', type: 'success', duration: 1500, onClose: () => this.search() })
          else this.$message.error(data.msg)
        })
      })
    }
  }
}
</script>
