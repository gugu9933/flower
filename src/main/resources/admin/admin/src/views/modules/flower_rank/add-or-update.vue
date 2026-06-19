<template>
  <div class="addEdit-block">
    <el-form ref="ruleForm" :model="ruleForm" :rules="rules" label-width="100px" class="detail-form-content">
      <el-row>
        <el-col :span="12">
          <el-form-item label="花卉名称" prop="flowerName">
            <el-input v-model="ruleForm.flowerName" :readonly="type === 'info'"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="花卉ID" prop="flowerId">
            <el-input v-model="ruleForm.flowerId" :readonly="type === 'info'"></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="排名类型" prop="rankType">
            <el-select v-model="ruleForm.rankType" :disabled="type === 'info'" placeholder="请选择排名类型">
              <el-option v-for="item in rankTypeOptions" :key="item.value" :label="item.label" :value="item.value"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="排名位置" prop="rankPosition">
            <el-input-number v-model="ruleForm.rankPosition" :disabled="type === 'info'" :min="1"></el-input-number>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="评分" prop="score">
            <el-input-number v-model="ruleForm.score" :disabled="type === 'info'" :min="0" :max="100"></el-input-number>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="投票数" prop="voteCount">
            <el-input-number v-model="ruleForm.voteCount" :disabled="type === 'info'" :min="0"></el-input-number>
          </el-form-item>
        </el-col>
      </el-row>
      <el-form-item class="btn">
        <el-button v-if="type !== 'info'" type="primary" class="btn-success" @click="onSubmit">提交</el-button>
        <el-button class="btn-close" @click="back">{{ type === 'info' ? '返回' : '取消' }}</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
export default {
  props: ['parent'],
  data() {
    return {
      id: '',
      type: '',
      rankTypeOptions: [
        { label: '热门榜', value: 'hot' },
        { label: '本周榜', value: 'weekly' },
        { label: '新品榜', value: 'new' },
        { label: '高分榜', value: 'rating' },
        { label: '当季推荐', value: 'season' }
      ],
      ruleForm: {
        flowerName: '',
        flowerId: '',
        rankType: '',
        rankPosition: 1,
        score: 0,
        voteCount: 0
      },
      rules: {
        flowerName: [{ required: true, message: '请输入花卉名称', trigger: 'blur' }],
        rankType: [{ required: true, message: '请选择排名类型', trigger: 'change' }]
      }
    }
  },
  methods: {
    init(id, type) {
      this.id = id || ''
      this.type = type || ''
      if (id) this.info(id)
    },
    info(id) {
      this.$http({ url: `flower_rank/info/${id}`, method: 'get' }).then(({ data }) => {
        if (data && data.code === 0) this.ruleForm = data.data
        else this.$message.error(data.msg)
      })
    },
    onSubmit() {
      this.$refs.ruleForm.validate(valid => {
        if (!valid) return
        this.$http({
          url: `flower_rank/${this.ruleForm.id ? 'update' : 'save'}`,
          method: 'post',
          data: this.ruleForm
        }).then(({ data }) => {
          if (data && data.code === 0) {
            this.$message({ message: '操作成功', type: 'success', duration: 1500, onClose: () => {
              this.parent.showFlag = true
              this.parent.addOrUpdateFlag = false
              this.parent.search()
            }})
          } else {
            this.$message.error(data.msg)
          }
        })
      })
    },
    back() {
      this.parent.showFlag = true
      this.parent.addOrUpdateFlag = false
    }
  }
}
</script>
