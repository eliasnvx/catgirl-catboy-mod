# Changelog

## 0.1.1

Fixes for crashes next to other mods. Same content as 0.1.0, worlds carry over.

- **Forge 1.20.1:** no more crash at startup (`catgirl$tint ... failed injection check`) next to mods that change how mob
  models are drawn. Pink and Neon kittens and the Cat Spirit get their colors without touching that code now.
- **All versions:** no more crash at startup next to other mods that move the status effect list beside the inventory.
  The effects now end up to the right of every panel.
- **1.21.1 and 1.20.1:** if another mod rewrites the same render code, a player in a cat bed or box (or a fishing
  Fisher Neko) just keeps the normal pose instead of the game stopping.
- The mod list now links to the [wiki on Cubimoon](https://cubimoon.com/en/wiki/catgirl-mod), the source code and the
  issue tracker.

## 0.1.0

First release: 26.3 and 1.21.1 on Fabric and NeoForge, 1.20.1 on Fabric and Forge.
