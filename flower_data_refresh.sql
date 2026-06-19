USE `wangshangchaoshi`;

-- Normalize image URLs to local static resources.
UPDATE `shangpinxinxi`
SET `tupian` = REPLACE(`tupian`, 'http://localhost:8080/wangshangchaoshi/', '')
WHERE `tupian` LIKE 'http://localhost:8080/wangshangchaoshi/%';

UPDATE `news`
SET `picture` = REPLACE(`picture`, 'http://localhost:8080/wangshangchaoshi/', '')
WHERE `picture` LIKE 'http://localhost:8080/wangshangchaoshi/%';

UPDATE `orders`
SET `picture` = REPLACE(`picture`, 'http://localhost:8080/wangshangchaoshi/', '')
WHERE `picture` LIKE 'http://localhost:8080/wangshangchaoshi/%';

UPDATE `cart`
SET `picture` = REPLACE(`picture`, 'http://localhost:8080/wangshangchaoshi/', '')
WHERE `picture` LIKE 'http://localhost:8080/wangshangchaoshi/%';

UPDATE `storeup`
SET `picture` = REPLACE(`picture`, 'http://localhost:8080/wangshangchaoshi/', '')
WHERE `picture` LIKE 'http://localhost:8080/wangshangchaoshi/%';

UPDATE `config`
SET `value` = REPLACE(`value`, 'http://localhost:8080/wangshangchaoshi/', '')
WHERE `value` LIKE 'http://localhost:8080/wangshangchaoshi/%';

UPDATE `yonghu`
SET `touxiang` = REPLACE(`touxiang`, 'http://localhost:8080/wangshangchaoshi/', '')
WHERE `touxiang` LIKE 'http://localhost:8080/wangshangchaoshi/%';

-- Flower knowledge records mapped to existing product IDs.
INSERT INTO `flower_knowledge`
(`id`, `flower_id`, `flower_name`, `category`, `color`, `flower_language`, `suitable_occasion`, `suitable_person`, `care_tips`, `meaning`, `season`, `price_range`, `knowledge_text`, `addtime`)
VALUES
(9001, 41, '黄色向日葵', '向日葵', '金黄', '向阳而生，坚定热烈', '毕业、祝福、探望', '同学、朋友、长辈', '浅水养护，每天换水，避免长时间暴晒。', '代表希望、坦率和前程似锦。', '夏秋', '80-150元', '向日葵花盘大、色彩明亮，适合毕业季和庆祝场景。搭配白色配花时更容易拍出层次感。', NOW()),
(9002, 42, '粉佳人', '康乃馨', '粉色', '温柔感恩，陪伴长久', '母亲节、探望、日常问候', '母亲、老师、长辈', '水位不要过高，剪去水面以下叶片，保持环境阴凉。', '象征感恩、温柔与细腻关怀。', '四季', '80-120元', '粉色康乃馨适合作为母亲节和探望类花礼，搭配百合或尤加利叶能提升整体质感。', NOW()),
(9003, 43, '西府海棠', '海棠', '粉红', '温婉美好，思念牵挂', '家居观赏、春日赠礼', '家人、朋友', '保持通风和散射光，花后及时修剪，避免盆土长期积水。', '寓意美好、相思与春日生机。', '春季', '90-130元', '海棠花枝条舒展，适合中式家居或春季布景，观赏性很强。', NOW()),
(9004, 44, '东方百合', '百合', '白色', '纯洁高雅，百年好合', '婚礼、探望、祝福', '恋人、长辈、客户', '勤换水，去花粉可延长花期，避免与成熟水果同放。', '代表纯洁、祝福和庄重。', '夏季', '90-160元', '东方百合花香浓郁，花朵硕大，适合作为礼赠主花材，也适合婚礼场景。', NOW()),
(9005, 45, '紫色紫罗兰', '紫罗兰', '紫色', '忠诚守护，安静浪漫', '纪念日、表白、家居布置', '恋人、朋友', '保持通风，控制水量，避免高温直晒。', '寓意真诚、浪漫与守护。', '春季', '90-140元', '紫罗兰色调高级，适合做偏法式或韩系花束，拍照时很容易出氛围感。', NOW()),
(9006, 46, '粉色紫罗兰', '紫罗兰', '粉色', '温柔心意，细腻喜欢', '生日、告白、纪念日', '恋人、闺蜜', '放置于通风散光处，勤换水，保持根部切口新鲜。', '象征温柔、陪伴和轻甜爱意。', '春季', '90-140元', '粉色紫罗兰适合搭配白色包装纸或奶油色系配花，整体视觉柔和。', NOW()),
(9007, 1615551151507, '帝皇郁金香', '郁金香', '混色', '优雅克制，真诚告白', '生日、纪念日、节日赠礼', '恋人、朋友、客户', '低水位养护，每天转动花瓶避免单侧弯头。', '代表优雅、祝福与真诚。', '春季', '100-180元', '郁金香有明显趋光性，插瓶后轻微弯曲属于正常现象，是很受欢迎的春季花材。', NOW()),
(9008, 1713186051399, '北方茉莉', '茉莉', '白色', '清新纯净，温柔陪伴', '日常居家、探望、送长辈', '家人、朋友、长辈', '喜光但怕暴晒，浇水见干见湿，花后补肥。', '象征纯净、温柔和清新气息。', '夏季', '50-80元', '茉莉花香清雅，非常适合放在窗边或阳台附近，能提升居家氛围。', NOW())
ON DUPLICATE KEY UPDATE
`flower_id` = VALUES(`flower_id`),
`flower_name` = VALUES(`flower_name`),
`category` = VALUES(`category`),
`color` = VALUES(`color`),
`flower_language` = VALUES(`flower_language`),
`suitable_occasion` = VALUES(`suitable_occasion`),
`suitable_person` = VALUES(`suitable_person`),
`care_tips` = VALUES(`care_tips`),
`meaning` = VALUES(`meaning`),
`season` = VALUES(`season`),
`price_range` = VALUES(`price_range`),
`knowledge_text` = VALUES(`knowledge_text`);

