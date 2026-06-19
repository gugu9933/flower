<template>
  <div class="dashboard">
    <el-row :gutter="20" class="stat-cards">
      <el-col :xs="12" :sm="6">
        <div class="stat-card" style="background: linear-gradient(135deg, #E8849B, #F5D5E0);">
          <div class="stat-icon">📦</div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.orderCount }}</div>
            <div class="stat-label">订单总数</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-card" style="background: linear-gradient(135deg, #7EC8A0, #A8E6CF);">
          <div class="stat-icon">💰</div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.totalSales }}</div>
            <div class="stat-label">近页销售额</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-card" style="background: linear-gradient(135deg, #F5A623, #FFD93D);">
          <div class="stat-icon">👤</div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.userCount }}</div>
            <div class="stat-label">用户总数</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-card" style="background: linear-gradient(135deg, #6C9BCF, #A0C4E8);">
          <div class="stat-icon">🌷</div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.flowerCount }}</div>
            <div class="stat-label">商品总数</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :xs="24" :sm="14">
        <el-card class="chart-card">
          <div slot="header" class="card-header"><span>近 7 日销售趋势</span></div>
          <div id="salesChart" style="height: 320px;"></div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="10">
        <el-card class="chart-card">
          <div slot="header" class="card-header"><span>花卉分类占比</span></div>
          <div id="categoryChart" style="height: 320px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :xs="24" :sm="14">
        <el-card class="chart-card">
          <div slot="header" class="card-header"><span>最新订单</span></div>
          <el-table :data="recentOrders" style="width: 100%;" size="small">
            <el-table-column prop="orderId" label="订单号" width="180"></el-table-column>
            <el-table-column prop="goodname" label="商品名称"></el-table-column>
            <el-table-column prop="total" label="金额" width="100">
              <template slot-scope="scope">¥{{ Number(scope.row.total || 0).toFixed(2) }}</template>
            </el-table-column>
            <el-table-column prop="status" label="状态" width="100">
              <template slot-scope="scope">
                <el-tag :type="statusType(scope.row.status)" size="small">{{ scope.row.status }}</el-tag>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="10">
        <el-card class="chart-card">
          <div slot="header" class="card-header"><span>快捷操作</span></div>
          <div class="quick-actions">
            <el-button type="primary" icon="el-icon-plus" @click="$router.push('/shangpinxinxi')" style="background:#E8849B;border-color:#E8849B;">新增商品</el-button>
            <el-button type="success" icon="el-icon-s-order" @click="$router.push('/orders/待审核')" style="background:#7EC8A0;border-color:#7EC8A0;">处理订单</el-button>
            <el-button type="warning" icon="el-icon-edit-outline" @click="$router.push('/flower_post')" style="background:#F5A623;border-color:#F5A623;">审核帖子</el-button>
            <el-button icon="el-icon-document-add" @click="$router.push('/news')">发布公告</el-button>
          </div>
          <div style="margin-top: 16px;">
            <el-alert v-for="(alert, idx) in alerts" :key="idx" :title="alert.title" :type="alert.type" :closable="false" show-icon style="margin-bottom: 8px;"></el-alert>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import router from '@/router/router-static'
