const api = {
    // 客服
    chatpage:'chat/page?sort=addtime&order=desc&isreply=1',
    chatbyuseridpage: 'chat/page?sort=addtime&order=desc&userid=',
    chatsave: 'chat/save',
    // 积分订单
    orderpage: 'orders/page',
    orderdelete: 'orders/delete',
    orderinfo: 'orders/info/',
    ordersave: 'orders/save',
    orderupdate: 'orders/update',
    // 配置
    configpage: 'config/page',
    configdelete: 'config/delete',
    configinfo: 'config/info/',
    configsave: 'config/save',
    configupdate: 'config/update',
    // 花卉科普
    flowerknowledgepage: 'flower_knowledge/page',
    flowerknowledgedelete: 'flower_knowledge/delete',
    flowerknowledgeinfo: 'flower_knowledge/info/',
    flowerknowledgesave: 'flower_knowledge/save',
    flowerknowledgeupdate: 'flower_knowledge/update',
    // 社区帖子
    flowerpostpage: 'flower_post/page',
    flowerpostdelete: 'flower_post/delete',
    flowerpostinfo: 'flower_post/info/',
    flowerpostsave: 'flower_post/save',
    flowerpostupdate: 'flower_post/update',
    // 帖子评论
    flowercommentpage: 'flower_comment/page',
    flowercommentdelete: 'flower_comment/delete',
    flowercommentinfo: 'flower_comment/info/',
    flowercommentsave: 'flower_comment/save',
    flowercommentupdate: 'flower_comment/update',
    // AI会话记录
    flowerchatsessionpage: 'flower_chat_session/page',
    flowerchatsessiondelete: 'flower_chat_session/delete',
    flowerchatsessioninfo: 'flower_chat_session/info/',
    flowerchatsessionsave: 'flower_chat_session/save',
    flowerchatsessionupdate: 'flower_chat_session/update',
    // AI聊天消息
    flowerchatmessagepage: 'flower_chat_message/page',
    flowerchatmessagedelete: 'flower_chat_message/delete',
    flowerchatmessageinfo: 'flower_chat_message/info/',
    flowerchatmessagesave: 'flower_chat_message/save',
    flowerchatmessageupdate: 'flower_chat_message/update',
    // AI生图
    flowerimagegenpage: 'flower_image_gen/page',
    flowerimagegendelete: 'flower_image_gen/delete',
    flowerimagegeninfo: 'flower_image_gen/info/',
    flowerimagegensave: 'flower_image_gen/save',
    flowerimagegenupdate: 'flower_image_gen/update',
    // 排名榜
    flowerrankpage: 'flower_rank/page',
    flowerrankdelete: 'flower_rank/delete',
    flowerrankinfo: 'flower_rank/info/',
    flowerranksave: 'flower_rank/save',
    flowerrankupdate: 'flower_rank/update'

}

export default api