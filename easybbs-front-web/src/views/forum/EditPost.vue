<template>
  <div class="edit-post">
    <el-form
      :model="formData"
      :rules="rules"
      ref="formDataRef"
      class="post-panel"
      label-width="60px"
    >
      <div class="post-editor">
        <el-card :body-style="{ padding: '5px' }">
          <template #header>
            <div class="post-editor-title">
              <span>正文</span>
              <div class="change-editor-type">
                <span class="ai-tools">
                  <el-button size="small" type="primary" plain @click="polishContent" :loading="polishLoading">
                    <span class="iconfont icon-change"></span> AI润色
                  </el-button>
                </span>
                <span class="iconfont icon-change" @click="changeEditor">
                  切换为{{
                    editorType == 0 ? "markdown编辑器" : "富文本编辑器"
                  }}
                </span>
              </div>
            </div>
          </template>
          
          <el-form-item prop="content" label-width="0">
            <EditorHtml
              :height="htmlEditorHeight"
              v-if="editorType == 0"
              v-model="formData.content"
            ></EditorHtml>
            <EditorMarkdown
              :height="markdownHeight"
              v-if="editorType == 1"
              v-model="formData.markdownContent"
              @htmlContent="setHtmlContent"
            >
            </EditorMarkdown>
          </el-form-item>
        </el-card>
      </div>
      <div class="post-setting">
        <el-card :body-style="{ padding: '5px' }">
          <template #header>
            <span>设置</span>
          </template>
          <div class="setting-inner">
            
            <el-form-item label="标题" prop="title">
              <el-input
                clearable
                :maxlength="150"
                placeholder="提示信息"
                v-model="formData.title"
              ></el-input>
            </el-form-item>
            <el-form-item label="板块" prop="boardIds">
              <el-cascader
                placeholder="请选择板块"
                :options="boardList"
                :props="boardProps"
                clearable
                v-model="formData.boardIds"
                :style="{ width: '100%' }"
              />
            </el-form-item>
            <el-form-item label="封面" prop="cover">
              <div class="cover-wrapper">
                <CoverUpload v-model="formData.cover"></CoverUpload>
                <el-button size="small" type="warning" plain @click="generateCoverHandler" :loading="coverLoading" class="ai-btn-cover">
                  <span class="iconfont icon-image"></span> AI生成封面
                </el-button>
              </div>
            </el-form-item>
            
            <el-form-item label="摘要" prop="summary">
              <div class="summary-wrapper">
                <el-input
                  clearable
                  placeholder="提示信息"
                  type="textarea"
                  :rows="5"
                  :maxlength="200"
                  resize="none"
                  show-word-limit
                  v-model="formData.summary"
                ></el-input>
                <el-button size="small" type="success" plain @click="generateSummaryHandler" :loading="summaryLoading" class="ai-btn">
                  <span class="iconfont icon-change"></span> AI生成
                </el-button>
              </div>
            </el-form-item>
            <el-form-item label="附件" prop="cover">
              <AttachmentSelector
                v-model="formData.attachment"
              ></AttachmentSelector>
            </el-form-item>
            
            <el-form-item
              label="积分"
              prop="integral"
              v-if="formData.attachment"
            >
              <el-input
                clearable
                placeholder="请输入积分"
                v-model="formData.integral"
              ></el-input>
              <span class="tips">附件下载积分，0表示无需积分下载</span>
            </el-form-item>
            
            <el-form-item label="" prop="">
              <el-button
                type="primary"
                :style="{ width: '100%' }"
                @click="postHandler"
                >保存</el-button
              >
            </el-form-item>
          </div>
        </el-card>
      </div>
    </el-form>
  </div>
</template>

<script setup>
import { ref, reactive, getCurrentInstance, watch, nextTick } from "vue";
import { useRouter, useRoute } from "vue-router";
import { ElMessageBox } from "element-plus";

const { proxy } = getCurrentInstance();
const router = useRouter();
const route = useRoute();