export default {
  data() {
    return {
      stats: { orderCount: 0, totalSales: '¥0.00', userCount: 0, flowerCount: 0 },
      recentOrders: [],
      alerts: [
        { title: '请优先处理待审核订单与待审核帖子。', type: 'warning' },
        { title: '公告、商品、订单、社区数据需要保持前后台一致。', type: 'info' }
      ]
    }
  },
  mounted() {
    this.init();
    this.loadStats();
    this.$nextTick(() => this.initCharts());
  },
  methods: {
    init() {
      if (this.$storage.get('Token')) {
        this.$http({ url: `${this.$storage.get('sessionTable')}/session`, method: 'get' }).then(({ data }) => {
          if (!data || data.code !== 0) router.push({ name: 'login' })
        })
      } else {
        router.push({ name: 'login' })
      }
    },
    loadStats() {
      this.loadCount('/orders/page', 'orderCount')
      this.loadCount('/yonghu/page', 'userCount')
      this.loadCount('/shangpinxinxi/page', 'flowerCount')
      this.loadRecentOrders()
    },
    loadCount(url, field) {
      this.$http({ url, method: 'get', params: { page: 1, limit: 1 } }).then(({ data }) => {
        if (data && data.code === 0 && data.data) {
          this.stats[field] = data.data.totalCount || data.data.total || 0
        }
      })
    },
    loadRecentOrders() {
      this.$http({ url: '/orders/page', method: 'get', params: { page: 1, limit: 8 } }).then(({ data }) => {
        if (data && data.code === 0 && data.data && data.data.list) {
          this.recentOrders = data.data.list
          var total = 0
          data.data.list.forEach(item => { total += Number(item.total || 0) })
          this.stats.totalSales = '¥' + total.toFixed(2)
        }
      })
    },
    statusType(status) {
      const map = {
        '待支付': '',
        '待审核': 'warning',
        '待发货': 'warning',
        '已发货': 'success',
        '已完成': 'success',
        '已取消': 'danger',
        '审核驳回': 'info'
      }
      return map[status] || ''
    },
    initCharts() {
      const salesDom = document.getElementById('salesChart')
      if (salesDom) {
        const salesChart = this.$echarts.init(salesDom)
        salesChart.setOption({
          tooltip: { trigger: 'axis' },
          xAxis: { type: 'category', data: ['周一', '周二', '周三', '周四', '周五', '周六', '周日'] },
          yAxis: { type: 'value' },
          series: [{
            data: [8200, 9320, 9010, 12900, 13300, 15200, 16800],
            type: 'line',
            smooth: true,
            itemStyle: { color: '#E8849B' },
            areaStyle: { color: { type: 'linear', x: 0, y: 0, x2: 0, y2: 1, colorStops: [{ offset: 0, color: 'rgba(232,132,155,0.4)' }, { offset: 1, color: 'rgba(232,132,155,0.05)' }] } }
          }]
        })
        window.addEventListener('resize', () => salesChart.resize())
      }
      const catDom = document.getElementById('categoryChart')
      if (catDom) {
        const catChart = this.$echarts.init(catDom)
        catChart.setOption({
          tooltip: { trigger: 'item' },
          legend: { bottom: '0%' },
          series: [{
            type: 'pie',
            radius: ['45%', '70%'],
            itemStyle: { borderRadius: 8, borderColor: '#fff', borderWidth: 2 },
            data: [
              { value: 1048, name: '玫瑰', itemStyle: { color: '#E8849B' } },
              { value: 735, name: '向日葵', itemStyle: { color: '#7EC8A0' } },
              { value: 580, name: '郁金香', itemStyle: { color: '#F5A623' } },
              { value: 484, name: '雏菊', itemStyle: { color: '#6C9BCF' } },
              { value: 300, name: '蒲公英', itemStyle: { color: '#C9A0DC' } }
            ]
          }]
        })
        window.addEventListener('resize', () => catChart.resize())
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.dashboard { padding: 20px; background: #F9F5F0; min-height: 100%; }
.stat-card { border-radius: 12px; padding: 20px; color: #fff; display: flex; align-items: center; gap: 16px; box-shadow: 0 2px 12px rgba(0,0,0,0.08); }
.stat-icon { font-size: 40px; opacity: 0.9; }
.stat-value { font-size: 28px; font-weight: 700; line-height: 1.2; }
.stat-label { font-size: 14px; opacity: 0.9; margin-top: 4px; }
.chart-card { border-radius: 12px; box-shadow: 0 2px 12px rgba(0,0,0,0.06); }
.card-header { display: flex; align-items: center; justify-content: space-between; font-size: 16px; font-weight: 600; color: #333; }
.quick-actions { display: flex; flex-wrap: wrap; gap: 10px; }
@media (max-width: 768px) { .stat-card { margin-bottom: 12px; } }
</style>
