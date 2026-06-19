/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 50735
 Source Host           : localhost:3306
 Source Schema         : wangshangchaoshi

 Target Server Type    : MySQL
 Target Server Version : 50735
 File Encoding         : 65001

 Date: 16/04/2024 20:32:18
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for address
-- ----------------------------
DROP TABLE IF EXISTS `address`;
CREATE TABLE `address`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `address` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '地址',
  `name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '收货人',
  `phone` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '电话',
  `isdefault` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '是否默认地址[是/否]',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1615000734922 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '地址' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of address
-- ----------------------------
INSERT INTO `address` VALUES (1, '2021-03-13 15:59:12', 1, '宇宙银河系金星1号', '金某', '13823888881', '是');
INSERT INTO `address` VALUES (2, '2021-03-13 15:59:12', 2, '宇宙银河系木星1号', '木某', '13823888882', '是');
INSERT INTO `address` VALUES (3, '2021-03-13 15:59:12', 3, '宇宙银河系水星1号', '水某', '13823888883', '是');
INSERT INTO `address` VALUES (4, '2021-03-13 15:59:12', 4, '宇宙银河系火星1号', '火某', '13823888884', '是');
INSERT INTO `address` VALUES (5, '2021-03-13 15:59:12', 5, '宇宙银河系土星1号', '土某', '13823888885', '是');
INSERT INTO `address` VALUES (6, '2021-03-13 15:59:12', 6, '宇宙银河系月球1号', '月某', '13823888886', '是');
INSERT INTO `address` VALUES (1615000734921, '2021-03-06 11:18:53', 11, '陕西省安康市旬阳市小河镇闫家坪', '联系人1', '12312312312', '是');

-- ----------------------------
-- Table structure for cart
-- ----------------------------
DROP TABLE IF EXISTS `cart`;
CREATE TABLE `cart`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `tablename` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'shangpinxinxi' COMMENT '商品表名',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `goodid` bigint(20) NOT NULL COMMENT '商品id',
  `goodname` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商品名称',
  `picture` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `buynumber` int(11) NOT NULL COMMENT '购买数量',
  `price` float NULL DEFAULT NULL COMMENT '单价',
  `discountprice` float NULL DEFAULT NULL COMMENT '会员价',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1713182000112 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '购物车表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cart
-- ----------------------------
INSERT INTO `cart` VALUES (1713182000111, '2024-04-15 19:53:19', 'shangpinxinxi', 11, 43, '西府海棠', 'http://localhost:8080/wangshangchaoshi/upload/1713152993455.jpg', 1, 99.9, 0);

-- ----------------------------
-- Table structure for chat
-- ----------------------------
DROP TABLE IF EXISTS `chat`;
CREATE TABLE `chat`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `adminid` bigint(20) NULL DEFAULT NULL COMMENT '管理员id',
  `ask` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '提问',
  `reply` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '回复',
  `isreply` int(11) NULL DEFAULT NULL COMMENT '是否回复',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1713155937212 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '客服聊天表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chat
-- ----------------------------
INSERT INTO `chat` VALUES (61, '2021-03-13 15:59:12', 1, 1, '提问1', '回复1', 0);
INSERT INTO `chat` VALUES (62, '2021-03-13 15:59:12', 2, 2, '提问2', '回复2', 2);
INSERT INTO `chat` VALUES (63, '2021-03-13 15:59:12', 3, 3, '提问3', '回复3', 3);
INSERT INTO `chat` VALUES (64, '2021-03-13 15:59:12', 4, 4, '提问4', '回复4', 4);
INSERT INTO `chat` VALUES (65, '2021-03-13 15:59:12', 5, 5, '提问5', '回复5', 5);
INSERT INTO `chat` VALUES (66, '2021-03-13 15:59:12', 6, 6, '提问6', '回复6', 6);
INSERT INTO `chat` VALUES (1615551500494, '2021-03-12 20:18:20', 11, NULL, '123123', NULL, 0);
INSERT INTO `chat` VALUES (1615551511515, '2021-03-12 20:18:30', 11, NULL, '这里可以和客服进行投书', NULL, 0);
INSERT INTO `chat` VALUES (1615551539376, '2021-03-12 20:18:58', 1, 1, NULL, '213231', NULL);
INSERT INTO `chat` VALUES (1615551539554, '2021-03-12 20:18:58', 1, 1, NULL, '213231', 0);
INSERT INTO `chat` VALUES (1615551545730, '2021-03-12 20:19:05', 11, 1, NULL, '213132132', 0);
INSERT INTO `chat` VALUES (1615551545806, '2021-03-12 20:19:05', 11, 1, NULL, '213132132', 0);
INSERT INTO `chat` VALUES (1615551546125, '2021-03-12 20:19:05', 11, 1, NULL, '213132132', 0);
INSERT INTO `chat` VALUES (1713155894840, '2024-04-15 12:38:14', 11, NULL, '你好', NULL, 0);
INSERT INTO `chat` VALUES (1713155923706, '2024-04-15 12:38:42', 11, NULL, '你好', NULL, 0);
INSERT INTO `chat` VALUES (1713155937211, '2024-04-15 12:38:56', 11, 1, NULL, 'nihao1', NULL);

-- ----------------------------
-- Table structure for config
-- ----------------------------
DROP TABLE IF EXISTS `config`;
CREATE TABLE `config`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '配置参数名称',
  `value` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '配置参数值',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '配置文件' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of config
-- ----------------------------
INSERT INTO `config` VALUES (1, 'picture1', 'http://localhost:8080/wangshangchaoshi/upload/1615036302134.jpg');
INSERT INTO `config` VALUES (2, 'picture2', 'http://localhost:8080/wangshangchaoshi/upload/1615036308980.jpg');
INSERT INTO `config` VALUES (3, 'picture3', 'http://localhost:8080/wangshangchaoshi/upload/1615036314868.jpg');
INSERT INTO `config` VALUES (6, 'homepage', 'http://localhost:8080/wangshangchaoshi/upload/1615036321972.jpg');

-- ----------------------------
-- Table structure for discussshangpinxinxi
-- ----------------------------
DROP TABLE IF EXISTS `discussshangpinxinxi`;
CREATE TABLE `discussshangpinxinxi`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `content` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '评论内容',
  `reply` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '回复内容',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1713159629086 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '商品信息评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of discussshangpinxinxi
-- ----------------------------
INSERT INTO `discussshangpinxinxi` VALUES (121, '2021-03-13 15:59:12', 1, 1, '评论内容1', '回复内容1');
INSERT INTO `discussshangpinxinxi` VALUES (122, '2021-03-13 15:59:12', 2, 2, '评论内容2', '回复内容2');
INSERT INTO `discussshangpinxinxi` VALUES (123, '2021-03-13 15:59:12', 3, 3, '评论内容3', '回复内容3');
INSERT INTO `discussshangpinxinxi` VALUES (124, '2021-03-13 15:59:12', 4, 4, '评论内容4', '回复内容4');
INSERT INTO `discussshangpinxinxi` VALUES (125, '2021-03-13 15:59:12', 5, 5, '评论内容5', '回复内容5');
INSERT INTO `discussshangpinxinxi` VALUES (126, '2021-03-13 15:59:12', 6, 6, '评论内容6', '回复内容6');
INSERT INTO `discussshangpinxinxi` VALUES (1615551314339, '2021-03-12 20:15:13', 1615551151507, 11, '买了几次挺不错的', NULL);
INSERT INTO `discussshangpinxinxi` VALUES (1713153680908, '2024-04-15 12:01:20', 44, 11, '很好', NULL);
INSERT INTO `discussshangpinxinxi` VALUES (1713159629085, '2024-04-15 13:40:28', 42, 11, '99999999', NULL);

-- ----------------------------
-- Table structure for news
-- ----------------------------
DROP TABLE IF EXISTS `news`;
CREATE TABLE `news`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '标题',
  `introduction` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '简介',
  `picture` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '图片',
  `content` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '内容',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 115 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '商品资讯' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of news
-- ----------------------------
INSERT INTO `news` VALUES (111, '2021-03-13 15:59:12', '标题1', '简介1', 'http://localhost:8080/wangshangchaoshi/upload/1615036500334.jpg', '<p>内容1</p>');
INSERT INTO `news` VALUES (112, '2021-03-13 15:59:12', '标题2', '简介2', 'http://localhost:8080/wangshangchaoshi/upload/1615036508609.jpg', '<p>内容2</p>');
INSERT INTO `news` VALUES (113, '2021-03-13 15:59:12', '标题3', '简介3', 'http://localhost:8080/wangshangchaoshi/upload/1615036516431.jpg', '<p>内容3</p>');
INSERT INTO `news` VALUES (114, '2021-03-13 15:59:12', '标题4', '简介4', 'http://localhost:8080/wangshangchaoshi/upload/1615036522325.jpg', '<p>内容4</p>');

-- ----------------------------
-- Table structure for orders
-- ----------------------------
DROP TABLE IF EXISTS `orders`;
CREATE TABLE `orders`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `orderid` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
  `tablename` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'shangpinxinxi' COMMENT '商品表名',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `goodid` bigint(20) NOT NULL COMMENT '商品id',
  `goodname` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商品名称',
  `picture` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商品图片',
  `buynumber` int(11) NOT NULL COMMENT '购买数量',
  `price` float NOT NULL DEFAULT 0 COMMENT '价格/积分',
  `total` float NOT NULL DEFAULT 0 COMMENT '总价格/总积分',
  `type` int(11) NULL DEFAULT 1 COMMENT '支付类型',
  `status` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '状态',
  `address` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '地址',
  `overtime` date NULL DEFAULT NULL COMMENT '订单结束时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `orderid`(`orderid`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1713270670533 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '订单' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of orders
-- ----------------------------
INSERT INTO `orders` VALUES (1713253901394, '2024-04-16 15:51:41', '20244161551415337260', 'shangpinxinxi', 11, 1713186051399, '北方茉莉', 'http://localhost:8080/wangshangchaoshi/upload/1713186031071.jpg', 2, 59.9, 119.8, 1, '已完成', '陕西省安康市旬阳市小河镇闫家坪', '2024-04-16');
INSERT INTO `orders` VALUES (1713270670532, '2024-04-16 20:31:09', '20244162031974697183', 'shangpinxinxi', 11, 1713229421495, '的撒旦', 'http://localhost:8080/wangshangchaoshi/upload/1713229409043.webp', 1, 45, 45, 1, '已支付', '陕西省安康市旬阳市小河镇闫家坪', NULL);

-- ----------------------------
-- Table structure for shangpinfenlei
-- ----------------------------
DROP TABLE IF EXISTS `shangpinfenlei`;
CREATE TABLE `shangpinfenlei`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shangpinfenlei` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '商品分类',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `shangpinfenlei`(`shangpinfenlei`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1615551113089 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '商品分类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shangpinfenlei
-- ----------------------------
INSERT INTO `shangpinfenlei` VALUES (21, '2021-03-13 15:59:12', '百合');
INSERT INTO `shangpinfenlei` VALUES (22, '2021-03-13 15:59:12', '郁金香');
INSERT INTO `shangpinfenlei` VALUES (23, '2021-03-13 15:59:12', '康乃馨');
INSERT INTO `shangpinfenlei` VALUES (24, '2021-03-13 15:59:12', '向日葵');
INSERT INTO `shangpinfenlei` VALUES (25, '2021-03-13 15:59:12', '紫罗兰');
INSERT INTO `shangpinfenlei` VALUES (26, '2021-03-13 15:59:12', '茉莉');
INSERT INTO `shangpinfenlei` VALUES (1615551113088, '2021-03-12 20:11:52', '海棠');

-- ----------------------------
-- Table structure for shangpinxinxi
-- ----------------------------
DROP TABLE IF EXISTS `shangpinxinxi`;
CREATE TABLE `shangpinxinxi`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shangpinmingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '商品名称',
  `shangpinfenlei` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '商品分类',
  `tupian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `savescolume` int(11) UNSIGNED NULL DEFAULT 0 COMMENT '销售量',
  `shangpinxiangqing` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '商品详情',
  `price` float NOT NULL COMMENT '价格',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1713229421496 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '商品信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shangpinxinxi
-- ----------------------------
INSERT INTO `shangpinxinxi` VALUES (41, '2021-03-13 15:59:12', '黄色向日葵', '向日葵', 'http://localhost:8080/wangshangchaoshi/upload/1713150093036.webp', 15, '非常可以', 99.9);
INSERT INTO `shangpinxinxi` VALUES (42, '2021-03-13 15:59:12', '粉佳人', '康乃馨', 'http://localhost:8080/wangshangchaoshi/upload/1713152974195.webp', 14, '推荐购买', 99.9);
INSERT INTO `shangpinxinxi` VALUES (43, '2021-03-13 15:59:12', '西府海棠', '海棠', 'http://localhost:8080/wangshangchaoshi/upload/1713152993455.jpg', 101, '值得购买', 99.9);
INSERT INTO `shangpinxinxi` VALUES (44, '2021-03-13 15:59:12', '东方百合', '百合', 'http://localhost:8080/wangshangchaoshi/upload/1713153004020.webp', 78, '可以购买', 99.9);
INSERT INTO `shangpinxinxi` VALUES (45, '2021-03-13 15:59:12', '紫色紫罗兰', '紫罗兰', 'http://localhost:8080/wangshangchaoshi/upload/1713153015283.webp', 86, '商品详情5', 99.9);
INSERT INTO `shangpinxinxi` VALUES (46, '2021-03-13 15:59:12', '粉色紫罗兰', '紫罗兰', 'http://localhost:8080/wangshangchaoshi/upload/1713153025989.webp', 28, '商品详情6', 99.9);
INSERT INTO `shangpinxinxi` VALUES (1615551151507, '2021-03-12 20:12:30', '帝皇郁金香', '郁金香', 'http://localhost:8080/wangshangchaoshi/upload/1713153036289.webp', 30, '详情信息', 112);
INSERT INTO `shangpinxinxi` VALUES (1713186051399, '2024-04-15 21:00:50', '北方茉莉', '茉莉', 'http://localhost:8080/wangshangchaoshi/upload/1713186031071.jpg', 5, '北方茉莉，真的好看', 59.9);
INSERT INTO `shangpinxinxi` VALUES (1713186223035, '2024-04-15 21:03:42', '笔尖茉莉', '茉莉', 'http://localhost:8080/wangshangchaoshi/upload/1713186207844.jpg', 2, '笔尖茉莉，魅力人生', 69.9);
INSERT INTO `shangpinxinxi` VALUES (1713186320034, '2024-04-15 21:05:19', '宝珠茉莉', '茉莉', 'http://localhost:8080/wangshangchaoshi/upload/1713186293370.jpg', 5, '宝珠茉莉，像宝珠一样珍贵', 79.9);
INSERT INTO `shangpinxinxi` VALUES (1713229421495, '2024-04-16 09:03:41', '的撒旦', '郁金香', 'http://localhost:8080/wangshangchaoshi/upload/1713229409043.webp', 3, '值得购买', 45);

-- ----------------------------
-- Table structure for storeup
-- ----------------------------
DROP TABLE IF EXISTS `storeup`;
CREATE TABLE `storeup`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `refid` bigint(20) NULL DEFAULT NULL COMMENT '收藏id',
  `tablename` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '表名',
  `name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '收藏名称',
  `picture` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '收藏图片',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1713167281290 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '收藏表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of storeup
-- ----------------------------
INSERT INTO `storeup` VALUES (1713159692600, '2024-04-15 13:41:32', 11, 42, 'shangpinxinxi', '粉佳人', 'http://localhost:8080/wangshangchaoshi/upload/1713152974195.webp');
INSERT INTO `storeup` VALUES (1713159725831, '2024-04-15 13:42:04', 11, 44, 'shangpinxinxi', '东方百合', 'http://localhost:8080/wangshangchaoshi/upload/1713153004020.webp');
INSERT INTO `storeup` VALUES (1713159915405, '2024-04-15 13:45:38', 11, 45, 'shangpinxinxi', '紫色紫罗兰', 'http://localhost:8080/wangshangchaoshi/upload/1713153015283.webp');
INSERT INTO `storeup` VALUES (1713167125302, '2024-04-15 15:45:24', 11, 41, 'shangpinxinxi', '黄色向日葵', 'http://localhost:8080/wangshangchaoshi/upload/1713150093036.webp');
INSERT INTO `storeup` VALUES (1713167281289, '2024-04-15 15:48:01', 11, 43, 'shangpinxinxi', '西府海棠', 'http://localhost:8080/wangshangchaoshi/upload/1713152993455.jpg');

-- ----------------------------
-- Table structure for token
-- ----------------------------
DROP TABLE IF EXISTS `token`;
CREATE TABLE `token`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `tablename` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '表名',
  `role` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色',
  `token` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'token表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of token
-- ----------------------------
INSERT INTO `token` VALUES (1, 11, '用户1', 'yonghu', '用户', 'rarlspij9gqwvmgdhzq3e2zink52sdyu', '2021-03-13 16:04:27', '2024-04-16 13:31:06');
INSERT INTO `token` VALUES (2, 1, 'abo', 'users', '管理员', 'b6pu4k1wirhx1ounoslcs67717p8hgtk', '2021-03-13 16:05:48', '2024-04-16 13:30:12');
INSERT INTO `token` VALUES (3, 1614241036888, '1', 'yonghu', '用户', 'w59s1pisbi8g0x8b2ur0mwjdewf0lepf', '2021-03-13 16:18:05', '2021-03-13 09:22:12');

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `role` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '管理员' COMMENT '角色',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, 'admin', 'admin', '管理员', '2021-03-13 15:59:12');

