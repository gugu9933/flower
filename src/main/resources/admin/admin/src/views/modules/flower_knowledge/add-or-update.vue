<template>
  <div class="addEdit-block">
    <el-form ref="ruleForm" :model="ruleForm" :rules="rules" label-width="100px" class="detail-form-content">
      <el-row>
        <el-col :span="12"><el-form-item label="花卉名称" prop="flowerName"><el-input v-model="ruleForm.flowerName" :readonly="type === 'info'"></el-input></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="花卉ID" prop="flowerId"><el-input v-model="ruleForm.flowerId" :readonly="type === 'info'"></el-input></el-form-item></el-col>
      </el-row>
      <el-row>
        <el-col :span="12"><el-form-item label="分类" prop="category"><el-input v-model="ruleForm.category" :readonly="type === 'info'"></el-input></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="颜色" prop="color"><el-input v-model="ruleForm.color" :readonly="type === 'info'"></el-input></el-form-item></el-col>
      </el-row>
      <el-row>
        <el-col :span="12"><el-form-item label="花语" prop="flowerLanguage"><el-input v-model="ruleForm.flowerLanguage" :readonly="type === 'info'"></el-input></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="适用场合" prop="suitableOccasion"><el-input v-model="ruleForm.suitableOccasion" :readonly="type === 'info'"></el-input></el-form-item></el-col>
      </el-row>
      <el-row>
        <el-col :span="12"><el-form-item label="适用人群" prop="suitablePerson"><el-input v-model="ruleForm.suitablePerson" :readonly="type === 'info'"></el-input></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="季节" prop="season"><el-input v-model="ruleForm.season" :readonly="type === 'info'"></el-input></el-form-item></el-col>
      </el-row>
      <el-row>
        <el-col :span="12"><el-form-item label="价格范围" prop="priceRange"><el-input v-model="ruleForm.priceRange" :readonly="type === 'info'"></el-input></el-form-item></el-col>
      </el-row>
      <el-form-item label="养护技巧" prop="careTips"><el-input type="textarea" :rows="4" v-model="ruleForm.careTips" :readonly="type === 'info'"></el-input></el-form-item>
      <el-form-item label="花语含义" prop="meaning"><el-input type="textarea" :rows="4" v-model="ruleForm.meaning" :readonly="type === 'info'"></el-input></el-form-item>
      <el-form-item label="科普内容" prop="knowledgeText"><el-input type="textarea" :rows="6" v-model="ruleForm.knowledgeText" :readonly="type === 'info'"></el-input></el-form-item>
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
      ruleForm: {
        flowerName: '',
        flowerId: '',
        category: '',
        color: '',
        flowerLanguage: '',
        suitableOccasion: '',
        suitablePerson: '',
        careTips: '',
        meaning: '',
        season: '',
        priceRange: '',
        knowledgeText: ''
      },
      rules: {
        flowerName: [{ required: true, message: '请输入花卉名称', trigger: 'blur' }]
      }
    }
  },
  methods: {
    init(id, type) { this.id = id || ''; this.type = type || ''; if (id) this.info(id) },
    info(id) {
      this.$http({ url: `flower_knowledge/info/${id}`, method: 'get' }).then(({ data }) => {
        if (data && data.code === 0) this.ruleForm = data.data
        else this.$message.error(data.msg)
      })
    },
    onSubmit() {
      this.$refs.ruleForm.validate(valid => {
        if (!valid) return
        this.$http({ url: `flower_knowledge/${this.ruleForm.id ? 'update' : 'save'}`, method: 'post', data: this.ruleForm }).then(({ data }) => {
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
    back() { this.parent.showFlag = true; this.parent.addOrUpdateFlag = false }
  }
}
</script>
