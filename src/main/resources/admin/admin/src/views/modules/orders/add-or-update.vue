<template>
  <div class="addEdit-block">
    <el-form class="detail-form-content" ref="ruleForm" :model="ruleForm" :rules="rules" label-width="90px" :style="{ backgroundColor: addEditForm.addEditBoxColor }">
      <el-row>
        <el-col :span="12">
          <el-form-item class="input" label="订单编号" prop="orderid">
            <el-input v-model="ruleForm.orderid" placeholder="订单编号" readonly></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" label="鲜花名称" prop="goodname">
            <el-input v-model="ruleForm.goodname" placeholder="鲜花名称" :readonly="type === 'info'"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item class="upload" label="鲜花图片" prop="picture" v-if="type !== 'info'">
            <file-upload tip="点击上传鲜花图片" action="file/upload" :limit="3" :multiple="true" :fileUrls="ruleForm.picture || ''" @change="pictureUploadChange"></file-upload>
          </el-form-item>
          <el-form-item v-else label="鲜花图片" prop="picture">
            <img style="margin-right:20px;" v-bind:key="index" v-for="(item,index) in (ruleForm.picture || '').split(',').filter(Boolean)" :src="item" width="100" height="100">
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" label="购买数量" prop="buynumber">
            <el-input v-model="ruleForm.buynumber" placeholder="购买数量" :readonly="type === 'info'"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" label="价格" prop="price">
            <el-input v-model="ruleForm.price" placeholder="价格" :readonly="type === 'info'"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" label="总价" prop="total">
            <el-input v-model="ruleForm.total" placeholder="总价" :readonly="type === 'info'"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item class="select" label="支付类型" prop="type" v-if="type !== 'info'">
            <el-select v-model="ruleForm.type" placeholder="请选择支付类型">
              <el-option v-for="(item, index) in typeOptions" :key="index" :label="item" :value="index + 1"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item class="input" label="支付类型" prop="type" v-else>
            <el-input :value="payTypeText(ruleForm.type)" readonly></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item class="select" label="状态" prop="status" v-if="type !== 'info'">
            <el-select v-model="ruleForm.status" placeholder="请选择状态">
              <el-option v-for="(item, index) in statusOptions" :key="index" :label="item" :value="item"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item class="input" label="状态" prop="status" v-else>
            <el-input v-model="ruleForm.status" readonly></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" label="收货地址" prop="address">
            <el-input v-model="ruleForm.address" placeholder="收货地址" :readonly="type === 'info'"></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      <el-form-item class="btn">
        <el-button v-if="type !== 'info'" type="primary" class="btn-success" @click="onSubmit">提交</el-button>
        <el-button class="btn-close" @click="back()">{{ type === 'info' ? '返回' : '取消' }}</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
<script>
import { isNumber, isIntNumer } from '@/utils/validate'
export default {
  data() {
    var validateNumber = (rule, value, callback) => {
      if (!value) callback()
      else if (!isNumber(value)) callback(new Error('请输入数字'))
      else callback()
    }
    var validateIntNumber = (rule, value, callback) => {
      if (!value) callback()
      else if (!isIntNumer(value)) callback(new Error('请输入整数'))
      else callback()
    }
    return {
      addEditForm: { addEditBoxColor: '#fff' },
      id: '',
      type: '',
      ro: { orderid: false, goodname: false, picture: false, buynumber: false, price: false, total: false, type: false, status: false, address: false },
      ruleForm: { orderid: this.getUUID(), userid: '', goodid: '', goodname: '', picture: '', buynumber: '', price: '', total: '', type: 1, status: '待支付', address: '' },
      typeOptions: ['支付宝', '微信支付', '银行卡'],
      statusOptions: ['待支付', '待审核', '待发货', '已发货', '已完成', '已取消', '审核驳回'],
      rules: {
        orderid: [{ required: true, message: '订单编号不能为空', trigger: 'blur' }],
        userid: [{ required: true, message: '用户ID不能为空', trigger: 'blur' }],
        goodid: [{ required: true, message: '鲜花ID不能为空', trigger: 'blur' }],
        buynumber: [{ required: true, message: '购买数量不能为空', trigger: 'blur' }, { validator: validateIntNumber, trigger: 'blur' }],
        price: [{ required: true, message: '价格不能为空', trigger: 'blur' }, { validator: validateNumber, trigger: 'blur' }],
        total: [{ required: true, message: '总价不能为空', trigger: 'blur' }, { validator: validateNumber, trigger: 'blur' }]
      }
    }
  },
  props: ['parent'],
  methods: {
    payTypeText(type) {
      if (type - 0 === 1) return '支付宝'
      if (type - 0 === 2) return '微信支付'
      if (type - 0 === 3) return '银行卡'
      return '未知'
    },
    init(id, type) {
      if (id) {
        this.id = id
        this.type = type
      }
      if (this.type === 'info' || this.type === 'else') this.info(id)
    },
    info(id) {
      this.$http({ url: `orders/info/${id}`, method: 'get' }).then(({ data }) => {
        if (data && data.code === 0) this.ruleForm = data.data
        else this.$message.error(data.msg)
      })
    },
    onSubmit() {
      this.$refs.ruleForm.validate((valid) => {
        if (valid) {
          this.$http({ url: `orders/${!this.ruleForm.id ? 'save' : 'update'}`, method: 'post', data: this.ruleForm }).then(({ data }) => {
            if (data && data.code === 0) {
              this.$message({ message: '操作成功', type: 'success', duration: 1500, onClose: () => {
                this.parent.showFlag = true
                this.parent.addOrUpdateFlag = false
                this.parent.ordersCrossAddOrUpdateFlag = false
                this.parent.search()
                this.parent.contentStyleChange && this.parent.contentStyleChange()
              }})
            } else {
              this.$message.error(data.msg)
            }
          })
        }
      })
    },
    getUUID() { return new Date().getTime() },
    back() {
      this.parent.showFlag = true
      this.parent.addOrUpdateFlag = false
      this.parent.ordersCrossAddOrUpdateFlag = false
      this.parent.contentStyleChange && this.parent.contentStyleChange()
    },
    pictureUploadChange(fileUrls) {
      this.ruleForm.picture = fileUrls
    }
  }
}
</script>
<style lang="scss">
.addEdit-block { margin: -10px; }
.detail-form-content { padding: 12px; }
.btn .el-button { padding: 0; }
</style>