-- Community seed posts with valid local images.
INSERT INTO `flower_post`
(`id`, `userid`, `username`, `title`, `content`, `picture`, `category`, `view_count`, `like_count`, `comment_count`, `status`, `addtime`)
VALUES
(9101, 11, '花语小助手', '红玫瑰养护心得分享', '收到花后先醒花，再45度斜剪根部。每天换水、避开空调直吹，夏天可以早晚各换一次水，花期会稳定很多。', 'upload/post1.jpg', '养护知识', 1520, 238, 45, '已发布', '2026-06-01 10:30:00'),
(9102, 12, '向日葵小姐', '毕业季送向日葵真的太合适了', '向日葵寓意前程似锦，和毕业服一起拍照特别上镜。建议搭配浅色包装和白色配花，视觉会更清爽。', 'upload/post4.jpg', '花束分享', 986, 156, 32, '已发布', '2026-06-03 14:20:00'),
(9103, 13, '小花匠阿明', '康乃馨如何养到10天？', '康乃馨水位不要太高，水面以下的叶子全部摘掉，一定要放在阴凉通风处。这个方法对新手很友好。', 'upload/post2.jpg', '养护知识', 2345, 412, 67, '已发布', '2026-06-05 09:15:00'),
(9104, 14, '浪漫满屋', '用满天星装点卧室真的很治愈', '粉色满天星做卧室布置很柔和，晾干以后还能继续留作干花，性价比很高。', 'upload/post6.jpg', '晒单分享', 756, 128, 21, '已发布', '2026-06-07 16:45:00'),
(9105, 15, '百合控', '婚礼上选了白百合花球，效果太好了', '白百合和白玫瑰搭配出来非常干净，高级感很强，婚礼当天整体照片质感明显更好。', 'upload/post3.jpg', '花束分享', 1890, 320, 54, '已发布', '2026-06-09 11:00:00'),
(9106, 16, '花艺师Lily', '郁金香为什么会弯头？', '郁金香会朝向光源继续生长，所以插瓶后轻微弯曲是正常现象。每天转动花瓶即可改善。', 'upload/post5.jpg', '选购指南', 2103, 356, 58, '已发布', '2026-06-11 08:50:00')
ON DUPLICATE KEY UPDATE
`title` = VALUES(`title`),
`content` = VALUES(`content`),
`picture` = VALUES(`picture`),
`category` = VALUES(`category`),
`view_count` = VALUES(`view_count`),
`like_count` = VALUES(`like_count`),
`comment_count` = VALUES(`comment_count`),
`status` = VALUES(`status`),
`username` = VALUES(`username`);
