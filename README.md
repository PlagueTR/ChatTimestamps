# Plague's Chat Timestamps

[![License](https://img.shields.io/badge/License-MIT%20License-green?style=for-the-badge)](https://raw.githubusercontent.com/PlagueTR/ChatTimestamps/main/LICENSE)
![Environment](https://img.shields.io/badge/Environment-Client-blue?style=for-the-badge)
[![Ko-Fi](https://img.shields.io/badge/BUY%20ME%20A%20COFFEE-limegreen?style=for-the-badge&logo=kofi&logoColor=white&logoSize=auto)](https://ko-fi.com/plaguetr)

A Minecraft mod that adds customizable timestamps to chat!

## 📖 What is this mod?

This is a client-side mod that allows users to add a customizable timestamp to their chat messages.

Have you ever returned to Minecraft after being AFK only to find that your friends have been messaging you and wondered when those messages were left?<br>
With this mod, you'll never have to guess again!<br>
The Timestamp mod adds timestamps to all chat messages, so you can easily see exactly when each message was sent.

The formatting along with the style of the timestamp can be customized.

Here are some screenshots!
\(Please note that I just joined a random server & asked for permission to take the screenshots.\)

![default settings](https://raw.githubusercontent.com/PlagueTR/ChatTimestamps/main/showcase/settings-default.png)

![default timestamp](https://raw.githubusercontent.com/PlagueTR/ChatTimestamps/main/showcase/timestamp-default.png)

![modified settings](https://raw.githubusercontent.com/PlagueTR/ChatTimestamps/main/showcase/settings-modified.png)

![modified timestamp](https://raw.githubusercontent.com/PlagueTR/ChatTimestamps/main/showcase/timestamp-modified.png)

![hover settings](https://raw.githubusercontent.com/PlagueTR/ChatTimestamps/main/showcase/settings-hover.png)

![hover timestamp](https://raw.githubusercontent.com/PlagueTR/ChatTimestamps/main/showcase/timestamp-hover.png)

## ✅ Features

- Automatic detection of timezone
- Format customization
  - Time formatting
    - 12-hour format / 24-hour format
    - Optional AM/PM marker
    - Second
    - Millisecond
  - Date formatting
    - Year
    - Numerical month
    - Short and long name of month \(ex: "Feb", "February"\)
    - Numerical day of the month
    - Short and long name of the day of the week \(ex: "Sat", "Saturday"\)
    - Short and long name of time zone \(ex: "PST", "Pacific Standard Time"\)
- Style customization
  - Color customization
  - Bold, italic and underlined text
  - Option to show the timestamp when hovered instead of as a prefix
    - Messages that already have hover text get the timestamp added to it
    - Messages that can not show hover text get the timestamp as a prefix instead
- Changing the settings also updates the timestamps of messages already in chat
- Each message keeps the time it arrived, even when the chat is refreshed
- The timestamp is only shown in game and is not written to the chat log
- Invalid timestamp formats are rejected in the settings screen, and a broken config file reverts to defaults

## 📖 Usage

Using this mod is very simple!

Put the jar file in your mods folder and you are good to go!

For [Fabric] and [Quilt] version, if you wish to be able to access the settings of the mod within the game; you will also need to put [ModMenu] and [Cloth Config API] in your mods folder.

For [Forge] and [NeoForge] version, if you wish to be able to access the settings of the mod within the game; you will also need to put [Cloth Config API] in your mods folder.

You can also edit the configuration file `config/plagueschattimestamps.json` manually if you wish to do so.

## 📖 Compatibility

This mod should be compatible with every mod.

## 🚀 Supported Versions

| Minecraft |   Fabric   |    Quilt    |    Forge    |  NeoForge   |
|:---------:|:----------:|:-----------:|:-----------:|:-----------:|
| 26.4.1  | ✅(1.3.69) | ⏳⁸ |     ❌      | ✅(1.3.69)  |
| **26.4**  | ✅(1.3.68) | ⏳⁸ |     ❌      | ✅(1.3.68)  |
| **26.3**  | ✅(1.3.67) | ✅(1.3.67)⁷ |     ❌      | ✅(1.3.67)  |
| **26.2**  | ✅(1.3.66) | ✅(1.3.66)⁵ |     ❌      | ✅(1.3.66)  |
|  26.1.2   | ✅(1.3.65) | ✅(1.3.65)⁴ |     ❌      | ✅(1.3.65)  |
|  26.1.1   | ✅(1.3.64) | ✅(1.3.64)⁴ |     ❌      | ✅(1.3.64)  |
| **26.1**  | ✅(1.3.63) | ✅(1.3.63)⁴ |     ❌      | ✅(1.3.63)  |
|  1.21.11  | ✅(1.3.62) | ✅(1.3.62)³ |     ❌      | ✅(1.3.62)  |
|  1.21.10  | ✅(1.3.61) | ✅(1.3.61)  |     ❌      | ✅(1.3.61)  |
|  1.21.9   | ✅(1.3.60) | ✅(1.3.60)  |     ❌      | ✅(1.3.60)² |
|  1.21.8   | ✅(1.3.59) | ✅(1.3.59)  |     ❌      | ✅(1.3.59)  |
|  1.21.7   | ✅(1.3.58) | ✅(1.3.58)  |     ❌      | ✅(1.3.58)  |
|  1.21.6   | ✅(1.3.57) | ✅(1.3.57)  |     ❌      | ✅(1.3.57)  |
|  1.21.5   | ✅(1.3.56) | ✅(1.3.56)  |     ❌      | ✅(1.3.56)  |
|  1.21.4   | ✅(1.3.55) | ✅(1.3.55)  | ✅(1.3.55)¹ | ✅(1.3.55)  |
|  1.21.3   | ✅(1.3.54) | ✅(1.3.54)  | ✅(1.3.54)  | ✅(1.3.54)  |
|  1.21.2   | ✅(1.3.53) | ✅(1.3.53)  |     ❌      | ✅(1.3.53)  |
|  1.21.1   | ✅(1.3.52) | ✅(1.3.52)  | ✅(1.3.52)  | ✅(1.3.52)  |
| **1.21**  | ✅(1.3.51) | ✅(1.3.51)  | ✅(1.3.51)  | ✅(1.3.51)  |
|  1.20.6   | ✅(1.3.50) | ✅(1.3.50)  | ✅(1.3.50)  | ✅(1.3.50)  |
|  1.20.5   | ✅(1.3.49) | ✅(1.3.49)  |     ❌      | ✅(1.3.49)  |
|  1.20.4   | ✅(1.3.48) | ✅(1.3.48)  | ✅(1.3.48)  | ✅(1.3.48)  |
|  1.20.3   | ✅(1.3.47) | ✅(1.3.47)  |     ❌      |     ❌      |
|  1.20.2   | ✅(1.3.46) | ✅(1.3.46)  | ✅(1.3.46)  | ✅(1.3.46)  |
|  1.20.1   | ✅(1.3.45) | ✅(1.3.45)  | ✅(1.3.45)  |     ❌      |
| **1.20**  | ✅(1.3.44) | ✅(1.3.44)  | ✅(1.3.44)  |     ❌      |
|  1.19.4   | ✅(1.3.43)  |  ✅(1.3.43)  |  ✅(1.3.43)  |     ❌      |
|  1.19.3   | ✅(1.3.42)  |  ✅(1.3.42)  |  ✅(1.3.42)  |     ❌      |
|  1.19.2   | ✅(1.3.41)  |  ✅(1.3.41)  |  ✅(1.3.41)  |     ❌      |
|  1.19.1   | ✅(1.3.40)  |  ✅(1.3.40)  |  ✅(1.3.40)  |     ❌      |
| **1.19**  | ✅(1.3.39)  |  ✅(1.3.39)  |  ✅(1.3.39)  |     ❌      |
|  1.18.2   | ✅(1.3.38)  |  ✅(1.3.38)  |  ✅(1.3.38)  |     ❌      |
|  1.18.1   | ✅(1.3.37)  |  ✅(1.3.37)  |  ✅(1.3.37)  |     ❌      |
| **1.18**  | ✅(1.3.36)  |  ✅(1.3.36)  |  ✅(1.3.36)  |     ❌      |
|  1.17.1   | ✅(1.3.35)  |  ✅(1.3.35)  |  ✅(1.3.35)  |     ❌      |
| **1.17**  | ✅(1.0.1)⁶ | ✅(1.0.1)⁶  |     ❌      |     ❌      |
|  1.16.5   | ✅(1.3.34)  |  ✅(1.3.34)  |  ✅(1.3.34)  |     ❌      |
|  1.16.4   | ✅(1.0.1)⁶ | ✅(1.0.1)⁶  |     ❌      |     ❌      |
|  1.16.3   | ✅(1.0.1)⁶ | ✅(1.0.1)⁶  |     ❌      |     ❌      |
|  1.16.2   | ✅(1.0.1)⁶ | ✅(1.0.1)⁶  |     ❌      |     ❌      |
|  1.16.1   | ✅(1.0.1)⁶ | ✅(1.0.1)⁶  |     ❌      |     ❌      |
| **1.16**  | ✅(1.0.1)⁶ | ✅(1.0.1)⁶  |     ❌      |     ❌      |

✅ - Supported ⏳ - Planned ❌ - Not supported

Notes:
- Latest mod version is written in parentheses
- ¹: **1.21.4 [Forge]** users can use cloth config for 1.21.3 since there is no build of cloth config for 1.21.4 Forge
- ²: **1.21.9 [NeoForge]** users should use NeoForge 21.9.15-beta or below since cloth config causes a crash on NeoForge 21.9.16-beta upon opening the mods list
- ³: **1.21.11 [Quilt]** users should use Quilt 0.29.3-beta.1 or above since mod menu now requires Fabric 0.17.3
- ⁴: **From 26.1 to 26.1.2 [Quilt]** users should use Quilt 0.30.0-beta.4 or above since mod menu now requires Fabric 0.18.4
- ⁵: **From 26.2 [Quilt]** users should use Quilt 0.30.0-beta.8 or above for mod menu to work
- ⁶: **Version 1.0.1** of the mod was compiled for Java 17, launch the game with Java 17 or newer even though older versions of the game could run on Java 16 or 1.8
- ⁷: **From 26.3 [Quilt]** users should use Quilt 0.30.2-beta.1 or above for the mod to work
- ⁸: **From 26.4 [Quilt]** is not supported yet since no Quilt Loader release supports mods that require Fabric Loader 0.20.0

[Fabric]: https://fabricmc.net
[Quilt]: https://quiltmc.org
[Forge]: https://minecraftforge.net
[NeoForge]: https://neoforged.net
[ModMenu]: https://modrinth.com/mod/modmenu "ModMenu Modrinth page"
[Cloth Config API]: https://modrinth.com/mod/cloth-config "Cloth Config API Modrinth page"
