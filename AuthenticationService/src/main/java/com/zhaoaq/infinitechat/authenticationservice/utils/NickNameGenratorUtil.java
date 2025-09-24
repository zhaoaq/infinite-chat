package com.zhaoaq.infinitechat.authenticationservice.utils;

import java.util.Random;

/**
 * @program: InfiniteChat
 * @class: NickNameGenratorUtil
 * @description: 随机生成用户昵称
 * @author: zhaoaq
 * @create: 2025-09-12 17:09
 **/
public class NickNameGenratorUtil {
    // 用形容词和名词拼接
    static String[] adj = {"酷炫的", "聪明的", "勇敢的", "温柔的", "神秘的", "活泼的", "安静的", "阳光的",
            " cool的", "闪电般的", "星辰般的", "梦幻的", "优雅的", "强大的", "敏捷的", "智慧的",
            "快乐的", "乐观的", "冷静的", "热情的", "可爱的", "帅气的", "美丽的", "迷人的",
            "飞速的", "闪耀的", "自由的", "坚定的", "创新的", "独特的", "非凡的", "卓越的"};

    static String[] nouns = {
    "小猫", "小狗", "小兔", "小熊", "小鹿", "小狐", "小狼", "小虎",
    "星星", "月亮", "太阳", "云朵", "彩虹", "雪花", "雨滴", "微风",
    "骑士", "战士", "法师", "射手", "刺客", "牧师", "德鲁伊", "萨满",
    "精灵", "矮人", "人类", "兽人", "天使", "恶魔", "龙", "凤凰",
    "王者", "冠军", "英雄", "传奇", "大师", "专家", "导师", "先锋",
    "闪电", "火焰", "冰霜", "雷电", "风暴", "地震", "火山", "海啸"};

    public static String generateNickName() {
        int adjIndex = (int) (Math.random() * 30);
        int nounIndex = (int) (Math.random() * 30);
        return adj[adjIndex] + nouns[nounIndex];
    }


}