const markdownHeight = window.innerHeight - 80 - 60;
const htmlEditorHeight = window.innerHeight - 80 - 140;

const api = {
  loadBoard: "/forum/loadBoard4Post",
  postArticle: "/forum/postArticle",
  articleDetail4Update: "/forum/articleDetail4Update",
  updateArticle: "/forum/updateArticle",
  polishArticle: "/forum/polishArticle",
  generateSummary: "/forum/generateSummary",
  generateCover: "/forum/generateCover",
};

const articleId = ref(null);
const getArticleDetail = () => {
  nextTick(async () => {
    formDataRef.value.resetFields();
    if (articleId.value) {
      
      let result = await proxy.Request({
        url: api.articleDetail4Update,
        params: {
          articleId: articleId.value,
        },
        showError: false,
        errorCallback: (response) => {
          ElMessageBox.alert(response.info, "错误", {
            "show-close": false,
            callback: (action) => {
              router.go(-1);
            },
          });
        },
      });
      if (!result) {
        return;
      }
      let articleInfo = result.data.forumArticle;
      
      editorType.value = articleInfo.editorType;
      
      articleInfo.boardIds = [];
      articleInfo.boardIds.push(articleInfo.pBoardId);
      if (articleInfo.boardId != null && articleInfo.boardId != 0) {
        articleInfo.boardIds.push(articleInfo.boardId);
      }
      
      if (articleInfo.cover) {
        articleInfo.cover = { imageUrl: articleInfo.cover };
      }
      
      if (result.data.attachment) {
        articleInfo.attachment = {
          name: result.data.attachment.fileName,
        };
        articleInfo.integral = result.data.attachment.integral;
      }
      formData.value = articleInfo;
    } else {
      formData.value = {};
      editorType.value = proxy.VueCookies.get("editorType") || 0;
    }
  });
};

const setHtmlContent = (htmlContent) => {
  formData.value.content = htmlContent;
};

watch(
  () => route,
  (newVal, oldVal) => {
    if (
      newVal.path.indexOf("/editPost") != -1 ||
      newVal.path.indexOf("/newPost") != -1
    ) {
      articleId.value = newVal.params.articleId;
      getArticleDetail();
    }
  },
  { immediate: true, deep: true }
);

const formData = ref({});
const formDataRef = ref();
const rules = {
  title: [{ required: true, message: "请输入标题" }],
  boardIds: [{ required: true, message: "请选择板块" }],
  content: [{ required: true, message: "请输入正文" }],
  integral: [
    { required: true, message: "请输入下载所需积分" },
    { validator: proxy.Verify.number, message: "积分只能是数字" },
  ],
};


const postHandler = () => {
  formDataRef.value.validate(async (valid) => {
    if (!valid) {
      return;
    }
    let params = {};
    Object.assign(params, formData.value);
    
    if (params.boardIds.length == 1) {
      params.pBoardId = params.boardIds[0];
    } else if (params.boardIds.length == 2) {
      params.pBoardId = params.boardIds[0];
      params.boardId = params.boardIds[1];
    }
    delete params.boardIds;
    
    params.editorType = editorType.value;
    
    const contentText = params.content.replace(/<(?!img).*?>/g, "");
    if (contentText == "") {
      proxy.message.warning("正文不能为空");
      return;
    }
    if (params.attachment != null) {
      params.attachmentType == 1;
    } else {
      params.attachmentType = 0;
    }

    
    if (!(params.cover instanceof File)) {
      delete params.cover;
    }
    
    if (!(params.attachment instanceof File)) {
      delete params.attachment;
    }

    let result = await proxy.Request({
      url: params.articleId ? api.updateArticle : api.postArticle,
      params: params,
    });
    if (!result) {
      return;
    }
    proxy.Message.success("保存成功");
    router.push(`/post/${result.data}`);
  });
};


const boardProps = {
  multiple: false,
  checkStrictly: true,
  value: "boardId",
  label: "boardName",
};
const boardList = ref([]);
const loadBardList = async () => {
  let result = await proxy.Request({
    url: api.loadBoard,
  });
  if (!result) {
    return;
  }
  boardList.value = result.data;
};
loadBardList();


