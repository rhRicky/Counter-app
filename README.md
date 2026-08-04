# 计数器 (Counter App)

一个简洁优雅的 Android 计数器应用，支持计数增减、重置、数据持久化与夜间模式。

<div align="center">

</div>

## 功能特性

- **计数操作**：支持 +1、-1 和重置操作
- **智能交互**：当计数为 0 时，减号按钮自动禁用并降低透明度
- **数据持久化**：使用 `SharedPreferences` 保存计数，应用重启后数据不丢失
- **状态保持**：支持屏幕旋转等场景下的状态保存（`onSaveInstanceState`）
- **动画反馈**：计数变化时具有流畅的缩放动画效果
- **夜间模式**：默认适配深色主题（`values-night`）
- **Material Design**：采用 Material Design 3 设计风格

## 技术栈

| 技术 | 说明 |
|------|------|
| **语言** | Java 8 |
| **最低 SDK** | Android 6.0 (API 23) |
| **目标 SDK** | Android 10 (API 29) |
| **UI 框架** | XML Layout + Material Components |
| **架构组件** | AppCompatActivity |
| **依赖管理** | Gradle + 阿里云镜像加速 |

## 项目结构

```
Counter-app/
├── app/
│   ├── build.gradle                 # 应用级 Gradle 配置
│   ├── proguard-rules.pro           # 混淆规则
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml  # 应用清单
│       │   ├── java/com/counter/ricky/
│       │   │   └── MainActivity.java # 主 Activity
│       │   └── res/
│       │       ├── drawable/        # 图标与背景（ic_plus, ic_minus, bg_plus, bg_minus）
│       │       ├── drawable-v24/    # 自适应图标前景
│       │       ├── layout/
│       │       │   └── activity_main.xml  # 主界面布局
│       │       ├── mipmap-*/        # 应用图标（多分辨率）
│       │       ├── values/          # 颜色、样式、字符串（日间模式）
│       │       └── values-night/    # 深色主题配置
│       ├── androidTest/             # 设备测试
│       └── test/                    # 单元测试
├── gradle/
│   └── wrapper/                     # Gradle Wrapper 配置
├── build.gradle                     # 项目级 Gradle 配置
├── settings.gradle                  # 项目设置
└── gradlew / gradlew.bat            # Gradle 脚本
```

## 核心逻辑说明

### 数据流

```
用户点击 (+) / (-)
        ↓
   change(delta)
        ↓
 约束 count >= 0
        ↓
  updateDisplay(animate)
        ↓
  ┌─────────────────┐
  │ ① 更新 TextView  │ ← 动画反馈（缩放 0.9x → 1.0x）
  │ ② 更新按钮状态   │ ← 减号按钮启用/禁用 + 透明度变化
  │ ③ 写入 SharedPref│ ← 持久化存储
  └─────────────────┘
```

### 关键实现细节

1. **底部限制**：通过 `Math.max(0, count + delta)` 确保计数不会低于 0
2. **持久化**：`SharedPreferences` 键名为 `counter`，字段为 `count`
3. **状态恢复**：`onSaveInstanceState` 与旋转后的 Android 生命周期保持一致
4. **动画**：`ViewPropertyAnimator` 实现 60ms 压缩 + 160ms 弹回的按压反馈

## 运行说明

### 环境要求

- Android Studio Arctic Fox 或更高版本
- JDK 8 或更高版本
- Android SDK API 29

### 构建与运行

```bash
# 克隆仓库
git clone https://github.com/rhRicky/Counter-app.git
cd Counter-app

# 使用 Gradle Wrapper 构建（推荐）
./gradlew assembleDebug     # 构建 Debug APK
./gradlew installDebug      # 安装到连接设备

# 或使用 Android Studio
# 直接打开项目并点击 Run
```

### 生成 APK

```bash
# Debug 版本
./gradlew assembleDebug

# Release 版本
./gradlew assembleRelease
```

生成的 APK 位于 `app/build/outputs/apk/` 目录。

## 构建配置

- **应用 ID**：`com.counter.ricky`
- **版本号**：1
- **版本名**：1.0
- **Gradle 插件**：com.android.tools.build:gradle:3.5.3

## 界面预览

应用采用极简设计，主要包含：

- 顶部标题栏（"计数器"）
- 中央卡片展示当前计数值（大字体显示）
- 底部一排操作按钮（减号、加号）与重置按钮
- 支持深色/浅色主题自动切换

## License

This project is released under the [Unlicense](https://unlicense.org/).

```
This is free and unencumbered software released into the public domain.

Anyone is free to copy, modify, publish, use, compile, sell, or
distribute this software, either in source code form or as a compiled
binary, for any purpose, commercial or non-commercial, and by any
means.

In jurisdictions that recognize copyright laws, the author or authors
of this software dedicate any and all copyright interest in the
software to the public domain. We make this dedication for the benefit
of the public at large and to the detriment of our heirs and
successors. We intend this dedication to be an overt act of
relinquishment in perpetuity of all present and future rights to this
software under copyright law.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
IN NO EVENT SHALL THE AUTHORS BE LIABLE FOR ANY CLAIM, DAMAGES OR
OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE,
ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR
OTHER DEALINGS IN THE SOFTWARE.
```

For more information, please refer to <https://unlicense.org>.

---

> 作者：Ricky  
> 仓库：[rhRicky/Counter-app](https://github.com/rhRicky/Counter-app)
