package com.boarddetective.app;

import java.util.ArrayList;

/** NFC/RFID、STM32、Teensy、micro:bit 等板卡资料 */
final class BoardDbMisc {

    private BoardDbMisc() {
    }

    static void add(ArrayList<Board> o) {
        o.add(Board.parse("pn532-v3|Elechouse PN532 NFC 模块 V3|NFC|NFC 读写模块|NXP PN532|13.56 MHz NFC 前端|—|—|—|—|3.3 V（5V 耐受）|43 × 40 mm（含线圈）|无（UART / I2C / SPI 排针）|libnfc / Adafruit_PN532 / Seeed NFC 库|"
                + "接到主控的 UART、I2C 或 SPI|最常用的 13.56MHz NFC 模块，能读卡、写卡、模拟卡，支持 MIFARE、Felica、NFC 标签。|方形小板，正面有一圈铜色 PCB 天线，中间是 PN532 芯片，侧面有拨码开关选择 HSU/I2C/SPI。|"
                + "V3 为白色板、带拨码开关；另有红板兼容版|f=small;p=few;c=pn532;u=none;o=none;r=none;s=nfc;v=3v3"));

        o.add(Board.parse("pn532-breakout|Adafruit PN532 NFC/RFID 扩展板|NFC|NFC 读写模块|NXP PN532|13.56 MHz NFC 前端|—|—|—|—|3.3 V（5V 耐受）|约 42 × 40 mm|无（I2C / SPI / UART 排针）|Adafruit_PN532 库|"
                + "Arduino / 树莓派接线使用|Adafruit 版本的 PN532 扩展板，做工规整，资料齐全。|深蓝色 PCB、圆形天线，芯片为 PN532，板上印 Adafruit 与引脚说明。|"
                + "有带排针与不带排针两种|f=small;p=few;c=pn532;u=none;o=none;r=none;s=nfc;v=3v3"));

        o.add(Board.parse("rc522|MFRC522 RFID 读卡模块|NFC|RFID 读卡模块|NXP MFRC522|13.56 MHz RFID 前端|—|—|—|—|3.3 V（不能接 5V）|约 60 × 40 mm|无（SPI 2×4 排针）|MFRC522 库|"
                + "SPI 接主控|最常见的 13.56MHz 读卡模块，只能读卡不能模拟卡，门禁/考勤入门首选。|长方形小板，中间方形 PCB 天线，芯片 MFRC522，2×8 排针，板上印 RC522。|"
                + "注意工作电压 3.3V，5V 会烧；还有带外壳的读卡器成品|f=small;p=few;c=rc522;u=none;o=none;r=none;s=nfc;v=3v3"));

        o.add(Board.parse("pn5180|NXP PN5180 NFC 前端模块|NFC|NFC 前端|NXP PN5180|13.56 MHz NFC 前端|—|—|—|—|3.3 V（部分板带 5V 电平转换）|约 40 × 40 mm|无（SPI 排针）|PN5180 库|"
                + "SPI + 电源接线|比 PN532 更强的 NFC 前端，支持 ISO15693 远距离读卡，常用于门禁和仓储。|模块上印 PN5180，常配大尺寸外置天线接口，芯片比 PN532 小。|"
                + "有带 PA 放大与不带 PA 两种|f=small;p=few;c=pn5180;u=none;o=none;r=none;s=nfc;v=3v3"));

        o.add(Board.parse("rdm6300|RDM6300 125kHz 读卡器|NFC|RFID 低频模块|RDM6300|125 kHz RFID|—|—|—|—|5 V|约 38 × 30 mm|无（UART 排针）|串口直接读 ID|"
                + "UART 9600 输出卡号|老式 EM4100 低频 ID 卡读头，只能读不能写，常见于旧门禁和车库门。|小板 + 外置铜线圈，芯片 RDM6300，板上标注 125kHz；线圈和板子是分开的。|"
                + "只能读 125kHz ID 卡，不能读 13.56MHz 的 IC 卡|f=small;p=few;c=rdm6300;u=none;o=none;r=none;s=nfc;v=5v"));

        o.add(Board.parse("acr122u|ACS ACR122U NFC 读卡器|NFC|USB 读卡器|NXP PN532|13.56 MHz NFC 读写器|—|—|—|—|5 V（USB 供电）|98 × 65 × 12.5 mm|USB 直连（免驱 CCID 读卡器）|PC/SC / libnfc / USB 串口库|"
                + "插电脑或手机 USB 直接用|最常见的 USB NFC 读卡器成品，能读写 MIFARE 卡、模拟卡、读写 NFC 标签。|像个扁平的白色/黑色小盒子，带一圈天线和蜂鸣器，USB-A 线直接插电脑，外壳印 ACR122U。|"
                + "国内有大量兼容版；注意分清 ACR122U 与 ACR1252U|f=other;p=few;c=pn532;u=native;o=other;r=none;s=nfc;v=5v"));

        o.add(Board.parse("pn532-hat|PN532 NFC HAT（树莓派扩展板）|NFC|树莓派 HAT|NXP PN532|13.56 MHz NFC 前端|—|—|—|—|3.3 V|65 × 30 mm|无（插树莓派 40 针排针）|libnfc / Python 库|"
                + "插在树莓派 GPIO 上|把 PN532 做成树莓派 HAT 的形态，常用于门禁、NFC 门锁项目。|板子形状与树莓派 Zero 差不多，带 40 针母座、铜色天线和 PN532 芯片，只有排针没有 USB。|"
                + "Waveshare / Seeed 都有类似版本，接口分 I2C 与 UART|f=module;p=40;c=pn532;u=none;o=none;r=none;s=nfc;v=3v3"));

        o.add(Board.parse("bluepill|STM32F103C8T6 最小系统板（Blue Pill）|其他|STM32 最小系统|STM32F103C8T6|ARM Cortex-M3|72 MHz|64 KB|20 KB SRAM|37|3.3 V|53 × 22.5 mm|STM32 原生 USB（Mini-USB）|STM32CubeIDE / Arduino（STM32 内核）|"
                + "ST-Link 下载 / 串口 ISP|十几块钱的 STM32 入门板，性能远超 Arduino，但需要自己配工具链。|蓝色小板、Mini-USB、两排针；板上印 STM32F103C8T6，跳线帽决定 BOOT0。|"
                + "常见 C8T6/C8T6B 两种 Flash 批次；还有国产 CH32F103 替代|f=small;p=40;c=stm32f103;u=native;o=mini;r=none;s=none;v=3v3"));

        o.add(Board.parse("blackpill|STM32F411CEU6 最小系统板（Black Pill）|其他|STM32 最小系统|STM32F411CEU6|ARM Cortex-M4F|100 MHz|512 KB|128 KB SRAM|37|3.3 V|53 × 25 mm|STM32 原生 USB（Type-C）|STM32CubeIDE / Arduino（STM32 内核）|"
                + "ST-Link 下载 / DFU|Blue Pill 的升级版，M4 内核 + 浮点，Flash 和 RAM 大得多。|黑色小板、Type-C 口、两个按键（BOOT0 + RESET），板上印 STM32F411。|"
                + "还有 F401/F405 版本，形状相同|f=small;p=40;c=stm32f4;u=native;o=typec;r=none;s=none;v=3v3"));

        o.add(Board.parse("teensy-4-0|Teensy 4.0|其他|Teensy|i.MX RT1062|ARM Cortex-M7|600 MHz|2 MB Flash|1 MB RAM|40|3.3 V|35 × 18 mm|i.MX RT1062 原生 USB（Micro）|Teensyduino（Arduino IDE 插件）|"
                + "USB 拖拽下载 / Teensy Loader|性能怪兽，600MHz 还能跑音频 DSP，很多合成器和键盘用它。|小长条、Micro-USB，板上有大量细密焊盘和 Teensy 丝印，主控为方形 RT1062。|"
                + "4.0 是 2MB Flash/1MB RAM；4.1 引脚更多并带网口|f=nano;p=30;c=rt1062;u=native;o=micro;r=none;s=none;v=3v3"));

        o.add(Board.parse("teensy-4-1|Teensy 4.1|其他|Teensy|i.MX RT1062|ARM Cortex-M7|600 MHz|8 MB Flash（含 QSPI）|1 MB RAM|55|3.3 V|61 × 18 mm|i.MX RT1062 原生 USB（Micro）|Teensyduino|"
                + "USB 拖拽下载|4.0 的加长版，引出以太网、SD 卡和更多 IO，性能相同。|比 4.0 更长，尾部多一排焊盘（Ethernet/SD/USB Host），板印 Teensy 4.1。|"
                + "可加装以太网 PHY 与 SD 卡座|f=nano;p=40;c=rt1062;u=native;o=micro;r=none;s=none;v=3v3"));

        o.add(Board.parse("microbit-v2|micro:bit V2|其他|micro:bit|Nordic nRF52833|ARM Cortex-M4F|64 MHz|512 KB|128 KB SRAM|—|3.3 V|52 × 43 mm|nRF52833 原生 USB（Micro）|MakeCode / MicroPython / Arduino|"
                + "USB 拖拽 hex 文件|英国 BBC 推出的教学板，5×5 LED 点阵、按键、麦克风、扬声器、蓝牙全都有。|信用卡大小的黑色板，正面 25 颗 LED 和两个按键，底部是金手指（边缘连接器）。|"
                + "V1 用 nRF51822（无麦克风/扬声器），V2 用 nRF52833|f=small;p=40;c=nrf52833;u=native;o=micro;r=bt;s=display;v=3v3"));

        o.add(Board.parse("digispark|Digispark ATtiny85|其他|ATTiny 小板|ATtiny85|AVR 8 位|16.5 MHz|8 KB|512 B SRAM|6|5 V|约 25 × 18 mm|软件模拟 USB（V-USB）|Arduino IDE + Digispark 支持包（需装驱动）|"
                + "USB 直接插电脑下载|超便宜的 ATtiny85 小板，用软件模拟 USB，能做 BadUSB 或简单控制器。|板子一端是 USB-A 插头（直接插电脑），主控是 8 脚 ATtiny85，只有少量 IO。|"
                + "有 micro-USB 版本和 ATtiny88 版本|f=small;p=few;c=attiny85;u=native;o=other;r=none;s=none;v=5v"));

        o.add(Board.parse("nrf52840-dongle|nRF52840 USB Dongle|其他|蓝牙模块|Nordic nRF52840|ARM Cortex-M4F|64 MHz|1 MB|256 KB SRAM|—|3.3 V|56 × 18 mm|nRF52840 原生 USB（USB-A 插头）|nRF Connect SDK / Arduino（Adafruit 内核）|"
                + "USB 插电脑，DFU 刷固件|官方蓝牙 5 狗，能当 BLE 嗅探器、Mesh 节点、Zigbee 网关。|像一个 U 盘，USB-A 插头直接插电脑，白色外壳或裸板，板上印 nRF52840 Dongle。|"
                + "常被刷成 OpenThread 边界路由器|f=small;p=few;c=nrf52840;u=native;o=other;r=bt;s=none;v=3v3"));
    }
}
