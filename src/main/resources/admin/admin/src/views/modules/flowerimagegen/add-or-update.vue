<template>
  <div class="addEdit-block">
    <el-form
      class="detail-form-content"
      ref="ruleForm"
      :model="ruleForm"
      :rules="rules"
      label-width="80px"
      :style="{backgroundColor:addEditForm.addEditBoxColor}"
    >
      <el-row>
        <el-col :span="12">
          <el-form-item class="input" v-if="type!='info'" label="用户ID" prop="userId">
            <el-input v-model="ruleForm.userId" placeholder="用户ID" clearable :readonly="ro.userId"></el-input>
          </el-form-item>
          <div v-else>
            <el-form-item class="input" label="用户ID" prop="userId">
              <el-input v-model="ruleForm.userId" placeholder="用户ID" readonly></el-input>
            </el-form-item>
          </div>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" v-if="type!='info'" label="用户名" prop="userName">
            <el-input v-model="ruleForm.userName" placeholder="用户名" clearable :readonly="ro.userName"></el-input>
          </el-form-item>
          <div v-else>
            <el-form-item class="input" label="用户名" prop="userName">
              <el-input v-model="ruleForm.userName" placeholder="用户名" readonly></el-input>
            </el-form-item>
          </div>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item class="input" v-if="type!='info'" label="提示词" prop="prompt">
            <el-input v-model="ruleForm.prompt" placeholder="提示词" clearable :readonly="ro.prompt"></el-input>
          </el-form-item>
          <div v-else>
            <el-form-item class="input" label="提示词" prop="prompt">
              <el-input v-model="ruleForm.prompt" placeholder="提示词" readonly></el-input>
            </el-form-item>
          </div>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" v-if="type!='info'" label="风格" prop="style">
            <el-input v-model="ruleForm.style" placeholder="风格" clearable :readonly="ro.style"></el-input>
          </el-form-item>
          <div v-else>
            <el-form-item class="input" label="风格" prop="style">
              <el-input v-model="ruleForm.style" placeholder="风格" readonly></el-input>
            </el-form-item>
          </div>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item class="input" v-if="type!='info'" label="图片URL" prop="imageUrl">
            <el-input v-model="ruleForm.imageUrl" placeholder="图片URL" clearable :readonly="ro.imageUrl"></el-input>
          </el-form-item>
          <div v-else>
            <el-form-item class="input" label="图片URL" prop="imageUrl">
              <el-input v-model="ruleForm.imageUrl" placeholder="图片URL" readonly></el-input>
            </el-form-item>
          </div>
        </el-col>
        <el-col :span="12">
          <el-form-item class="input" v-if="type!='info'" label="图片尺寸" prop="imageSize">
            <el-input v-model="ruleForm.imageSize" placeholder="图片尺寸" clearable :readonly="ro.imageSize"></el-input>
          </el-form-item>
          <div v-else>
            <el-form-item class="input" label="图片尺寸" prop="imageSize">
              <el-input v-model="ruleForm.imageSize" placeholder="图片尺寸" readonly></el-input>
            </el-form-item>
          </div>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item class="input" v-if="type!='info'" label="状态" prop="status">
            <el-input v-model="ruleForm.status" placeholder="状态" clearable :readonly="ro.status"></el-input>
          </el-form-item>
          <div v-else>
            <el-form-item class="input" label="状态" prop="status">
              <el-input v-model="ruleForm.status" placeholder="状态" readonly></el-input>
            </el-form-item>
          </div>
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
import { isNumber, isIntNumer, isEmail, isPhone, isMobile, isURL, checkIdCard } from "@/utils/validate";
export default {
  data() {
    return {
      addEditForm: {"btnSaveFontColor":"#fff","selectFontSize":"14px","btnCancelBorderColor":"#DCDFE6","inputBorderRadius":"4px","inputFontSize":"14px","textareaBgColor":"#fff","btnSaveFontSize":"14px","textareaBorderRadius":"4px","uploadBgColor":"#fff","textareaBorderStyle":"solid","btnCancelWidth":"88px","textareaHeight":"120px","dateBgColor":"#fff","btnSaveBorderRadius":"4px","uploadLableFontSize":"14px","textareaBorderWidth":"1px","inputLableColor":"#606266","addEditBoxColor":"#fff","dateIconFontSize":"14px","btnSaveBgColor":"rgba(252, 201, 51, 1)","uploadIconFontColor":"#8c939d","textareaBorderColor":"#DCDFE6","btnCancelBgColor":"rgba(220, 223, 230, 1)","selectLableColor":"#606266","btnSaveBorderStyle":"solid","dateBorderWidth":"1px","dateLableFontSize":"14px","dateBorderRadius":"4px","btnCancelBorderStyle":"solid","selectLableFontSize":"14px","selectBorderStyle":"solid","selectIconFontColor":"#C0C4CC","btnCancelHeight":"44px","inputHeight":"40px","btnCancelFontColor":"rgba(81, 81, 81, 1)","dateBorderColor":"#DCDFE6","dateIconFontColor":"#C0C4CC","uploadBorderStyle":"solid","dateBorderStyle":"solid","dateLableColor":"#606266","dateFontSize":"14px","inputBorderWidth":"1px","uploadIconFontSize":"28px","selectHeight":"40px","inputFontColor":"#606266","uploadHeight":"148px","textareaLableColor":"#606266","textareaLableFontSize":"14px","btnCancelFontSize":"14px","inputBorderStyle":"solid","btnCancelBorderRadius":"4px","inputBgColor":"#fff","inputLableFontSize":"14px","uploadLableColor":"#606266","uploadBorderRadius":"4px","btnSaveHeight":"44px","selectBgColor":"#fff","btnSaveWidth":"88px","selectIconFontSize":"14px","dateHeight":"40px","selectBorderColor":"#DCDFE6","inputBorderColor":"#DCDFE6","uploadBorderColor":"#DCDFE6","textareaFontColor":"#606266","selectBorderWidth":"1px","dateFontColor":"#606266","btnCancelBorderWidth":"0px","uploadBorderWidth":"1px","textareaFontSize":"14px","selectBorderRadius":"4px","selectFontColor":"#606266","btnSaveBorderColor":"#409EFF","btnSaveBorderWidth":"0px"},
      id: '',
      type: '',
      ro: {
        userId: false,
        userName: false,
        prompt: false,
        style: false,
        imageUrl: false,
        imageSize: false,
        status: false
      },
      ruleForm: {
        userId: '',
        userName: '',
        prompt: '',
        style: '',
        imageUrl: '',
        imageSize: '',
        status: ''
      },
      rules: {
        userId: [],
        userName: [
          { required: true, message: '用户名不能为空', trigger: 'blur' }
        ],
        prompt: [],
        style: [],
        imageUrl: [],
        imageSize: [],
        status: []
      }
    };
  },
  props: ["parent"],
  computed: {},
  created() {
    this.addEditStyleChange();
    this.addEditUploadStyleChange();
  },
  methods: {
    download(file) {
      window.open(`${file}`);
    },
    init(id, type) {
      if (id) {
        this.id = id;
        this.type = type;
      }
      if (this.type == 'info' || this.type == 'else') {
        this.info(id);
      } else if (this.type == 'cross') {
        var obj = this.$storage.getObj('crossObj');
        for (var o in obj) {
          if (o == 'userId') { this.ruleForm.userId = obj[o]; this.ro.userId = true; continue; }
          if (o == 'userName') { this.ruleForm.userName = obj[o]; this.ro.userName = true; continue; }
          if (o == 'prompt') { this.ruleForm.prompt = obj[o]; this.ro.prompt = true; continue; }
          if (o == 'style') { this.ruleForm.style = obj[o]; this.ro.style = true; continue; }
          if (o == 'imageUrl') { this.ruleForm.imageUrl = obj[o]; this.ro.imageUrl = true; continue; }
          if (o == 'imageSize') { this.ruleForm.imageSize = obj[o]; this.ro.imageSize = true; continue; }
          if (o == 'status') { this.ruleForm.status = obj[o]; this.ro.status = true; continue; }
        }
      }
    },
    info(id) {
      this.$http({
        url: `flowerimagegen/info/${id}`,
        method: "get"
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.ruleForm = data.data;
        } else {
          this.$message.error(data.msg);
        }
      });
    },
    onSubmit() {
      this.$refs["ruleForm"].validate(valid => {
        if (valid) {
          this.$http({
            url: `flowerimagegen/${!this.ruleForm.id ? "save" : "update"}`,
            method: "post",
            data: this.ruleForm
          }).then(({ data }) => {
            if (data && data.code === 0) {
              this.$message({
                message: "操作成功",
                type: "success",
                duration: 1500,
                onClose: () => {
                  this.parent.showFlag = true;
                  this.parent.addOrUpdateFlag = false;
                  this.parent.flowerimagegenCrossAddOrUpdateFlag = false;
                  this.parent.search();
                  this.parent.contentStyleChange();
                }
              });
            } else {
              this.$message.error(data.msg);
            }
          });
        }
      });
    },
    getUUID() {
      return new Date().getTime();
    },
    back() {
      this.parent.showFlag = true;
      this.parent.addOrUpdateFlag = false;
      this.parent.flowerimagegenCrossAddOrUpdateFlag = false;
      this.parent.contentStyleChange();
    },
    addEditStyleChange() {
      this.$nextTick(() => {
        document.querySelectorAll('.addEdit-block .input .el-input__inner').forEach(el => {
          el.style.height = this.addEditForm.inputHeight;
          el.style.color = this.addEditForm.inputFontColor;
          el.style.fontSize = this.addEditForm.inputFontSize;
          el.style.borderWidth = this.addEditForm.inputBorderWidth;
          el.style.borderStyle = this.addEditForm.inputBorderStyle;
          el.style.borderColor = this.addEditForm.inputBorderColor;
          el.style.borderRadius = this.addEditForm.inputBorderRadius;
          el.style.backgroundColor = this.addEditForm.inputBgColor;
        });
        document.querySelectorAll('.addEdit-block .input .el-form-item__label').forEach(el => {
          el.style.lineHeight = this.addEditForm.inputHeight;
          el.style.color = this.addEditForm.inputLableColor;
          el.style.fontSize = this.addEditForm.inputLableFontSize;
        });
        document.querySelectorAll('.addEdit-block .select .el-input__inner').forEach(el => {
          el.style.height = this.addEditForm.selectHeight;
          el.style.color = this.addEditForm.selectFontColor;
          el.style.fontSize = this.addEditForm.selectFontSize;
          el.style.borderWidth = this.addEditForm.selectBorderWidth;
          el.style.borderStyle = this.addEditForm.selectBorderStyle;
          el.style.borderColor = this.addEditForm.selectBorderColor;
          el.style.borderRadius = this.addEditForm.selectBorderRadius;
          el.style.backgroundColor = this.addEditForm.selectBgColor;
        });
        document.querySelectorAll('.addEdit-block .select .el-form-item__label').forEach(el => {
          el.style.lineHeight = this.addEditForm.selectHeight;
          el.style.color = this.addEditForm.selectLableColor;
          el.style.fontSize = this.addEditForm.selectLableFontSize;
        });
        document.querySelectorAll('.addEdit-block .select .el-select__caret').forEach(el => {
          el.style.color = this.addEditForm.selectIconFontColor;
          el.style.fontSize = this.addEditForm.selectIconFontSize;
        });
        document.querySelectorAll('.addEdit-block .date .el-input__inner').forEach(el => {
          el.style.height = this.addEditForm.dateHeight;
          el.style.color = this.addEditForm.dateFontColor;
          el.style.fontSize = this.addEditForm.dateFontSize;
          el.style.borderWidth = this.addEditForm.dateBorderWidth;
          el.style.borderStyle = this.addEditForm.dateBorderStyle;
          el.style.borderColor = this.addEditForm.dateBorderColor;
          el.style.borderRadius = this.addEditForm.dateBorderRadius;
          el.style.backgroundColor = this.addEditForm.dateBgColor;
        });
        document.querySelectorAll('.addEdit-block .date .el-form-item__label').forEach(el => {
          el.style.lineHeight = this.addEditForm.dateHeight;
          el.style.color = this.addEditForm.dateLableColor;
          el.style.fontSize = this.addEditForm.dateLableFontSize;
        });
        document.querySelectorAll('.addEdit-block .date .el-input__icon').forEach(el => {
          el.style.color = this.addEditForm.dateIconFontColor;
          el.style.fontSize = this.addEditForm.dateIconFontSize;
          el.style.lineHeight = this.addEditForm.dateHeight;
        });
        let iconLineHeight = parseInt(this.addEditForm.uploadHeight) - parseInt(this.addEditForm.uploadBorderWidth) * 2 + 'px';
        document.querySelectorAll('.addEdit-block .upload .el-upload--picture-card').forEach(el => {
          el.style.width = this.addEditForm.uploadHeight;
          el.style.height = this.addEditForm.uploadHeight;
          el.style.borderWidth = this.addEditForm.uploadBorderWidth;
          el.style.borderStyle = this.addEditForm.uploadBorderStyle;
          el.style.borderColor = this.addEditForm.uploadBorderColor;
          el.style.borderRadius = this.addEditForm.uploadBorderRadius;
          el.style.backgroundColor = this.addEditForm.uploadBgColor;
        });
        document.querySelectorAll('.addEdit-block .upload .el-form-item__label').forEach(el => {
          el.style.lineHeight = this.addEditForm.uploadHeight;
          el.style.color = this.addEditForm.uploadLableColor;
          el.style.fontSize = this.addEditForm.uploadLableFontSize;
        });
        document.querySelectorAll('.addEdit-block .upload .el-icon-plus').forEach(el => {
          el.style.color = this.addEditForm.uploadIconFontColor;
          el.style.fontSize = this.addEditForm.uploadIconFontSize;
          el.style.lineHeight = iconLineHeight;
          el.style.display = 'block';
        });
        document.querySelectorAll('.addEdit-block .textarea .el-textarea__inner').forEach(el => {
          el.style.height = this.addEditForm.textareaHeight;
          el.style.color = this.addEditForm.textareaFontColor;
          el.style.fontSize = this.addEditForm.textareaFontSize;
          el.style.borderWidth = this.addEditForm.textareaBorderWidth;
          el.style.borderStyle = this.addEditForm.textareaBorderStyle;
          el.style.borderColor = this.addEditForm.textareaBorderColor;
          el.style.borderRadius = this.addEditForm.textareaBorderRadius;
          el.style.backgroundColor = this.addEditForm.textareaBgColor;
        });
        document.querySelectorAll('.addEdit-block .textarea .el-form-item__label').forEach(el => {
          el.style.color = this.addEditForm.textareaLableColor;
          el.style.fontSize = this.addEditForm.textareaLableFontSize;
        });
        document.querySelectorAll('.addEdit-block .btn .btn-success').forEach(el => {
          el.style.width = this.addEditForm.btnSaveWidth;
          el.style.height = this.addEditForm.btnSaveHeight;
          el.style.color = this.addEditForm.btnSaveFontColor;
          el.style.fontSize = this.addEditForm.btnSaveFontSize;
          el.style.borderWidth = this.addEditForm.btnSaveBorderWidth;
          el.style.borderStyle = this.addEditForm.btnSaveBorderStyle;
          el.style.borderColor = this.addEditForm.btnSaveBorderColor;
          el.style.borderRadius = this.addEditForm.btnSaveBorderRadius;
          el.style.backgroundColor = this.addEditForm.btnSaveBgColor;
        });
        document.querySelectorAll('.addEdit-block .btn .btn-close').forEach(el => {
          el.style.width = this.addEditForm.btnCancelWidth;
          el.style.height = this.addEditForm.btnCancelHeight;
          el.style.color = this.addEditForm.btnCancelFontColor;
          el.style.fontSize = this.addEditForm.btnCancelFontSize;
          el.style.borderWidth = this.addEditForm.btnCancelBorderWidth;
          el.style.borderStyle = this.addEditForm.btnCancelBorderStyle;
          el.style.borderColor = this.addEditForm.btnCancelBorderColor;
          el.style.borderRadius = this.addEditForm.btnCancelBorderRadius;
          el.style.backgroundColor = this.addEditForm.btnCancelBgColor;
        });
      });
    },
    addEditUploadStyleChange() {
      this.$nextTick(() => {
        document.querySelectorAll('.addEdit-block .upload .el-upload-list--picture-card .el-upload-list__item').forEach(el => {
          el.style.width = this.addEditForm.uploadHeight;
          el.style.height = this.addEditForm.uploadHeight;
          el.style.borderWidth = this.addEditForm.uploadBorderWidth;
          el.style.borderStyle = this.addEditForm.uploadBorderStyle;
          el.style.borderColor = this.addEditForm.uploadBorderColor;
          el.style.borderRadius = this.addEditForm.uploadBorderRadius;
          el.style.backgroundColor = this.addEditForm.uploadBgColor;
        });
      });
    }
  }
};
</script>
<style lang="scss">
.editor { height: 500px; }
.editor ::v-deep .ql-container { height: 310px; }
.amap-wrapper { width: 100%; height: 500px; }
.search-box { position: absolute; }
.addEdit-block { margin: -10px; }
.detail-form-content { padding: 12px; }
.btn .el-button { padding: 0; }
</style>