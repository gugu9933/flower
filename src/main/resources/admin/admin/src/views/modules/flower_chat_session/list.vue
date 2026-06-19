<template>
  <div class="main-content">
    <div v-if="showFlag">
      <el-form :inline="true" :model="searchForm" class="form-content">
        <el-row :gutter="20" class="slt">
          <el-form-item label="会话标题"><el-input v-model="searchForm.sessionTitle" placeholder="请输入会话标题" clearable></el-input></el-form-item>
          <el-form-item><el-button type="success" @click="search">查询</el-button></el-form-item>
        </el-row>
      </el-form>
      <div class="table-content">
        <el-table v-if="isAuth('flower_chat_session','查看')" :data="dataList" v-loading="dataListLoading" border stripe @selection-change="selectionChangeHandler">
          <el-table-column type="selection" width="50"></el-table-column>
          <el-table-column type="index" label="序号" width="60"></el-table-column>
          <el-table-column prop="userId" label="用户ID" min-width="100"></el-table-column>
          <el-table-column prop="sessionTitle" label="会话标题" min-width="200"></el-table-column>
          <el-table-column prop="createTime" label="创建时间" min-width="160"></el-table-column>
          <el-table-column prop="updateTime" label="更新时间" min-width="160"></el-table-column>
          <el-table-column label="操作" width="200">
            <template slot-scope="scope">
              <el-button type="success" size="mini" @click="addOrUpdateHandler(scope.row.id, 'info')">详情</el-button>
              <el-button v-if="isAuth('flower_chat_session','删除')" type="danger" size="mini" @click="deleteHandler(scope.row.id)">删除</el-button>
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
      searchForm: { sessionTitle: '' },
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
      if (this.searchForm.sessionTitle) params.sessionTitle = '%' + this.searchForm.sessionTitle + '%'
      this.$http({ url: 'flower_chat_session/page', method: 'get', params }).then(({ data }) => {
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
        this.$http({ url: 'flower_chat_session/delete', method: 'post', data: ids }).then(({ data }) => {
          if (data && data.code === 0) this.$message({ message: '操作成功', type: 'success', duration: 1500, onClose: () => this.search() })
          else this.$message.error(data.msg)
        })
      })
    }
  }
}
</script>
