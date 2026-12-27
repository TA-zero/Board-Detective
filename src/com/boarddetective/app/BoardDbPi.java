package com.boarddetective.app;

import java.util.ArrayList;

/** RP2040 / 树莓派 / 其他单板计算机资料 */
final class BoardDbPi {

    private BoardDbPi() {
    }

    static void add(ArrayList<Board> o) {
        o.add(Board.parse("pi-pico|Raspberry Pi Pico|RP2040|Pico 系列|RP2040|ARM Cortex-M0+ 双核|133 MHz|2 MB Flash|264 KB SRAM|26|3.3 V|51 × 21 mm|RP2040 原生 USB（Micro）|arduino:mbed_rp2040:pico（或 arduino-pico 内核）|"
                + "拖拽 UF2 文件 / MicroPython / Arduino|树莓派基金会做的单片机板，双核 M0+，PIO 外设非常好用，价格便宜。|细长绿色板，两排各 20 针，Micro-USB 在短边；板上有三针调试焊盘和 BOOTSEL 按键。|"
                + "Pico H 预焊排针；Pico W 增加 WiFi；Pico 2 换成 RP2350|f=small;p=40;c=rp2040;u=native;o=micro;r=none;s=none;v=3v3"));

        o.add(Board.parse("pi-pico-w|Raspberry Pi Pico W|RP2040|Pico 系列|RP2040 + CYW43439|ARM Cortex-M0+ 双核|133 MHz|2 MB Flash|264 KB SRAM|26|3.3 V|51 × 21 mm|RP2040 原生 USB（Micro）|arduino-pico 内核 / MicroPython|"
                + "同上，WiFi 需要专用固件|在 Pico 基础上加了 WiFi/蓝牙，板上多一块银色无线模块。|与 Pico 外形完全一致，但板上有金属屏蔽的 CYW43439 无线模块，丝印 Pico W。|"
                + "Pico 2 W 使用 RP2350 + CYW43439|f=small;p=40;c=rp2040;u=native;o=micro;r=wifi;s=none;v=3v3"));

        o.add(Board.parse("pi-pico-2|Raspberry Pi Pico 2|RP2040|Pico 系列|RP2350|ARM Cortex-M33 / RISC-V 双核|150 MHz|4 MB Flash|520 KB SRAM|26|3.3 V|51 × 21 mm|RP2350 原生 USB（Micro）|arduino-pico 内核 / MicroPython|"
                + "2024 年发布，兼容 Pico 引脚|Pico 的升级版，双核可选 M33 或 RISC-V，RAM 翻倍，仍保持同样引脚和价格。|外观与 Pico 几乎一致，Micro-USB，丝印 Pico 2；主控为 RP2350。|"
                + "有普通版与预焊排针的 Pico 2 H|f=small;p=40;c=rp2350;u=native;o=micro;r=none;s=none;v=3v3"));

        o.add(Board.parse("pi-pico-2-w|Raspberry Pi Pico 2 W|RP2040|Pico 系列|RP2350 + CYW43439|ARM Cortex-M33 / RISC-V|150 MHz|4 MB Flash|520 KB SRAM|26|3.3 V|51 × 21 mm|RP2350 原生 USB（Micro）|arduino-pico 内核 / MicroPython|"
                + "2024 年底发布|Pico 2 的无线版本，带 WiFi/蓝牙。|外形同 Pico W，背面丝印 Pico 2 W，主控 RP2350。|"
                + "与 Pico W 只能靠丝印/芯片区分|f=small;p=40;c=rp2350;u=native;o=micro;r=wifi;s=none;v=3v3"));

        o.add(Board.parse("rp2040-zero|Waveshare RP2040-Zero|RP2040|迷你板|RP2040|ARM Cortex-M0+ 双核|133 MHz|2 MB Flash|264 KB SRAM|—|3.3 V|23 × 18 mm|RP2040 原生 USB（Type-C）|arduino-pico 内核|"
                + "拖拽 UF2 / Arduino|把 Pico 塞进拇指大小板子的代表，Type-C 口，板载 RGB LED。|极小方形板、Type-C，四周半孔，板背印 RP2040-Zero。|"
                + "同系列有 RP2350-Zero、Zero W（带 WiFi）|f=small;p=few;c=rp2040;u=native;o=typec;r=none;s=none;v=3v3"));

        o.add(Board.parse("xiao-rp2040|Seeed XIAO RP2040|RP2040|XIAO 系列|RP2040|ARM Cortex-M0+ 双核|133 MHz|2 MB Flash|264 KB SRAM|—|3.3 V|20 × 17.5 mm|RP2040 原生 USB（Type-C）|arduino-pico 内核|"
                + "Arduino IDE 选 Seeed XIAO RP2040|XIAO 家族的 RP2040 版本，带 RGB LED，适合键盘和可穿戴。|同 XIAO 外形，Type-C，板背印 XIAO RP2040。|"
                + "XIAO 系列不同主控外形一致，务必看丝印|f=small;p=few;c=rp2040;u=native;o=typec;r=none;s=none;v=3v3"));

        o.add(Board.parse("pi-5|Raspberry Pi 5|树莓派|树莓派 5|BCM2712|ARM Cortex-A76 四核|2.4 GHz|无板载 Flash（用 microSD/NVMe）|4/8/16 GB LPDDR4X|40 针 GPIO|3.3 V|85 × 56 mm|USB-C 供电 + 原生 USB|Raspberry Pi OS|"
                + "刷 microSD 启动|2023 年底发布的旗舰单板电脑，性能接近入门 PC，首次加入 PCIe 与电源键。|板上有两个 Micro-HDMI、两个 USB-A、一个千兆网口、Type-C 供电和电源按键，丝印 Raspberry Pi 5。|"
                + "2GB/4GB/8GB/16GB 内存版本；需 5V/5A 电源|f=sbc;p=many;c=bcm;u=native;o=typec;r=wifi_bt;s=eth;v=3v3"));

        o.add(Board.parse("pi-4b|Raspberry Pi 4 Model B|树莓派|树莓派 4B|BCM2711|ARM Cortex-A72 四核|1.5 GHz|无板载 Flash|2/4/8 GB LPDDR4|40 针 GPIO|3.3 V|85 × 56 mm|USB-C 供电 + 原生 USB|Raspberry Pi OS|"
                + "刷 microSD 启动|最流行的树莓派型号，双 Micro-HDMI + 千兆网口 + 4 个 USB 口，能当小电脑用。|板上有 USB-C 供电口、两个 Micro-HDMI、两个 USB3 + 两个 USB2、千兆网口，丝印 Raspberry Pi 4。|"
                + "内存 1/2/4/8GB；注意早期 USB-C 供电电路缺陷|f=sbc;p=many;c=bcm;u=native;o=typec;r=wifi_bt;s=eth;v=3v3"));

        o.add(Board.parse("pi-3b-plus|Raspberry Pi 3 Model B+|树莓派|树莓派 3B+|BCM2837B0|ARM Cortex-A53 四核|1.4 GHz|无板载 Flash|1 GB LPDDR2|40 针 GPIO|3.3 V|85 × 56 mm|Micro-USB 供电 + 原生 USB|Raspberry Pi OS|"
                + "刷 microSD 启动|3B 的小升级版，双频 WiFi 和千兆（受限）网口，仍是 Micro-USB 供电。|全尺寸 HDMI、4 个 USB-A、网口、Micro-USB 供电，丝印 Raspberry Pi 3 Model B+。|"
                + "3B 与 3B+ 外形几乎相同，3B+ 有金属屏蔽罩且 WiFi 双频|f=sbc;p=many;c=bcm;u=native;o=micro;r=wifi_bt;s=eth;v=3v3"));

        o.add(Board.parse("pi-zero-2-w|Raspberry Pi Zero 2 W|树莓派|Zero 系列|RP3A0（BCM2710A1）|ARM Cortex-A53 四核|1 GHz|无板载 Flash|512 MB LPDDR2|40 针 GPIO|3.3 V|65 × 30 mm|Micro-USB OTG + 供电|Raspberry Pi OS|"
                + "刷 microSD 启动|Zero 系列的性能版，四核 + WiFi，只有口香糖大小。|超小板，两个 Micro-USB（一个供电一个 OTG）、Mini-HDMI、40 针焊盘，板上有金属屏蔽罩。|"
                + "Zero W 是单核 BCM2835，Zero 2 W 为四核|f=sbc;p=many;c=bcm;u=native;o=micro;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("pi-zero-w|Raspberry Pi Zero W|树莓派|Zero 系列|BCM2835|ARM11 单核|1 GHz|无板载 Flash|512 MB|40 针 GPIO|3.3 V|65 × 30 mm|Micro-USB OTG + 供电|Raspberry Pi OS|"
                + "刷 microSD 启动|2017 年的最小树莓派，带 WiFi/蓝牙，常用于摄像头和便携项目。|与 Zero 2 W 外形一致，但板背没有金属屏蔽罩，主控是 BCM2835。|"
                + "Zero（无 WiFi）、Zero W、Zero 2 W 三种|f=sbc;p=many;c=bcm;u=native;o=micro;r=wifi;s=none;v=3v3"));

        o.add(Board.parse("pi-cm4|Raspberry Pi Compute Module 4|树莓派|Compute Module|BCM2711|ARM Cortex-A72 四核|1.5 GHz|可选 8/16/32 GB eMMC|2/4/8 GB LPDDR4|—|3.3 V|55 × 40 mm|无（通过板对板连接器）|Raspberry Pi OS|"
                + "需要底板才能使用|把树莓派做成核心板，用两个高密度连接器引出所有接口，常用在量产设备里。|长方形模块，两块板对板连接器、eMMC 芯片、无任何 USB/HDMI 口。|"
                + "有 Lite（无 eMMC）与带 eMMC 版本，无线可选|f=module;p=many;c=bcm;u=none;o=none;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("beaglebone-black|BeagleBone Black|单板机|BeagleBone|TI AM3358|ARM Cortex-A8|1 GHz|4 GB eMMC|512 MB DDR3|92|3.3 V|86 × 53 mm|Mini-USB 客户端 + USB-A Host|Debian / Ubuntu 镜像|"
                + "刷 eMMC 或 microSD|TI 方案的开源单板机，实时 IO（PRU）很强，工业项目常见。|板上有 RJ45、USB-A、Mini-USB、Micro-HDMI 和两排长排针，丝印 BeagleBone Black。|"
                + "有 Black（4GB eMMC）与 Blue/Green 等衍生版|f=sbc;p=many;c=am3358;u=other;o=mini;r=none;s=eth;v=3v3"));

        o.add(Board.parse("opi-zero-2w|Orange Pi Zero 2W|单板机|Orange Pi|全志 H618|ARM Cortex-A53 四核|1.5 GHz|无板载 Flash|1/1.5/2/4 GB LPDDR4|—|3.3 V|65 × 30 mm|Type-C OTG + 供电|Armbian / Ubuntu|"
                + "刷 microSD 启动|香橙派的 Zero 系列，尺寸与树莓派 Zero 接近，价格更低。|小板、两个 Type-C、Mini-HDMI、WiFi 模块，板上印 Orange Pi Zero 2W。|"
                + "有 1/1.5/2/4GB 版本；注意与 Zero 2（带网口）区分|f=sbc;p=many;c=soc;u=native;o=typec;r=wifi_bt;s=none;v=3v3"));

        o.add(Board.parse("jetson-nano|NVIDIA Jetson Nano 开发者套件|单板机|Jetson|NVIDIA Tegra X1|ARM Cortex-A57 四核 + 128 核 GPU|1.43 GHz|16 GB eMMC（部分版本）|4 GB LPDDR4|40 针 GPIO|3.3 V|100 × 80 mm|Micro-USB 供电/数据 + USB-A|NVIDIA JetPack（Ubuntu）|"
                + "刷镜像到 microSD|能跑 CUDA 的入门 AI 单板机，做图像识别、目标检测很常用。|大板、散热片很大，有 4 个 USB-A、千兆网口、Micro-HDMI 和 40 针 GPIO。|"
                + "有 2GB/4GB 版本；Orin Nano 是新替代品|f=sbc;p=many;c=soc;u=other;o=micro;r=none;s=eth;v=3v3"));
    }
}