-- ----------------------------
-- Table structure for yonghu
-- ----------------------------
DROP TABLE IF EXISTS `yonghu`;
CREATE TABLE `yonghu`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yonghuming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `mima` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `xingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `touxiang` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '头像',
  `xingbie` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性别',
  `lianxidianhua` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `money` float NULL DEFAULT 0 COMMENT '余额',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `yonghuming`(`yonghuming`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1713158295713 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yonghu
-- ----------------------------
INSERT INTO `yonghu` VALUES (11, '2021-03-13 15:59:12', '111', '111', '姓名1', 'http://localhost:8080/wangshangchaoshi/upload/1615036163640.jpg', '男', '13823888881', 2016.4);
INSERT INTO `yonghu` VALUES (12, '2021-03-13 15:59:12', '用户2', '123456', '姓名2', 'http://localhost:8080/wangshangchaoshi/upload/1615036189919.jpg', '男', '13823888882', 100);
INSERT INTO `yonghu` VALUES (13, '2021-03-13 15:59:12', '用户3', '123456', '姓名3', 'http://localhost:8080/wangshangchaoshi/upload/1615036201218.jpg', '男', '13823888883', 100);
INSERT INTO `yonghu` VALUES (14, '2021-03-13 15:59:12', '用户4', '123456', '姓名4', 'http://localhost:8080/wangshangchaoshi/upload/1615036215497.jpg', '男', '13823888884', 100);
INSERT INTO `yonghu` VALUES (15, '2021-03-13 15:59:12', '用户5', '123456', '姓名5', 'http://localhost:8080/wangshangchaoshi/upload/1615036231399.jpg', '男', '13823888885', 100);
INSERT INTO `yonghu` VALUES (16, '2021-03-13 15:59:12', '用户6', '123456', '姓名6', 'http://localhost:8080/wangshangchaoshi/upload/1615036258696.jpg', '男', '13823888886', 100);
INSERT INTO `yonghu` VALUES (1713158295712, '2024-04-15 13:18:15', '1232', '111', '张三', NULL, NULL, '12345678911', 0);

-- =============================================
-- 花卉知识库表
-- =============================================
DROP TABLE IF EXISTS `flower_knowledge`;
CREATE TABLE `flower_knowledge` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `flower_id` bigint(20) DEFAULT NULL COMMENT '关联商品ID',
  `flower_name` varchar(100) NOT NULL COMMENT '花卉名称',
  `category` varchar(50) DEFAULT NULL COMMENT '分类',
  `color` varchar(50) DEFAULT NULL COMMENT '颜色',
  `flower_language` varchar(500) DEFAULT NULL COMMENT '花语',
  `suitable_occasion` varchar(500) DEFAULT NULL COMMENT '适用场合',
  `suitable_person` varchar(200) DEFAULT NULL COMMENT '赠送对象',
  `care_tips` text COMMENT '养护知识',
  `meaning` varchar(500) DEFAULT NULL COMMENT '象征意义',
  `season` varchar(50) DEFAULT NULL COMMENT '最佳季节',
  `price_range` varchar(50) DEFAULT NULL COMMENT '价格区间',
  `knowledge_text` text NOT NULL COMMENT '完整知识描述（向量化来源）',
  `embedding_id` varchar(100) DEFAULT NULL COMMENT '向量存储ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='花卉知识库';

-- =============================================
-- AI对话会话表
-- =============================================
DROP TABLE IF EXISTS `flower_chat_session`;
CREATE TABLE `flower_chat_session` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `session_title` varchar(200) DEFAULT '新对话' COMMENT '会话标题',
  `create_time` datetime DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_user_id` (`user_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='AI对话会话';

-- =============================================
-- AI对话消息表
-- =============================================
DROP TABLE IF EXISTS `flower_chat_message`;
CREATE TABLE `flower_chat_message` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `session_id` bigint(20) NOT NULL COMMENT '会话ID',
  `role` varchar(20) NOT NULL COMMENT '角色: user/assistant',
  `content` text NOT NULL COMMENT '消息内容',
  `create_time` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_session_id` (`session_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='AI对话消息';

-- =============================================
-- 初始化知识库数据
-- =============================================
INSERT INTO `flower_knowledge` (`flower_name`, `category`, `color`, `flower_language`, `suitable_occasion`, `suitable_person`, `care_tips`, `meaning`, `knowledge_text`) VALUES
('红玫瑰', '玫瑰', '红色', '热烈的爱、我爱你', '表白,情人节,求婚,纪念日', '恋人,伴侣', '斜剪根部45度，每日换水，避免阳光直射和空调出风口，水中可加少许白糖延长花期', '真爱与激情', '红玫瑰是爱情最经典的象征花卉。适合在表白、情人节、求婚、结婚纪念日等重要场合送给恋人或伴侣。红玫瑰花语是"热烈的爱、我爱你"，表达深沉而热烈的爱意。红玫瑰寓意真爱、激情与浪漫，是世界上最受欢迎的鲜切花之一。价格通常在¥99-¥299之间。'),

('粉玫瑰', '玫瑰', '粉色', '初恋、感动、爱的宣言', '表白,约会,生日,道歉,感谢', '恋人,暧昧对象,闺蜜', '45度斜剪根部，每日换水，花期约5-7天，避免与水果同放', '温柔的爱意与甜蜜', '粉玫瑰象征温柔的爱与甜蜜感动。适合表白初期、浪漫约会、女友生日以及道歉认错场合。粉色代表着甜蜜与温柔，不会过于热烈但足够真挚动人。也适合送给闺蜜表达感谢。'),

('白百合', '百合', '白色', '纯洁、百年好合、神圣', '婚礼,探望病人,母亲节,祝福', '长辈,朋友,新婚夫妇,母亲', '去除花蕊（花粉）可延长花期并避免花粉沾染衣物，每2天换水，斜剪根部', '纯洁与美好祝福', '白百合象征纯洁与"百年好合"，是婚礼最常用的花卉之一。同时适合探望病人表达健康祝愿，以及送给长辈表达尊敬与祝福。白百合花香清雅，搭配其他花材效果更佳。'),

('康乃馨', '康乃馨', '多色', '母爱、温馨、祝福、感恩', '母亲节,教师节,探望长辈,生日', '母亲,老师,长辈', '水位1/3即可，2-3天换水，去除水面以下叶片防止腐烂', '感恩与母爱', '康乃馨是母亲节的代表花卉，象征母爱与感恩。粉色康乃馨代表"母爱"，红色代表"健康长寿"，白色代表"纯洁的爱"。适合母亲节、教师节送给妈妈和老师表达感恩之情。价格亲民。'),

('向日葵', '向日葵', '黄色', '阳光、忠诚、爱慕、崇拜', '毕业季,生日,探望病人,加油鼓励', '朋友,同学,同事,毕业生', '需充足水分，每天换水，喜欢光照但避免暴晒，花茎脆弱需小心处理', '积极向上与阳光', '向日葵永远朝向太阳，象征阳光、乐观和忠诚。适合毕业季送给同学祝愿前程似锦、朋友生日传递快乐、给备考的朋友加油打气。明亮的黄色给人温暖向上的力量。'),

('薰衣草', '薰衣草', '紫色', '等待爱情、浪漫、宁静', '表白,求婚,日常装饰,助眠', '恋人,自己', '可倒挂晾干制成干花长期保存，鲜切花需浅水养护，通风环境', '浪漫与等待', '薰衣草紫色浪漫，代表"等待爱情"，适合制造浪漫氛围。可做干花长期保存作为装饰。其清新香气有助眠安神功效，也适合放在卧室。选择薰衣草适合送给喜欢浪漫气息的恋人。'),

('郁金香', '郁金香', '多色', '爱的宣言、永恒的爱', '表白,情人节,纪念日', '恋人,伴侣', '喜凉爽环境，去叶后斜剪，水位不超过花茎1/3，每日换水', '高贵与永恒', '郁金香代表"爱的宣言"与"永恒的爱"，花型优雅高贵。红色郁金香代表热烈的爱，紫色代表高贵，粉色代表幸福。适合情人节和纪念日送给珍爱的人。'),

('满天星', '满天星', '白色/粉色', '思念、纯洁、真爱', '婚礼点缀,日常装饰,搭配花束', '恋人,朋友', '可做干花，鲜切浅水养护，通风干燥环境', '甘愿做配角', '满天星常作为花束的配花，但单独成束格外清新。代表"甘愿做配角"的深情，也象征纯洁与思念。适合搭配其他主花提升花束层次感，也可制作干花装饰。');

SET FOREIGN_KEY_CHECKS = 1;
