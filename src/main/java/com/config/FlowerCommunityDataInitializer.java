package com.config;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.dao.FlowerCommentDao;
import com.dao.FlowerPostDao;
import com.entity.FlowerCommentEntity;
import com.entity.FlowerPostEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Component
public class FlowerCommunityDataInitializer implements CommandLineRunner {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Autowired
    private FlowerPostDao flowerPostDao;

    @Autowired
    private FlowerCommentDao flowerCommentDao;

    @Override
    public void run(String... args) throws Exception {
        seedPostsIfEmpty();
        seedCommentsIfEmpty();
        syncCommentCounts();
    }

    private void seedPostsIfEmpty() throws ParseException {
        if (flowerPostDao.selectCount(new EntityWrapper<FlowerPostEntity>()) > 0) {
            return;
        }

        insertPost(2001L, 101L, "花语小助手", "玫瑰收到后怎么醒花更稳妥？",
                "玫瑰到手后先去掉入水线以下的叶片，再用深水醒花 2 到 4 小时，之后 45 度斜剪根部，每天换水一次，花期会明显更稳定。",
                FlowerImageLibrary.ROSE, "养护知识", 1520, 238, 0, "已发布", "2026-06-01 10:30:00");
        insertPost(2002L, 102L, "向阳花店", "毕业季真的很适合送向日葵",
                "向日葵花型大、颜色明亮，拍照效果好，寓意也很直接，适合毕业、升学和开启新阶段时送人。",
                FlowerImageLibrary.FORSYTHIA, "花束分享", 986, 156, 0, "已发布", "2026-06-03 14:20:00");
        insertPost(2003L, 103L, "小花匠阿晴", "郁金香插瓶后为什么容易长高？",
                "郁金香属于有继续伸长特性的花材，插瓶后茎杆还会继续生长，建议使用稍高花瓶并减少强光直晒。",
                FlowerImageLibrary.TULIP, "科普答疑", 1288, 204, 0, "已发布", "2026-06-05 09:15:00");
        insertPost(2004L, 104L, "桌面布置控", "雏菊真的很适合办公桌",
                "雏菊整体轻盈，预算压力不大，搭配透明花瓶就很好看。办公位如果空间有限，可以选短枝款。",
                FlowerImageLibrary.JASMINE, "空间摆花", 1467, 188, 0, "已发布", "2026-06-08 12:30:00");
        insertPost(2005L, 105L, "自然系生活", "蒲公英系花材更适合什么风格包装？",
                "这类花材更适合亚麻色、牛皮纸或浅米色包装，整体会更自然，也更符合轻松松弛的视觉氛围。",
                FlowerImageLibrary.PLUM, "花艺搭配", 778, 96, 0, "已发布", "2026-06-10 16:05:00");
    }

    private void seedCommentsIfEmpty() throws ParseException {
        if (flowerCommentDao.selectCount(new EntityWrapper<FlowerCommentEntity>()) > 0) {
            return;
        }

        insertComment(3001L, 2001L, 201L, "小林", "我一般会先把外层保护瓣去掉一点，再醒花，状态会更自然。", "2026-06-01 11:12:00");
        insertComment(3002L, 2001L, 202L, "花店常客", "45 度斜剪真的有用，第二天吸水速度明显快很多。", "2026-06-01 16:45:00");
        insertComment(3003L, 2002L, 203L, "毕业季同学", "向日葵配白包装纸真的很上镜，我们班拍照几乎都选了这个。", "2026-06-03 18:08:00");
        insertComment(3004L, 2003L, 204L, "阿南", "原来不是我剪短了也会长，是它本身就会继续伸长，学到了。", "2026-06-05 12:26:00");
        insertComment(3005L, 2004L, 205L, "桌面审美组", "雏菊加一点浅绿叶材就很好看，办公桌看着会舒服很多。", "2026-06-08 13:18:00");
        insertComment(3006L, 2005L, 206L, "森系控", "牛皮纸和浅麻绳很搭，整体会比亮面包装更适合这种风格。", "2026-06-10 18:40:00");
    }

    private void syncCommentCounts() {
        for (FlowerPostEntity post : flowerPostDao.selectList(new EntityWrapper<FlowerPostEntity>())) {
            int commentCount = flowerCommentDao.selectCount(new EntityWrapper<FlowerCommentEntity>().eq("post_id", post.getId()));
            post.setCommentCount(commentCount);
            flowerPostDao.updateById(post);
        }
    }

    private void insertPost(Long id, Long userId, String username, String title, String content, String picture,
                            String category, Integer viewCount, Integer likeCount, Integer commentCount,
                            String status, String addtime) throws ParseException {
        FlowerPostEntity post = new FlowerPostEntity();
        post.setId(id);
        post.setUserid(userId);
        post.setUsername(username);
        post.setTitle(title);
        post.setContent(content);
        post.setPicture(picture);
        post.setCategory(category);
        post.setViewCount(viewCount);
        post.setLikeCount(likeCount);
        post.setCommentCount(commentCount);
        post.setStatus(status);
        post.setAddtime(parseDate(addtime));
        flowerPostDao.insert(post);
    }

    private void insertComment(Long id, Long postId, Long userId, String username, String content, String addtime) throws ParseException {
        FlowerCommentEntity comment = new FlowerCommentEntity();
        comment.setId(id);
        comment.setPostId(postId);
        comment.setUserid(userId);
        comment.setUsername(username);
        comment.setContent(content);
        comment.setAddtime(parseDate(addtime));
        flowerCommentDao.insert(comment);
    }

    private Date parseDate(String value) throws ParseException {
        return DATE_FORMAT.parse(value);
    }
}
