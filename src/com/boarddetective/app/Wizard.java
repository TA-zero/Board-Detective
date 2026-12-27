package com.boarddetective.app;

/** 引导识别的问题定义。codes 为 null 的项是分组标题，不可点。 */
public final class Wizard {

    public static final class Q {
        public final String key;
        public final String title;
        public final String hint;
        public final boolean multi;
        public final String[] labels;
        public final String[][] codes;

        Q(String key, String title, String hint, boolean multi, String[] labels, String[][] codes) {
            this.key = key;
            this.title = title;
            this.hint = hint;
            this.multi = multi;
            this.labels = labels;
            this.codes = codes;
        }
    }

    private static String[] c(String... v) {
        return v;
    }

    public static final Q[] QS = {
            new Q("f", "板子的外形最像哪一种？", "拿尺子量一下长宽，或者和手掌比一比", false,
                    new String[]{"Uno 尺寸长条板（约 69 × 53 mm）", "窄长条、两排针（约 45 × 18 mm）",
                            "超大板（约 102 × 53 mm）", "名片大小或更小（55 × 28 mm 以内）",
                            "单板电脑：有 HDMI / 网口 / USB-A", "只有排针的模块，没有 USB 口", "其他形状 / 不确定"},
                    new String[][]{c("uno"), c("nano"), c("mega"), c("small"), c("sbc"), c("module"), c()}),

            new Q("p", "大概有多少个引脚（排针孔）？", "两排加起来数，不用很精确", false,
                    new String[]{"20 针以内", "约 24 针", "约 30 针", "约 40 针", "约 70 针", "80 针以上", "没数过 / 不确定"},
                    new String[][]{c("few"), c("24"), c("30"), c("40"), c("70"), c("many"), c()}),

            new Q("c", "主控芯片上的丝印是？", "板上最大那颗芯片，磨掉了就选不确定", false,
                    new String[]{
                            "AVR 单片机",
                            "ATmega328P / 328PB", "ATmega2560", "ATmega32U4", "ATmega4809", "ATtiny85",
                            "Atmel / Microchip 32 位",
                            "SAMD21（ATSAMD21）", "SAMD51 / SAM3X",
                            "ESP 无线芯片",
                            "ESP32 / ESP32-WROOM", "ESP32-S2", "ESP32-S3", "ESP32-C3", "ESP32-C6", "ESP8266 / ESP-12F",
                            "树莓派 / ARM",
                            "RP2040", "RP2350", "STMicro STM32F103", "STM32F4xx", "STM32H7",
                            "nRF52840", "nRF52833", "i.MX RT1062（Teensy）", "BCM2711 / BCM2712（树莓派）",
                            "全志 / 瑞芯微 / 其他 ARM SoC", "TI AM3358",
                            "NFC 芯片",
                            "PN532", "MFRC522 / RC522", "PN5180", "RDM6300",
                            "Renesas RA4M1", "没有字 / 不确定"},
                    new String[][]{
                            null,
                            c("m328"), c("m2560"), c("m32u4"), c("m4809"), c("attiny85"),
                            null,
                            c("samd21"), c("samd51"),
                            null,
                            c("esp32"), c("esp32s2"), c("esp32s3"), c("esp32c3"), c("esp32c6"), c("esp8266"),
                            null,
                            c("rp2040"), c("rp2350"), c("stm32f103"), c("stm32f4"), c("stm32h7"),
                            c("nrf52840"), c("nrf52833"), c("rt1062"), c("bcm"),
                            c("soc"), c("am3358"),
                            null,
                            c("pn532"), c("rc522"), c("pn5180"), c("rdm6300"),
                            c("ra4m1"), c()}),

            new Q("u", "USB 座旁边的小芯片是？", "那颗 8~28 脚的小芯片决定了板子的串口方式", false,
                    new String[]{"CH340 / CH341（长方形，印 CH340）", "CP2102 / CP2104（方形小芯片）",
                            "FT232（方形，印 FTDI）", "ATmega16U2 / 8U2（USB 后面的方形芯片）",
                            "没有转串口芯片，主控直连 USB", "没有 USB 口", "其他 / 看不清"},
                    new String[][]{c("ch340"), c("cp2102"), c("ftdi"), c("u16u2"), c("native"), c("none"), c("other")}),

            new Q("o", "USB 接口是什么形状？", "没有 USB 口就选最后一项", false,
                    new String[]{"Type-C（椭圆，正反都能插）", "Micro-USB（扁梯形）", "Mini-USB（较厚的梯形）",
                            "USB-B 方口（打印机那种）", "没有 USB 口", "其他"},
                    new String[][]{c("typec"), c("micro"), c("mini"), c("b"), c("none"), c("other")}),

            new Q("r", "有没有无线模块或天线？", "金属屏蔽罩、蛇形天线、外置天线座都算", false,
                    new String[]{"有 WiFi + 蓝牙", "只有 WiFi", "只有蓝牙", "有外置天线座（IPEX / SMA）",
                            "没有无线", "不确定"},
                    new String[][]{c("wifi_bt"), c("wifi"), c("bt"), c("ipx"), c("none"), c("other")}),

            new Q("s", "板子上有没有这些明显元件？", "可以多选；都没有就选最后一项", true,
                    new String[]{"NFC / RFID 铜色线圈、天线", "继电器、电机驱动、大电流端子",
                            "摄像头排线座、TF 卡槽", "RJ45 网口", "屏幕（OLED / LCD / 点阵）",
                            "都没有", "其他特殊元件"},
                    new String[][]{c("nfc"), c("driver"), c("cam"), c("eth"), c("display"),
                            c("none"), c("other")}),

            new Q("v", "IO 电平是 5V 还是 3.3V？", "看板上稳压芯片的丝印，或看引脚标注", false,
                    new String[]{"5V（有 5V 引脚 / AMS1117-5.0）", "3.3V", "不确定"},
                    new String[][]{c("5v"), c("3v3"), c()}),
    };

    private Wizard() {
    }
}
