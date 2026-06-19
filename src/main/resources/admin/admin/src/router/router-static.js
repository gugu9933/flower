import Vue from 'vue';
import VueRouter from 'vue-router';
Vue.use(VueRouter);

import Index from '@/views/index';
import Home from '@/views/home';
import Login from '@/views/login';
import NotFound from '@/views/404';
import UpdatePassword from '@/views/update-password';
import pay from '@/views/pay';
import register from '@/views/register';
import center from '@/views/center';
import news from '@/views/modules/news/list';
import shangpinpingjia from '@/views/modules/shangpinpingjia/list';
import yonghu from '@/views/modules/yonghu/list';
import shangpinfenlei from '@/views/modules/shangpinfenlei/list';
import chat from '@/views/modules/chat/list';
import discussshangpinxinxi from '@/views/modules/discussshangpinxinxi/list';
import shangpinxinxi from '@/views/modules/shangpinxinxi/list';
import orders from '@/views/modules/orders/list';
import storeup from '@/views/modules/storeup/list';
import config from '@/views/modules/config/list';
import flowerknowledge from '@/views/modules/flower_knowledge/list';
import flowerpost from '@/views/modules/flower_post/list';
import flowercomment from '@/views/modules/flower_comment/list';
import flowerchatsession from '@/views/modules/flower_chat_session/list';
import flowerchatmessage from '@/views/modules/flower_chat_message/list';
import flowerimagegen from '@/views/modules/flower_image_gen/list';
import flowerrank from '@/views/modules/flower_rank/list';

const routes = [
  {
    path: '/index',
    name: '首页',
    component: Index,
    children: [
      { path: '/', name: '工作台', component: Home, meta: { title: 'center' } },
      { path: '/updatePassword', name: '修改密码', component: UpdatePassword, meta: { title: 'updatePassword' } },
      { path: '/pay', name: '支付', component: pay, meta: { title: 'pay' } },
      { path: '/center', name: '个人信息', component: center, meta: { title: 'center' } },
      { path: '/news', name: '公告管理', component: news },
      { path: '/shangpinpingjia', name: '鲜花评价', component: shangpinpingjia },
      { path: '/yonghu', name: '用户', component: yonghu },
      { path: '/shangpinfenlei', name: '鲜花分类', component: shangpinfenlei },
      { path: '/chat', name: '客服管理', component: chat },
      { path: '/discussshangpinxinxi', name: '鲜花评论', component: discussshangpinxinxi },
      { path: '/shangpinxinxi', name: '鲜花信息', component: shangpinxinxi },
      { path: '/orders/:status', name: '订单管理', component: orders },
      { path: '/storeup', name: '我的收藏', component: storeup },
      { path: '/config', name: '轮播图管理', component: config },
      { path: '/flower_knowledge', name: '花卉科普', component: flowerknowledge },
      { path: '/flower_post', name: '社区帖子', component: flowerpost },
      { path: '/flower_comment', name: '社区评论', component: flowercomment },
      { path: '/flower_chat_session', name: 'AI 会话记录', component: flowerchatsession },
      { path: '/flower_chat_message', name: 'AI 聊天消息', component: flowerchatmessage },
      { path: '/flower_image_gen', name: 'AI 生图记录', component: flowerimagegen },
      { path: '/flower_rank', name: '花卉排名', component: flowerrank }
    ]
  },
  { path: '/login', name: 'login', component: Login, meta: { title: 'login' } },
  { path: '/register', name: 'register', component: register, meta: { title: 'register' } },
  { path: '/', name: '首页重定向', redirect: '/index' },
  { path: '*', component: NotFound }
];

const router = new VueRouter({
  mode: 'hash',
  routes
});

export default router;
