Here is the revised `README.md` content, rebranded as **WISIT**. I've added a touch of wit to the description to match the "What is it?" acronym.

---

# WISIT (What Is It?)

**The definitive "point-and-know" utility for Minecraft.**

## 📖 Overview

Have you ever looked at a block and wondered, *"What is it?"* **WISIT** (pronounced *whiz-it*) is a lightweight utility mod that answers that exact question. Inspired by classic "What Am I Looking At" (WAILA) mods, WISIT provides an instant, on-screen definition of whatever block your crosshair is currently targeting. Whether you're navigating a massive modpack or just forgot what kind of wood that is, WISIT has your back.

## ✨ Features

* **Instant ID:** Real-time raycasting identifies targeted blocks within the player's reach.
* **Dynamic HUD:** A sleek overlay that tells you the block's name and its parent mod.
* **Zero Clutter:** The UI only appears when you're focused on a block—it stays out of the way during combat and exploration.
* **Modpack Ready:** Automatically detects names from any installed mod, not just vanilla Minecraft.

## 🛠 Technical Details

* **Acronym:** **W**hat **I**s **S**it **I**t? (Okay, the grammar is a bit "Minecraft-y," but the name sticks!)
* **Engine:** Built using MCreator's procedure system.
* **Logic:** Uses a precision raycasting vector:



Where  is the player's eye level and  is the reach distance.

## 🚀 Installation

### For Players

1. Download the latest `WISIT.jar` from the [Releases](https://www.google.com/search?q=https://github.com/YourUsername/YourRepo/releases) page.
2. Ensure you have the correct version of **NeoForge** (or Forge/Fabric depending on build) installed.
3. Place the `.jar` file into your `%appdata%/.minecraft/mods` folder.
4. Point, look, and never ask "What is it?" again.

### For Developers (Setup)

To tinker with the WISIT logic:

1. Clone this repo: `git clone https://github.com/YourUsername/WISIT.git`
2. Open **MCreator**.
3. Select **"Import Workspace"** and navigate to the `WISIT.mcreator` file.
4. Allow Gradle to complete the setup (this may take several minutes).

## 📁 Project Structure

* `/elements`: The heart of WISIT—contains the raycasting procedures and HUD logic.
* `/src`: The generated Java source code.
* `WISIT.mcreator`: The primary workspace file.

---

## 📜 License

This project is licensed under the **MIT License** - see the [LICENSE](https://www.google.com/search?q=LICENSE) file for details.

## 🙌 Credits

* **Developer:** [EricJDotNet]
* **Tooling:** [MCreator](https://mcreator.net/)

---
