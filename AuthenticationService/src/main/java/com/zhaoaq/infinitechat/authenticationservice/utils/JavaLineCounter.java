package com.zhaoaq.infinitechat.authenticationservice.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
/**
 * @program: InfiniteChat
 * @class: JavaLineCounter
 * @description: 统计这个项目的行数
 * @author: zhaoaq
 * @create: 2025-09-12 18:10
 **/

public class JavaLineCounter {
    private int totalLines = 0;
    private int fileCount = 0;

    /**
     * 统计指定目录下所有Java文件的总行数
     * @param directoryPath 项目根目录路径
     * @return 总行数
     */
    public int countJavaLines(String directoryPath) {
        File directory = new File(directoryPath);

        // 检查目录是否存在且是一个有效的目录
        if (!directory.exists() || !directory.isDirectory()) {
            System.err.println("无效的目录路径: " + directoryPath);
            return 0;
        }

        // 重置计数器
        totalLines = 0;
        fileCount = 0;

        // 递归统计所有Java文件
        countLinesInDirectory(directory);

        System.out.println("统计完成: 共 " + fileCount + " 个Java文件，总计 " + totalLines + " 行");
        return totalLines;
    }

    /**
     * 递归遍历目录并统计Java文件行数
     */
    private void countLinesInDirectory(File directory) {
        // 获取目录下所有文件和子目录
        File[] files = directory.listFiles();

        if (files == null) {
            return;
        }

        for (File file : files) {
            if (file.isDirectory()) {
                // 如果是目录，递归处理
                countLinesInDirectory(file);
            } else if (file.getName().endsWith(".java")) {
                // 如果是Java文件，统计行数
                int lines = countLinesInFile(file);
                totalLines += lines;
                fileCount++;

                // 可以取消注释下面一行来显示每个文件的行数
                // System.out.println(file.getAbsolutePath() + ": " + lines + " 行");
            }
        }
    }

    /**
     * 统计单个文件的行数
     */
    private int countLinesInFile(File file) {
        int lines = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            // 读取每一行直到文件结束
            while (reader.readLine() != null) {
                lines++;
            }
        } catch (IOException e) {
            System.err.println("读取文件时出错: " + file.getAbsolutePath() + " - " + e.getMessage());
        }

        return lines;
    }

    /**
     * 尝试找到有效的Java源代码目录
     */
    private static String findJavaSourceDirectory() {
        // 常见的Java源代码目录
        String[] commonDirs = {"src", "src/main/java", "src/main", "java", "app/src/main/java"};

        for (String dir : commonDirs) {
            File directory = new File(dir);
            if (directory.exists() && directory.isDirectory()) {
                // 检查目录下是否有.java文件
                if (hasJavaFiles(directory)) {
                    return dir;
                }
            }
        }

        // 如果找不到常见目录，返回当前目录
        return ".";
    }

    /**
     * 检查目录下是否有Java文件
     */
    private static boolean hasJavaFiles(File directory) {
        File[] files = directory.listFiles();
        if (files == null) return false;

        for (File file : files) {
            if (file.isDirectory() && hasJavaFiles(file)) {
                return true;
            } else if (file.getName().endsWith(".java")) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        JavaLineCounter counter = new JavaLineCounter();
        String projectPath;

        // 优先使用命令行参数
        if (args.length > 0) {
            projectPath = args[0];
        } else {
            // 尝试自动检测源代码目录
            projectPath = findJavaSourceDirectory();
            System.out.println("自动检测到可能的源代码目录: " + projectPath);
        }

        counter.countJavaLines(projectPath);
    }
}

