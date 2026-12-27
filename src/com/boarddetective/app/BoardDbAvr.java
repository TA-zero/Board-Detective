package com.boarddetective.app;

import java.util.ArrayList;

/** Arduino 官方 AVR / 新世代板卡资料 */
final class BoardDbAvr {

    private BoardDbAvr() {
    }

    static void add(ArrayList<Board> o) {
        addRow(o, "uno-r3|Arduino Uno R3|Arduino AVR|Uno 系列|ATmega328P|AVR 8 位|16 MHz|32 KB（0.5 KB 被 bootloader 占用）|2 KB SRAM|20（14 数字 + 6 模拟）|5 V|68.6 × 53.4 mm|ATmega16U2|arduino:avr:uno|"
                + "Arduino IDE 一键下载 / ISP|最经典的入门板，扩展板和教程最多，几乎所有的 Arduino 教材都以它为基准。|板面大字印着 UNO，USB 是方形 USB-B 口；USB 座后面有一颗方形贴片 ATmega16U2，主控是 28 脚 ATmega328P（DIP 或贴片）。|"
                + "官方意大利产为 16U2；市面上大量兼容板改用 CH340 并配 Type-C 口，丝印写 UNO R3 CH340|f=uno;p=30;c=m328;u=u16u2;o=b;r=none;s=none;v=5v");

        addRow(o, "uno-r3-clone|Arduino Uno R3 兼容板（CH340）|Arduino AVR|Uno 系列|ATmega328P|AVR 8 位|16 MHz|32 KB|2 KB SRAM|20|5 V|68.6 × 53.4 mm|CH340G / CH340C|arduino:avr:uno|"
                + "Arduino IDE（选 Arduino Uno）|国内最常见的 Uno 复制品，价格便宜，功能与官方 Uno 一致，只是串口芯片换成了国产 CH340。|外形与 Uno 相同，但 USB 座旁边是 16 脚的 CH340 小芯片，没有方形 16U2；部分新版用 Type-C 口并在板上印 CH340。|"
                + "有 CH340、CP2102 两种版本；安装驱动后与 Uno 完全兼容|f=uno;p=30;c=m328;u=ch340;o=b/typec;r=none;s=none;v=5v");

        addRow(o, "uno-r4-minima|Arduino Uno R4 Minima|Arduino 新板|Uno R4 系列|Renesas RA4M1|ARM Cortex-M4|48 MHz|256 KB|32 KB SRAM|20|5 V|68.6 × 53.4 mm|RA4M1 原生 USB（Type-C）|arduino:renesas_uno:minima|"
                + "Arduino IDE 2.x + Renesas UNO 内核|2023 年推出的 Uno 继任者，性能约为 Uno R3 的 10 倍，仍是 5V 逻辑、Uno 外形。|Uno 外形但接口是 Type-C，板上印 UNO R4；没有 16U2 或 CH340，USB 直连主控 RA4M1（方形 64 脚）。|"
                + "Minima 无 WiFi；WiFi 版多一颗 ESP32-S3 模块和 12×8 LED 矩阵|f=uno;p=30;c=ra4m1;u=native;o=typec;r=none;s=none;v=5v");

        addRow(o, "uno-r4-wifi|Arduino Uno R4 WiFi|Arduino 新板|Uno R4 系列|Renesas RA4M1 + ESP32-S3|ARM Cortex-M4 + Xtensa|48 MHz / 240 MHz|256 KB + 8 MB|32 KB SRAM|20|5 V|68.6 × 53.4 mm|RA4M1 原生 USB（Type-C）|arduino:renesas_uno:unor4wifi|"
                + "Arduino IDE 2.x + Renesas UNO 内核|在 R4 Minima 基础上加了 ESP32-S3 做 WiFi/蓝牙，并带一块 12×8 红色 LED 矩阵，可显示文字和动画。|Type-C 口，板上有一块明显的 LED 点阵和 ESP32-S3 金属屏蔽模块，丝印写 UNO R4 WiFi。|"
                + "R4 WiFi 独有 LED 矩阵与 ESP32-S3；无 WiFi 的是 Minima|f=uno;p=30;c=ra4m1;u=native;o=typec;r=wifi_bt;s=display;v=5v");

        addRow(o, "mega2560-r3|Arduino Mega 2560 R3|Arduino AVR|Mega 系列|ATmega2560|AVR 8 位|16 MHz|256 KB|8 KB SRAM|54（16 模拟）|5 V|101.5 × 53.3 mm|ATmega16U2|arduino:avr:mega|"
                + "Arduino IDE 一键下载 / ISP|引脚最多的经典 Arduino，适合 3D 打印机、多舵机、大量传感器的项目。|板子明显比 Uno 长一倍，双排 + 三排组合的排针，主控是 100 脚方形 ATmega2560，USB 座后是 16U2。|"
                + "官方 16U2；兼容板常见 CH340，且丝印写 MEGA 2560 CH340|f=mega;p=70;c=m2560;u=u16u2;o=b;r=none;s=none;v=5v");

        addRow(o, "mega2560-clone|Arduino Mega 2560 兼容板（CH340）|Arduino AVR|Mega 系列|ATmega2560|AVR 8 位|16 MHz|256 KB|8 KB SRAM|54|5 V|101.5 × 53.3 mm|CH340G|arduino:avr:mega|"
                + "Arduino IDE（选 Mega 2560）|Mega 2560 的国产版本，价格约为官方一半，引脚完全兼容。|与官方 Mega 同样大板，但 USB 座旁是 CH340，且多数为 Type-C 接口。|"
                + "常见 CH340 版本；少数用 CP2102|f=mega;p=70;c=m2560;u=ch340;o=b/typec;r=none;s=none;v=5v");

        addRow(o, "mega-adk|Arduino Mega ADK|Arduino AVR|Mega 系列|ATmega2560 + MAX3421E|AVR 8 位|16 MHz|256 KB|8 KB SRAM|54|5 V|101.5 × 53.3 mm|ATmega16U2|arduino:avr:mega|"
                + "Arduino IDE（选 Mega ADK）|为 Android 手机外设设计的 Mega，多了一颗 MAX3421E USB Host 芯片和一个 USB-A 母口。|外形同 Mega 2560，但右侧多出一个 USB-A 大口和 MAX3421E 芯片；板面印 MEGA ADK。|"
                + "已停产，二手较多|f=mega;p=70;c=m2560;u=u16u2;o=b;r=none;s=other;v=5v");

        addRow(o, "leonardo|Arduino Leonardo|Arduino AVR|Leonardo 系列|ATmega32U4|AVR 8 位|16 MHz|32 KB|2.5 KB SRAM|20|5 V|68.6 × 53.4 mm|ATmega32U4 原生 USB|arduino:avr:leonardo|"
                + "Arduino IDE（选 Leonardo）|主控自带 USB，可以直接模拟键盘、鼠标、MIDI 设备，是做 HID 项目的经典板。|Uno 外形、Micro-USB 口，但没有 16U2/CH340——USB 直接进主控 32U4，板上印 LEONARDO。|"
                + "衍生板有 Micro、Pro Micro、Esplora（都是 32U4）|f=uno;p=30;c=m32u4;u=native;o=micro;r=none;s=none;v=5v");

        addRow(o, "micro|Arduino Micro|Arduino AVR|Leonardo 系列|ATmega32U4|AVR 8 位|16 MHz|32 KB|2.5 KB SRAM|20|5 V|48 × 18 mm|ATmega32U4 原生 USB|arduino:avr:micro|"
                + "Arduino IDE（选 Arduino Micro）|Leonardo 的缩小版，面包板友好，同样能模拟键鼠。|窄长条、Micro-USB、两排针；主控为 32U4，板上印 Arduino Micro。|"
                + "与 Pro Micro 引脚顺序不同，Micro 多 2 个引脚|f=nano;p=30;c=m32u4;u=native;o=micro;r=none;s=none;v=5v");

        addRow(o, "pro-micro|Pro Micro（32U4）|Arduino AVR|Leonardo 系列|ATmega32U4|AVR 8 位|16 MHz（3.3V 版 8 MHz）|32 KB|2.5 KB SRAM|18|5 V / 3.3 V|33 × 18 mm|ATmega32U4 原生 USB|arduino:avr:pro（需装 SparkFun 支持包）|"
                + "Arduino IDE / QMK 键盘固件|键盘圈最常用的主控小板，能直接模拟 HID，常被焊在自制键盘里。|比 Nano 更短更窄，两排各 12 针，Micro-USB 在短边；板上常印 Pro Micro 或 SparkFun。|"
                + "5V/16MHz 与 3.3V/8MHz 两种；也有 Type-C 版本|f=nano;p=24;c=m32u4;u=native;o=micro/typec;r=none;s=none;v=5v/3v3");

        addRow(o, "esplora|Arduino Esplora|Arduino AVR|Leonardo 系列|ATmega32U4|AVR 8 位|16 MHz|32 KB|2.5 KB SRAM|—|5 V|165 × 60 mm|ATmega32U4 原生 USB|arduino:avr:esplora|"
                + "Arduino IDE（选 Esplora）|把手柄做成了开发板：摇杆、按键、滑杆、光线、温度、蜂鸣器、彩色 LCD 全都焊好。|游戏手柄形状，板上有一块小 LCD 和摇杆，Micro-USB 在顶部。|"
                + "已停产，属于收藏级板卡|f=other;p=few;c=m32u4;u=native;o=micro;r=none;s=display;v=5v");

        addRow(o, "robot-control|Arduino Robot 控制板|Arduino AVR|Robot 系列|ATmega32U4|AVR 8 位|16 MHz|32 KB|2.5 KB SRAM|—|5 V|圆形控制板|ATmega32U4 原生 USB|arduino:avr:robotControl|"
                + "Arduino IDE（选 Robot Control）|Arduino 机器人套件的上层控制板，带 LCD、按键、电机接口。|圆形板，带小 LCD 和按键，四周有排线座。|"
                + "与 Robot Motor 板配套使用|f=other;p=few;c=m32u4;u=native;o=micro;r=none;s=display/driver;v=5v");

        addRow(o, "robot-motor|Arduino Robot 电机板|Arduino AVR|Robot 系列|ATmega32U4|AVR 8 位|16 MHz|32 KB|2.5 KB SRAM|—|5 V|圆形电机板|ATmega32U4 原生 USB|arduino:avr:robotMotor|"
                + "Arduino IDE（选 Robot Motor）|机器人套件的底层电机驱动板，负责两个轮子的编码器与 PWM。|圆形板，有明显的大电流电机座和电池接口。|"
                + "与 Robot Control 板叠在一起使用|f=other;p=few;c=m32u4;u=native;o=micro;r=none;s=driver;v=5v");

        addRow(o, "nano-ch340|Arduino Nano（CH340 版）|Arduino AVR|Nano 系列|ATmega328P|AVR 8 位|16 MHz|32 KB|2 KB SRAM|22（8 模拟）|5 V|45 × 18 mm|CH340G|arduino:avr:nano|"
                + "Arduino IDE（处理器选 ATmega328P）|最常见的 Nano 版本，面包板友好，价格极低。|窄长条、两排共 30 针、Mini-USB 口，USB 旁有 CH340 芯片；板上印 NANO V3.0。|"
                + "CH340 版与 FT232 版外观几乎一样，看 USB 旁的芯片；还有 Type-C 新款|f=nano;p=30;c=m328;u=ch340;o=mini;r=none;s=none;v=5v");

        addRow(o, "nano-ftdi|Arduino Nano（FT232 版）|Arduino AVR|Nano 系列|ATmega328P|AVR 8 位|16 MHz|32 KB|2 KB SRAM|22|5 V|45 × 18 mm|FT232RL|arduino:avr:nano|"
                + "Arduino IDE + FTDI 驱动|较早期的 Nano 或更贵的兼容板，串口芯片用原厂 FT232RL，稳定性好。|与 CH340 版同形，但 USB 旁是 28 脚的 FT232RL，板上印 FTDI。|"
                + "价格高于 CH340 版，常见于早期批次|f=nano;p=30;c=m328;u=ftdi;o=mini;r=none;s=none;v=5v");

        addRow(o, "nano-old|Arduino Nano（旧 bootloader）|Arduino AVR|Nano 系列|ATmega328P|AVR 8 位|16 MHz|32 KB|2 KB SRAM|22|5 V|45 × 18 mm|CH340 / FT232|arduino:avr:nano（处理器选 ATmega328P (Old Bootloader)）|"
                + "Arduino IDE（旧 bootloader 选项，57600 波特率）|2018 年前后的 Nano 使用 57600 波特率的旧 bootloader，直接下载会报错，需要在 IDE 里切换选项。|外观与普通 Nano 完全一致，无法目视区分，只能靠下载失败提示判断。|"
                + "下载报 avrdude 超时/同步失败时，先试旧 bootloader 选项|f=nano;p=30;c=m328;u=ch340/ftdi;o=mini;r=none;s=none;v=5v");

        addRow(o, "nano-every|Arduino Nano Every|Arduino 新板|Nano 系列|ATmega4809|AVR 8 位（新一代）|20 MHz|48 KB|6 KB SRAM|22|5 V|45 × 18 mm|板载 USB 桥接芯片（非 CH340）|arduino:megaavr:nona4809|"
                + "Arduino IDE + megaAVR 内核|Nano 的升级版，RAM 和 Flash 更大，价格与 Nano 接近。|与 Nano 同形，主控是 28 脚贴片 ATmega4809（不是 328P），USB 旁没有 CH340 字样。|"
                + "另有 Nano Every 带排针/无排针版本|f=nano;p=30;c=m4809;u=other;o=micro;r=none;s=none;v=5v");

        addRow(o, "pro-mini-5v|Arduino Pro Mini 5V/16MHz|Arduino AVR|Pro Mini 系列|ATmega328P|AVR 8 位|16 MHz|32 KB|2 KB SRAM|22|5 V|33 × 18 mm|无（需外接 USB-TTL）|arduino:avr:pro（5V/16MHz）|"
                + "外接 USB-TTL 下载 / ISP|没有 USB 口的最小 Arduino，靠 6 针排针接 USB-TTL 模块烧写，常用于成品焊接。|极窄小板，只有两排针和 6 针下载口，没有 USB 座；板背面有电压焊盘可切换 3.3V/5V。|"
                + "5V/16MHz 与 3.3V/8MHz 两个版本，看晶振和稳压芯片|f=nano;p=30;c=m328;u=none;o=none;r=none;s=none;v=5v");

        addRow(o, "pro-mini-3v3|Arduino Pro Mini 3.3V/8MHz|Arduino AVR|Pro Mini 系列|ATmega328P|AVR 8 位|8 MHz|32 KB|2 KB SRAM|22|3.3 V|33 × 18 mm|无（需外接 USB-TTL）|arduino:avr:pro（3.3V/8MHz）|"
                + "外接 USB-TTL 下载 / ISP|3.3V 版本的 Pro Mini，适合与 3.3V 传感器、电池供电项目配合。|外形同 Pro Mini，晶振为 8MHz 圆柱，稳压芯片为 3.3V 型号，板上常印 3.3V 8MHz。|"
                + "供电超过 3.6V 会烧板，接线前务必确认|f=nano;p=30;c=m328;u=none;o=none;r=none;s=none;v=3v3");

        addRow(o, "pro-mini-168|Arduino Pro Mini（ATmega168）|Arduino AVR|Pro Mini 系列|ATmega168|AVR 8 位|16 MHz|16 KB|1 KB SRAM|22|5 V|33 × 18 mm|无（需外接 USB-TTL）|arduino:avr:pro（ATmega168）|"
                + "外接 USB-TTL 下载|更早期的 Pro Mini，Flash 只有 16KB，程序稍大就会溢出。|外形与 328 版完全相同，只能靠主控丝印 ATmega168 区分。|"
                + "老库存较多，买前注意主控型号|f=nano;p=30;c=other;u=none;o=none;r=none;s=none;v=5v");

        addRow(o, "duemilanove|Arduino Duemilanove（2009）|Arduino AVR|经典老款|ATmega328P / ATmega168|AVR 8 位|16 MHz|32 KB|2 KB SRAM|20|5 V|68.6 × 53.3 mm|FTDI FT232RL|arduino:avr:uno（多数可兼容）|"
                + "Arduino IDE / ISP|2009 年的 Uno 前身，用 FTDI 芯片做 USB 转串口，自带电源自动切换电路。|Uno 外形、USB-B 方口，但 USB 旁是 FT232RL；板上印 DUEMILANOVE，常见绿色阻焊。|"
                + "有 168 与 328 两个主控版本|f=uno;p=30;c=m328;u=ftdi;o=b;r=none;s=none;v=5v");

        addRow(o, "diecimila|Arduino Diecimila|Arduino AVR|经典老款|ATmega168|AVR 8 位|16 MHz|16 KB|1 KB SRAM|20|5 V|68.6 × 53.3 mm|FTDI FT232RL|arduino:avr:diecimila|"
                + "Arduino IDE（老版本）/ ISP|2007 年的老古董，是很多人手里的第一块 Arduino。|与 Duemilanove 外形几乎一致，主控丝印为 ATmega168，板上印 DIECIMILA。|"
                + "已停产多年，注意电容老化|f=uno;p=30;c=other;u=ftdi;o=b;r=none;s=none;v=5v");

        addRow(o, "ethernet|Arduino Ethernet|Arduino AVR|网络板|ATmega328P + W5100|AVR 8 位|16 MHz|32 KB|2 KB SRAM|20|5 V|68.6 × 53.3 mm|无（用 ICSP 或外接 USB-TTL）|arduino:avr:ethernet|"
                + "Arduino IDE（选 Arduino Ethernet）|把网口做进 Uno 外形里，带 RJ45 和 PoE 供电模块接口。|Uno 外形，右侧有 RJ45 网口和 PoE 排针，没有 USB 座。|"
                + "也有带 PoE 模块的套装版|f=uno;p=30;c=m328;u=none;o=none;r=none;s=eth;v=5v");

        addRow(o, "yun|Arduino Yún|Arduino 新板|Yún 系列|ATmega32U4 + Atheros AR9331|AVR 8 位 + MIPS Linux|16 MHz / 400 MHz|32 KB + 16 MB|2.5 KB + 64 MB DDR2|20|5 V|68.6 × 53.3 mm|ATmega32U4 原生 USB|arduino:avr:yun|"
                + "Arduino IDE（选 Yún）+ 网页控制台|Uno 外形里塞了一台跑 OpenWrt 的 Linux 小电脑，能做 WiFi、SD 卡、网页服务。|Uno 外形但板上叠着金属屏蔽罩（AR9331）、RJ45 网口、Micro-SD 卡槽和 Micro-USB。|"
                + "注意与 Yún Mini 区分，后者是方形小板|f=uno;p=30;c=m32u4;u=native;o=micro;r=wifi;s=eth;v=5v");

        addRow(o, "yun-mini|Arduino Yún Mini|Arduino 新板|Yún 系列|ATSAMD21 + Atheros AR9331|ARM Cortex-M0+ + MIPS|48 MHz / 400 MHz|256 KB + 16 MB|32 KB + 64 MB|—|3.3 V|约 70 × 40 mm|ATSAMD21 原生 USB|arduino:samd:yunmini|"
                + "Arduino IDE（选 Yún Mini）|Yún 的缩小版，方形板，同样带 Linux 侧和 WiFi。|方形小板，金属屏蔽罩、网口座、Micro-SD 都在，USB 是 Micro 口。|"
                + "停产，二手市场偶尔可见|f=small;p=few;c=samd21;u=native;o=micro;r=wifi;s=eth;v=3v3");

        addRow(o, "zero|Arduino Zero|Arduino 新板|Zero 系列|ATSAMD21G18|ARM Cortex-M0+|48 MHz|256 KB|32 KB SRAM|20|3.3 V|68.6 × 53.4 mm|ATSAMD21 原生 USB（Micro）|arduino:samd:arduino_zero_native|"
                + "Arduino IDE（选 Arduino Zero）|Uno 外形的 32 位板，带 EDBG 调试芯片，是 SAMD 系列的原型。|Uno 外形、Micro-USB；板上有两个 USB 口（原生 + EDBG 调试），丝印 ZERO。|"
                + "国内少见的原厂板，兼容板多做成 M0|f=uno;p=30;c=samd21;u=native;o=micro;r=none;s=none;v=3v3");

        addRow(o, "due|Arduino Due|Arduino 新板|Due 系列|ATSAM3X8E|ARM Cortex-M3|84 MHz|512 KB|96 KB SRAM|54|3.3 V|101.5 × 53.3 mm|ATSAM3X8E 原生 USB（Micro）|arduino:samd:arduino_due_x|"
                + "Arduino IDE（选 Arduino Due）|第一块 32 位 Arduino，Mega 外形，双 DAC 输出。|Mega 尺寸、Micro-USB，主控是 100 脚 SAM3X8E，板上印 DUE；所有 IO 都是 3.3V，接了 5V 会烧。|"
                + "已停产；注意 5V 不耐受|f=mega;p=70;c=samd51;u=native;o=micro;r=none;s=none;v=3v3");

        addRow(o, "mkr-wifi-1010|Arduino MKR WiFi 1010|Arduino 新板|MKR 系列|ATSAMD21 + u-blox NINA-W102|ARM Cortex-M0+|48 MHz|256 KB|32 KB SRAM|—|3.3 V|61.5 × 25 mm|ATSAMD21 原生 USB（Micro）|arduino:samd:mkrwifi1010|"
                + "Arduino IDE + SAMD 内核|面向物联网的小板，板载 WiFi/蓝牙和锂电池充电电路。|细长小板，Micro-USB，板上有 NINA-W102 金属模块和 JST 电池座，丝印 MKR。|"
                + "MKR 家族型号多（NB、GSM、Zero、RS485），形状一致|f=small;p=30;c=samd21;u=native;o=micro;r=wifi_bt;s=none;v=3v3");

        addRow(o, "mkr-zero|Arduino MKR Zero|Arduino 新板|MKR 系列|ATSAMD21|ARM Cortex-M0+|48 MHz|256 KB|32 KB SRAM|—|3.3 V|61.5 × 25 mm|ATSAMD21 原生 USB|arduino:samd:mkrzero|"
                + "Arduino IDE + SAMD 内核|为音频和 SD 卡设计的小板，带 I2S 和 Micro-SD 槽。|MKR 外形，板上有 Micro-SD 卡槽，没有无线模块。|"
                + "与 MKR WiFi 1010 外形相同，看有无 SD 槽|f=small;p=30;c=samd21;u=native;o=micro;r=none;s=none;v=3v3");

        addRow(o, "nano-33-iot|Arduino Nano 33 IoT|Arduino 新板|Nano 33 系列|ATSAMD21 + u-blox NINA-W102|ARM Cortex-M0+|48 MHz|256 KB|32 KB SRAM|22|3.3 V|45 × 18 mm|ATSAMD21 原生 USB|arduino:samd:nano_33_iot|"
                + "Arduino IDE + SAMD 内核|Nano 外形 + WiFi/蓝牙，做小型物联网节点很方便。|与经典 Nano 同形但 Micro-USB 旁没有串口芯片，板上多一块方形 NINA 模块，丝印 NANO 33 IoT。|"
                + "3.3V 逻辑，5V 只能接 VIN|f=nano;p=30;c=samd21;u=native;o=micro;r=wifi_bt;s=none;v=3v3");

        addRow(o, "nano-33-ble|Arduino Nano 33 BLE|Arduino 新板|Nano 33 系列|Nordic nRF52840|ARM Cortex-M4F|64 MHz|1 MB|256 KB SRAM|22|3.3 V|45 × 18 mm|nRF52840 原生 USB|arduino:mbed_nano:nano33ble|"
                + "Arduino IDE + mbed_nano 内核|基于 nRF52840 的蓝牙小板，支持 BLE 5 和蓝牙 Mesh。|Nano 外形，板上有大块 nRF52840 模块与天线，丝印 NANO 33 BLE。|"
                + "Sense 版多一堆传感器|f=nano;p=30;c=nrf52840;u=native;o=micro;r=bt;s=none;v=3v3");

        addRow(o, "nano-33-ble-sense|Arduino Nano 33 BLE Sense|Arduino 新板|Nano 33 系列|Nordic nRF52840 + 传感器组|ARM Cortex-M4F|64 MHz|1 MB|256 KB SRAM|22|3.3 V|45 × 18 mm|nRF52840 原生 USB|arduino:mbed_nano:nano33ble|"
                + "Arduino IDE + mbed_nano 内核|自带九轴 IMU、温湿度、气压、麦克风、颜色和手势传感器的蓝牙板。|外形同 Nano 33 BLE，但板上元件更密，能看到多颗小传感器芯片。|"
                + "有 Sense（Rev1/Rev2）与普通 BLE 之分|f=nano;p=30;c=nrf52840;u=native;o=micro;r=bt;s=none;v=3v3");

        addRow(o, "giga-r1|Arduino GIGA R1 WiFi|Arduino 新板|GIGA 系列|STM32H747 + Murata 1DX|ARM Cortex-M7 + M4|480 MHz / 240 MHz|2 MB + 16 MB|1 MB SRAM|76|3.3 V（部分 5V 耐受）|101.5 × 53.3 mm|STM32H747 原生 USB（Type-C）|arduino:mbed_giga:giga|"
                + "Arduino IDE + GIGA 内核|Mega 外形的旗舰板，双核 STM32H7，带 WiFi/蓝牙、音频、JTAG 调试口。|Mega 大小、Type-C 口，板上有 Murata 无线模块和两个 USB 口（Type-C + USB-A）。|"
                + "GIGA Display Shield 可叠加|f=mega;p=70;c=stm32h7;u=native;o=typec;r=wifi_bt;s=none;v=3v3");

        addRow(o, "nano-r4|Arduino Nano R4|Arduino 新板|Nano R4 系列|Renesas RA4M1|ARM Cortex-M4|48 MHz|256 KB|32 KB SRAM|22|5 V|45 × 18 mm|RA4M1 原生 USB（Type-C）|arduino:renesas_uno:nanor4|"
                + "Arduino IDE 2.x + Renesas 内核|2024 年推出的 Nano 新版，Type-C、5V 逻辑，兼容经典 Nano 外形。|Nano 尺寸但接口为 Type-C，无 CH340/FT232，USB 直连 RA4M1，丝印 NANO R4。|"
                + "与 Uno R4 同一颗主控|f=nano;p=30;c=ra4m1;u=native;o=typec;r=none;s=none;v=5v");
    }

    private static void addRow(ArrayList<Board> o, String raw) {
        o.add(Board.parse(raw));
    }
}
