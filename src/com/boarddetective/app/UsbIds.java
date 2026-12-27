package com.boarddetective.app;

/** USB VID/PID → 芯片与候选板型。纯 Java，方便单独测试。 */
public final class UsbIds {

    public static final class Info {
        public final String title;
        public final String desc;
        public final String[] boardIds;

        Info(String title, String desc, String[] boardIds) {
            this.title = title;
            this.desc = desc;
            this.boardIds = boardIds;
        }
    }

    private UsbIds() {
    }

    public static String hex(int v) {
        String s = Integer.toHexString(v & 0xFFFF).toUpperCase();
        while (s.length() < 4) {
            s = "0" + s;
        }
        return "0x" + s;
    }

    public static Info lookup(int vid, int pid) {
        if (vid == 0x2341 || vid == 0x2A03) {
            String who = vid == 0x2341 ? "Arduino LLC" : "Arduino SA";
            if (pid == 0x0043 || pid == 0x0001 || pid == 0x0243) {
                return new Info("Arduino Uno（官方 16U2）",
                        "VID 属于 " + who + "，PID 对应 Uno。16U2 转串口，不是 CH340。",
                        new String[]{"uno-r3"});
            }
            if (pid == 0x0010 || pid == 0x0042 || pid == 0x0210) {
                return new Info("Arduino Mega 2560（官方 16U2）",
                        "VID 属于 " + who + "，PID 对应 Mega 2560。",
                        new String[]{"mega2560-r3"});
            }
            if (pid == 0x0036 || pid == 0x8036) {
                return new Info("Arduino Leonardo（32U4 原生 USB）",
                        "PID 0x0036 是 Leonardo 的 CDC 端口；同时会出现键盘/鼠标设备。",
                        new String[]{"leonardo"});
            }
            if (pid == 0x0044) {
                return new Info("Arduino Due（SAM3X 原生 USB）", "PID 对应 Due。",
                        new String[]{"due"});
            }
            if (pid == 0x0058 || pid == 0x8058) {
                return new Info("Arduino Nano Every（4809）", "PID 对应 Nano Every。",
                        new String[]{"nano-every"});
            }
            return new Info("Arduino 官方板卡（" + who + "）",
                    "VID 已确认是 Arduino 官方，但 PID 未在资料库中。看板面型号即可确定。",
                    new String[]{"uno-r3", "mega2560-r3", "leonardo", "nano-every"});
        }
        if (vid == 0x1A86) {
            if (pid == 0x7523 || pid == 0x5523 || pid == 0x7522) {
                return new Info("CH340 USB 转串口",
                        "国产 CH340 系列，是兼容版 Arduino、NodeMCU、ESP32 开发板最常见的串口芯片。Android 没有内置驱动，但读取描述符不需要驱动。",
                        new String[]{"uno-r3-clone", "nano-ch340", "nodemcu-v3", "esp32-devkit-38", "d1-mini", "mega2560-clone"});
            }
            if (pid == 0x55D3 || pid == 0x55D4) {
                return new Info("CH343 / CH334 USB 转串口",
                        "WCH 的新款高速串口芯片，常见于较新的 ESP32-S3 / C6 板。",
                        new String[]{"esp32-devkit-38", "esp32-s3-devkitc-1", "esp32-c6-devkitc-1"});
            }
            return new Info("WCH 芯片（CH340 系列）",
                    "厂商为南京沁恒，绝大多数情况是 CH340 类串口芯片。",
                    new String[]{"uno-r3-clone", "nano-ch340", "nodemcu-v3", "d1-mini"});
        }
        if (vid == 0x10C4) {
            return new Info("CP2102 / CP2104 USB 转串口",
                    "Silicon Labs 的串口芯片，NodeMCU、ESP32 DevKit、路由器板常见；稳定性好于 CH340。",
                    new String[]{"nodemcu-v1", "esp32-devkit-v1", "nodemcu-32s", "d1-mini-pro", "lolin32"});
        }
        if (vid == 0x0403) {
            return new Info("FTDI FT232 / FT2232",
                    "原厂 FTDI 芯片，常见于早期 Arduino（Duemilanove、Nano FTDI 版）、ESP32-WROVER-KIT 等。",
                    new String[]{"nano-ftdi", "duemilanove", "esp32-wrover-kit"});
        }
        if (vid == 0x303A) {
            return new Info("Espressif 原生 USB（ESP32-S2/S3/C3/C6）",
                    "乐鑫芯片自带的 USB（不是转串口芯片），说明主控直接连 USB。",
                    new String[]{"esp32-s3-devkitc-1", "esp32-c3-devkitm-1", "esp32-c6-devkitc-1", "xiao-esp32s3", "esp32-s2-saola-1"});
        }
        if (vid == 0x2E8A) {
            if (pid == 0x0003) {
                return new Info("RP2040 BOOTSEL 模式（RPI-RP2）",
                        "板子处于 UF2 下载模式：拔插时按住 BOOTSEL 就会这样显示。",
                        new String[]{"pi-pico", "pi-pico-w", "pi-pico-2", "rp2040-zero"});
            }
            return new Info("Raspberry Pi RP2040/RP2350 原生 USB",
                    "树莓派 Pico 系列或 RP2040 小板，原生 USB。",
                    new String[]{"pi-pico", "pi-pico-w", "pi-pico-2", "pi-pico-2-w", "rp2040-zero", "xiao-rp2040"});
        }
        if (vid == 0x0483) {
            if (pid == 0x374B || pid == 0x3748 || pid == 0x374E) {
                return new Info("ST-Link 调试器",
                        "不是开发板本身，而是 ST-Link 下载器；板子可能是 Blue Pill / Black Pill 等 STM32 板。",
                        new String[]{"bluepill", "blackpill"});
            }
            if (pid == 0x5740) {
                return new Info("STM32 原生 USB CDC", "STM32 芯片直接枚举的串口。",
                        new String[]{"bluepill", "blackpill"});
            }
            if (pid == 0xDF11) {
                return new Info("STM32 DFU 下载模式",
                        "STM32 处于系统存储器启动模式，可直接用 dfu-util 刷固件。",
                        new String[]{"bluepill", "blackpill"});
            }
            return new Info("STMicroelectronics 设备", "ST 官方 VID，可能是 STM32 板或 ST-Link。",
                    new String[]{"bluepill", "blackpill"});
        }
        if (vid == 0x16C0) {
            return new Info("Teensy / V-USB 设备（共享 VID）",
                    "0x16C0 是 PJRC 与 V-USB 项目共用的 VID，Teensy 和 Digispark 都可能出现。",
                    new String[]{"teensy-4-0", "teensy-4-1", "digispark"});
        }
        if (vid == 0x1915) {
            return new Info("Nordic nRF52 设备",
                    "若是一个 U 盘形状的狗，就是 nRF52840 Dongle；也可能是 nRF52 开发板。",
                    new String[]{"nrf52840-dongle", "nano-33-ble", "microbit-v2"});
        }
        if (vid == 0x1366) {
            return new Info("SEGGER J-Link", "调试器，不是开发板本身。多数 ARM 板都能接 J-Link 调试。",
                    new String[]{"bluepill", "blackpill", "teensy-4-1"});
        }
        if (vid == 0x239A) {
            return new Info("Adafruit 板卡", "Adafruit 官方 VID，看板面丝印确认具体型号。",
                    new String[]{"feather-esp32s3", "feather-esp32c6", "qtpy-esp32c3", "huzzah-esp8266"});
        }
        if (vid == 0x1B4F) {
            return new Info("SparkFun 板卡", "SparkFun 官方 VID，常见 Pro Micro、ESP32 Thing 等。",
                    new String[]{"pro-micro", "esp32-devkit-v1"});
        }
        if (vid == 0x067B) {
            return new Info("Prolific PL2303 USB 转串口",
                    "老式串口芯片，常见于很早期的兼容板与下载线。",
                    new String[]{"duemilanove", "diecimila"});
        }
        if (vid == 0x03EB) {
            return new Info("Microchip / Atmel 设备",
                    "Atmel 官方 VID，可能是 ATmega16U2 的 DFU 模式或 Xplained 开发板。",
                    new String[]{"uno-r3", "mega2560-r3"});
        }
        if (vid == 0x04D8) {
            return new Info("Microchip 设备", "Microchip 官方 VID，常见于 PIC / SAM 开发板。",
                    new String[]{});
        }
        if (vid == 0x1D50 || vid == 0x1209) {
            return new Info("开源硬件共用 VID",
                    "pid.codes / OpenMoko 分配的开源硬件 VID，需要看产品描述符才能确定。",
                    new String[]{});
        }
        return null;
    }
}