const editorType = ref(null);
const changeEditor = () => {
  proxy.Confirm("切换编辑器会清空正在编辑的内容，确定要切换吗？", () => {
    editorType.value = editorType.value == 0 ? 1 : 0;
    formData.value.content = "";
    formData.value.markdownContent = "";
    proxy.VueCookies.set("editorType", editorType.value, -1);
  });
};

const polishLoading = ref(false);
const summaryLoading = ref(false);
const coverLoading = ref(false);

const polishContent = async () => {
  const content = formData.value.content || formData.value.markdownContent;
  if (!content || content.replace(/<[^>]*>/g, '').trim() === '') {
    proxy.Message.warning('请先输入正文内容');
    return;
  }
  polishLoading.value = true;
  try {
    const result = await proxy.Request({
      url: api.polishArticle,
      params: { content: content, style: 'professional' },
      timeout: 600000,
      showLoading: false,
    });
    if (result && result.data && result.data.polishedContent) {
      formData.value.content = result.data.polishedContent;
      formData.value.markdownContent = result.data.polishedContent;
      proxy.Message.success('AI润色完成');
    }
  } finally {
    polishLoading.value = false;
  }
};

const generateSummaryHandler = async () => {
  const content = formData.value.content || formData.value.markdownContent;
  if (!content || content.replace(/<[^>]*>/g, '').trim() === '') {
    proxy.Message.warning('请先输入正文内容');
    return;
  }
  summaryLoading.value = true;
  try {
    const result = await proxy.Request({
      url: api.generateSummary,
      params: { content: content },
      timeout: 600000,
      showLoading: false,
    });
    if (result && result.data && result.data.summary) {
      formData.value.summary = result.data.summary;
      proxy.Message.success('AI摘要生成成功');
    }
  } finally {
    summaryLoading.value = false;
  }
};

const generateCoverHandler = async () => {
  const title = formData.value.title;
  if (!title) {
    proxy.Message.warning('请先输入文章标题');
    return;
  }
  const content = formData.value.content || formData.value.markdownContent;
  if (!content || content.replace(/<[^>]*>/g, '').trim() === '') {
    proxy.Message.warning('请先输入正文内容');
    return;
  }
  coverLoading.value = true;
  try {
    const result = await proxy.Request({
      url: api.generateCover,
      params: { title: title, content: content },
      timeout: 600000,
      showLoading: false,
    });
    if (result && result.data && result.data.imageUrl) {
      formData.value.cover = { imageUrl: result.data.imageUrl };
      proxy.Message.success('AI封面生成成功');
    }
  } finally {
    coverLoading.value = false;
  }
};
</script>

<style lang="scss">
.edit-post {
  .post-panel {
    display: flex;
    .el-card__header {
      padding: 10px;
    }
    .post-editor {
      flex: 1;
      .post-editor-title {
  display: flex;
  justify-content: space-between;
  align-items: center;
  .change-editor-type {
    display: flex;
    align-items: center;
    gap: 10px;
    .ai-tools {
      display: flex;
    }
    .iconfont {
      cursor: pointer;
      color: var(--link);
      font-size: 14px;
    }
  }
}
    }
    .post-setting {
      margin-left: 10px;
      width: 450px;
      .setting-inner {
        max-height: calc(100vh - 120px);
        overflow: auto;
        .el-form-item {
          align-items: flex-start;
        }
        .summary-wrapper {
          width: 100%;
          position: relative;
          .ai-btn {
            position: absolute;
            right: 10px;
            bottom: 10px;
            z-index: 1;
          }
        }
        .cover-wrapper {
          display: flex;
          align-items: center;
          gap: 10px;
          .ai-btn-cover {
            margin-top: 10px;
          }
        }
      }
      .tips {
        color: #797979;
        font-size: 13px;
      }
    }
  }
}
</style>