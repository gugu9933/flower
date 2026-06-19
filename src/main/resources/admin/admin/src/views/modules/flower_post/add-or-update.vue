<template>
  <div class="addEdit-block">
    <el-form class="detail-form-content" ref="ruleForm" :model="ruleForm" :rules="rules" label-width="80px" :style="{backgroundColor:addEditForm.addEditBoxColor}">
      <el-row>
        <el-col :span="12">
          <el-form-item class="input" v-if="type!='info'" label="帖子标题" prop="title">
            <el-input v-model="ruleForm.title" placeholder="帖子标题" clearable :readonly="ro.title"></el-input>
          </el-form-item>
          <div v-else><el-form-item class="input" label="帖子标题" prop="title"><el-input v-model="ruleForm.title" placeholder="帖子标题" readonly></el-input></el-form-item></div>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" v-if="type!='info'" label="用户ID" prop="userid">
            <el-input v-model="ruleForm.userid" placeholder="用户ID" clearable :readonly="ro.userid"></el-input>
          </el-form-item>
          <div v-else><el-form-item class="input" label="用户ID" prop="userid"><el-input v-model="ruleForm.userid" placeholder="用户ID" readonly></el-input></el-form-item></div>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item class="input" v-if="type!='info'" label="用户名" prop="username">
            <el-input v-model="ruleForm.username" placeholder="用户名" clearable :readonly="ro.username"></el-input>
          </el-form-item>
          <div v-else><el-form-item class="input" label="用户名" prop="username"><el-input v-model="ruleForm.username" placeholder="用户名" readonly></el-input></el-form-item></div>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" v-if="type!='info'" label="帖子类型" prop="category">
            <el-input v-model="ruleForm.category" placeholder="帖子类型" clearable :readonly="ro.category"></el-input>
          </el-form-item>
          <div v-else><el-form-item class="input" label="帖子类型" prop="category"><el-input v-model="ruleForm.category" placeholder="帖子类型" readonly></el-input></el-form-item></div>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="8">
          <el-form-item class="input" v-if="type!='info'" label="浏览量" prop="viewCount">
            <el-input-number v-model="ruleForm.viewCount" placeholder="浏览量" :readonly="ro.viewCount"></el-input-number>
          </el-form-item>
          <div v-else><el-form-item class="input" label="浏览量" prop="viewCount"><el-input v-model="ruleForm.viewCount" placeholder="浏览量" readonly></el-input></el-form-item></div>
        </el-col>
        <el-col :span="8">
          <el-form-item class="input" v-if="type!='info'" label="点赞数" prop="likeCount">
            <el-input-number v-model="ruleForm.likeCount" placeholder="点赞数" :readonly="ro.likeCount"></el-input-number>
          </el-form-item>
          <div v-else><el-form-item class="input" label="点赞数" prop="likeCount"><el-input v-model="ruleForm.likeCount" placeholder="点赞数" readonly></el-input></el-form-item></div>
        </el-col>
        <el-col :span="8">
          <el-form-item class="input" v-if="type!='info'" label="评论数" prop="commentCount">
            <el-input-number v-model="ruleForm.commentCount" placeholder="评论数" :readonly="ro.commentCount"></el-input-number>
          </el-form-item>
          <div v-else><el-form-item class="input" label="评论数" prop="commentCount"><el-input v-model="ruleForm.commentCount" placeholder="评论数" readonly></el-input></el-form-item></div>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="24">
          <el-form-item class="textarea" v-if="type!='info'" label="帖子内容" prop="content">
            <el-input style="min-width: 200px; max-width: 600px;" type="textarea" :rows="8" placeholder="帖子内容" v-model="ruleForm.content"></el-input>
          </el-form-item>
          <div v-else><el-form-item v-if="ruleForm.content" label="帖子内容" prop="content"><span>{{ruleForm.content}}</span></el-form-item></div>
        </el-col>
      </el-row>
      <el-form-item class="btn">
        <el-button v-if="type!='info'" type="primary" class="btn-success" @click="onSubmit">提交</el-button>
        <el-button v-if="type!='info'" class="btn-close" @click="back()">取消</el-button>
        <el-button v-if="type=='info'" class="btn-close" @click="back()">返回</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
