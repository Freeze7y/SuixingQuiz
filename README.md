# 随行练习 SuixingQuiz

当前版本为 v1.0 正式版。

免费开源的离线刷题工具。无需登录，题库、笔记和进度保存在本机。内置三道示例题，可自行导入题库。

[下载 Android 安装包](https://github.com/Freeze7y/SuixingQuiz/releases/latest/download/SuixingQuiz-v1.0.apk) · [下载单文件网页版](https://github.com/Freeze7y/SuixingQuiz/releases/latest/download/index.html) · [所有版本](https://github.com/Freeze7y/SuixingQuiz/releases)

## 开始练习

安卓 8.0 及以上安装 APK，建议更新系统 WebView。电脑下载 index.html 后用新版 Chrome 或 Edge 打开。点击右上角加号可多选文件，每个文件对应一个题库。

- 顺序练习、随机练习、背题、未做题、选项乱序、答对自动跳转
- 错题分类、收藏、笔记、关键词搜索、批量管理
- 限时模考、答题卡、自动交卷、考后复盘
- 左右滑动翻题、夜间模式、字号调整

## 导入格式

TXT 请用 UTF-8 保存，每行一题，用半角竖线分隔。选择题最多八个选项，多选答案连续填写字母。

```text
一周有几天？|六天|七天|八天|B
哪些是偶数？|2|3|4|AC
太阳是一颗恒星。|正确
```

考试宝 .xlsx 使用首张工作表。A 列题干，B 列题型（单选题、多选题、判断题），C 至 J 列选项，K 列正确答案，L 列可填解析。判断题留空选项，答案填正确或错误。导入 Excel 需要支持 DecompressionStream 的浏览器或 WebView。

清除浏览器数据、切换本地文件路径或卸载应用都可能导致记录不可用。请保留原始题库。

## 修改和构建

网页源码、样式与逻辑都在 index.html 内，修改后直接打开即可。Main.java 和 AndroidManifest.xml 是 Android WebView 外壳，未申请联网权限。

Windows 使用 PowerShell 7.3+、JDK 17、Android SDK Platform 36 和 Build Tools 35.0.0。设置 ANDROID_SDK_ROOT 并将 JDK 的 bin 目录加入 PATH，在项目根目录执行 `./build.ps1`。首次构建按提示创建自己的本地签名，输出 SuixingQuiz.apk。请自行保管密钥，不要提交到仓库。自签版本无法直接覆盖不同签名的安装包。

## 许可

[MIT](LICENSE) 允许使用、修改和再分发，请保留版权和许可声明。
