# Slightly Bigger Chickens

A small RuneLite cosmetic plugin that makes ordinary chickens look slightly bigger.

The idea comes from [u/noma_coma's original r/2007scape suggestion](https://www.reddit.com/r/2007scape/comments/1cfzvzz/comment/l1soffs/):

> A plugin thats an overlay which makes normal chickens into slightly bigger chickens

This implementation interprets “slightly” as **150%**.

## How it works

- Only the canonical ordinary chicken (`NpcID.CHICKEN`) is included.
- The real NPC remains in place and continues to control identity, movement, menus, clickbox, and every game interaction.
- A larger, upright, animated, non-interactive cosmetic model is rendered over the real chicken.
- There is no scale setting and the player model is never modified.

Keeping the original NPC authoritative means the plugin changes appearance without enlarging or moving its real interaction target. Because the original and cosmetic models are both rendered, a small amount of visual overlap or transparency can be visible from some angles.

## Status

This repository is public source for review and discussion. The plugin has **not** been approved for or added to the RuneLite Plugin Hub.

## Local development

Java 11 is required.

```powershell
.\gradlew.bat clean test
.\gradlew.bat run
```

The `run` task starts a RuneLite development client. Jagex Accounts must be opened using RuneLite's documented [development-client login flow](https://github.com/runelite/runelite/wiki/Using-Jagex-Accounts).

## License

[BSD 2-Clause](LICENSE)