<script>
export default {
  data() {
    return {
      addEditForm: {"btnSaveFontColor":"#fff","selectFontSize":"14px","btnCancelBorderColor":"#DCDFE6","inputBorderRadius":"4px","inputFontSize":"14px","textareaBgColor":"#fff","btnSaveFontSize":"14px","textareaBorderRadius":"4px","uploadBgColor":"#fff","textareaBorderStyle":"solid","btnCancelWidth":"88px","textareaHeight":"120px","dateBgColor":"#fff","btnSaveBorderRadius":"4px","uploadLableFontSize":"14px","textareaBorderWidth":"1px","inputLableColor":"#606266","addEditBoxColor":"#fff","dateIconFontSize":"14px","btnSaveBgColor":"rgba(252, 201, 51, 1)","uploadIconFontColor":"#8c939d","textareaBorderColor":"#DCDFE6","btnCancelBgColor":"rgba(220, 223, 230, 1)","selectLableColor":"#606266","btnSaveBorderStyle":"solid","dateBorderWidth":"1px","dateLableFontSize":"14px","dateBorderRadius":"4px","btnCancelBorderStyle":"solid","selectLableFontSize":"14px","selectBorderStyle":"solid","selectIconFontColor":"#C0C4CC","btnCancelHeight":"44px","inputHeight":"40px","btnCancelFontColor":"rgba(81, 81, 81, 1)","dateBorderColor":"#DCDFE6","dateIconFontColor":"#C0C4CC","uploadBorderStyle":"solid","dateBorderStyle":"solid","dateLableColor":"#606266","dateFontSize":"14px","inputBorderWidth":"1px","uploadIconFontSize":"28px","selectHeight":"40px","inputFontColor":"#606266","uploadHeight":"148px","textareaLableColor":"#606266","textareaLableFontSize":"14px","btnCancelFontSize":"14px","inputBorderStyle":"solid","btnCancelBorderRadius":"4px","inputBgColor":"#fff","inputLableFontSize":"14px","uploadLableColor":"#606266","uploadBorderRadius":"4px","btnSaveHeight":"44px","selectBgColor":"#fff","btnSaveWidth":"88px","selectIconFontSize":"14px","dateHeight":"40px","selectBorderColor":"#DCDFE6","inputBorderColor":"#DCDFE6","uploadBorderColor":"#DCDFE6","textareaFontColor":"#606266","selectBorderWidth":"1px","dateFontColor":"#606266","btnCancelBorderWidth":"0px","uploadBorderWidth":"1px","textareaFontSize":"14px","selectBorderRadius":"4px","selectFontColor":"#606266","btnSaveBorderColor":"#409EFF","btnSaveBorderWidth":"0px"},
      id: '', type: '',
      ro: { title: false, userid: false, username: false, category: false, content: false, viewCount: false, likeCount: false, commentCount: false },
      ruleForm: { title: '', userid: '', username: '', category: '', content: '', viewCount: 0, likeCount: 0, commentCount: 0 },
      rules: { title: [{ required: true, message: '帖子标题不能为空', trigger: 'blur' }] }
    };
  },
  props: ['parent'],
  created() { this.addEditStyleChange(); this.addEditUploadStyleChange(); },
  methods: {
    init(id, type) {
      if (id) { this.id = id; this.type = type; }
      if (this.type == 'info' || this.type == 'else') { this.info(id); }
    },
    info(id) {
      this.$http({ url: `flower_post/info/${id}`, method: 'get' }).then(({ data }) => {
        if (data && data.code === 0) { this.ruleForm = data.data; } else { this.$message.error(data.msg); }
      });
    },
    onSubmit() {
      this.$refs['ruleForm'].validate(valid => {
        if (valid) {
          this.$http({ url: `flower_post/${!this.ruleForm.id ? 'save' : 'update'}`, method: 'post', data: this.ruleForm }).then(({ data }) => {
            if (data && data.code === 0) {
              this.$message({ message: '操作成功', type: 'success', duration: 1500, onClose: () => {
                this.parent.showFlag = true; this.parent.addOrUpdateFlag = false; this.parent.search();
              }});
            } else { this.$message.error(data.msg); }
          });
        }
      });
    },
    back() { this.parent.showFlag = true; this.parent.addOrUpdateFlag = false; },
    addEditStyleChange() {},
    addEditUploadStyleChange() {}
  }
};
</script>
<style lang="scss">
.addEdit-block { margin: -10px; }
.detail-form-content { padding: 12px; }
.btn .el-button { padding: 0; }
</style>
