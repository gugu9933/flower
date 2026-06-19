const menu = {
  list() {
    return [
      {
        backMenu: [
          {
            menu: '用户管理',
            child: [
              { menu: '用户', menuJump: '列表', tableName: 'yonghu', buttons: ['新增', '查看', '修改', '删除'] }
            ]
          },
          {
            menu: '商品管理',
            child: [
              { menu: '鲜花分类', menuJump: '列表', tableName: 'shangpinfenlei', buttons: ['新增', '查看', '修改', '删除'] },
              { menu: '鲜花信息', menuJump: '列表', tableName: 'shangpinxinxi', buttons: ['新增', '查看', '修改', '删除', '查看评论'] }
            ]
          },
          {
            menu: '花卉内容管理',
            child: [
              { menu: '花卉排名', menuJump: '列表', tableName: 'flower_rank', buttons: ['新增', '查看', '修改', '删除'] },
              { menu: '花卉科普', menuJump: '列表', tableName: 'flower_knowledge', buttons: ['新增', '查看', '修改', '删除'] }
            ]
          },
          {
            menu: '社区管理',
            child: [
              { menu: '社区帖子', menuJump: '列表', tableName: 'flower_post', buttons: ['新增', '查看', '修改', '删除', '审核通过', '驳回'] },
              { menu: '社区评论', menuJump: '列表', tableName: 'flower_comment', buttons: ['查看', '删除'] }
            ]
          },
          {
            menu: 'AI 功能管理',
            child: [
              { menu: 'AI 会话记录', menuJump: '列表', tableName: 'flower_chat_session', buttons: ['查看', '删除'] },
              { menu: 'AI 聊天消息', menuJump: '列表', tableName: 'flower_chat_message', buttons: ['查看', '删除'] },
              { menu: 'AI 生图记录', menuJump: '列表', tableName: 'flower_image_gen', buttons: ['新增', '查看', '修改', '删除'] }
            ]
          },
          {
            menu: '订单管理',
            child: [
              { menu: '待支付订单', menuJump: '列表', tableName: 'orders/待支付', buttons: ['查看', '删除'] },
              { menu: '待审核订单', menuJump: '列表', tableName: 'orders/待审核', buttons: ['查看', '审核通过', '驳回'] },
              { menu: '待发货订单', menuJump: '列表', tableName: 'orders/待发货', buttons: ['查看', '删除', '发货'] },
              { menu: '已发货订单', menuJump: '列表', tableName: 'orders/已发货', buttons: ['查看', '删除'] },
              { menu: '已完成订单', menuJump: '列表', tableName: 'orders/已完成', buttons: ['查看', '删除'] },
              { menu: '已取消订单', menuJump: '列表', tableName: 'orders/已取消', buttons: ['查看', '删除'] },
              { menu: '审核驳回订单', menuJump: '列表', tableName: 'orders/审核驳回', buttons: ['查看', '删除'] }
            ]
          },
          {
            menu: '审核管理',
            child: [
              { menu: '订单审核', menuJump: '列表', tableName: 'orders/待审核', buttons: ['查看', '审核通过', '驳回'] },
              { menu: '帖子审核', menuJump: '列表', tableName: 'flower_post', buttons: ['查看', '审核通过', '驳回'] }
            ]
          },
          {
            menu: '系统管理',
            child: [
              { menu: '公告管理', menuJump: '列表', tableName: 'news', buttons: ['新增', '查看', '修改', '删除'] },
              { menu: '客服管理', menuJump: '列表', tableName: 'chat', buttons: ['新增', '查看', '修改', '删除'] }
            ]
          }
        ],
        frontMenu: [
          {
            menu: '鲜花信息模块',
            child: [
              { menu: '鲜花信息列表', menuJump: '列表', tableName: 'shangpinxinxi', buttons: ['查看'] }
            ]
          }
        ],
        hasBackLogin: '是',
        hasBackRegister: '否',
        hasFrontLogin: '否',
        hasFrontRegister: '否',
        roleName: '管理员',
        tableName: 'users'
      },
      {
        backMenu: [
          {
            menu: '评价与收藏',
            child: [
              { menu: '鲜花评价', menuJump: '列表', tableName: 'shangpinpingjia', buttons: ['新增', '查看', '修改', '删除'] },
              { menu: '我的收藏', menuJump: '列表', tableName: 'storeup', buttons: ['查看', '删除'] }
            ]
          },
          {
            menu: '我的订单',
            child: [
              { menu: '待支付订单', menuJump: '列表', tableName: 'orders/待支付', buttons: ['查看'] },
              { menu: '待审核订单', menuJump: '列表', tableName: 'orders/待审核', buttons: ['查看'] },
              { menu: '待发货订单', menuJump: '列表', tableName: 'orders/待发货', buttons: ['查看'] },
              { menu: '已发货订单', menuJump: '列表', tableName: 'orders/已发货', buttons: ['查看', '确认收货'] },
              { menu: '已完成订单', menuJump: '列表', tableName: 'orders/已完成', buttons: ['查看'] },
              { menu: '已取消订单', menuJump: '列表', tableName: 'orders/已取消', buttons: ['查看'] },
              { menu: '审核驳回订单', menuJump: '列表', tableName: 'orders/审核驳回', buttons: ['查看'] }
            ]
          }
        ],
        frontMenu: [
          {
            menu: '鲜花信息模块',
            child: [
              { menu: '鲜花信息列表', menuJump: '列表', tableName: 'shangpinxinxi', buttons: ['查看'] }
            ]
          }
        ],
        hasBackLogin: '否',
        hasBackRegister: '否',
        hasFrontLogin: '是',
        hasFrontRegister: '是',
        roleName: '用户',
        tableName: 'yonghu'
      }
    ]
  }
}

export default menu;
