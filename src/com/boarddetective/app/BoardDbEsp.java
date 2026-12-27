package com.boarddetective.app;

import java.util.ArrayList;

/** ESP32 / ESP8266 系列资料 */
final class BoardDbEsp {

    private BoardDbEsp() {
    }

    static void add(ArrayList<Board> o) {
        o.add(Board.parse("esp32-devkit-v1|ESP32 DevKit V1（30 针）|ESP32|ESP32 DevKit|ESP32-WROOM-32|Xtensa LX6 双核|240 MHz|4 MB Flash|520 KB SRAM|30|3.3 V|约 55 × 28 mm|CP2102|arduino:esp32:esp32（ESP32 Dev Module）|"
                + "Arduino IDE + ESP32 内核 / esptool|最常见的 ESP32 入门板，双核 WiFi + 蓝牙，引脚两排各 15 个。|黑色 PCB、Micro-USB，板上是带金属屏蔽罩的 ESP32-WROOM-32 模块，USB 旁有一颗 CP2102。|"
                + "也有 CH340 版、38 针版；注意 30 针与 38 针引脚定义不同|f=small;p=30;c=esp32;u=cp2102;o=micro;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("esp32-devkit-38|ESP32 DevKit V1（38 针 / CH340）|ESP32|ESP32 DevKit|ESP32-WROOM-32|Xtensa LX6 双核|240 MHz|4 MB Flash|520 KB SRAM|38|3.3 V|约 55 × 28 mm|CH340C|arduino:esp32:esp32（ESP32 Dev Module）|"
                + "Arduino IDE + ESP32 内核 / esptool|38 针版本把 GND、3V3 等电源脚补齐，接线更宽松，常见于国产套件。|比 30 针版多一排电源脚，USB 旁是 CH340；板上丝印常写 ESP32 DEVKIT V1。|"
                + "NB 版把 CH340 换成 CP2102；还有 Type-C 新版|f=small;p=40;c=esp32;u=ch340;o=micro/typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("nodemcu-32s|NodeMCU-32S|ESP32|NodeMCU|ESP32-WROOM-32|Xtensa LX6 双核|240 MHz|4 MB Flash|520 KB SRAM|38|3.3 V|约 56 × 28 mm|CP2102|arduino:esp32:esp32（NodeMCU-32S）|"
                + "Arduino IDE + ESP32 内核|打着 NodeMCU 品牌的 ESP32 板，与 DevKit V1 几乎一样，做工更整齐。|板面印 NodeMCU-32S，USB 旁是 CP2102 或 CH340，模块为 WROOM-32。|"
                + "安信可原厂为 CP2102；兼容板可能用 CH340|f=small;p=40;c=esp32;u=cp2102;o=micro;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("esp32-wroom-module|ESP32-WROOM-32 裸模块|ESP32|裸模块|ESP32-WROOM-32|Xtensa LX6 双核|240 MHz|4 MB Flash|520 KB SRAM|38|3.3 V|25.5 × 18 mm|无（需外接 USB-TTL）|arduino:esp32:esp32|"
                + "外接 USB-TTL + esptool，需手动进入下载模式|单独的 ESP32 模块，通常焊在自制板或转接板上，没有 USB 口。|只有 38 个半孔焊盘和金属屏蔽罩，背面印 ESP32-WROOM-32，无 USB 座。|"
                + "WROOM-32D、32E、32UE 引脚基本一致，天线形式不同|f=module;p=40;c=esp32;u=none;o=none;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("esp32-wrover-kit|ESP32-WROVER-KIT|ESP32|开发套件|ESP32-WROVER|Xtensa LX6 双核|240 MHz|4 MB Flash + 8 MB PSRAM|520 KB + 8 MB PSRAM|—|3.3 V|约 100 × 32 mm|FTDI FT2232H|arduino:esp32:esp32（ESP32 Wrover Module）|"
                + "Arduino IDE + ESP32 内核|乐鑫官方的多媒体开发套件，自带 3.2 寸 LCD、摄像头排线座和 JTAG 调试口。|长条板，正面一块 LCD 和摄像头座，板上有 FTDI FT2232H 与两个 USB 口（一个调试、一个串口）。|"
                + "有带摄像头/不带摄像头两个版本|f=small;p=40;c=esp32;u=ftdi;o=micro;r=wifi_bt;s=display/cam;v=3v3"));

        o.add(Board.parse("esp32-cam|ESP32-CAM（AI-Thinker）|ESP32|摄像头板|ESP32-S 模块|Xtensa LX6 双核|240 MHz|4 MB Flash|520 KB + 4 MB PSRAM|—|5 V 供电 / 3.3 V 逻辑|27 × 40.5 mm|无（需 USB-TTL 下载）|arduino:esp32:esp32（AI Thinker ESP32-CAM）|"
                + "USB-TTL 下载（IO0 接地进入下载模式）|十几块钱的摄像头小板，做图传、人脸识别入门项目最常用。|板上直接焊着 OV2640 摄像头和 TF 卡槽，没有 USB 口，只有一排排针；背面有 ESP32-S 模块。|"
                + "另有 ESP32-CAM-MB（带 USB 底板）与 3.3V 供电注意事项|f=small;p=few;c=esp32;u=none;o=none;r=wifi_bt;s=cam;v=3v3"));

        o.add(Board.parse("esp32-s3-devkitc-1|ESP32-S3-DevKitC-1|ESP32|ESP32-S3 DevKit|ESP32-S3-WROOM-1|Xtensa LX7 双核|240 MHz|8 MB Flash|512 KB SRAM + PSRAM|44|3.3 V|约 63 × 25.5 mm|ESP32-S3 原生 USB（Type-C）|arduino:esp32:esp32（ESP32S3 Dev Module）|"
                + "Arduino IDE + ESP32 内核 2.0.3 以上|带 AI 指令和原生 USB 的新一代 ESP32，可直接模拟键鼠、U 盘。|Type-C 口、两排各 22 针，模块为 ESP32-S3-WROOM-1，板上常有两个 USB 口（UART + USB）。|"
                + "有 8MB/16MB Flash 与 N8R8/N16R8 等版本|f=small;p=40;c=esp32s3;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("esp32-s2-saola-1|ESP32-S2-Saola-1|ESP32|ESP32-S2 开发板|ESP32-S2-WROVER|Xtensa LX7 单核|240 MHz|4 MB Flash + 2 MB PSRAM|320 KB SRAM|—|3.3 V|约 63 × 25.5 mm|ESP32-S2 原生 USB（Micro）|arduino:esp32:esp32（ESP32S2 Dev Module）|"
                + "Arduino IDE + ESP32 内核|乐鑫官方的 S2 开发板，只有 WiFi 没有蓝牙，但 USB 支持很全。|细长板、Micro-USB，模块为 ESP32-S2-WROVER（带屏蔽罩），板上印 SAOLA。|"
                + "S2 系列还有 DevKitM、Pico 等形态|f=small;p=40;c=esp32s2;u=native;o=micro;r=wifi;s=none;v=3v3"));

        o.add(Board.parse("esp32-c3-devkitm-1|ESP32-C3-DevKitM-1|ESP32|ESP32-C3 DevKit|ESP32-C3-MINI-1|RISC-V 单核|160 MHz|4 MB Flash|400 KB SRAM|30|3.3 V|约 55 × 25 mm|ESP32-C3 原生 USB（Micro）|arduino:esp32:esp32（ESP32C3 Dev Module）|"
                + "Arduino IDE + ESP32 内核 2.0 以上|乐鑫官方 C3 开发板，RISC-V 内核，便宜省电，带 WiFi/蓝牙 5。|小板、Micro-USB，模块是方形 ESP32-C3-MINI-1，丝印清晰。|"
                + "C3 系列兼容板极多，引脚数各不相同|f=small;p=30;c=esp32c3;u=native;o=micro;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("esp32-c6-devkitc-1|ESP32-C6-DevKitC-1|ESP32|ESP32-C6 DevKit|ESP32-C6-WROOM-1|RISC-V 单核|160 MHz|8 MB Flash|512 KB SRAM|30|3.3 V|约 63 × 25.5 mm|ESP32-C6 原生 USB（Type-C）|arduino:esp32:esp32（ESP32C6 Dev Module）|"
                + "Arduino IDE + ESP32 内核 3.0 以上|支持 WiFi 6、蓝牙 5、Thread/Zigbee 的新款 RISC-V 板，是 C3 的升级。|Type-C、细长板，模块为 ESP32-C6-WROOM-1，板上印 C6。|"
                + "C6 内核需要较新的 Arduino-ESP32 版本|f=small;p=30;c=esp32c6;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("esp32-c3-supermini|ESP32-C3 SuperMini|ESP32|迷你板|ESP32-C3FN4|RISC-V 单核|160 MHz|4 MB Flash|400 KB SRAM|—|3.3 V|22.5 × 18 mm|ESP32-C3 原生 USB（Type-C）|arduino:esp32:esp32（ESP32C3 Dev Module）|"
                + "Arduino IDE + ESP32 内核|拇指大小的 C3 板，Type-C 供电，常被做成传感器节点。|极小方形板、Type-C 在短边，只有两排半孔/排针，板上印 SuperMini。|"
                + "MakerGO、Nologo 等多家贴牌，引脚一致|f=small;p=few;c=esp32c3;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("esp32-c6-supermini|ESP32-C6 SuperMini|ESP32|迷你板|ESP32-C6FH4|RISC-V 单核|160 MHz|4 MB Flash|512 KB SRAM|—|3.3 V|约 23 × 18 mm|ESP32-C6 原生 USB（Type-C）|arduino:esp32:esp32（ESP32C6 Dev Module）|"
                + "Arduino IDE + ESP32 内核 3.0 以上|C3 SuperMini 的 C6 版本，多了 WiFi 6 和 Thread。|外形与 C3 SuperMini 几乎一样，只能看模块丝印 C6 或板底印字区分。|"
                + "2024 年后新出的贴牌板|f=small;p=few;c=esp32c6;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("esp32-c3-zero|Waveshare ESP32-C3-Zero|ESP32|迷你板|ESP32-C3-MINI-1|RISC-V 单核|160 MHz|4 MB Flash|400 KB SRAM|—|3.3 V|约 23 × 18 mm|ESP32-C3 原生 USB（Type-C）|arduino:esp32:esp32（ESP32C3 Dev Module）|"
                + "Arduino IDE + ESP32 内核|微雪出的 C3 小板，Type-C 口，板载 RGB LED 和排针。|板子正面印 ESP32-C3-Zero，模块为 MINI-1，Type-C 在短边。|"
                + "同系列还有 C6-Zero、S3-Zero|f=small;p=few;c=esp32c3;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("esp32-c6-zero|Waveshare ESP32-C6-Zero|ESP32|迷你板|ESP32-C6-MINI-1|RISC-V 单核|160 MHz|4 MB Flash|512 KB SRAM|—|3.3 V|约 23 × 18 mm|ESP32-C6 原生 USB（Type-C）|arduino:esp32:esp32（ESP32C6 Dev Module）|"
                + "Arduino IDE + ESP32 内核 3.0 以上|C6 版本的 Zero 小板，带 WiFi 6 / Thread。|外形与 C3-Zero 一致，看板上丝印或模块型号区分。|"
                + "注意与 C3-Zero 引脚不完全相同|f=small;p=few;c=esp32c6;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("xiao-esp32c3|Seeed XIAO ESP32-C3|ESP32|XIAO 系列|ESP32-C3|RISC-V 单核|160 MHz|4 MB Flash|400 KB SRAM|—|3.3 V|20 × 17.5 mm|ESP32-C3 原生 USB（Type-C）|arduino:esp32:esp32（XIAO_ESP32C3）|"
                + "Arduino IDE + ESP32 内核 2.0.5 以上|Seeed 的拇指板，做工好，适合可穿戴。|极小方形、Type-C，板上有 Seeed 标志和 XIAO 字样，背面是半孔焊盘。|"
                + "XIAO 系列还有 C6、S3、RP2040、SAMD21 等|f=small;p=few;c=esp32c3;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("xiao-esp32c6|Seeed XIAO ESP32-C6|ESP32|XIAO 系列|ESP32-C6|RISC-V 单核|160 MHz|4 MB Flash|512 KB SRAM|—|3.3 V|20 × 17.5 mm|ESP32-C6 原生 USB（Type-C）|arduino:esp32:esp32（XIAO_ESP32C6）|"
                + "Arduino IDE + ESP32 内核 3.0 以上|XIAO 家族的 C6 版本，支持 WiFi 6 和 Thread。|与 XIAO C3 同形，Type-C 口，只能靠丝印区分。|"
                + "另有带天线座版本|f=small;p=few;c=esp32c6;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("xiao-esp32s3|Seeed XIAO ESP32-S3|ESP32|XIAO 系列|ESP32-S3|Xtensa LX7 双核|240 MHz|8 MB Flash|512 KB SRAM|—|3.3 V|20 × 17.5 mm|ESP32-S3 原生 USB（Type-C）|arduino:esp32:esp32（XIAO_ESP32S3）|"
                + "Arduino IDE + ESP32 内核 2.0.11 以上|带摄像头接口和麦克风的 XIAO，适合做语音/视觉小项目。|同 XIAO 外形，板上有摄像头排线座和麦克风孔。|"
                + "有 Sense（带摄像头）与普通版|f=small;p=few;c=esp32s3;u=native;o=typec;r=wifi_bt;s=cam;v=3v3"));

        o.add(Board.parse("wemos-d1-r32|Wemos D1 R32（ESP32）|ESP32|Uno 外形|ESP32-WROOM-32|Xtensa LX6 双核|240 MHz|4 MB Flash|520 KB SRAM|—|3.3 V|68.6 × 53.4 mm|CH340|arduino:esp32:esp32（ESP32 Dev Module）|"
                + "Arduino IDE + ESP32 内核|把 ESP32 做成 Uno 外形，可以直接插 Uno 扩展板，是升级老项目最省事的方案。|Uno 尺寸、双排针，但丝印写 D1 R32 / ESP32，USB 旁为 CH340，板上没有 16U2。|"
                + "注意 IO 是 3.3V，插 5V 扩展板要小心|f=uno;p=30;c=esp32;u=ch340;o=micro;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("lolin32|LOLIN32 / D32 开发板|ESP32|LOLIN 系列|ESP32-WROOM-32|Xtensa LX6 双核|240 MHz|4 MB Flash|520 KB SRAM|30|3.3 V|约 58 × 25.4 mm|CP2102|arduino:esp32:esp32（ESP32 Dev Module）|"
                + "Arduino IDE + ESP32 内核|Wemos 出品的 ESP32 板，板载锂电池充电，体积紧凑。|黑/蓝 PCB、Micro-USB，板上有电池接口和 CP2102，丝印 LOLIN32。|"
                + "后续型号有 LOLIN32 Lite、D32 Pro|f=small;p=30;c=esp32;u=cp2102;o=micro;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("lolin-s3|LOLIN S3 / Wemos S3|ESP32|LOLIN 系列|ESP32-S3-WROOM-1|Xtensa LX7 双核|240 MHz|8 MB Flash|512 KB SRAM|40|3.3 V|约 60 × 25.4 mm|ESP32-S3 原生 USB（Type-C）|arduino:esp32:esp32（LOLIN S3）|"
                + "Arduino IDE + ESP32 内核 2.0.5 以上|Wemos 的 S3 板，带 RGB LED 和电池管理，屏幕扩展方便。|Type-C、两排共 40 针，板上有 0.96 寸 OLED 焊盘位（部分版本已焊）。|"
                + "有带屏与不带屏版本|f=small;p=40;c=esp32s3;u=native;o=typec;r=wifi_bt;s=display;v=3v3"));

        o.add(Board.parse("m5stack-core|M5Stack Core（Basic/Gray）|ESP32|M5Stack|ESP32-D0WDQ6|Xtensa LX6 双核|240 MHz|16 MB Flash|520 KB SRAM|—|5 V 输入 / 3.3 V 逻辑|54 × 54 × 17 mm|CP2102 / CH9102|arduino:esp32:esp32（M5Stack-Core-ESP32）|"
                + "Arduino IDE + ESP32 内核 + M5Stack 库|方块外壳的模块化套件，自带屏幕、按键、电池和扩展总线。|明显的方形塑料外壳，正面 2 寸彩屏和三个按键，背面有磁吸和扩展接口。|"
                + "Core2 换成 ESP32-S3 并加触摸屏；Gray 带 MPU6886|f=small;p=few;c=esp32;u=cp2102;o=typec/micro;r=wifi_bt;s=display;v=3v3"));

        o.add(Board.parse("m5stamp-c3|M5Stamp C3|ESP32|M5Stack|ESP32-C3|RISC-V 单核|160 MHz|4 MB Flash|400 KB SRAM|—|3.3 V|约 30 × 20 mm|ESP32-C3 原生 USB（Type-C）|arduino:esp32:esp32（ESP32C3 Dev Module）|"
                + "Arduino IDE + ESP32 内核|邮票孔小模块，可贴片也可插针，带 RGB LED。|方形小板、Type-C，四周半孔焊盘，背面印 M5Stamp C3。|"
                + "有 C3U（带 USB-A 插头）与普通 C3|f=small;p=few;c=esp32c3;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("m5nano-c6|M5Nano C6|ESP32|M5Stack|ESP32-C6|RISC-V 单核|160 MHz|4 MB Flash|512 KB SRAM|—|3.3 V|约 25 × 18 mm|ESP32-C6 原生 USB（Type-C）|arduino:esp32:esp32（ESP32C6 Dev Module）|"
                + "Arduino IDE + ESP32 内核 3.0 以上|极小的 C6 板，带红外发射和 RGB LED，适合做遥控节点。|板子极小、Type-C，正面有红外灯和按键，印 M5NanoC6。|"
                + "M5 家族里最小的 C6 板|f=small;p=few;c=esp32c6;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("ttgo-t-display|TTGO T-Display|ESP32|TTGO|ESP32-WROOM-32|Xtensa LX6 双核|240 MHz|4 MB Flash|520 KB SRAM|—|3.3 V|约 51 × 25 mm|CP2102|arduino:esp32:esp32（ESP32 Dev Module）|"
                + "Arduino IDE + ESP32 内核|带 1.14 寸彩屏和电池接口的小板，做桌面小工具很合适。|板正面有一块 1.14 寸 LCD，两个侧键，背面是电池座和 WROOM 模块。|"
                + "另有 T-Display S3、T-QT 等衍生型号|f=small;p=30;c=esp32;u=cp2102;o=typec/micro;r=wifi_bt;s=display;v=3v3"));

        o.add(Board.parse("heltec-wifi-lora-32|Heltec WiFi LoRa 32（V2/V3）|ESP32|LoRa 板|ESP32 + SX1276/SX1262|Xtensa LX6 双核|240 MHz|8 MB Flash|520 KB SRAM|—|3.3 V|约 51 × 25 mm|CP2102|arduino:esp32:esp32（Heltec WiFi LoRa 32）|"
                + "Arduino IDE + ESP32 内核 + Heltec 库|带 LoRa 和 0.96 寸 OLED 的物联网板，适合做远距离传感网。|板上有 OLED 屏、LoRa 金属屏蔽罩、SMA 天线座，丝印 Heltec。|"
                + "V2 用 SX1276（433/868/915MHz），V3 用 SX1262|f=small;p=30;c=esp32;u=cp2102;o=typec/micro;r=wifi_bt;s=display;v=3v3"));

        o.add(Board.parse("dfrobot-beetle-esp32c3|DFRobot Beetle ESP32-C3|ESP32|迷你板|ESP32-C3|RISC-V 单核|160 MHz|4 MB Flash|400 KB SRAM|—|3.3 V|约 25 × 20 mm|ESP32-C3 原生 USB（Type-C）|arduino:esp32:esp32（ESP32C3 Dev Module）|"
                + "Arduino IDE + ESP32 内核|DFRobot 的甲虫系列小板，引出的 IO 少但体积小，适合可穿戴。|Type-C 口、板身印 Beetle ESP32-C3，只有一排半孔焊盘。|"
                + "同系列还有 Beetle ESP32-C6|f=small;p=few;c=esp32c3;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("feather-esp32s3|Adafruit Feather ESP32-S3|ESP32|Feather 系列|ESP32-S3|Xtensa LX7 双核|240 MHz|8 MB Flash|512 KB SRAM|—|3.3 V|50.8 × 22.8 mm|ESP32-S3 原生 USB（Type-C）|arduino:esp32:esp32（Adafruit Feather ESP32-S3）|"
                + "Arduino IDE + ESP32 内核|Adafruit Feather 标准外形，带锂电池充电和 STEMMA QT 接口。|细长板、Type-C，板上有 JST 电池座和两个 Qwiic 接口，丝印 Feather ESP32-S3。|"
                + "有 4MB/8MB Flash、带摄像头等版本|f=small;p=30;c=esp32s3;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("feather-esp32c6|Adafruit Feather ESP32-C6|ESP32|Feather 系列|ESP32-C6|RISC-V 单核|160 MHz|4 MB Flash|512 KB SRAM|—|3.3 V|50.8 × 22.8 mm|ESP32-C6 原生 USB（Type-C）|arduino:esp32:esp32（Adafruit Feather ESP32-C6）|"
                + "Arduino IDE + ESP32 内核 3.0 以上|Feather 外形的 C6 板，支持 WiFi 6 与 Thread，适合低功耗传感。|外形与 Feather S3 相同，看板底丝印与模块型号区分。|"
                + "另有 Feather ESP32-C6 4MB/8MB 版本|f=small;p=30;c=esp32c6;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("qtpy-esp32c3|Adafruit QT Py ESP32-C3|ESP32|QT Py 系列|ESP32-C3|RISC-V 单核|160 MHz|4 MB Flash|400 KB SRAM|—|3.3 V|22 × 17.8 mm|ESP32-C3 原生 USB（Type-C）|arduino:esp32:esp32（Adafruit QT Py ESP32-C3）|"
                + "Arduino IDE + ESP32 内核|Adafruit 的超小板，带 STEMMA QT 接口，适合快速接线做原型。|极小方形板、Type-C，板上有 STEMMA QT 小接口和 NeoPixel。|"
                + "QT Py 家族还有 S3、C6、RP2040|f=small;p=few;c=esp32c3;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("weact-esp32c3|WeAct Studio ESP32-C3|ESP32|迷你板|ESP32-C3-MINI-1|RISC-V 单核|160 MHz|4 MB Flash|400 KB SRAM|—|3.3 V|约 25 × 20 mm|ESP32-C3 原生 USB（Type-C）|arduino:esp32:esp32（ESP32C3 Dev Module）|"
                + "Arduino IDE + ESP32 内核|深圳 WeAct 出的高性价比 C3 小板，做工和资料都不错。|Type-C、黑色 PCB，板背印 WeAct Studio 与引脚图。|"
                + "有 4MB/16MB Flash 版本|f=small;p=few;c=esp32c3;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("nodemcu-v1|NodeMCU V1.0（ESP8266）|ESP8266|NodeMCU|ESP8266 ESP-12E|Xtensa L106|80 MHz|4 MB Flash|80 KB DRAM|30|3.3 V|约 49 × 26 mm|CP2102|arduino:esp8266:esp8266（NodeMCU 1.0）|"
                + "Arduino IDE + ESP8266 内核|让 ESP8266 火起来的第一块开发板，USB 转串口和自动下载电路齐全。|细长板、Micro-USB，两排各 15 针；板上有一块大字 NodeMCU 与 ESP-12E 模块。|"
                + "V2 用 CP2102，V3 改成 CH340 且更窄|f=small;p=30;c=esp8266;u=cp2102;o=micro;r=wifi;s=none;v=3v3"));

        o.add(Board.parse("nodemcu-v3|NodeMCU V3（ESP8266 / CH340）|ESP8266|NodeMCU|ESP8266 ESP-12F|Xtensa L106|80 MHz|4 MB Flash|80 KB DRAM|30|3.3 V|约 49 × 25 mm|CH340G|arduino:esp8266:esp8266（NodeMCU 1.0）|"
                + "Arduino IDE + ESP8266 内核|最常见的 ESP8266 板，比 V1 窄一点，价格更低。|Micro-USB、CH340、ESP-12F 模块，板上印 NodeMCU V3 / LoLin。|"
                + "LoLin 版与 Amica 版引脚顺序略有差别|f=small;p=30;c=esp8266;u=ch340;o=micro;r=wifi;s=none;v=3v3"));

        o.add(Board.parse("d1-mini|Wemos D1 Mini（ESP8266）|ESP8266|D1 mini 系列|ESP8266 ESP-12F|Xtensa L106|80 MHz|4 MB Flash|80 KB DRAM|11|3.3 V|34 × 25.6 mm|CH340|arduino:esp8266:esp8266（LOLIN(WEMOS) D1 mini）|"
                + "Arduino IDE + ESP8266 内核|体积小、带屏蔽罩的经典 WiFi 板，配 D1 mini 扩展板可层层叠加。|方形小板、Micro-USB，板上有 ESP-12F 模块和 CH340，丝印 D1 mini。|"
                + "另有 Pro（CP2104 + 外置天线）、Lite（ESP8285）|f=small;p=few;c=esp8266;u=ch340;o=micro;r=wifi;s=none;v=3v3"));

        o.add(Board.parse("d1-mini-pro|Wemos D1 Mini Pro|ESP8266|D1 mini 系列|ESP8266 ESP-12F|Xtensa L106|80 MHz|16 MB Flash|80 KB DRAM|11|3.3 V|34 × 25.6 mm|CP2104|arduino:esp8266:esp8266（LOLIN(WEMOS) D1 mini Pro）|"
                + "Arduino IDE + ESP8266 内核|D1 mini 的增强版，Flash 更大，带陶瓷天线和 IPEX 外置天线座。|比普通 D1 mini 多一个天线切换电阻和 IPEX 座，USB 旁为 CP2104。|"
                + "有 16MB 与 4MB 两个批次|f=small;p=few;c=esp8266;u=cp2102;o=micro;r=ipx;s=none;v=3v3"));

        o.add(Board.parse("d1-r2|Wemos D1 R2（Uno 外形）|ESP8266|D1 系列|ESP8266 ESP-12F|Xtensa L106|80 MHz|4 MB Flash|80 KB DRAM|—|3.3 V|68.6 × 53.4 mm|CH340|arduino:esp8266:esp8266（LOLIN(WEMOS) D1 R2 & mini）|"
                + "Arduino IDE + ESP8266 内核|把 ESP8266 做成 Uno 外形，可以直接用 Uno 扩展板。|Uno 尺寸、Micro-USB、CH340，板上印 D1 R2；IO 只有 3.3V。|"
                + "与 D1 R32（ESP32 版）名字相近但主控不同|f=uno;p=30;c=esp8266;u=ch340;o=micro;r=wifi;s=none;v=3v3"));

        o.add(Board.parse("esp-01s|ESP-01S 模块|ESP8266|裸模块|ESP8266 ESP-01S|Xtensa L106|80 MHz|1 MB Flash|80 KB DRAM|8|3.3 V|24.8 × 14.3 mm|无|arduino:esp8266:esp8266（Generic ESP8266 Module）|"
                + "外接 USB-TTL，需手动拉 IO0 进入下载|最便宜的 WiFi 模块，只有 8 个引脚，通常插在继电器板上用。|蓝色小方块、双排 2×4 针、板载蛇形天线，没有 USB。|"
                + "ESP-01 为 1MB，ESP-01S 换了新 Flash，引脚相同|f=module;p=few;c=esp8266;u=none;o=none;r=wifi;s=none;v=3v3"));

        o.add(Board.parse("esp-12f-module|ESP-12F 模块|ESP8266|裸模块|ESP8266 ESP-12F|Xtensa L106|80 MHz|4 MB Flash|80 KB DRAM|—|3.3 V|24 × 16 mm|无|arduino:esp8266:esp8266（Generic ESP8266 Module）|"
                + "贴片使用，需自制底板或转接板|NodeMCU、D1 mini 上用的就是它，单独买来是带屏蔽罩的贴片模块。|金属屏蔽罩、四周半孔焊盘、背面蛇形天线，没有 USB。|"
                + "ESP-12E 与 12F 引脚兼容，Flash 容量不同|f=module;p=few;c=esp8266;u=none;o=none;r=wifi;s=none;v=3v3"));

        o.add(Board.parse("sonoff-basic|Sonoff Basic（ESP8266）|ESP8266|智能开关|ESP8266 ESP-12F|Xtensa L106|80 MHz|1 MB Flash|80 KB DRAM|—|3.3 V|约 88 × 40 mm|无|arduino:esp8266:esp8266（Generic ESP8266 Module）|"
                + "需焊线用 USB-TTL 刷机（Tasmota/ESPHome）|十几块钱的 WiFi 开关，拆开就是一块 ESP8266 + 继电器板。|白色塑料外壳、接线端子、继电器，拆开后可见 ESP-12F 模块，没有 USB。|"
                + "Sonoff 系列型号多（POW、TH16、4CH），主控都是 ESP8266/ESP32|f=other;p=few;c=esp8266;u=none;o=none;r=wifi;s=driver;v=3v3"));

        o.add(Board.parse("huzzah-esp8266|Adafruit HUZZAH ESP8266|ESP8266|Feather 系列|ESP8266 ESP-12S|Xtensa L106|80 MHz|4 MB Flash|80 KB DRAM|—|3.3 V|约 25 × 20 mm|无（FTDI 6 针）|arduino:esp8266:esp8266（Adafruit Feather HUZZAH ESP8266）|"
                + "外接 FTDI 下载|Adafruit 早期的 ESP8266 小板，带电池充电和 6 针 FTDI 下载口。|小板上有 JST 电池座和 6 针下载排针，没有 USB 座，板印 HUZZAH。|"
                + "已停产，属于经典板|f=small;p=few;c=esp8266;u=none;o=none;r=wifi;s=none;v=3v3"));
    }
}
