<template>
  <div class="main-content">
    <div v-if="showFlag">
      <el-form :inline="true" :model="searchForm" class="form-content">
        <el-row :gutter="20" class="slt">
          <el-form-item label="订单号"><el-input v-model="searchForm.orderid" placeholder="请输入订单号" clearable></el-input></el-form-item>
          <el-form-item label="鲜花名称"><el-input v-model="searchForm.goodname" placeholder="请输入鲜花名称" clearable></el-input></el-form-item>
          <el-form-item><el-button type="success" @click="search">查询</el-button></el-form-item>
        </el-row>
      </el-form>
      <div class="table-content">
        <el-table v-if="isAuth('orders/' + orderStatus, '查看')" :data="dataList" v-loading="dataListLoading" border stripe @selection-change="selectionChangeHandler">
          <el-table-column type="selection" width="50"></el-table-column>
          <el-table-column type="index" label="序号" width="60"></el-table-column>
          <el-table-column prop="orderId" label="订单号" min-width="150"></el-table-column>
          <el-table-column prop="yonghuming" label="购买用户" min-width="120"></el-table-column>
          <el-table-column prop="goodname" label="鲜花名称" min-width="160"></el-table-column>
          <el-table-column prop="address" label="收货地址" min-width="220" show-overflow-tooltip></el-table-column>
          <el-table-column prop="lianxidianhua" label="联系电话" min-width="120"></el-table-column>
          <el-table-column prop="buynumber" label="购买数量" min-width="100"></el-table-column>
          <el-table-column prop="total" label="总价" min-width="100"></el-table-column>
          <el-table-column prop="status" label="订单状态" min-width="100"></el-table-column>
          <el-table-column prop="addtime" label="创建时间" min-width="160"></el-table-column>
          <el-table-column prop="overtime" label="完成时间" min-width="160"></el-table-column>
          <el-table-column label="操作" width="380" fixed="right">
            <template slot-scope="scope">
              <el-button type="success" size="mini" @click="addOrUpdateHandler(scope.row.id, 'info')">详情</el-button>
              <el-button v-if="isAuth('orders/' + orderStatus, '修改')" type="primary" size="mini" @click="addOrUpdateHandler(scope.row.id)">修改</el-button>
              <el-button v-if="scope.row.status === '待审核'" type="warning" size="mini" @click="reviewOrder(scope.row, 'approve')">审核通过</el-button>
              <el-button v-if="scope.row.status === '待审核'" type="info" size="mini" @click="reviewOrder(scope.row, 'reject')">驳回</el-button>
              <el-button v-if="scope.row.status === '待发货'" type="primary" size="mini" @click="shipOrder(scope.row)">发货</el-button>
              <el-button v-if="scope.row.status === '已发货' && isAuth('orders/' + orderStatus, '确认收货')" type="primary" size="mini" @click="finishOrder(scope.row)">确认收货</el-button>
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
      searchForm: { orderid: '', goodname: '' },
      dataList: [],
      pageIndex: 1,
      pageSize: 10,
      totalPage: 0,
      dataListLoading: false,
      dataListSelections: [],
      showFlag: true,
      addOrUpdateFlag: false,
      orderStatus: this.$route.params.status
    }
  },
  created() { this.getDataList() },
  watch: {
    '$route'() {
      this.orderStatus = this.$route.params.status
      this.getDataList()
    }
  },
  methods: {
    search() { this.pageIndex = 1; this.getDataList() },
    getDataList() {
      this.dataListLoading = true
      const params = { page: this.pageIndex, limit: this.pageSize, sort: 'id', status: this.orderStatus }
      if (this.searchForm.orderid) params.orderid = '%' + this.searchForm.orderid + '%'
      if (this.searchForm.goodname) params.goodname = '%' + this.searchForm.goodname + '%'
      this.$http({ url: 'orders/page', method: 'get', params }).then(({ data }) => {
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
    reviewOrder(row, action) {
      const label = action === 'approve' ? '审核通过' : '驳回'
      this.$confirm(`确定要${label}该订单吗？`, '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }).then(() => {
        this.$http({ url: `orders/review/${row.orderId}`, method: 'post', data: { action } }).then(({ data }) => {
          if (data && data.code === 0) this.$message({ message: '操作成功', type: 'success', duration: 1500, onClose: () => this.search() })
          else this.$message.error(data.msg)
        })
      })
    },
    shipOrder(row) {
      this.$confirm('确定进行发货操作吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }).then(() => {
        const payload = Object.assign({}, row, { status: '已发货' })
        this.$http({ url: 'orders/update', method: 'post', data: payload }).then(({ data }) => {
          if (data && data.code === 0) this.$message({ message: '操作成功', type: 'success', duration: 1500, onClose: () => this.search() })
          else this.$message.error(data.msg)
        })
      })
    },
    finishOrder(row) {
      this.$confirm('确定确认收货吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }).then(() => {
        const payload = Object.assign({}, row, { status: '已完成' })
        this.$http({ url: 'orders/update', method: 'post', data: payload }).then(({ data }) => {
          if (data && data.code === 0) this.$message({ message: '操作成功', type: 'success', duration: 1500, onClose: () => this.search() })
          else this.$message.error(data.msg)
        })
      })
    }
  }
}
</script>
