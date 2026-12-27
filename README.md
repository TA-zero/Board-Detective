# 板子侦探 · Board Detective

> 一块磨掉丝印的开发板，插上手机或回答 8 个问题，就能查清它到底是什么型号。
---

## 目录

- [简介](#简介)
- [功能特性](#功能特性)
- [支持的板卡](#支持的板卡)
- [下载与安装](#下载与安装)
- [使用方法](#使用方法)
- [从源码构建](#从源码构建)
- [项目结构](#项目结构)
- [技术实现](#技术实现)
- [常见问题](#常见问题)
- [隐私与免责声明](#隐私与免责声明)
- [路线图](#路线图)
- [参与贡献](#参与贡献)
- [致谢](#致谢)
- [发布 Release（维护者指南）](#发布-release维护者指南)

---

## 简介

**板子侦探**是一款帮助电子爱好者辨认开发板型号的 Android 应用。

起因很朴素：很久以前买的开发板，放久了丝印磨没了，既不知道型号，也不知道该装哪个 Arduino 内核、该用哪个 FQBN 编译。常见的做法是翻论坛对照片、量尺寸、猜芯片，非常低效。

于是有了这个 App：

- **不用 root，不联网**，只读取 USB 描述符或根据你看到的外观特征做加权匹配；
- **三条识别路径**：USB 快扫、8 步引导识别、102 款板卡的型号图鉴；
- **不止 Arduino**：ESP32 / ESP8266、RP2040、树莓派与单板机、NFC/RFID 模块、STM32、Teensy、micro:bit 都收在库里；
- **纯 Java + 平台 API**，不用 AndroidX、不用 Gradle，用 `aapt2 + javac + d8 + apksigner` 手工构建，方便在 Termux 里直接改、直接打包。

## 功能特性

| 模块 | 说明 |
| --- | --- |
| USB 快扫 | 用 OTG 把板子接到手机，读取 VID/PID 判断串口芯片（CH340、CP2102、FT232、ATmega16U2、原生 USB 等），并给出候选板型；授权后还能读到厂商名、产品名、序列号 |
| 引导识别 | 8 个选择题：外形、排针数量、主控丝印、转串口芯片、USB 接口形状、无线、特殊元件、逻辑电平；按权重实时收敛候选，结果页给出置信度与“匹配依据” |
| 型号图鉴 | 102 款板卡，支持分类筛选与关键词搜索（型号、芯片丝印、FQBN、克隆差异都能搜） |
| 板卡详情 | 主控、架构、主频、Flash、RAM、IO、逻辑电平、尺寸、USB 方案、Arduino FQBN、烧录方式、识别要点、常见版本差异 |
| 丝印速查 | 输入 `ATmega328P`、`CH340`、`ESP32-WROOM`、`MFRC522` 之类的丝印，直接跳到对应板卡 |
| 免 root / 零权限 | 不申请存储、网络、定位等任何运行时权限；USB 只读描述符，不写入、不刷机 |

## 支持的板卡

当前共 **102 款**，分布如下：

| 分类 | 数量 | 代表型号 |
| --- | ---: | --- |
| Arduino AVR | 20 | Uno R3 / 兼容 CH340 版、Mega 2560、Leonardo、Micro、Pro Micro、Nano（CH340/FT232/旧 bootloader）、Pro Mini 3.3V/5V、Duemilanove、Diecimila、Ethernet、Robot |
| Arduino 新板 | 14 | Uno R4 Minima/WiFi、Nano R4、Nano Every、Nano 33 IoT/BLE/Sense、MKR WiFi 1010、MKR Zero、Zero、Due、GIGA R1、Yún / Yún Mini |
| ESP32 | 30 | DevKit V1（30/38 针）、NodeMCU-32S、WROVER-KIT、ESP32-CAM、S3/S2/C3/C6 DevKit、各厂 SuperMini / Zero、XIAO、M5Stack、TTGO T-Display、Heltec LoRa、Feather、QT Py、D1 R32 |
| ESP8266 | 9 | NodeMCU V1/V3、D1 mini / Pro / R2、ESP-01S、ESP-12F、Sonoff Basic、HUZZAH |
| RP2040 | 6 | Pico、Pico W、Pico 2、Pico 2 W、RP2040-Zero、XIAO RP2040 |
| 树莓派 | 6 | Pi 5、Pi 4B、Pi 3B+、Zero 2 W、Zero W、CM4 |
| 单板机 | 3 | BeagleBone Black、Orange Pi Zero 2W、Jetson Nano |
| NFC / RFID | 7 | Elechouse PN532 V3、Adafruit PN532、MFRC522/RC522、PN5180、RDM6300、ACR122U、PN532 HAT |
| 其他 | 7 | STM32 Blue Pill / Black Pill、Teensy 4.0 / 4.1、micro:bit V2、Digispark ATtiny85、nRF52840 Dongle |

## 下载与安装

1. 打开 [Releases](../../releases) 页面，下载最新的 `板子侦探_开发板识别器_vX.Y.Z.apk`；
2. 在手机上允许“安装未知来源应用”；
3. 安装后打开即可，无需注册、无需联网。

系统要求：**Android 5.0（API 21）及以上**；USB 快扫需要手机支持 **USB Host / OTG**（不支持也不影响引导识别和图鉴）。

## 使用方法

### 方式一：USB 快扫（最快）

1. 用 OTG 转接头把开发板接到手机；
2. 打开 App → 「USB 快扫」→ **扫描 USB 设备**；
3. 看到 `VID 0x1A86 · PID 0x7523 → CH340 USB 转串口`，下方会列出可能的板型，点进去看参数；
4. 想读厂商/产品名，点「授权读取厂商 / 产品名」即可（只读，不写）。

> 插板子时如果系统弹出“用板子侦探打开”，直接点它，App 会自动扫描。

### 方式二：引导识别（字磨掉了也能用）

1. 「引导识别」→ **开始引导识别**；
2. 按题目选择：外形 → 引脚数 → 主控丝印 → USB 旁的小芯片 → 接口形状 → 无线 → 特殊元件 → 逻辑电平；
3. 每一步右上角会显示“最像 XXX 83%”，答完点「查看结果」；
4. 结果页按置信度排序，点击任意一条查看完整参数。

答题技巧：

- 主控是板上**最大**的那颗芯片，金属屏蔽罩下通常是 ESP32 / ESP8266 / nRF；
- USB 座旁边的小芯片决定串口方式：CH340 常见于兼容板，CP2102 多见于 ESP32，方形 ATmega16U2 是官方 Uno；
- 铜色线圈＝NFC/RFID，RJ45＝网口，黄色电容＋继电器＝控制板；
- 拿不准的题直接跳过，答得越全置信度越高。

### 方式三：型号图鉴 / 丝印速查

- 「型号图鉴」支持分类筛选和关键词搜索；
- 「USB 快扫 → 丝印速查」可输入芯片丝印，例如 `328`、`CH34`、`ESP32-C3`、`RC522`。

## 从源码构建

本项目**不使用 Gradle**，构建脚本把 Android 的打包流程完整走了一遍：

```
aapt2 compile → aapt2 link → javac → d8 → 注入 classes.dex → zipalign → apksigner
```

### 环境要求

| 依赖 | 说明 |
| --- | --- |
| JDK | 8 及以上；**推荐 JDK 17**。JDK 25 会写入 `MethodParameters` 属性，导致 build-tools 34 的 `d8` 抛 NPE，可 `JAVA_HOME=/path/to/jdk17 ./build.sh` |
| Android build-tools | 需包含 `aapt2`、`zipalign`、`apksigner`、`lib/d8.jar` |
| `android.jar` | 编译用。放在 `$PREFIX/share/java/`、`$HOME/`（`android.jar` / `android-34.jar` / `android-35.jar`）或 `ANDROID_JAR=...` 指定 |
| Python 3 | 注入 dex、校验框架资源用 |

### 构建

```bash
unzip 板子侦探-源码.zip
cd 板子侦探-源码
bash build.sh
# 产物：build/app.apk
```

Termux 下同样适用（`pkg install openjdk-17 aapt2 zipalign apksigner python`）。

### 关于 android.jar 与框架资源

`aapt2 link` 解析 `@android:style/...`、`android:attr/...` 时，要求 `-I` 指向的 jar **含 `resources.arsc`**。很多 Termux 教程提供的 `android.jar` 是纯 class 的 stub，会报：

```
error: resource android:style/Theme.Material.NoActionBar not found.
res/values/styles.xml:4: error: style attribute 'android:attr/windowBackground' not found.
```

`build.sh` 已自动处理：检测到 jar 内没有 `resources.arsc` 时，改用仓库内 `framework/fw-res.zip`（框架资源表）完成链接，`javac` / `d8` 仍用你的 `android.jar`，**无需联网、无需下载 SDK**。

也可指定完整 SDK 的 `android.jar` 覆盖：

```bash
ANDROID_JAR=~/android.jar ./build.sh
```

### 自定义

| 变量 | 作用 |
| --- | --- |
| `ANDROID_JAR` | 指定 android.jar |
| `AAPT2_FRAMEWORK` | 指定 aapt2 用的框架资源包 |
| `BT` | build-tools 目录（未装进 PATH 时） |
| `JAVAC` / `JAVA_HOME` | 指定编译器 |
| `KEYSTORE` | 签名用的 keystore，默认 `~/.android/debug.keystore` |

版本号、包名在 `AndroidManifest.xml` 中修改，包名改完记得同步 `src/` 下目录结构与 `package` 声明。

## 项目结构

```
板子侦探-源码/
├── AndroidManifest.xml          # 包名、版本、Activity、USB 过滤器
├── build.sh                     # 七步构建流水线
├── framework/
│   └── fw-res.zip               # 框架资源表（stub android.jar 场景使用）
├── res/
│   ├── values/                  # colors / strings / styles
│   ├── drawable/                # 自适应图标背景
│   ├── mipmap-*/                # 各密度启动图标
│   └── mipmap-anydpi-v26/       # 自适应图标
├── src/com/boarddetective/app/
│   ├── MainActivity.java        # 三个标签页：USB 快扫 / 引导识别 / 型号图鉴
│   ├── WizardActivity.java      # 8 步问答
│   ├── ResultActivity.java      # 置信度排序结果
│   ├── BoardDetailActivity.java # 板卡详情
│   ├── Board.java               # 数据模型 + 单行文本解析
│   ├── BoardDb.java             # 数据入口、分类、搜索
│   ├── BoardDbAvr.java          # Arduino AVR / 新板数据
│   ├── BoardDbEsp.java          # ESP32 / ESP8266 数据
│   ├── BoardDbPi.java           # RP2040 / 树莓派 / 单板机数据
│   ├── BoardDbMisc.java         # NFC、STM32、Teensy 等数据
│   ├── MatchEngine.java         # 加权匹配与置信度
│   ├── UsbIds.java              # VID/PID → 芯片与候选板型
│   ├── Wizard.java              # 问题定义
│   └── Ui.java                  # 手写 UI 组件（卡片、标签、按钮）
└── test/SmokeTest.java          # Robolectric 冒烟测试
```

## 技术实现

### 加权匹配

8 个维度各自带权重，命中加分、不符减分，最后按“答了多少题”折算覆盖率：

| 维度 | 权重 | 维度 | 权重 |
| --- | ---: | --- | ---: |
| 主控芯片 | 30 | 无线 | 14 |
| 外形 | 20 | 引脚数 | 10 |
| 转串口芯片 | 16 | 特殊元件 | 10 |
| USB 接口 | 6 | 逻辑电平 | 6 |

```
score   = Σ 命中权重 − 0.85 × Σ 不符权重
ratio   = score / 已答权重          // −1 ~ 1
coverage= 0.45 + 0.55 × 已答权重 / 112
置信度   = (ratio + 1) / 2 × coverage × 100%
```

答得越全，`coverage` 越接近 1，最高分才越接近 100%；只答一题时最高约 60%，避免“只凭主控就 100% 像”的误导。

### USB 识别

Android 没有 CH340/CP2102 的内核驱动，但读取 USB 描述符不需要驱动，也不需要 root：

```java
UsbDevice dev = ...;
UsbIds.Info info = UsbIds.lookup(dev.getVendorId(), dev.getProductId());
// 0x1A86:0x7523 → CH340；0x10C4:0xEA60 → CP2102；0x303A:* → Espressif 原生 USB
```

已覆盖 Arduino、WCH、Silicon Labs、FTDI、Espressif、Raspberry Pi、ST、Nordic、PJRC、Adafruit、SparkFun 等 18 个厂商。授权后读取 `getManufacturerName()` / `getProductName()` / `getSerialNumber()` 进一步缩小范围。

### 其他

- 全套 UI 用平台控件手写（`LinearLayout` + `TextView` + `GradientDrawable`），**无 AndroidX、无 Jetpack、无反射 hack**；
- 数据库是纯 Java 字符串常量，一行一款板，`|` 分隔，加载时解析，方便 PR 增补；
- 启动图标由脚本生成（PIL 绘制 PCB + 放大镜），含 API 26 自适应图标。

## 常见问题

**Q：`aapt2 link` 报 `resource android:style/Theme.Material.NoActionBar not found`？**
`android.jar` 缺 `resources.arsc`。新 `build.sh` 会自动回退到内置 `framework/fw-res.zip`；也可换成完整 SDK 的 `android.jar`。

**Q：`d8` 抛 `NullPointerException: String.length() ... parameter1 is null`？**
JDK 版本过高（如 25）编译出的 class 带 `MethodParameters`，build-tools 34 的 d8 解析不了。用 JDK 17 构建。

**Q：手机扫描不到板子？**
确认手机支持 OTG；带屏、带网口的板子耗电大，请单独供电；有些板子需要先按复位或进入下载模式才会枚举 USB。

**Q：想读 USB 厂商名，但一直没弹授权框？**
部分 ROM 会拦截 USB 权限弹窗，可到系统设置里给“板子侦探”授予 USB 访问权限后重试；不授权也能靠 VID/PID 识别。

**Q：识别结果不准？**
先看结果页的“匹配依据”，补答不确定的题目；兼容板（各种 Nano/Uno 克隆）外观几乎一致，最终以板面丝印和主控型号为准。

**Q：为什么没有我那块板？**
数据库是人工整理的，欢迎提 Issue 附照片与丝印，或直接按 `BoardDb*.java` 的格式提交 PR。

## 隐私与免责声明

- **不联网**：应用没有网络权限，不上传任何数据；
- **不收集**：无统计 SDK、无账号、无广告；
- **只读 USB**：仅在获得授权后读取描述符，不写入、不刷写固件；
- 板卡参数来自公开资料整理，**仅供参考**，个别克隆板可能存在差异；据此接线或供电造成的损失需自行承担。

## 路线图

- [ ] 支持按板卡照片做辅助比对（本地特征，不上传）
- [ ] 增加“引导识别”结果的历史记录与收藏
- [ ] 板卡数据外置为 JSON，支持社区增量更新
- [ ] 补充更多国产板卡（合宙、安信可、微雪、M5 全系）
- [ ] GitHub Actions：打 tag 自动构建并上传 APK

## 参与贡献

1. Fork 本仓库并新建分支：`git checkout -b feat/board-xxx`；
2. 增补板卡：在对应的 `BoardDb*.java` 里按 `id|名称|分类|系列|主控|架构|主频|Flash|RAM|IO|电平|尺寸|USB|FQBN|烧录|简介|识别要点|版本差异|匹配码` 追加一行；
3. 确保 `bash build.sh` 通过，必要时补一条测试；
4. 提交 PR，说明新增/修正的型号与资料来源。

匹配码格式：`f=uno;p=30;c=m328;u=ch340;o=b;r=none;s=none;v=5v`，多值用 `/` 分隔。

## 版本历史

### v1.0.0（2026-12-27）

- 首个版本：USB 快扫、8 步引导识别、102 款板卡图鉴与详情；
- 覆盖 Arduino AVR/新板、ESP32/ESP8266、RP2040、树莓派与单板机、NFC/RFID、STM32、Teensy、micro:bit；
- 纯 Java 实现，无 AndroidX/Gradle，`build.sh` 七步构建；
- 免 root、零运行时权限、不联网。

## 致谢

- 板卡参数参考 Arduino、Espressif、Raspberry Pi、NXP、Adafruit、Seeed、Waveshare 等官方文档与公开资料；
- UI 参考了 Arduino IDE 的板卡列表组织方式；
- 构建流程参考 Termux 社区的“纯手工打 APK”实践。

---