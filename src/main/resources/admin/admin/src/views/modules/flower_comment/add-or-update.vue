<template>
  <div class="addEdit-block">
    <el-form class="detail-form-content" ref="ruleForm" :model="ruleForm" :rules="rules" label-width="80px" :style="{backgroundColor:addEditForm.addEditBoxColor}">
      <el-row>
        <el-col :span="12">
          <el-form-item class="input" label="帖子ID" prop="postId">
            <el-input v-model="ruleForm.postId" placeholder="帖子ID" readonly></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" label="用户ID" prop="userid">
            <el-input v-model="ruleForm.userid" placeholder="用户ID" readonly></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item class="input" label="用户名" prop="username">
            <el-input v-model="ruleForm.username" placeholder="用户名" readonly></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" label="评论时间" prop="addtime">
            <el-input v-model="ruleForm.addtime" placeholder="评论时间" readonly></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="24">
          <el-form-item class="textarea" label="评论内容" prop="content">
            <el-input style="min-width: 200px; max-width: 600px;" type="textarea" :rows="8" placeholder="评论内容" v-model="ruleForm.content" readonly></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      <el-form-item class="btn">
        <el-button class="btn-close" @click="back()">返回</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
<script>
export default {
  data() {
    return {
      addEditForm: {"addEditBoxColor":"#fff"},
      id: '', type: '',
      ruleForm: { postId: '', userid: '', username: '', content: '', addtime: '' },
      rules: {}
    };
  },
  props: ['parent'],
  methods: {
    init(id, type) {
      this.id = id;
      this.type = type;
      this.info(id);
    },
    info(id) {
      this.$http({ url: `flower_comment/info/${id}`, method: 'get' }).then(({ data }) => {
        if (data && data.code === 0) { this.ruleForm = data.data; } else { this.$message.error(data.msg); }
      });
    },
    back() { this.parent.showFlag = true; this.parent.addOrUpdateFlag = false; }
  }
};
</script>
<style lang="scss">
.addEdit-block { margin: -10px; }
.detail-form-content { padding: 12px; }
.btn .el-button { padding: 0; }
</style>
