# Changelog

## 4.39.1 - 2026-12-16

### Bug Fix

- Restore bytecode allowing groovyscript mixin to be applicable *[commit by [@Rongmario](https://github.com/Rongmario) in [9befc5c](https://github.com/CleanroomMC/HadEnoughItems/commit/9befc5c705916a5d36046cb34df818fa32f32a74)]*
- **input**: Swallow mouse release after recipe transfer closes the screen *[commit by [@Rongmario](https://github.com/Rongmario) in [69ebba3](https://github.com/CleanroomMC/HadEnoughItems/commit/69ebba3945bcb573c4fbc7b3fa1251609cbf1aba)]*

### Performance

- **recipes**: Reduce recipe map memory and release batches once added *[commit by [@Rongmario](https://github.com/Rongmario) in [1654ef7](https://github.com/CleanroomMC/HadEnoughItems/commit/1654ef79098a1ced067cbcc8498229c52cd2fdd1)]*
- **ingredients**: Bound uid cache and drop hash caches after loading *[commit by [@Rongmario](https://github.com/Rongmario) in [189d9db](https://github.com/CleanroomMC/HadEnoughItems/commit/189d9dbd312346574203bb0045b6999b240125c1)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.39.0-beta...4.39.1

## 4.39.0-beta - 2026-12-09

### Feature

- **startup**: Optionally start HEI in the background, loads main menu sooner *[commit by [@Rongmario](https://github.com/Rongmario) in [04599a3](https://github.com/CleanroomMC/HadEnoughItems/commit/04599a3e7c9d5038222c0403f26da74627260acc)]*
- **bookmarks**: Collapsible recipe bookmark groups *[PR by [@TheFriedEgg618](https://github.com/TheFriedEgg618) in [#280](https://github.com/CleanroomMC/HadEnoughItems/pull/280)]*

### Bug Fix

- Group entries of shared stacks & use CountUtil for badges *[commit by [@Rsslone](https://github.com/Rsslone) in [84b673b](https://github.com/CleanroomMC/HadEnoughItems/commit/84b673be08d80f6a6b4c5a5d18e9ecc3022814e4)]*
- **bookmarks**: Save recipe group collapse preference while hidden *[commit by [@Rongmario](https://github.com/Rongmario) in [04d1046](https://github.com/CleanroomMC/HadEnoughItems/commit/04d1046abed71c4b82d9ace427ac44f97e320edb)]*
- Draw slot hover highlight once *[commit by [@Rongmario](https://github.com/Rongmario), ZZZank in [13da414](https://github.com/CleanroomMC/HadEnoughItems/commit/13da414fb54e09f957ee3ae1ac5048d08b441d46)]*
    *[Fixes issue #278 by [@ZZZank](https://github.com/ZZZank)]*
- **input**: Don't query closed screens from input events *[PR by [@TheFriedEgg618](https://github.com/TheFriedEgg618) in [#279](https://github.com/CleanroomMC/HadEnoughItems/pull/279)]*
- Run recipe slot tooltip callbacks in pinned tooltips *[commit by [@Rongmario](https://github.com/Rongmario) in [a5283ad](https://github.com/CleanroomMC/HadEnoughItems/commit/a5283add3df19fcbb27b675bbd3ca833f3293162)]*

### Performance

- **groups**: Index wildcard prefixes instead of building cache eagerly *[commit by [@Rongmario](https://github.com/Rongmario) in [8d13ec5](https://github.com/CleanroomMC/HadEnoughItems/commit/8d13ec58de496f08fafe351f13ed76c512fbb618)]*
- **groups**: Cache other group membership in editor, snapshot group uids *[commit by [@Rongmario](https://github.com/Rongmario) in [5926da5](https://github.com/CleanroomMC/HadEnoughItems/commit/5926da5cd9900a7f111b803e2bfa4a9f27de8ac1)]*
- Build cache early to improve init hickups *[PR by [@Rsslone](https://github.com/Rsslone) in [#205](https://github.com/CleanroomMC/HadEnoughItems/pull/205)]*
- Cache uid's & dedupe rebuildCards. *[PR by [@Rsslone](https://github.com/Rsslone) in [#201](https://github.com/CleanroomMC/HadEnoughItems/pull/201)]*
- **search trees**: Shared queue and build over several client ticks if needed *[commit by [@Rongmario](https://github.com/Rongmario) in [794e6fa](https://github.com/CleanroomMC/HadEnoughItems/commit/794e6fa18d0f130bdabd8b89cc92caa64b172319)]*
- **registration**: Parallelize recipes *[commit by [@Rongmario](https://github.com/Rongmario) in [88b8561](https://github.com/CleanroomMC/HadEnoughItems/commit/88b85613ccc95013716d244410028ee25b9a14bb)]*
- **registration**: Parallelize plugins *[commit by [@Rongmario](https://github.com/Rongmario) in [a1989b2](https://github.com/CleanroomMC/HadEnoughItems/commit/a1989b2a6cc7b70c89fa1b66b0254568598deb47)]*
- Cut allocations when building + reading ingredients *[commit by [@Rongmario](https://github.com/Rongmario) in [cc251ca](https://github.com/CleanroomMC/HadEnoughItems/commit/cc251ca4a526bec45f0d881299f90a32e0b7298a)]*

### Build and Dependencies

- **deps**: Update Conventions to 1.8.0 *[commit by [@Rongmario](https://github.com/Rongmario) in [ae9a664](https://github.com/CleanroomMC/HadEnoughItems/commit/ae9a66416190483ee6081d1e9e17b554d685e0ae)]*

### First-time Contributors

- **[@TheFriedEgg618](https://github.com/TheFriedEgg618) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.38.1...4.39.0-beta

## 4.38.1 - 2026-11-16

### Bug Fix

- Stop recipe transfer handlers from stacking tooltip callbacks *[commit by [@Rongmario](https://github.com/Rongmario) in [dde1bcc](https://github.com/CleanroomMC/HadEnoughItems/commit/dde1bccae465a02353ac6149ed603cde144131a2)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.38.0...4.38.1

## 4.38.0 - 2026-11-13

### Bug Fix

- Guard against extremely invalid RecipesGui dimensions *[commit by [@Rongmario](https://github.com/Rongmario) in [38d06a1](https://github.com/CleanroomMC/HadEnoughItems/commit/38d06a1272343e56c5f5bc9eb5c77738f8350187)]*
- Disable candidate tooltip and `+` marker when ingredient preview config is disabled *[PR by [@ZZZank](https://github.com/ZZZank) in [#272](https://github.com/CleanroomMC/HadEnoughItems/pull/272)]*
- Complex item (stair, tank) rendering in tooltip preview *[PR by [@ZZZank](https://github.com/ZZZank) in [#276](https://github.com/CleanroomMC/HadEnoughItems/pull/276)]*

### Refactor

- **render**: Improvements on buffering ingredients *[commit by [@Rongmario](https://github.com/Rongmario) in [a17b607](https://github.com/CleanroomMC/HadEnoughItems/commit/a17b60725c06162b8ac4fb24b8eb6bf4b4051d18)]*
- Draw `+` marker at top-right instead of bottom-right *[PR by [@ZZZank](https://github.com/ZZZank) in [#273](https://github.com/CleanroomMC/HadEnoughItems/pull/273)]*
- Generalized autocrafting support for workbench-like containers *[PR by [@ZZZank](https://github.com/ZZZank) in [#274](https://github.com/CleanroomMC/HadEnoughItems/pull/274)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.37.3...4.38.0

## 4.37.3 - 2026-11-02

### Feature

- **lang**: Update Simplified Chinese localization *[PR by [@ZHAY10086](https://github.com/ZHAY10086), Rongmario in [#197](https://github.com/CleanroomMC/HadEnoughItems/pull/197)]*
- Display all ingredient candidates in tooltip when showing ingredient's usage *[PR by [@ZZZank](https://github.com/ZZZank) in [#271](https://github.com/CleanroomMC/HadEnoughItems/pull/271)]*

### Bug Fix

- Regression caused by unstable modular machinery ce mixin *[commit by [@Rongmario](https://github.com/Rongmario) in [19799c8](https://github.com/CleanroomMC/HadEnoughItems/commit/19799c86d6373a586d64416920eda17e60241288)]*
    *[Fixes issue #268 by [@Butterfly-Kiyo](https://github.com/Butterfly-Kiyo)]*
- Regression in highlighted button texture *[commit by [@Rongmario](https://github.com/Rongmario) in [e8ca267](https://github.com/CleanroomMC/HadEnoughItems/commit/e8ca267b6a8050eda2cc71a0debe07b58d2d024e)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.37.2...4.37.3

## 4.37.2 - 2026-10-31

### Bug Fix

- Regression that did not consider binary compatibility *[commit by [@Rongmario](https://github.com/Rongmario) in [f8b0c6b](https://github.com/CleanroomMC/HadEnoughItems/commit/f8b0c6b7c4108e766d5a3b7d2094287133e93579)]*
    *[Fixes issue #269 by [@Circulate233](https://github.com/Circulate233)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.37.1...4.37.2

## 4.37.1 - 2026-10-30

### Bug Fix

- Regression in AE2FC transformation compatibility *[commit by [@Rongmario](https://github.com/Rongmario) in [264b353](https://github.com/CleanroomMC/HadEnoughItems/commit/264b353a2ca9b4f3ce3e2e7f982e9c584c3b7d67)]*
- Pause recipe cycling keybind not working *[commit by [@Rongmario](https://github.com/Rongmario) in [ecdb0c6](https://github.com/CleanroomMC/HadEnoughItems/commit/ecdb0c6f34560aa992ac478058b4543fd22eb813)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.37.0...4.37.1

## 4.37.0 - 2026-10-29

### Feature

- **groups**: Toggle collapsible groups with Alt+middle click so Alt+click can cheat to the inventory *[commit by [@Rongmario](https://github.com/Rongmario) in [6f683a0](https://github.com/CleanroomMC/HadEnoughItems/commit/6f683a00839060dfd99fcf67f2df2305ed935e40)]*
- **cheat**: Add Alt+click shortcuts to cheat items straight into the inventory *[commit by [@Rongmario](https://github.com/Rongmario) in [5bbb125](https://github.com/CleanroomMC/HadEnoughItems/commit/5bbb125f61aa4bcae31184ebb335da139e76adcd)]*
- **overlay**: Optionally hide ingredients until searching, hide empty grids and make config button shortcuts rebindable *[commit by [@Rongmario](https://github.com/Rongmario) in [c26503d](https://github.com/CleanroomMC/HadEnoughItems/commit/c26503d980d1903ee3068a30c096b7d8c71070cb)]*
- **keybinds**: Add recipe GUI keybinds to transfer, copy recipe IDs, close and pause cycling *[commit by [@Rongmario](https://github.com/Rongmario) in [b2821b2](https://github.com/CleanroomMC/HadEnoughItems/commit/b2821b28f80b9d8c56e035637ce39fcdb8f1e93d)]*
- **api**: Expose crafting grid slot indexes *[commit by [@Rongmario](https://github.com/Rongmario) in [bde5564](https://github.com/CleanroomMC/HadEnoughItems/commit/bde5564511bda370527898c8cf7fa1b09ddf7695)]*
- **api**: Allow several tooltip callbacks on one recipe slot *[commit by [@Rongmario](https://github.com/Rongmario) in [388eff0](https://github.com/CleanroomMC/HadEnoughItems/commit/388eff0cfd62e4d78d1dfac5480a598ff143089e)]*
- **api**: Refresh ingredient search at runtime after searchable data changes *[commit by [@Rongmario](https://github.com/Rongmario) in [2bd236d](https://github.com/CleanroomMC/HadEnoughItems/commit/2bd236d71f80adcb36d9037d0aa72f2d88585cc6)]*
- **search**: Add ingredient and mod search aliases, and short mod name searches *[commit by [@Rongmario](https://github.com/Rongmario) in [6ef7d51](https://github.com/CleanroomMC/HadEnoughItems/commit/6ef7d51aabe6416884cffd55b25914747fe4efc0)]*
- **api**: Expose the screen the recipes GUI was opened from *[commit by [@Rongmario](https://github.com/Rongmario) in [8a0ca8c](https://github.com/CleanroomMC/HadEnoughItems/commit/8a0ca8c8ac7d9afe28f2ebe3b7d986d1fe8fa858)]*
- **overlay**: Fit the ingredient list into narrower spaces *[commit by [@Rongmario](https://github.com/Rongmario) in [c2e242a](https://github.com/CleanroomMC/HadEnoughItems/commit/c2e242a1b76cd525b1fa03af0d00039618bb3fa6)]*
- **crafting**: Show firework, shield decoration and shulker box recoloring recipes *[commit by [@Rongmario](https://github.com/Rongmario) in [0b2f02a](https://github.com/CleanroomMC/HadEnoughItems/commit/0b2f02afa3162ce1ede119309b1aed36e958d6de)]*
- **api**: Let recipe transfer info explain why it cannot handle a container *[commit by [@Rongmario](https://github.com/Rongmario) in [585cc60](https://github.com/CleanroomMC/HadEnoughItems/commit/585cc60fbc17329a1b4a82191ab79f07c228d82b)]*
- **search**: Match the full resource location in resource ID searches *[commit by [@Rongmario](https://github.com/Rongmario) in [eeb3be2](https://github.com/CleanroomMC/HadEnoughItems/commit/eeb3be2ec77541c11f178e62033b877abdd181c5)]*
- **brewing**: Show every potion conversion with grouped reagents and skip broken potion mixes *[commit by [@Rongmario](https://github.com/Rongmario) in [52d6b79](https://github.com/CleanroomMC/HadEnoughItems/commit/52d6b793b569a30dbcf917e33df305a5824d4c25)]*
- **anvil**: Link anvil inputs and outputs to the focused ingredient *[commit by [@Rongmario](https://github.com/Rongmario) in [f53b92a](https://github.com/CleanroomMC/HadEnoughItems/commit/f53b92a5c513919c60b530cdf3ab09536a0e9c61)]*
- **api**: Let screen handlers provide the ingredient under the mouse, ahead of slots *[commit by [@Rongmario](https://github.com/Rongmario) in [289ce0c](https://github.com/CleanroomMC/HadEnoughItems/commit/289ce0c4141ffc91cfa05ff336067e1135d82ff7)]*
- **api**: Add cosmetic recipe transfer errors that keep the transfer button usable *[commit by [@Rongmario](https://github.com/Rongmario) in [9065e1e](https://github.com/CleanroomMC/HadEnoughItems/commit/9065e1e5922cad2bc95c37a9b2d0e0da3fd55511)]*
- **anvil**: Allow anvil recipes with mismatched input sizes or no right input *[commit by [@Rongmario](https://github.com/Rongmario) in [0fa8513](https://github.com/CleanroomMC/HadEnoughItems/commit/0fa8513e3d0e9dd077e45839f299e4ef5b920980)]*

### Bug Fix

- **recipes**: Show the shapeless tooltip only over the shapeless icon *[commit by [@Rongmario](https://github.com/Rongmario) in [13c8b6c](https://github.com/CleanroomMC/HadEnoughItems/commit/13c8b6c75fac614a5e08db17e9d88b5b2356e71d)]*
- **catalysts**: Skip recipe catalysts that are invalid or missing on the server *[commit by [@Rongmario](https://github.com/Rongmario) in [cb36981](https://github.com/CleanroomMC/HadEnoughItems/commit/cb36981f3a12689a1e86c2e275ab9309c5fd7829)]*
- **network**: Require cheat permission before deleting the held item *[commit by [@Rongmario](https://github.com/Rongmario) in [14bc7fc](https://github.com/CleanroomMC/HadEnoughItems/commit/14bc7fcc5cf95c6f0a8b3fc1031e9cdafd5fb816)]*
- **bookmarks**: Stop scrolling bookmarks under GUI exclusion areas *[commit by [@Rongmario](https://github.com/Rongmario) in [d95bac8](https://github.com/CleanroomMC/HadEnoughItems/commit/d95bac8c5139928ebb650ed2c7cd566d5f28f3c0)]*
- **tooltips**: Contain modded tooltip rendering crashes and drop null tooltip lines *[commit by [@Rongmario](https://github.com/Rongmario) in [34579d0](https://github.com/CleanroomMC/HadEnoughItems/commit/34579d0bde3f237e12953f547b385640b472d467)]*
- **ingredients**: Keep registered ingredient types in registration order *[commit by [@Rongmario](https://github.com/Rongmario) in [98f7576](https://github.com/CleanroomMC/HadEnoughItems/commit/98f75761e1f45c6340934fa759f0e1b875ef27c1)]*
- **fluids**: Report whether a fluid exists on the server *[commit by [@Rongmario](https://github.com/Rongmario) in [05ff12a](https://github.com/CleanroomMC/HadEnoughItems/commit/05ff12a6c3b2403230d09bbfa29e6e2971f5582c)]*
- **bookmarks**: Write bookmarks through a temporary file to avoid partial saves *[commit by [@Rongmario](https://github.com/Rongmario) in [d11eb7b](https://github.com/CleanroomMC/HadEnoughItems/commit/d11eb7b47fa84be9045babebaa2cf1b2887cae84)]*
- **ingredients**: Skip empty creative tab stacks without logging *[commit by [@Rongmario](https://github.com/Rongmario) in [ff5914f](https://github.com/CleanroomMC/HadEnoughItems/commit/ff5914fa9fa21c2baf6da0de953eb5bed736f629)]*
- **config**: Keep per-world config stable on Realms *[commit by [@Rongmario](https://github.com/Rongmario) in [2b95b11](https://github.com/CleanroomMC/HadEnoughItems/commit/2b95b11d8b8713f52abe3b141afd91f55a1fc06b)]*
- **color**: Handle color extraction edge cases *[commit by [@Rongmario](https://github.com/Rongmario) in [b77971f](https://github.com/CleanroomMC/HadEnoughItems/commit/b77971f31f0e03e73478a5537d6ddfb32b39c86c)]*
- **crafting**: Log skipped crafting recipes at debug level *[commit by [@Rongmario](https://github.com/Rongmario) in [695f08e](https://github.com/CleanroomMC/HadEnoughItems/commit/695f08ebcc1c5f32fcf77dc370ac0b8c93ccfb1f)]*
- **fuel**: Size the fuel category to fit the longest smelt count and burn time *[commit by [@Rongmario](https://github.com/Rongmario) in [07defdb](https://github.com/CleanroomMC/HadEnoughItems/commit/07defdbfb791d86856dcdadbb389e2195e68c115)]*
- **fluids**: Log and skip fluids that crash while rendering or building tooltips *[commit by [@Rongmario](https://github.com/Rongmario) in [5803eb7](https://github.com/CleanroomMC/HadEnoughItems/commit/5803eb7d83ff5a5427be3ded497c2a65d80069b5)]*
- **cheat**: Only delete the held item on left click *[commit by [@Rongmario](https://github.com/Rongmario) in [ff6719d](https://github.com/CleanroomMC/HadEnoughItems/commit/ff6719db46ce6e82abecbf556adbb961e05cf357)]*
- **ingredients**: Ignore ingredients whose unique ID throws *[commit by [@Rongmario](https://github.com/Rongmario) in [f57ad62](https://github.com/CleanroomMC/HadEnoughItems/commit/f57ad62bf9dc47df1bfab850c1b9cd859c86cf15)]*
- **anvil**: Skip anvil cost lookups that fail to link *[commit by [@Rongmario](https://github.com/Rongmario) in [b6c8e3a](https://github.com/CleanroomMC/HadEnoughItems/commit/b6c8e3ae3885133e40417e0a0d02c3da97b7c63b)]*
- **config**: Migrate the misplaced advanced tooltip search option and label the search colors config *[commit by [@Rongmario](https://github.com/Rongmario) in [6a2c017](https://github.com/CleanroomMC/HadEnoughItems/commit/6a2c0176c9335701bb6d543f6f20a75cd46aebfe)]*
- **ghost**: Clear hovered drop targets when a ghost drag stops *[commit by [@Rongmario](https://github.com/Rongmario) in [f1ec667](https://github.com/CleanroomMC/HadEnoughItems/commit/f1ec667113b266a29229830699b41980fdcc5428)]*
- **startup**: Skip plugin classes that throw while loading *[commit by [@Rongmario](https://github.com/Rongmario) in [8d03ede](https://github.com/CleanroomMC/HadEnoughItems/commit/8d03ede4aa0f3e2264c9d2997ab3666b81b4f7cd)]*
- **util**: Survive reflection into classes that fail to link *[commit by [@Rongmario](https://github.com/Rongmario) in [222e869](https://github.com/CleanroomMC/HadEnoughItems/commit/222e8694165205068830de0fe6ddb4d89dae98b3)]*
- **recipes**: Survive too many catalysts or too little room beside the GUI *[commit by [@Rongmario](https://github.com/Rongmario) in [728b5ea](https://github.com/CleanroomMC/HadEnoughItems/commit/728b5eabc8c62910e3f29633685c313275cdeb0b)]*
- **transfer**: Validate recipe transfer packets on the server *[commit by [@Rongmario](https://github.com/Rongmario) in [d94a2f3](https://github.com/CleanroomMC/HadEnoughItems/commit/d94a2f3be1c21658cd8427f3054fa357f1c3fbd9)]*
- **network**: Handle packets on the main thread and contain handler failures *[commit by [@Rongmario](https://github.com/Rongmario) in [5c20a7b](https://github.com/CleanroomMC/HadEnoughItems/commit/5c20a7b820df68add05cb66b73a35d3e057c7c68)]*
- **overlay**: Reject invalid GUI properties instead of crashing *[commit by [@Rongmario](https://github.com/Rongmario) in [9a30e04](https://github.com/CleanroomMC/HadEnoughItems/commit/9a30e04b99986ebd6c6148b85a72db80f9d52875)]*
- **recipes**: Isolate the matrix stack while recipe categories draw *[commit by [@Rongmario](https://github.com/Rongmario) in [5416882](https://github.com/CleanroomMC/HadEnoughItems/commit/541688280f06f217586e46068047a43304704699)]*
- **logging**: Truncate huge ingredient lists in error logs *[commit by [@Rongmario](https://github.com/Rongmario) in [c898962](https://github.com/CleanroomMC/HadEnoughItems/commit/c898962e3bec130159959987cd906018c2bda2a6)]*
- **transfer**: Log why a recipe transfer helper does not fit its container *[commit by [@Rongmario](https://github.com/Rongmario) in [cba6e69](https://github.com/CleanroomMC/HadEnoughItems/commit/cba6e69eff59b6930201b68cc312dd604aaf807c)]*
- **overlay**: Match potion effect exclusion areas to their drawn height *[commit by [@Rongmario](https://github.com/Rongmario) in [82c2b39](https://github.com/CleanroomMC/HadEnoughItems/commit/82c2b3982894f1a1f7b5579b6515d250477a2675)]*
- **recipes**: Close the recipe screen without looping when it has no parent screen *[commit by [@Rongmario](https://github.com/Rongmario) in [aef9d42](https://github.com/CleanroomMC/HadEnoughItems/commit/aef9d42624753721e099c492a0402908da17a229)]*
- **input**: Skip recipe click areas while carrying an item *[commit by [@Rongmario](https://github.com/Rongmario) in [514cf12](https://github.com/CleanroomMC/HadEnoughItems/commit/514cf124bf15fbc5d3aadc20f1057b0bf31d96c9)]*
- **input**: Stop ingredient hotkeys firing while typing in the search bar *[commit by [@Rongmario](https://github.com/Rongmario) in [eb310f7](https://github.com/CleanroomMC/HadEnoughItems/commit/eb310f7d90e3be54de9d6d6f66315897b0dd8bae)]*
- **input**: Ignore screens without HEI and keep search bar keystrokes from reaching the screen *[commit by [@Rongmario](https://github.com/Rongmario) in [e17434b](https://github.com/CleanroomMC/HadEnoughItems/commit/e17434bb713d6222db11ca06cee67bb2fed15c66)]*
- **recipes**: Choose the closest recipe handler when several match *[commit by [@Rongmario](https://github.com/Rongmario) in [c47480d](https://github.com/CleanroomMC/HadEnoughItems/commit/c47480d3f1bf09a5f480ba68bcfe4a0f9c0b66c5)]*
- **smelting**: Skip invalid smelting recipes and survive broken experience lookups *[commit by [@Rongmario](https://github.com/Rongmario) in [980cd3d](https://github.com/CleanroomMC/HadEnoughItems/commit/980cd3d813f5e3dec4dbb2936d42cb40c2db7675)]*

### Build and Dependencies

- Register access transformers on applyJST so changes reach the decompiled sources *[commit by [@Rongmario](https://github.com/Rongmario) in [2755eeb](https://github.com/CleanroomMC/HadEnoughItems/commit/2755eeb825116fce34fbf9591f3958a324ad964f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.36.1...4.37.0

## 4.36.1 - 2026-10-13

### Feature

- **bookmarks**: Press twice to remove a bookmark group *[commit by [@Rongmario](https://github.com/Rongmario) in [05ad007](https://github.com/CleanroomMC/HadEnoughItems/commit/05ad007590dc954c0ca14f0580ed323923d6c3fd)]*

### Bug Fix

- **config**: Mix-up between recipeBookmarksEnabled & autocraftingEnabled *[commit by [@Rongmario](https://github.com/Rongmario) in [e110d8b](https://github.com/CleanroomMC/HadEnoughItems/commit/e110d8b45e7a847a09d9e62fd86659baa17d82d2)]*
- **reload**: Ensure erroneous plugins aren't removed globally *[commit by [@Rongmario](https://github.com/Rongmario) in [0ed3bd5](https://github.com/CleanroomMC/HadEnoughItems/commit/0ed3bd5c5d2479dc690b9a9c955060d1a57223d6)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.36.0...4.36.1

## 4.36.0 - 2026-10-09

### Feature

- History grid from JEI Utilities *[PR by [@Rongmario](https://github.com/Rongmario), tttsaurus in [#264](https://github.com/CleanroomMC/HadEnoughItems/pull/264)]*
- **reload**: Warn about third-party plugin leaks on reload *[commit by [@Rongmario](https://github.com/Rongmario) in [318b280](https://github.com/CleanroomMC/HadEnoughItems/commit/318b28079627369b7957a8ee59bc16451e92368e)]*

### Bug Fix

- **bookmark**: Unwrap bookmarks when editing the blacklist in edit mode *[commit by [@Rongmario](https://github.com/Rongmario) in [173564f](https://github.com/CleanroomMC/HadEnoughItems/commit/173564f6c1f6a13eebdc2a48226825a21a9e6175)]*
- **bookmark**: Return the bookmarked ingredient from the bookmark overlay API *[commit by [@Rongmario](https://github.com/Rongmario) in [5b511c2](https://github.com/CleanroomMC/HadEnoughItems/commit/5b511c2898f9ba1745ff61c7b9648dc9c6169d91)]*
    *[Fixes issue #236 by [@Cal-Is-Burning](https://github.com/Cal-Is-Burning)]*
- **bookmark**: Disallow dragging when bookmarks are disabled *[commit by [@Rongmario](https://github.com/Rongmario) in [34c65b3](https://github.com/CleanroomMC/HadEnoughItems/commit/34c65b3ae704f5d988ff123ed6f02d6f42588a6b)]*
    *[Fixes issue #234 by [@Circulate233](https://github.com/Circulate233)]*
- **reload**: Drop stale anvil and brewing caches on reload *[commit by [@Rongmario](https://github.com/Rongmario) in [f8698e1](https://github.com/CleanroomMC/HadEnoughItems/commit/f8698e140c4ba1d80de28c88a4a668388ee6d7ee)]*
- **reload**: Reset the order tracker and string interner on full reload *[commit by [@Rongmario](https://github.com/Rongmario) in [638b109](https://github.com/CleanroomMC/HadEnoughItems/commit/638b109aec668e63d87e6c9d0c083469203438ca)]*
- **reload**: Refresh the reused ingredient filter on recipes-only reload *[commit by [@Rongmario](https://github.com/Rongmario) in [63f3452](https://github.com/CleanroomMC/HadEnoughItems/commit/63f3452cf0d630b6d61af945612ed216b2fca10d)]*
- **reload**: Build synchronous search indexes on full reload *[commit by [@Rongmario](https://github.com/Rongmario) in [49f9cee](https://github.com/CleanroomMC/HadEnoughItems/commit/49f9cee572fed7a61e0fc91a8c6cfe5fa687abaa)]*
- **reload**: Interrupt superseded search tree builds instead of waiting *[commit by [@Rongmario](https://github.com/Rongmario) in [1c85d9f](https://github.com/CleanroomMC/HadEnoughItems/commit/1c85d9f4f6ba51269e1a780ee94d0531008973b3)]*
- **reload**: Finish the search tree build on full reload *[commit by [@Rongmario](https://github.com/Rongmario) in [01aaa04](https://github.com/CleanroomMC/HadEnoughItems/commit/01aaa04d4c142194570e1a3d558ee596ff988f02)]*
- **reload**: Let the recipe search thread time out when idle *[commit by [@Rongmario](https://github.com/Rongmario) in [67b6947](https://github.com/CleanroomMC/HadEnoughItems/commit/67b69479936cda6a57b6249bd0b7cdab2e452711)]*
- **reload**: Delete ingredient grid framebuffers when the runtime is replaced *[commit by [@Rongmario](https://github.com/Rongmario) in [91e1f3f](https://github.com/CleanroomMC/HadEnoughItems/commit/91e1f3f2ea7456be9e57ddef85a04b0578f27994)]*
- **reload**: Clear stale filter listeners on recipes-only reload *[commit by [@Rongmario](https://github.com/Rongmario) in [dc02c36](https://github.com/CleanroomMC/HadEnoughItems/commit/dc02c368154fa63923461eee9f82f7628fecd890)]*
- **reload**: Unregister previous EnchantedBookCache on reload *[commit by [@Rongmario](https://github.com/Rongmario) in [d04f890](https://github.com/CleanroomMC/HadEnoughItems/commit/d04f8901b60091a9f1c04503438abe26da5502b3)]*

### Refactor

- **ghost**: Pass the raw ingredient under the mouse to ghost dragging *[commit by [@Rongmario](https://github.com/Rongmario) in [2a325c0](https://github.com/CleanroomMC/HadEnoughItems/commit/2a325c02967c3cc6291d57bd7c32a188b6a85d68)]*
- **bookmark**: Redirect bookmark focuses and unwraps through the helper *[commit by [@Rongmario](https://github.com/Rongmario) in [fb0497a](https://github.com/CleanroomMC/HadEnoughItems/commit/fb0497a74d51be1ce44fa94d928cfdb65bb34938)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.35.1...4.36.0

## 4.35.1 - 2026-10-07

### Feature

- Improve Russian translations for JEI tooltips *[PR by [@GitNell](https://github.com/GitNell) in [#254](https://github.com/CleanroomMC/HadEnoughItems/pull/254)]*
- Implement Config button position settings *[PR by [@atferrys](https://github.com/atferrys) in [#262](https://github.com/CleanroomMC/HadEnoughItems/pull/262)]*
- Add border to pinned tooltip *[PR by [@ZZZank](https://github.com/ZZZank) in [#257](https://github.com/CleanroomMC/HadEnoughItems/pull/257)]*
- Remove amount limit when creating GuiIngredient *[PR by [@ZZZank](https://github.com/ZZZank) in [#256](https://github.com/CleanroomMC/HadEnoughItems/pull/256)]*
- **api**: Expose "recipe by:" id tooltip callback *[PR by [@jbredwards](https://github.com/jbredwards) in [#258](https://github.com/CleanroomMC/HadEnoughItems/pull/258)]*

### Bug Fix

- Tooltip preview for GuiIngredients bigger than 16*16 *[PR by [@ZZZank](https://github.com/ZZZank) in [#260](https://github.com/CleanroomMC/HadEnoughItems/pull/260)]*

### Other

- Revert "Close #2951 Update recipe transfer handlers every tick" *[PR by [@ZZZank](https://github.com/ZZZank) in [#261](https://github.com/CleanroomMC/HadEnoughItems/pull/261)]*
    *[Fixes issue #2951]*

### First-time Contributors

- **[@GitNell](https://github.com/GitNell) made their first contribution!**
- **[@atferrys](https://github.com/atferrys) made their first contribution!**
- **[@jbredwards](https://github.com/jbredwards) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.35.0...4.35.1

## 4.35.0 - 2026-09-20

### Build and Dependencies

- Conventions *[commit by [@Rongmario](https://github.com/Rongmario) in [977ed05](https://github.com/CleanroomMC/HadEnoughItems/commit/977ed05592ee18cabf2c833d6d3d7de14a608811)]*

### Other

- Cherrypick some commits from JEI *[PR by [@ZZZank](https://github.com/ZZZank), Rongmario, mezz in [#243](https://github.com/CleanroomMC/HadEnoughItems/pull/243)]*
    *[Fixes issue #2890]*
    *[Fixes issue #2790]*
    *[Fixes issue #3009]*
    *[Fixes issue #2951]*
    *[Fixes issue #3894]*
    *[Fixes issue #4227]*
- Bookmark recipe only when not bookmarking ingredient *[PR by [@ZZZank](https://github.com/ZZZank) in [#249](https://github.com/CleanroomMC/HadEnoughItems/pull/249)]*
- API for adding autocrafting support for legacy mods *[PR by [@ZZZank](https://github.com/ZZZank) in [#252](https://github.com/CleanroomMC/HadEnoughItems/pull/252)]*
- Ingredient tooltip *[PR by [@ZZZank](https://github.com/ZZZank) in [#251](https://github.com/CleanroomMC/HadEnoughItems/pull/251)]*
- Add scroll bar to `IngredientInfoRecipe` *[PR by [@ZZZank](https://github.com/ZZZank) in [#248](https://github.com/CleanroomMC/HadEnoughItems/pull/248)]*
- Fix texture trim handling *[PR by [@ZZZank](https://github.com/ZZZank) in [#247](https://github.com/CleanroomMC/HadEnoughItems/pull/247)]*
- Fixes #237, restored compatibility with AE2FC + forks' class transformations *[commit by [@Rongmario](https://github.com/Rongmario) in [0b571da](https://github.com/CleanroomMC/HadEnoughItems/commit/0b571da8c2b04538b39494742b161bd5fc3e2d95), issue by [@bartoszkiljanski](https://github.com/bartoszkiljanski)]*
- Resolves #235 *[commit by [@Rongmario](https://github.com/Rongmario) in [d60fcb5](https://github.com/CleanroomMC/HadEnoughItems/commit/d60fcb5ed8c4de2c8df894142c1aed0dd821f225), issue by [@Circulate233](https://github.com/Circulate233)]*
- Fixes #245 *[commit by [@Rongmario](https://github.com/Rongmario) in [2c7753d](https://github.com/CleanroomMC/HadEnoughItems/commit/2c7753db63e88c9e2599ac95ec468a577ad221a0), issue by [@FunkyPotao](https://github.com/FunkyPotao)]*
- Fixes #242 *[commit by [@Rongmario](https://github.com/Rongmario) in [3198b05](https://github.com/CleanroomMC/HadEnoughItems/commit/3198b05ef40f663bd286fabd3a681a3c7c160929), issue by [@FlashyGuitar603](https://github.com/FlashyGuitar603)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.34.3...4.35.0

## 4.34.3 - 2026-08-14

### Other

- Fixed autocrafting sometimes throwing NPE when creating recipe layout - Bump to 4.34.3 *[commit by [@Rongmario](https://github.com/Rongmario) in [3a8ef14](https://github.com/CleanroomMC/HadEnoughItems/commit/3a8ef14fea9b2396c4df196ac26dce5a500215cd)]*
- Play animation for every item in a recipe bookmark when it is added *[commit by [@Rongmario](https://github.com/Rongmario) in [3edbbe3](https://github.com/CleanroomMC/HadEnoughItems/commit/3edbbe357175d47461e80a8f5381bd6fb5f631ad)]*
- Disallow ingredients from being dragged into/out of recipe bookmarks *[commit by [@Rongmario](https://github.com/Rongmario) in [e6b7b6b](https://github.com/CleanroomMC/HadEnoughItems/commit/e6b7b6b1031942528b224e50f7aeca65a1343dc9)]*
- Resolved incompatibility with MoreOverlays *[commit by [@Rongmario](https://github.com/Rongmario) in [5a5969c](https://github.com/CleanroomMC/HadEnoughItems/commit/5a5969ca471f47ad77a95075e20456f513b28e45)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.34.2...4.34.3

## 4.34.2 - 2026-08-14

### Other

- Update README with new version string *[commit by [@Rongmario](https://github.com/Rongmario) in [5f9dcea](https://github.com/CleanroomMC/HadEnoughItems/commit/5f9dcea5058c5f51afaed39d2c72d81311c2dafe)]*
- Bump to 4.34.2 *[commit by [@Rongmario](https://github.com/Rongmario) in [35fc334](https://github.com/CleanroomMC/HadEnoughItems/commit/35fc3344c2d7e551a0f213a1790fb46084d363e4)]*
- Fixes #240 *[commit by [@Rongmario](https://github.com/Rongmario) in [46a17d3](https://github.com/CleanroomMC/HadEnoughItems/commit/46a17d34a614a39f78bba9e21c66d554fe2dfa97), issue by [@MaGeBZz](https://github.com/MaGeBZz)]*
- Fixes #238 *[commit by [@Rongmario](https://github.com/Rongmario) in [b6de808](https://github.com/CleanroomMC/HadEnoughItems/commit/b6de8087d5f0241c8e1e48c9bdc08e054a80873f), issue by [@FlashyGuitar603](https://github.com/FlashyGuitar603)]*
- Handle multiple outputs a little better for bookmarked recipes *[commit by [@Rongmario](https://github.com/Rongmario) in [e334caa](https://github.com/CleanroomMC/HadEnoughItems/commit/e334caab3d7aca45f75b85840714d5af36e4441a)]*
- Fixed bookmark hotkey bypasses some checks *[commit by [@Rongmario](https://github.com/Rongmario) in [61c64b3](https://github.com/CleanroomMC/HadEnoughItems/commit/61c64b3c294163c92a36e628e4bd62bc794469d0)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.34.1...4.34.2

## 4.34.1 - 2026-08-06

### Other

- Fixes #233 - Bump to 4.34.1 *[commit by [@Rongmario](https://github.com/Rongmario) in [500327b](https://github.com/CleanroomMC/HadEnoughItems/commit/500327b92c663d38caec1c0e8398b2886e6b5aee), issue by [@Krutoy242](https://github.com/Krutoy242)]*
- Disable async index building due to Resource Hogs issue, fixes #141 *[commit by [@Rongmario](https://github.com/Rongmario) in [a3048b5](https://github.com/CleanroomMC/HadEnoughItems/commit/a3048b5e7ea1d0db7ac57f078392d6defab6f704), issue by [@Apis035](https://github.com/Apis035)]*
- Guard against wider exceptions when building search indices *[commit by [@Rongmario](https://github.com/Rongmario) in [e45949e](https://github.com/CleanroomMC/HadEnoughItems/commit/e45949e1b65e1d045759b07e1e16f7aedbe750b3)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.34.0...4.34.1

## 4.34.0 - 2026-08-04

### Other

- Bump to 4.34.0 *[commit by [@Rongmario](https://github.com/Rongmario) in [348a90b](https://github.com/CleanroomMC/HadEnoughItems/commit/348a90bf09e63c5a18696a8ca35e6db997ae3fb0)]*
- Fix atlas bleed shown in certain cases when arrows are being drawn *[commit by [@Rongmario](https://github.com/Rongmario) in [9f848a5](https://github.com/CleanroomMC/HadEnoughItems/commit/9f848a5a494f317f3eea36d3cf04dc5ad9ff76e9)]*
- Fix bookmarks dragging + new config to resolve #3 *[commit by [@Rongmario](https://github.com/Rongmario) in [6874713](https://github.com/CleanroomMC/HadEnoughItems/commit/68747137da1876a97d043f0016ce8a4f6fc11093), issue by [@PrototypeTrousers](https://github.com/PrototypeTrousers)]*
- Fix bookmarks not able to be dragged *[commit by [@Rongmario](https://github.com/Rongmario) in [ecf39d7](https://github.com/CleanroomMC/HadEnoughItems/commit/ecf39d78db2d81046540e046c505c3eb8b5132c8)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.33.0...4.34.0

## 4.33.0 - 2026-08-04

### Other

- Revert bump and bump to 4.33.0 instead for compatibility's sake *[commit by [@Rongmario](https://github.com/Rongmario) in [8f380d2](https://github.com/CleanroomMC/HadEnoughItems/commit/8f380d22b05f2e163870d90884f4216a58535e45)]*
- Dumb *[commit by [@Rongmario](https://github.com/Rongmario) in [d44f65b](https://github.com/CleanroomMC/HadEnoughItems/commit/d44f65b786a96d6496e99a2bca25462637f8e9be)]*
- Changelog *[commit by [@Rongmario](https://github.com/Rongmario) in [9498e16](https://github.com/CleanroomMC/HadEnoughItems/commit/9498e165d87029098b35194aa4449e048fe569ae)]*
- Setup publishing, bump to 5.0.0 *[commit by [@Rongmario](https://github.com/Rongmario) in [e79041c](https://github.com/CleanroomMC/HadEnoughItems/commit/e79041c1253634e3bf164a8a41cd2de7914f526b)]*
- Preparation to bump major versioning *[commit by [@Rongmario](https://github.com/Rongmario) in [bb7eb30](https://github.com/CleanroomMC/HadEnoughItems/commit/bb7eb30c3830eedded9c425b6bf806c94e217501)]*
- Introduce search index replacing API, for JECh/HECh + cleanup *[commit by [@Rongmario](https://github.com/Rongmario) in [29ae2e5](https://github.com/CleanroomMC/HadEnoughItems/commit/29ae2e5437222cc52ebdfd9dbddb297cbe7fce99)]*
- Fixed blacklisting issues, resolves #84 *[commit by [@Rongmario](https://github.com/Rongmario) in [e3467cb](https://github.com/CleanroomMC/HadEnoughItems/commit/e3467cbebd0f850e62d92400a213b7f79201d4a9), issue by [@FlashyGuitar603](https://github.com/FlashyGuitar603)]*
- Disable categories through config, resolves #116 *[commit by [@Rongmario](https://github.com/Rongmario) in [ed6a21e](https://github.com/CleanroomMC/HadEnoughItems/commit/ed6a21eb12105a720dee560e878a2774bdca4c77), issue by [@Bronitt](https://github.com/Bronitt)]*
- Animate adding bookmark ingredients, resolves #82 *[commit by [@Rongmario](https://github.com/Rongmario) in [ca05671](https://github.com/CleanroomMC/HadEnoughItems/commit/ca0567179629577f7c8ed90eff0df7ad19a27608), issue by [@xJon](https://github.com/xJon)]*
- Improve navigation layout around GUI exclusion areas *[PR by [@Circulate233](https://github.com/Circulate233) in [#225](https://github.com/CleanroomMC/HadEnoughItems/pull/225)]*
- Search indexing powered by mezz's new library + token fixes *[PR by [@Rongmario](https://github.com/Rongmario) in [#231](https://github.com/CleanroomMC/HadEnoughItems/pull/231)]*
- Avoid consuming scroll event if mouse is in exclusion area *[PR by [@ZZZank](https://github.com/ZZZank) in [#222](https://github.com/CleanroomMC/HadEnoughItems/pull/222)]*
- Move to the most logical page when adding/removing bookmarks *[commit by [@Rongmario](https://github.com/Rongmario) in [ab30c3b](https://github.com/CleanroomMC/HadEnoughItems/commit/ab30c3b50fe6b98ef78ef87c8cc005f05f010c20)]*
- Allow prev/next page buttons to wrap when it isn't 1/1 *[commit by [@Rongmario](https://github.com/Rongmario) in [7930653](https://github.com/CleanroomMC/HadEnoughItems/commit/793065378da2c89c565bdb419124b82cfc4d169d)]*
- Correctly report bookmark pagination for buttons to disable properly *[commit by [@Rongmario](https://github.com/Rongmario) in [d7bc4fb](https://github.com/CleanroomMC/HadEnoughItems/commit/d7bc4fb93ab86b7ef6d526f02c3c9f63d0f664b1)]*
- Removed stale comment left in previous PR *[commit by [@Rongmario](https://github.com/Rongmario) in [54cabe6](https://github.com/CleanroomMC/HadEnoughItems/commit/54cabe66b38a4644f5d00950543c39aefc13610d)]*
- Button now abide the hideOnSinglePage, enabled only when there are adjacent pages *[PR by [@default-dx](https://github.com/default-dx) in [#227](https://github.com/CleanroomMC/HadEnoughItems/pull/227)]*
- Dedupe updateLayout on first open. *[PR by [@Rsslone](https://github.com/Rsslone) in [#203](https://github.com/CleanroomMC/HadEnoughItems/pull/203)]*
- Allow mods to expose a slot's ingredient type through providers *[PR by [@romanfedyniak](https://github.com/romanfedyniak) in [#230](https://github.com/CleanroomMC/HadEnoughItems/pull/230)]*
    *[Fixes issue #229 by [@romanfedyniak](https://github.com/romanfedyniak)]*
- Store actions separately from buttons to prevent collisions, fixes #206 *[commit by [@Rongmario](https://github.com/Rongmario) in [d490998](https://github.com/CleanroomMC/HadEnoughItems/commit/d49099824da2ce5f569ddd02a0aba1bcf3283eac), issue by [@gberguy](https://github.com/gberguy)]*
- Skip HEI keybinds if text field is focused, fixes #168 *[commit by [@Rongmario](https://github.com/Rongmario) in [3b5e182](https://github.com/CleanroomMC/HadEnoughItems/commit/3b5e18248c8c014468b3aa72125c5e1ce889ee37), issue by [@romanfedyniak](https://github.com/romanfedyniak)]*
- Fixes #226 *[commit by [@Rongmario](https://github.com/Rongmario) in [1ad8fa7](https://github.com/CleanroomMC/HadEnoughItems/commit/1ad8fa7aeafc4d77111177de3d149fde03a34b13), issue by [@ChromaPIE](https://github.com/ChromaPIE)]*
- Use the new up and down bookmarks *[commit by [@Rongmario](https://github.com/Rongmario) in [f6e3c9a](https://github.com/CleanroomMC/HadEnoughItems/commit/f6e3c9a5a5a9332f74361b79e1a2bcbaa3f321dd)]*
- Only open the bookmark overlay once a recipe is bookmarked *[commit by [@Rongmario](https://github.com/Rongmario) in [3c26b03](https://github.com/CleanroomMC/HadEnoughItems/commit/3c26b03e39e26e3a21de41a6d61edc479b6658a7)]*
- README on keybinds *[commit by [@Rongmario](https://github.com/Rongmario) in [96a2919](https://github.com/CleanroomMC/HadEnoughItems/commit/96a29192b70ce6a0069ee20c2aaf6e6aee14592c)]*
- Allow the ability to add to a new bookmark group, solidify controls *[commit by [@Rongmario](https://github.com/Rongmario) in [53f023d](https://github.com/CleanroomMC/HadEnoughItems/commit/53f023dfc34c72f59df653bd18dc5b167c2555d2)]*
- Ignore recipe layouts from a closed recipe screen *[commit by [@Rongmario](https://github.com/Rongmario) in [8a1aa7a](https://github.com/CleanroomMC/HadEnoughItems/commit/8a1aa7af20746fa7400a37b1532f77dfe552d8d0)]*
- A little bookmarks & autocrafting rewrite *[commit by [@Rongmario](https://github.com/Rongmario) in [202bc45](https://github.com/CleanroomMC/HadEnoughItems/commit/202bc45c238da112eb41b4118d5830594ff7deed)]*
- Update gradle + RFG *[commit by [@Rongmario](https://github.com/Rongmario) in [51d34db](https://github.com/CleanroomMC/HadEnoughItems/commit/51d34dba1cf634606c5883aa918bb34d489df4bf)]*

### First-time Contributors

- **[@default-dx](https://github.com/default-dx) made their first contribution!**
- **[@romanfedyniak](https://github.com/romanfedyniak) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.32.0...4.33.0

## 4.32.0 - 2026-07-10

### Bug Fix

- Fix wrong lang key ids *[PR by [@WaitingIdly](https://github.com/WaitingIdly) in [#211](https://github.com/CleanroomMC/HadEnoughItems/pull/211)]*

### Other

- Bump to 4.32.0 - Beta *[commit by [@Rongmario](https://github.com/Rongmario) in [44ea858](https://github.com/CleanroomMC/HadEnoughItems/commit/44ea858b0e715767d25dc68dfc6cdcc7928d6c9d)]*
- Consider crafting grid as part of the inventory *[commit by [@Rongmario](https://github.com/Rongmario) in [d684b38](https://github.com/CleanroomMC/HadEnoughItems/commit/d684b38801d79ba2eff906a585338091035a66dc)]*
- Autocrafting fixes + cyclical recipe fixes *[commit by [@Rongmario](https://github.com/Rongmario) in [3170fe0](https://github.com/CleanroomMC/HadEnoughItems/commit/3170fe0ae6921b80742fedf055b2f4b5aacbf64e)]*
- Search recipe in both favorite-d and other bookmarked recipes *[PR by [@ZZZank](https://github.com/ZZZank) in [#216](https://github.com/CleanroomMC/HadEnoughItems/pull/216)]*
- Optimize AnvilRecipe storage *[PR by [@jchung01](https://github.com/jchung01) in [#208](https://github.com/CleanroomMC/HadEnoughItems/pull/208)]*
- Fixes #217 *[commit by [@Rongmario](https://github.com/Rongmario) in [befac97](https://github.com/CleanroomMC/HadEnoughItems/commit/befac972009d36f968ac0fd09569568e8fc576bf), issue by [@Romz24](https://github.com/Romz24)]*
- Fix race conditions with recipe wrappers casting to the wrong classes *[commit by [@Rongmario](https://github.com/Rongmario) in [d5a4491](https://github.com/CleanroomMC/HadEnoughItems/commit/d5a449180fbf29744114ee3c062683a961cafea7)]*

### First-time Contributors

- **[@ZZZank](https://github.com/ZZZank) made their first contribution!**
- **[@jchung01](https://github.com/jchung01) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.31.2...4.32.0

## 4.31.2 - 2026-05-13

### Bug Fix

- Fix enable mode for filter *[PR by [@Goldenlion5648](https://github.com/Goldenlion5648) in [#200](https://github.com/CleanroomMC/HadEnoughItems/pull/200)]*

### Other

- Bump to 4.31.2 *[commit by [@Rongmario](https://github.com/Rongmario) in [8ec006c](https://github.com/CleanroomMC/HadEnoughItems/commit/8ec006c48573556f1ce4a0a24f11b98fa085d3d0)]*
- PairList *[commit by [@Rongmario](https://github.com/Rongmario) in [c127dd9](https://github.com/CleanroomMC/HadEnoughItems/commit/c127dd9d45ccdca36f8792ced1cb3685e242a5b0)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.31.1...4.31.2

## 4.31.1 - 2026-04-28

### Other

- Bump to 4.31.1 *[commit by [@Rongmario](https://github.com/Rongmario) in [ae3d26b](https://github.com/CleanroomMC/HadEnoughItems/commit/ae3d26b643902237710900a75ab4cdf08a4e2ca5)]*
- Ungrab search on update *[PR by [@WaitingIdly](https://github.com/WaitingIdly) in [#199](https://github.com/CleanroomMC/HadEnoughItems/pull/199)]*
- Short-circuit at start of off-thread task *[commit by [@Rongmario](https://github.com/Rongmario) in [0730f79](https://github.com/CleanroomMC/HadEnoughItems/commit/0730f793267beba038acd6e15a7bd52517af3515)]*
- Utilize cached ingredients for recipe searching *[commit by [@Rongmario](https://github.com/Rongmario) in [042a4fd](https://github.com/CleanroomMC/HadEnoughItems/commit/042a4fdf7caed52e9a0d616537b656f69b4793df)]*
- RecipeUtil#search *[commit by [@Rongmario](https://github.com/Rongmario) in [8197f75](https://github.com/CleanroomMC/HadEnoughItems/commit/8197f7590d727412abaed7671d69ee01a6e766f3)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.31.0...4.31.1

## 4.31.0 - 2026-04-26

### Other

- Bump to 4.31.0 *[commit by [@Rongmario](https://github.com/Rongmario) in [2b9f28a](https://github.com/CleanroomMC/HadEnoughItems/commit/2b9f28a331099ce862de05af370336d0b8f5d8b6)]*
- Recipe Search/Filtering *[PR by [@WaitingIdly](https://github.com/WaitingIdly) in [#188](https://github.com/CleanroomMC/HadEnoughItems/pull/188)]*
- Allow shift + scroll wheel to change recipe category *[PR by [@Goldenlion5648](https://github.com/Goldenlion5648) in [#194](https://github.com/CleanroomMC/HadEnoughItems/pull/194)]*
- Update Simplified Chinese localization *[PR by [@ZHAY10086](https://github.com/ZHAY10086) in [#192](https://github.com/CleanroomMC/HadEnoughItems/pull/192)]*
- Fix regression with NBT differentiated itemstacks. *[PR by [@Rsslone](https://github.com/Rsslone) in [#191](https://github.com/CleanroomMC/HadEnoughItems/pull/191)]*
- Add category uid to tooltip *[PR by [@WaitingIdly](https://github.com/WaitingIdly) in [#190](https://github.com/CleanroomMC/HadEnoughItems/pull/190)]*
- Improve Node's `contains` performance *[commit by [@Rongmario](https://github.com/Rongmario) in [ba0b631](https://github.com/CleanroomMC/HadEnoughItems/commit/ba0b631520942cafe3de401813efb557dc1e09cf)]*

### First-time Contributors

- **[@Goldenlion5648](https://github.com/Goldenlion5648) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.30.3...4.31.0

## 4.30.3 - 2026-04-17

### Other

- Bump to 4.30.3 *[commit by [@Rongmario](https://github.com/Rongmario) in [79f8eca](https://github.com/CleanroomMC/HadEnoughItems/commit/79f8eca5683952ebc729d392a4019c8f3f734521)]*
- Recipe Category Header Fix *[PR by [@WaitingIdly](https://github.com/WaitingIdly) in [#189](https://github.com/CleanroomMC/HadEnoughItems/pull/189)]*
- Fix collapsed group order & explicit search returns *[PR by [@Rsslone](https://github.com/Rsslone) in [#187](https://github.com/CleanroomMC/HadEnoughItems/pull/187)]*
- Fix Info Recipe Ingredients *[PR by [@WaitingIdly](https://github.com/WaitingIdly) in [#186](https://github.com/CleanroomMC/HadEnoughItems/pull/186)]*
- Add keybinds for switching recipe category *[PR by [@WaitingIdly](https://github.com/WaitingIdly) in [#184](https://github.com/CleanroomMC/HadEnoughItems/pull/184)]*
- Make Collapsible Groups Colorable *[PR by [@WaitingIdly](https://github.com/WaitingIdly) in [#180](https://github.com/CleanroomMC/HadEnoughItems/pull/180)]*
- Fix rendering issue on collapsed group *[PR by [@Rsslone](https://github.com/Rsslone) in [#183](https://github.com/CleanroomMC/HadEnoughItems/pull/183)]*
- Add Ghost Ingredient Quick Move API Method *[PR by [@WaitingIdly](https://github.com/WaitingIdly) in [#185](https://github.com/CleanroomMC/HadEnoughItems/pull/185)]*
- Keep bookmarked collapsible groups persistent when searching *[commit by [@Rongmario](https://github.com/Rongmario) in [13e22ea](https://github.com/CleanroomMC/HadEnoughItems/commit/13e22ea61a396a2459914ac55735ee69bf880d0c)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.30.2...4.30.3

## 4.30.2 - 2026-04-09

### Other

- Bump to 4.30.2 *[commit by [@Rongmario](https://github.com/Rongmario) in [4c8ec67](https://github.com/CleanroomMC/HadEnoughItems/commit/4c8ec6728645a5c627e01d18ee35094e1d1789c2)]*
- Fixed weird extra spaces *[commit by [@Rongmario](https://github.com/Rongmario) in [d9648e5](https://github.com/CleanroomMC/HadEnoughItems/commit/d9648e50e348fa011746435b9c2fc7e655c15976)]*
- Fixed collapsible group bookmarks not being loaded properly *[commit by [@Rongmario](https://github.com/Rongmario) in [988c2f6](https://github.com/CleanroomMC/HadEnoughItems/commit/988c2f641a6ee5ba98c78fb7a0104fa616e86241)]*
- Formatting *[commit by [@Rongmario](https://github.com/Rongmario) in [bc7ced2](https://github.com/CleanroomMC/HadEnoughItems/commit/bc7ced28b1b33cc599805365a80c0b6b96df3a31)]*
- Fix underdraw/overdraw of group border & Fix translate langkey. *[PR by [@Rsslone](https://github.com/Rsslone) in [#179](https://github.com/CleanroomMC/HadEnoughItems/pull/179)]*
- Fixed collapsible groups not following same conventions as bookmarks *[commit by [@Rongmario](https://github.com/Rongmario) in [3b4f034](https://github.com/CleanroomMC/HadEnoughItems/commit/3b4f03400c27ed9dca56c1edc19cafd3f30d8209)]*
- Rollback caching baked models in ItemStackFastRenderer *[commit by [@Rongmario](https://github.com/Rongmario) in [96bf07b](https://github.com/CleanroomMC/HadEnoughItems/commit/96bf07b1b44e64205af0c4947b3dae7050293e59)]*
- Fix more bugs with collapsible groups in the bookmark grid *[commit by [@Rongmario](https://github.com/Rongmario) in [0386b6b](https://github.com/CleanroomMC/HadEnoughItems/commit/0386b6bcfcaf0ba85b47ebcf34cdc8aeb2ff3af9)]*
- Fix toggling all groups not working as expected *[commit by [@Rongmario](https://github.com/Rongmario) in [e0af140](https://github.com/CleanroomMC/HadEnoughItems/commit/e0af140828849d209a5039c3870c61c5becee0a1)]*
- Differentiate default and modded collapsible groups *[commit by [@Rongmario](https://github.com/Rongmario) in [e545161](https://github.com/CleanroomMC/HadEnoughItems/commit/e54516160a49af0779a052dce940998043b2cceb)]*
- Render collapsible group's tooltip when it is bookmarked *[commit by [@Rongmario](https://github.com/Rongmario) in [94f769c](https://github.com/CleanroomMC/HadEnoughItems/commit/94f769c7418020ada47895f5414b825d48d51e51)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.30.1...4.30.2

## 4.30.1 - 2026-04-07

### Other

- Bump to 4.30.1 *[commit by [@Rongmario](https://github.com/Rongmario) in [d915e24](https://github.com/CleanroomMC/HadEnoughItems/commit/d915e24e5e7d288628e624aee4a08dfa98305846)]*
- Update Simplified Chinese localization *[PR by [@ZHAY10086](https://github.com/ZHAY10086) in [#178](https://github.com/CleanroomMC/HadEnoughItems/pull/178)]*
- Fix wildcard related issues *[commit by [@Rongmario](https://github.com/Rongmario) in [310df04](https://github.com/CleanroomMC/HadEnoughItems/commit/310df049428fd3f233721d04f8b7f913807561b4)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.30.0...4.30.1

## 4.30.0 - 2026-04-07

### Bug Fix

- Fix bug *[PR by [@Circulate233](https://github.com/Circulate233) in [#176](https://github.com/CleanroomMC/HadEnoughItems/pull/176)]*

### Other

- 4.30.0 Beta *[commit by [@Rongmario](https://github.com/Rongmario) in [d1b584b](https://github.com/CleanroomMC/HadEnoughItems/commit/d1b584b3add0a44192586748ab0ff986b7cd6950)]*
- Add ability to reorder bookmark groups, hotkey for adding recipes to bookmarks *[PR by [@kacperoo29](https://github.com/kacperoo29) in [#171](https://github.com/CleanroomMC/HadEnoughItems/pull/171)]*
- Revert "Fix infinite loop in BookmarkListBatchRenderer when there's no space for any items" *[commit by [@Rongmario](https://github.com/Rongmario) in [123a297](https://github.com/CleanroomMC/HadEnoughItems/commit/123a297096aeeac3cc4ac5f5399bbfb1313f4e01)]*
- Fix infinite loop in BookmarkListBatchRenderer when there's no space for any items *[PR by [@Monniasza](https://github.com/Monniasza) in [#170](https://github.com/CleanroomMC/HadEnoughItems/pull/170)]*
- Update Chinese translations *[PR by [@ZHAY10086](https://github.com/ZHAY10086) in [#152](https://github.com/CleanroomMC/HadEnoughItems/pull/152)]*
- Group enchanted books properly *[commit by [@Rongmario](https://github.com/Rongmario) in [fc309a1](https://github.com/CleanroomMC/HadEnoughItems/commit/fc309a101d542cf282c25caf25e9d7c82dc3b066)]*
- Cleanup and fixes for previous PR + fix line endings *[commit by [@Rongmario](https://github.com/Rongmario) in [7fcdfb5](https://github.com/CleanroomMC/HadEnoughItems/commit/7fcdfb5a0a0edc4300eac9e2d92ad11f33e74183)]*
- Implement Collapsible Groups *[PR by [@Rsslone](https://github.com/Rsslone) in [#175](https://github.com/CleanroomMC/HadEnoughItems/pull/175)]*
- Update RFG maven *[commit by [@Rongmario](https://github.com/Rongmario) in [2f2aad0](https://github.com/CleanroomMC/HadEnoughItems/commit/2f2aad0cb89d2a24e5c6d23a886e9dd3d5ace6bb)]*
- Ability to build recipe queries, going overboard? *[commit by [@Rongmario](https://github.com/Rongmario) in [99160ba](https://github.com/CleanroomMC/HadEnoughItems/commit/99160badf675a128ae420b04e707b6e67860c463)]*
- Added input queries to RecipeUtil *[commit by [@Rongmario](https://github.com/Rongmario) in [b2bb5c3](https://github.com/CleanroomMC/HadEnoughItems/commit/b2bb5c30d1ab79d78cc9e58fe08129adbc87e7cb)]*
- IRecipe getter in `ShapelessRecipeWrapper` and its child classes *[commit by [@Rongmario](https://github.com/Rongmario) in [1dbed33](https://github.com/CleanroomMC/HadEnoughItems/commit/1dbed33ec6d8a72953234fd00a1ef7f36d0ddfb9)]*
- Since javadoc marker for new RecipeUtil class *[commit by [@Rongmario](https://github.com/Rongmario) in [b092ffc](https://github.com/CleanroomMC/HadEnoughItems/commit/b092ffc518521c740a9d6047c68d80ef15668613)]*
- Helps modders search for recipes quickly *[commit by [@Rongmario](https://github.com/Rongmario) in [2f839d9](https://github.com/CleanroomMC/HadEnoughItems/commit/2f839d9429b2bd8a2516dc26688783d6ad121b4c)]*

### First-time Contributors

- **[@kacperoo29](https://github.com/kacperoo29) made their first contribution!**
- **[@Monniasza](https://github.com/Monniasza) made their first contribution!**
- **[@ZHAY10086](https://github.com/ZHAY10086) made their first contribution!**
- **[@Rsslone](https://github.com/Rsslone) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.15...4.30.0

## 4.29.15 - 2026-01-24

### Other

- Bump to 4.29.15 *[commit by [@Rongmario](https://github.com/Rongmario) in [1c5a70d](https://github.com/CleanroomMC/HadEnoughItems/commit/1c5a70d75513a5218474477a36b69c50103cc03d)]*
- Minify payload for PacketCraftUpdate *[commit by [@Rongmario](https://github.com/Rongmario) in [3bc82ae](https://github.com/CleanroomMC/HadEnoughItems/commit/3bc82aed617bb5bb8a692f29395165c4d514dc03)]*
- Run item crafted tracker on server side, fixes #166 *[commit by [@Rongmario](https://github.com/Rongmario) in [aa9bab4](https://github.com/CleanroomMC/HadEnoughItems/commit/aa9bab49f27c5644d65e8747d0320569d7e11885), issue by [@saovenn](https://github.com/saovenn)]*
- Fixes #167, only attempt to remove old search entries when config is old *[commit by [@Rongmario](https://github.com/Rongmario) in [52b7e21](https://github.com/CleanroomMC/HadEnoughItems/commit/52b7e2191077cd001717b5f2e2137758e4203acc), issue by [@Apis035](https://github.com/Apis035)]*
- Toggle overlay to work in GUIs and when text isn't focused, fixes #164 *[commit by [@Rongmario](https://github.com/Rongmario) in [246fc70](https://github.com/CleanroomMC/HadEnoughItems/commit/246fc70b05fef9596d3310d96bec17f159c4b347), issue by [@ProTriforcer](https://github.com/ProTriforcer)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.14...4.29.15

## 4.29.14 - 2025-12-28

### Other

- Bump to 4.29.14 *[commit by [@Rongmario](https://github.com/Rongmario) in [c8d2088](https://github.com/CleanroomMC/HadEnoughItems/commit/c8d2088994a9b8774a3e7a20aaf2373fa99651ee)]*
- Make sure packet releases regardless of player existence *[commit by [@Rongmario](https://github.com/Rongmario) in [e93f1d7](https://github.com/CleanroomMC/HadEnoughItems/commit/e93f1d7c7d30e61f436f5311619932b60874b928)]*
- Also applied netty leak fix for PacketHandlerClient *[commit by [@Rongmario](https://github.com/Rongmario) in [7475bd0](https://github.com/CleanroomMC/HadEnoughItems/commit/7475bd0e92f8086ccb7e1d67f274d53d5e4f30ea)]*
- Fix netty native memory leak *[PR by [@mlbv](https://github.com/mlbv) in [#163](https://github.com/CleanroomMC/HadEnoughItems/pull/163)]*
- Fix Fluid Rendering in Bookmarks *[PR by [@IntegerLimit](https://github.com/IntegerLimit) in [#161](https://github.com/CleanroomMC/HadEnoughItems/pull/161)]*
- Allow Using Keypad Enter to Give Up Focus *[PR by [@IntegerLimit](https://github.com/IntegerLimit) in [#160](https://github.com/CleanroomMC/HadEnoughItems/pull/160)]*

### First-time Contributors

- **[@mlbv](https://github.com/mlbv) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.13...4.29.14

## 4.29.13 - 2025-12-16

### Other

- Bump to 4.29.13 *[commit by [@Rongmario](https://github.com/Rongmario) in [7236ccd](https://github.com/CleanroomMC/HadEnoughItems/commit/7236ccd55888b709269c2ad1c264f043ceb96205)]*
- Formatting *[commit by [@Rongmario](https://github.com/Rongmario) in [929efab](https://github.com/CleanroomMC/HadEnoughItems/commit/929efabcf41c2bb63e706c9fda127b1b67d50b3a)]*
- Stop Craftable Ingredients Map Transferring State Across HEI Loads *[PR by [@IntegerLimit](https://github.com/IntegerLimit) in [#159](https://github.com/CleanroomMC/HadEnoughItems/pull/159)]*
- Improve Group Organisation Tooltips *[PR by [@IntegerLimit](https://github.com/IntegerLimit), Waiting Idly in [#158](https://github.com/CleanroomMC/HadEnoughItems/pull/158)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.12...4.29.13

## 4.29.12 - 2025-12-01

### Other

- Bump to 4.29.12 *[commit by [@Rongmario](https://github.com/Rongmario) in [30c139e](https://github.com/CleanroomMC/HadEnoughItems/commit/30c139ea594bb0b52ecd8e1a07e71a4b23c76a52)]*
- Allow left panel to have wrapped prev/next pages, original behaviour *[commit by [@Rongmario](https://github.com/Rongmario) in [b8e9608](https://github.com/CleanroomMC/HadEnoughItems/commit/b8e9608bfd8fe54ea91ff0c54be6d1bd579637ad)]*
- Draw prev/next buttons if available (works with wrapped paginations) *[commit by [@Rongmario](https://github.com/Rongmario) in [9ed54cf](https://github.com/CleanroomMC/HadEnoughItems/commit/9ed54cf10d4413c4e0baa8df79697259d9949ef1)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.11...4.29.12

## 4.29.11 - 2025-11-19

### Other

- Bump to 4.29.11 *[commit by [@Rongmario](https://github.com/Rongmario) in [a060e5e](https://github.com/CleanroomMC/HadEnoughItems/commit/a060e5eb86973f947465397eb5e3c161d31806b4)]*
- Fixed erroneous rendering on labels that should be hidden *[commit by [@Rongmario](https://github.com/Rongmario) in [de71ddb](https://github.com/CleanroomMC/HadEnoughItems/commit/de71ddb12a5fe2d9235dce8f8591fa5a85815893)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.10...4.29.11

## 4.29.10 - 2025-11-18

### Other

- Bump to 4.29.10 *[commit by [@Rongmario](https://github.com/Rongmario) in [c269e1e](https://github.com/CleanroomMC/HadEnoughItems/commit/c269e1e8558bd925a6e16e4f722336287706c22c)]*
- Leave gap on the left hand side for navigation + bookmark button *[commit by [@Rongmario](https://github.com/Rongmario) in [f4cf4eb](https://github.com/CleanroomMC/HadEnoughItems/commit/f4cf4eb57aa0b1a7167c4bb7ba16a111de6c3f3d)]*
- Only draw the bookmark button when config is off and if list isn't empty *[commit by [@Rongmario](https://github.com/Rongmario) in [f01914a](https://github.com/CleanroomMC/HadEnoughItems/commit/f01914a20048d622e1275f25713d12a02b68fd6c)]*
- Draw page count without arrows when there is only a singular page *[commit by [@Rongmario](https://github.com/Rongmario) in [65bdb7c](https://github.com/CleanroomMC/HadEnoughItems/commit/65bdb7cb3db13653562e3261a63c3336fcd456db)]*
- Only draw bookmark button and tooltip if list is displayed *[commit by [@Rongmario](https://github.com/Rongmario) in [a407072](https://github.com/CleanroomMC/HadEnoughItems/commit/a4070726fef7b567a9a916339b953cd725ed419f)]*
- Small UI Tweaks *[PR by [@ihfuhgljclhflhc](https://github.com/ihfuhgljclhflhc), Gregory in [#157](https://github.com/CleanroomMC/HadEnoughItems/pull/157)]*
- Show recipe id only when advanced tooltips is on and shift is pressed *[commit by [@Rongmario](https://github.com/Rongmario) in [42e3170](https://github.com/CleanroomMC/HadEnoughItems/commit/42e317017860c288aa152d2a574f2eda2fdc5a7f)]*
- Fixed sources jar containing api classes instead of sources *[commit by [@Rongmario](https://github.com/Rongmario) in [2560363](https://github.com/CleanroomMC/HadEnoughItems/commit/2560363724f1b65396dd5e792dbe7c3be5e334a0)]*

### First-time Contributors

- **[@ihfuhgljclhflhc](https://github.com/ihfuhgljclhflhc) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.9...4.29.10

## 4.29.9 - 2025-11-02

### Other

- Bump to 4.29.9 *[commit by [@Rongmario](https://github.com/Rongmario) in [34bf2b4](https://github.com/CleanroomMC/HadEnoughItems/commit/34bf2b448d6ae7a879fd875cd0b1d6c35440fb7c)]*
- Fix Search Bar Not Giving Up Focus *[PR by [@IntegerLimit](https://github.com/IntegerLimit) in [#154](https://github.com/CleanroomMC/HadEnoughItems/pull/154)]*
- Backwards Compatibility for Old Bookmark Files *[PR by [@IntegerLimit](https://github.com/IntegerLimit) in [#153](https://github.com/CleanroomMC/HadEnoughItems/pull/153)]*
- Fixed #150 *[commit by [@Rongmario](https://github.com/Rongmario) in [ad5c142](https://github.com/CleanroomMC/HadEnoughItems/commit/ad5c142861c24a5ea771bdeacfa570324f003c45), issue by [@daveytan1117](https://github.com/daveytan1117)]*
- Resolves #144 *[commit by [@Rongmario](https://github.com/Rongmario) in [6912ce8](https://github.com/CleanroomMC/HadEnoughItems/commit/6912ce81c3331cb8b6a6ce6184b89d2e1b5db6d9), issue by [@Bronitt](https://github.com/Bronitt)]*
- Rebuild search trees on any search category configs changing, fixes #151 *[commit by [@Rongmario](https://github.com/Rongmario) in [4e9746d](https://github.com/CleanroomMC/HadEnoughItems/commit/4e9746d0f67ee7ee8fb8ec30887a3dc460886fdb), issue by [@lordPhantom397](https://github.com/lordPhantom397)]*
- Failsafe when paginating, resolves #146 *[commit by [@Rongmario](https://github.com/Rongmario) in [fc95c81](https://github.com/CleanroomMC/HadEnoughItems/commit/fc95c81741f5974ca005a6a8f9f3dceadb243bee), issue by [@twowzh](https://github.com/twowzh)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.8...4.29.9

## 4.29.8 - 2025-10-02

### Bug Fix

- Backwards compat with AE2 *[PR by [@bruberu](https://github.com/bruberu) in [#145](https://github.com/CleanroomMC/HadEnoughItems/pull/145)]*

### Other

- Bump to 4.29.8 *[commit by [@Rongmario](https://github.com/Rongmario) in [feaf4b2](https://github.com/CleanroomMC/HadEnoughItems/commit/feaf4b2e3ba75519903e8a14a95058d0c0232bae)]*
- Update README *[commit by [@Rongmario](https://github.com/Rongmario) in [cd941eb](https://github.com/CleanroomMC/HadEnoughItems/commit/cd941ebe3aa61752b4ba9fa7500dd25bfacaa95e)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.7...4.29.8

## 4.29.7 - 2025-09-04

### Bug Fix

- UI logic *[PR by [@bruberu](https://github.com/bruberu) in [#135](https://github.com/CleanroomMC/HadEnoughItems/pull/135)]*

### Other

- Bump to 4.29.7 *[commit by [@Rongmario](https://github.com/Rongmario) in [12b6e09](https://github.com/CleanroomMC/HadEnoughItems/commit/12b6e093cd29e35ff67836e2e561d791eeca602e)]*
- Ctor reordering *[commit by [@Rongmario](https://github.com/Rongmario) in [2409769](https://github.com/CleanroomMC/HadEnoughItems/commit/24097697dfef75f2a9fa8917cb032b52af14346e)]*
- Fixes #137, backwards compatibility with PacketRecipeTransfer ctors *[commit by [@Rongmario](https://github.com/Rongmario) in [24990be](https://github.com/CleanroomMC/HadEnoughItems/commit/24990beb837137766474eb782e28d4143c84b6f4), issue by [@Circulate233](https://github.com/Circulate233)]*
- Add logo *[PR by duckuser123 in [#139](https://github.com/CleanroomMC/HadEnoughItems/pull/139)]*
- Fix incorrect key *[PR by [@Circulate233](https://github.com/Circulate233) in [#136](https://github.com/CleanroomMC/HadEnoughItems/pull/136)]*

### First-time Contributors

- **[@Circulate233](https://github.com/Circulate233) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.6...4.29.7

## 4.29.6 - 2025-08-26

### Other

- Bump to 4.29.6 (Beta) *[commit by [@Rongmario](https://github.com/Rongmario) in [7be2c43](https://github.com/CleanroomMC/HadEnoughItems/commit/7be2c431ca4e65c18f9006fbd6491fd2a832f327)]*
- Fixes #129 *[commit by [@Rongmario](https://github.com/Rongmario) in [7619670](https://github.com/CleanroomMC/HadEnoughItems/commit/7619670c90bb7b62524e7459aec1fe2d71bf8c30), issue by [@ChromaPIE](https://github.com/ChromaPIE)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.5...4.29.6

## 4.29.5 - 2025-08-26

### Bug Fix

- Autocrafting issues round 4 *[PR by [@bruberu](https://github.com/bruberu) in [#132](https://github.com/CleanroomMC/HadEnoughItems/pull/132)]*

### Other

- Bump to 4.29.5 (Beta) *[commit by [@Rongmario](https://github.com/Rongmario) in [962822e](https://github.com/CleanroomMC/HadEnoughItems/commit/962822e5693d732ee0f993ca4573c8d66fd45824)]*
- Bandaged fix, resolves #129 *[commit by [@Rongmario](https://github.com/Rongmario) in [38418c0](https://github.com/CleanroomMC/HadEnoughItems/commit/38418c03f8c1e35bc10affb1aeb657731162219f), issue by [@ChromaPIE](https://github.com/ChromaPIE)]*
- Replaced some lang mentions of JEI to HEI *[commit by [@Rongmario](https://github.com/Rongmario) in [45ea99e](https://github.com/CleanroomMC/HadEnoughItems/commit/45ea99ea4be5e9ea5224ca9ee91f21ebe08372cf)]*
- Fixed up some lang entries *[commit by [@Rongmario](https://github.com/Rongmario) in [3a0b966](https://github.com/CleanroomMC/HadEnoughItems/commit/3a0b966825ba701157581deb11cf1b99472062cd)]*
- Decoupled count rendering, use it on bookmarks, resolves #124 *[commit by [@Rongmario](https://github.com/Rongmario) in [48c7c95](https://github.com/CleanroomMC/HadEnoughItems/commit/48c7c95856085f3748d3fdc82fc162cdde9698d5), issue by [@cpq456y](https://github.com/cpq456y)]*
- Cleanup recipe layout button methods *[commit by [@Rongmario](https://github.com/Rongmario) in [748a267](https://github.com/CleanroomMC/HadEnoughItems/commit/748a267477568b4157cb4236638e1cf1da69ad31)]*
- Resolves #131 with a null check *[commit by [@Rongmario](https://github.com/Rongmario) in [b7b527c](https://github.com/CleanroomMC/HadEnoughItems/commit/b7b527ca6d20f89467fd2d11c9dc222513da78ca), issue by [@Xplodin](https://github.com/Xplodin)]*
- Resolves #127, the root issue needs investigating *[commit by [@Rongmario](https://github.com/Rongmario) in [4f5c8b4](https://github.com/CleanroomMC/HadEnoughItems/commit/4f5c8b4190c68113454829018c25cd3af1bd6128), issue by [@Xplodin](https://github.com/Xplodin)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.4...4.29.5

## 4.29.4 - 2025-08-25

### Bug Fix

- CME *[PR by [@bruberu](https://github.com/bruberu) in [#130](https://github.com/CleanroomMC/HadEnoughItems/pull/130)]*

### Other

- Bump to 4.29.4 (Beta) *[commit by [@Rongmario](https://github.com/Rongmario) in [836af6c](https://github.com/CleanroomMC/HadEnoughItems/commit/836af6cf1c58df742483dfc8278d56954a4b9e95)]*
- Fix buffering ingredients not working properly with bookmark grid *[commit by [@Rongmario](https://github.com/Rongmario) in [90b86fd](https://github.com/CleanroomMC/HadEnoughItems/commit/90b86fd1f534308532c82e300bd91ba712decbd2)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.3...4.29.4

## 4.29.3 - 2025-08-20

### Bug Fix

- Autocrafting issues, round 2 *[PR by [@bruberu](https://github.com/bruberu) in [#123](https://github.com/CleanroomMC/HadEnoughItems/pull/123)]*
    *[Fixes issue #122 by [@Xplodin](https://github.com/Xplodin)]*

### Other

- Bump to 4.29.3 (Beta) *[commit by [@Rongmario](https://github.com/Rongmario) in [c318ea3](https://github.com/CleanroomMC/HadEnoughItems/commit/c318ea3fc6d7f0c910b563ae191bba3586f2ed07)]*
- Copy only once in removeNulls method *[commit by [@Rongmario](https://github.com/Rongmario) in [7999d6b](https://github.com/CleanroomMC/HadEnoughItems/commit/7999d6bce31e047abcd854243c5defbc8da96561)]*
- Fixes #125, reintroduces a method, deprecate it and warn in logs *[commit by [@Rongmario](https://github.com/Rongmario) in [a85c18e](https://github.com/CleanroomMC/HadEnoughItems/commit/a85c18e1339afc08ef9e1d8ffe9c74e25e5a961d), issue by [@Inbalurgator](https://github.com/Inbalurgator)]*
- Eliminate unnecessary lookups & a typo fix from last commit *[commit by [@Rongmario](https://github.com/Rongmario) in [6bbd2ea](https://github.com/CleanroomMC/HadEnoughItems/commit/6bbd2ead754c03764965957209cb460615128eb1)]*
- Use correctly typed primitive interfaces for correct method calls *[commit by [@Rongmario](https://github.com/Rongmario) in [fdbe09f](https://github.com/CleanroomMC/HadEnoughItems/commit/fdbe09f379d17c85bd24eb4f989829d5df786163)]*
- Removed duplicated recipeIds map insertion *[commit by [@Rongmario](https://github.com/Rongmario) in [240de45](https://github.com/CleanroomMC/HadEnoughItems/commit/240de45cc1b0489b0446f22e433120f6abb17d32)]*
- Only add one more step of hashing if tag actually exists *[commit by [@Rongmario](https://github.com/Rongmario) in [3d06156](https://github.com/CleanroomMC/HadEnoughItems/commit/3d061568d53abf1549c73e273348fa188afc6667)]*
- Use Object2IntMap and removed one lookup when hash exists in the cache *[commit by [@Rongmario](https://github.com/Rongmario) in [30136ed](https://github.com/CleanroomMC/HadEnoughItems/commit/30136ed6ccff488ca0371028ea464cac134094e7)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.2...4.29.3

## 4.29.2 - 2025-08-08

### Bug Fix

- Autocrafting issues, round 1 *[PR by [@bruberu](https://github.com/bruberu) in [#119](https://github.com/CleanroomMC/HadEnoughItems/pull/119)]*

### Other

- Bump to 4.29.2 (Beta) *[commit by [@Rongmario](https://github.com/Rongmario) in [8651b7d](https://github.com/CleanroomMC/HadEnoughItems/commit/8651b7ddefb7eeb9d627e7a720e961dafec7d062)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.1...4.29.2

## 4.29.1 - 2025-07-30

### Other

- Bump to 4.29.1 (Beta) *[commit by [@Rongmario](https://github.com/Rongmario) in [b600b95](https://github.com/CleanroomMC/HadEnoughItems/commit/b600b95e46c9f3764d9a07e562f8016d7f25a081)]*
- Mark nullable for bookmark item's group *[commit by [@Rongmario](https://github.com/Rongmario) in [a176e65](https://github.com/CleanroomMC/HadEnoughItems/commit/a176e65599505cf5eb1110ab33dc87b369a60457)]*
- Fix compatibility with later Guava versions like the one used in Cleanroom *[commit by [@Rongmario](https://github.com/Rongmario) in [1beabac](https://github.com/CleanroomMC/HadEnoughItems/commit/1beabacfb5d77ed7e154036f5afaa1cdebda6d38)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.29.0...4.29.1

## 4.29.0 - 2025-07-29

### Feature

- Autocrafting *[PR by [@bruberu](https://github.com/bruberu), romanfedyniak in [#115](https://github.com/CleanroomMC/HadEnoughItems/pull/115)]*

### Other

- Bump to 4.29.0 (Beta) *[commit by [@Rongmario](https://github.com/Rongmario) in [8c7bd0b](https://github.com/CleanroomMC/HadEnoughItems/commit/8c7bd0b00ed651a184bd0f53f260ce8914bf12d8)]*

### First-time Contributors

- **[@bruberu](https://github.com/bruberu) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.28.1...4.29.0

## 4.28.1 - 2025-07-29

### Other

- Bump to 4.28.1 *[commit by [@Rongmario](https://github.com/Rongmario) in [46024a5](https://github.com/CleanroomMC/HadEnoughItems/commit/46024a57f6af40e1bf11ef74e49ba8b95f57a811)]*
- Better way of moving bookmark file, closes #110, thanks @Exaxxion! *[commit by [@Rongmario](https://github.com/Rongmario) in [520cef7](https://github.com/CleanroomMC/HadEnoughItems/commit/520cef79ef315f107807d0e427c296d0b0df81e2), issue by [@Exaxxion](https://github.com/Exaxxion)]*
- Simplify logic when rendering stacks (Thanks to ne01nvader for the heads up) *[commit by [@Rongmario](https://github.com/Rongmario) in [963f1b9](https://github.com/CleanroomMC/HadEnoughItems/commit/963f1b9f136806a0fbf013172ac19138825db679)]*
- Fix Alignment of Counts in Custom Renderer *[PR by [@IntegerLimit](https://github.com/IntegerLimit) in [#111](https://github.com/CleanroomMC/HadEnoughItems/pull/111)]*
- Change Default Start to Recipe Only False *[PR by [@IntegerLimit](https://github.com/IntegerLimit) in [#112](https://github.com/CleanroomMC/HadEnoughItems/pull/112)]*

### First-time Contributors

- **[@IntegerLimit](https://github.com/IntegerLimit) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.28.0...4.28.1

## 4.28.0 - 2025-04-25

### Other

- Bump to 4.28.0 *[commit by [@Rongmario](https://github.com/Rongmario) in [97cac76](https://github.com/CleanroomMC/HadEnoughItems/commit/97cac76b521d4a7baf768ddf20ec2bf2dbc55f5d)]*
- Added experimental way to skip ingredients when reloading recipes only *[commit by [@Rongmario](https://github.com/Rongmario) in [c3fea78](https://github.com/CleanroomMC/HadEnoughItems/commit/c3fea788a2950ed36feb20f97c8afaf4a60a2725)]*
- Improved Item Stack Count Rendering with Custom Formatting and Scaling *[PR by [@gardenevery](https://github.com/gardenevery) in [#102](https://github.com/CleanroomMC/HadEnoughItems/pull/102)]*
- Optimize ore dictionary names getter *[commit by [@Rongmario](https://github.com/Rongmario) in [163f02c](https://github.com/CleanroomMC/HadEnoughItems/commit/163f02c02a213881b833b64a702dd2cce8707c97)]*
- Remove deprecated intern set *[commit by [@Rongmario](https://github.com/Rongmario) in [fc1530d](https://github.com/CleanroomMC/HadEnoughItems/commit/fc1530d085f6c8fd7048949593344538fc2a8311)]*
- Experimental decrease of memory usage of ingredients + string interning *[commit by [@Rongmario](https://github.com/Rongmario) in [421c15d](https://github.com/CleanroomMC/HadEnoughItems/commit/421c15da5a2755c1191d494fc1afe62b6d4c8517)]*
- Fix show hidden ingredients in creative to cover all basis *[commit by [@Rongmario](https://github.com/Rongmario) in [6467cd6](https://github.com/CleanroomMC/HadEnoughItems/commit/6467cd615c9ad79728c7b5b3f95ef6c784f05049)]*
- Further optimizes memory layout of search trees *[commit by [@Rongmario](https://github.com/Rongmario) in [7423693](https://github.com/CleanroomMC/HadEnoughItems/commit/7423693983fcfb0f6993a225f2c8bc9b91abb23a)]*
- Update gradle + RFG *[commit by [@Rongmario](https://github.com/Rongmario) in [2793f06](https://github.com/CleanroomMC/HadEnoughItems/commit/2793f06ba25a19b629232b0e4e0c49171f5ee675)]*

### First-time Contributors

- **[@gardenevery](https://github.com/gardenevery) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.27.3...4.28.0

## 4.27.3 - 2025-02-12

### Other

- Bump to 4.27.3 *[commit by [@Rongmario](https://github.com/Rongmario) in [1f0a3c4](https://github.com/CleanroomMC/HadEnoughItems/commit/1f0a3c49313252b478471565d7a22d25193dfa6b)]*
- Allow ordered temp map to be linked too *[commit by [@Rongmario](https://github.com/Rongmario) in [b3f4f56](https://github.com/CleanroomMC/HadEnoughItems/commit/b3f4f56ea75eef7c4e96ca03807a2dedaadb0031)]*
- Dunno *[commit by [@Rongmario](https://github.com/Rongmario) in [bd4d8d7](https://github.com/CleanroomMC/HadEnoughItems/commit/bd4d8d74b229e0f23e39d3da2f3050352b8fb980)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.27.2...4.27.3

## 4.27.2 - 2025-02-11

### Other

- Bump to 4.27.2 *[commit by [@Rongmario](https://github.com/Rongmario) in [7558139](https://github.com/CleanroomMC/HadEnoughItems/commit/7558139a95d2b4f4e2efeeaa02f8f3dec2717ba6)]*
- Separated OrderedMultiMap from MultiMap *[PR by [@tttsaurus](https://github.com/tttsaurus) in [#99](https://github.com/CleanroomMC/HadEnoughItems/pull/99)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.27.1...4.27.2

## 4.27.1 - 2025-02-09

### Other

- Bump to 4.27.1 *[commit by [@Rongmario](https://github.com/Rongmario) in [fba2c92](https://github.com/CleanroomMC/HadEnoughItems/commit/fba2c924565832e53c28473959e18402043a8ab2)]*
- Better MultiMap.entrySet *[PR by [@tttsaurus](https://github.com/tttsaurus) in [#97](https://github.com/CleanroomMC/HadEnoughItems/pull/97)]*
- Fixes #52, and resolves sp614x/optifine#4476 *[commit by [@Rongmario](https://github.com/Rongmario) in [95de948](https://github.com/CleanroomMC/HadEnoughItems/commit/95de948047acc58672bc54bf222434b9e73961bc), issue by [@RuiXuqi](https://github.com/RuiXuqi), [@Lassebq](https://github.com/Lassebq)]*
- Update README to account for new version *[commit by [@Rongmario](https://github.com/Rongmario) in [ba8fb97](https://github.com/CleanroomMC/HadEnoughItems/commit/ba8fb97769cd4ecb9adb2724771cb96f34ade897)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.27.0...4.27.1

## 4.27.0 - 2025-02-09

### Other

- Bump to 4.27.0 *[commit by [@Rongmario](https://github.com/Rongmario) in [34285d4](https://github.com/CleanroomMC/HadEnoughItems/commit/34285d42658f7ae2f846fb91bcce170f2356b5dd)]*
- Shift+A to move a bookmark entry to the front, resolves #85 *[PR by [@tttsaurus](https://github.com/tttsaurus) in [#96](https://github.com/CleanroomMC/HadEnoughItems/pull/96), issue by [@Goldenlion5648](https://github.com/Goldenlion5648)]*
- Resolves #91 and resolves #93 *[PR by [@tttsaurus](https://github.com/tttsaurus) in [#95](https://github.com/CleanroomMC/HadEnoughItems/pull/95), issue by [@faeldray](https://github.com/faeldray), [@strubium](https://github.com/strubium)]*
- Don't draw HEI's own tooltips in excluded areas *[commit by [@Rongmario](https://github.com/Rongmario) in [874db44](https://github.com/CleanroomMC/HadEnoughItems/commit/874db443e9b217599ac26823dac5e59fabbc9ab8)]*
- Add a "for devs" section on README *[PR by Ametsuchi in [#90](https://github.com/CleanroomMC/HadEnoughItems/pull/90)]*

### First-time Contributors

- **[@tttsaurus](https://github.com/tttsaurus) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.26.2...4.27.0

## 4.26.2 - 2024-11-16

### Other

- Bump to 4.26.2 *[commit by [@Rongmario](https://github.com/Rongmario) in [be2bec8](https://github.com/CleanroomMC/HadEnoughItems/commit/be2bec825ada592b8d387372ecfec078d4c18c8a)]*
- Improve OptiFine compat for buffer ingredient renderers *[PR by [@lingmo0909](https://github.com/lingmo0909) in [#87](https://github.com/CleanroomMC/HadEnoughItems/pull/87)]*

### First-time Contributors

- **[@lingmo0909](https://github.com/lingmo0909) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.26.1...4.26.2

## 4.26.1 - 2024-10-15

### Other

- Bump to 4.26.1 *[commit by [@Rongmario](https://github.com/Rongmario) in [e5d3a85](https://github.com/CleanroomMC/HadEnoughItems/commit/e5d3a85d0a6931e667af74a4c957f880d41f0260)]*
- Fixes #86 *[commit by [@Rongmario](https://github.com/Rongmario) in [ba17ad7](https://github.com/CleanroomMC/HadEnoughItems/commit/ba17ad77fc73ad761f257c3de3b166bbe1f140bb), issue by [@tttsaurus](https://github.com/tttsaurus)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.26.0...4.26.1

## 4.26.0 - 2024-09-15

### Other

- Bump to 4.26.0 *[commit by [@Rongmario](https://github.com/Rongmario) in [b0c21c6](https://github.com/CleanroomMC/HadEnoughItems/commit/b0c21c6bdf01f17e68aa7be9f277ab96b4e06304)]*
- Fixes #62 *[commit by [@Rongmario](https://github.com/Rongmario) in [7c16830](https://github.com/CleanroomMC/HadEnoughItems/commit/7c16830bbe095ae61adfa905d29836049b3dec03), issue by [@Atricos](https://github.com/Atricos)]*
- Remove remnants of old issue template/stale plugin config *[commit by [@Rongmario](https://github.com/Rongmario) in [2a1986c](https://github.com/CleanroomMC/HadEnoughItems/commit/2a1986c98b53e4a2d35a267fae9c06c76359f316)]*
- Resolves #74, improved ingredient loading message as well *[commit by [@Rongmario](https://github.com/Rongmario) in [e888878](https://github.com/CleanroomMC/HadEnoughItems/commit/e888878b95aaadcf80f23aaca7ca0a4982f9aef0), issue by [@Krutoy242](https://github.com/Krutoy242)]*
- Implemented command to reload bookmarks, closes #63 *[commit by [@Rongmario](https://github.com/Rongmario) in [84f9d6a](https://github.com/CleanroomMC/HadEnoughItems/commit/84f9d6a83877d57bd849049b60c5f3881283f13c), issue by [@Krutoy242](https://github.com/Krutoy242)]*
- Fixes #42 *[commit by [@Rongmario](https://github.com/Rongmario) in [12ab457](https://github.com/CleanroomMC/HadEnoughItems/commit/12ab4579817a8e826d4d0e448be76c58b658cb21), issue by [@ProTriforcer](https://github.com/ProTriforcer)]*
- Amend buildscript + publish to maven *[commit by [@Rongmario](https://github.com/Rongmario) in [d677ac1](https://github.com/CleanroomMC/HadEnoughItems/commit/d677ac103b766eab62ca8185b94c002ce382421b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.25.5...4.26.0

## 4.25.5 - 2024-06-25

### Other

- Bump to 4.25.5 *[commit by [@Rongmario](https://github.com/Rongmario) in [b7748e4](https://github.com/CleanroomMC/HadEnoughItems/commit/b7748e4bd453b85c3ffe725a8fc2b6d1bc8eed18)]*
- Temporary fix for #75 *[PR by [@vfyjxf](https://github.com/vfyjxf) in [#77](https://github.com/CleanroomMC/HadEnoughItems/pull/77)]*

### First-time Contributors

- **[@vfyjxf](https://github.com/vfyjxf) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.25.4...4.25.5

## 4.25.4 - 2024-04-02

### Other

- Expose isIngredientBlacklistedByApi + better short-circuit on isVisible *[commit by [@Rongmario](https://github.com/Rongmario) in [c4a1e13](https://github.com/CleanroomMC/HadEnoughItems/commit/c4a1e13fa0eb8d376bb311998497a1f8d904c850)]*
- Show hidden ingredients in creative mode feature *[PR by [@ACGaming](https://github.com/ACGaming) in [#73](https://github.com/CleanroomMC/HadEnoughItems/pull/73)]*
- Fixes items not hiding/un-hiding in certain scenarios *[commit by [@Rongmario](https://github.com/Rongmario) in [e8e0509](https://github.com/CleanroomMC/HadEnoughItems/commit/e8e0509d3a3e2dbec7b80240cf2b3b3318a63a00)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.25.3...4.25.4

## 4.25.3 - 2024-03-25

### Other

- Bump to 4.25.3 *[commit by [@Rongmario](https://github.com/Rongmario) in [e94cfed](https://github.com/CleanroomMC/HadEnoughItems/commit/e94cfed17f0ac89d39eb42de93075427c531e38a)]*
- Scheduling updateHidden on the main client thread *[commit by [@Rongmario](https://github.com/Rongmario) in [e24ea33](https://github.com/CleanroomMC/HadEnoughItems/commit/e24ea339c7f0264769ba74beab146fb5c3a28a16)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.25.2...4.25.3

## 4.25.2 - 2024-03-03

### Other

- Bump to 4.25.2 *[commit by [@Rongmario](https://github.com/Rongmario) in [31a763b](https://github.com/CleanroomMC/HadEnoughItems/commit/31a763b4282e2865c0f47e069d82acc80edd7f23)]*
- Caching and invalidation of the locale for translations *[commit by [@Rongmario](https://github.com/Rongmario) in [912ce1d](https://github.com/CleanroomMC/HadEnoughItems/commit/912ce1d7ad8a10adc7427565a928e89afe1cdc5a)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.25.1...4.25.2

## 4.25.1 - 2023-10-22

### Other

- Bump to 4.25.1 *[commit by [@Rongmario](https://github.com/Rongmario) in [c758ecb](https://github.com/CleanroomMC/HadEnoughItems/commit/c758ecb461c97587914474e364c6399b23cb101c)]*
- Migrate to RFG + Gradle 8.4 + remove deprecated version checker *[commit by [@Rongmario](https://github.com/Rongmario) in [249ea8d](https://github.com/CleanroomMC/HadEnoughItems/commit/249ea8d2c9c903704c3ed3f6beb6b6a86789aaec)]*
- Fixes #66, defends against unmodifiable lists *[commit by [@Rongmario](https://github.com/Rongmario) in [4038ab2](https://github.com/CleanroomMC/HadEnoughItems/commit/4038ab2067e3af59be1780dc633f9ee66f6e1bb6), issue by [@ChromaPIE](https://github.com/ChromaPIE)]*
- Add ko_KR *[PR by [@yor42](https://github.com/yor42) in [#60](https://github.com/CleanroomMC/HadEnoughItems/pull/60)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.25.0...4.25.1

## 4.25.0 - 2023-06-07

### Other

- Bump to 4.25.0 *[commit by [@Rongmario](https://github.com/Rongmario) in [2daa804](https://github.com/CleanroomMC/HadEnoughItems/commit/2daa804b21035e49f3e3a9a3fc817b8d7596cd48)]*
- Smarter reload logic when reloading resource packs *[PR by [@embeddedt](https://github.com/embeddedt) in [#58](https://github.com/CleanroomMC/HadEnoughItems/pull/58)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.24.7...4.25.0

## 4.24.7 - 2023-05-19

### Other

- Bump to 4.24.7 *[commit by [@Rongmario](https://github.com/Rongmario) in [861f00b](https://github.com/CleanroomMC/HadEnoughItems/commit/861f00ba6080d859670bcc0c8f913945b365b7bd)]*
- Mezz/JustEnoughItems#3218 *[commit by [@Rongmario](https://github.com/Rongmario) in [ad2be2b](https://github.com/CleanroomMC/HadEnoughItems/commit/ad2be2b6954381ead12bec3a4bd10c4cb9f2333b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.24.6...4.24.7

## 4.24.6 - 2023-04-25

### Other

- 4.24.6 - last async fix, otherwise its getting binned until Cleanroom *[commit by [@Rongmario](https://github.com/Rongmario) in [01912e0](https://github.com/CleanroomMC/HadEnoughItems/commit/01912e0d8eb490a0fad23764df1e57b5229dfa51)]*
- Only schedule delegated actions for the client thread to run *[commit by [@Rongmario](https://github.com/Rongmario) in [a293c8b](https://github.com/CleanroomMC/HadEnoughItems/commit/a293c8bab3aebac08127d161b27d0181b0d36a47)]*
- Terminate service after 90s instead of potentially blocking forever *[commit by [@Rongmario](https://github.com/Rongmario) in [e7a2fc2](https://github.com/CleanroomMC/HadEnoughItems/commit/e7a2fc2c47109d2b8bb672c6703a35330852e293)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.24.5...4.24.6

## 4.24.5 - 2023-03-22

### Other

- Bump to 4.24.5 - fixed diacritic CME *[commit by [@Rongmario](https://github.com/Rongmario) in [0521f27](https://github.com/CleanroomMC/HadEnoughItems/commit/0521f2700cfd0728fff435505c0e9133a5560b0e)]*
- Fixes #49 *[commit by [@Rongmario](https://github.com/Rongmario) in [f66ae63](https://github.com/CleanroomMC/HadEnoughItems/commit/f66ae63d546463a0b1e1e2967bf3d9561f8fdcba), issue by [@blazenight](https://github.com/blazenight)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.24.4...4.24.5

## 4.24.4 - 2023-03-22

### Other

- Bump to 4.24.4 - fixed issue from not blocking the main thread *[commit by [@Rongmario](https://github.com/Rongmario) in [0826f61](https://github.com/CleanroomMC/HadEnoughItems/commit/0826f61bbe7e54751b80474266bb6a649687b330)]*
- Fixes #51 *[commit by [@Rongmario](https://github.com/Rongmario) in [58c7ff3](https://github.com/CleanroomMC/HadEnoughItems/commit/58c7ff3d4c97f753cd03463eee592694416531e5), issue by [@MagmaSlime123](https://github.com/MagmaSlime123)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.24.3...4.24.4

## 4.24.3 - 2023-03-17

### Other

- Bump to 4.24.3 - fixes + furnace recipe optimization & improvements *[commit by [@Rongmario](https://github.com/Rongmario) in [03ea228](https://github.com/CleanroomMC/HadEnoughItems/commit/03ea228a9b8b1c9a4c992fc7c3babc615fecd21f)]*
- Correct "fix" for Optifine *[PR by [@Asek3](https://github.com/Asek3) in [#47](https://github.com/CleanroomMC/HadEnoughItems/pull/47)]*
- Missed out ingredient addition actions *[commit by [@Rongmario](https://github.com/Rongmario) in [07e3b00](https://github.com/CleanroomMC/HadEnoughItems/commit/07e3b00cfc57bbea45e588fc1e013c6d7194cce6)]*
- Run runtime actions just before the player joins the world *[commit by [@Rongmario](https://github.com/Rongmario) in [211c65d](https://github.com/CleanroomMC/HadEnoughItems/commit/211c65d625f015ae7a5fdd9cd2805ea9f7b0a285)]*
- Update to Forge 2847 *[commit by [@Rongmario](https://github.com/Rongmario) in [c70fe72](https://github.com/CleanroomMC/HadEnoughItems/commit/c70fe72fbdd77c716111fb09f6b5ea25d606e2f6)]*
- Tooltip searchtree building non async, fixes #50 and EIO issues *[commit by [@Rongmario](https://github.com/Rongmario) in [fb161c7](https://github.com/CleanroomMC/HadEnoughItems/commit/fb161c7b3e1ef80e5e7cd621ac35f7c85dacd575), issue by [@Shazuli](https://github.com/Shazuli)]*
- Cache RecipeCategory catalyst for icon rendering *[commit by [@Rongmario](https://github.com/Rongmario) in [58e0cc8](https://github.com/CleanroomMC/HadEnoughItems/commit/58e0cc882eed49a4e42da474a9c76fd75e1a1bb5)]*
- Don't sort again after creating base ingredient list *[commit by [@Rongmario](https://github.com/Rongmario) in [03811f2](https://github.com/CleanroomMC/HadEnoughItems/commit/03811f25688c18970be36f46cbe057f9afddafda)]*
- Clear intermediary list when errored *[commit by [@Rongmario](https://github.com/Rongmario) in [60cfc21](https://github.com/CleanroomMC/HadEnoughItems/commit/60cfc21dffec2e748f7446612217f80034429317)]*
- Re-use stack NonNullList *[commit by [@Rongmario](https://github.com/Rongmario) in [009a169](https://github.com/CleanroomMC/HadEnoughItems/commit/009a1696afa95a7dbc98a5364d644ca8e3bd52b3)]*
- Group fuel recipes together and ordered *[commit by [@Rongmario](https://github.com/Rongmario) in [9e0dd9b](https://github.com/CleanroomMC/HadEnoughItems/commit/9e0dd9bd4c263fa88ccb5f608dc9e7b5e48bef28)]*
- Short circuit bufferIngredientRenders when Optifine is installed *[commit by [@Rongmario](https://github.com/Rongmario) in [eec8041](https://github.com/CleanroomMC/HadEnoughItems/commit/eec804124346f2dedbee893b003553d28f1530f0)]*
- Fixes #45 *[commit by [@Rongmario](https://github.com/Rongmario) in [e6a064e](https://github.com/CleanroomMC/HadEnoughItems/commit/e6a064e8b5a25826f5ec09941b44fdd34a462b47), issue by [@xJon](https://github.com/xJon)]*
- Shows burn time in ticks for furnace fuels *[commit by [@Rongmario](https://github.com/Rongmario) in [7ef0284](https://github.com/CleanroomMC/HadEnoughItems/commit/7ef02840ba9848a44b8f0c617f5f6c3ed9b45403)]*
- Optimized + simplified smelting recipes *[commit by [@Rongmario](https://github.com/Rongmario) in [2819193](https://github.com/CleanroomMC/HadEnoughItems/commit/281919398715c84220192a0d1443cf3baedd2fdb)]*
- Fixed dev env server crash found by @KorewaLidesu *[commit by [@Rongmario](https://github.com/Rongmario) in [c22ec3b](https://github.com/CleanroomMC/HadEnoughItems/commit/c22ec3ba9109823d5ffaa6a01c56af71440dda16)]*
- Fixes #18 *[commit by [@Rongmario](https://github.com/Rongmario) in [f568517](https://github.com/CleanroomMC/HadEnoughItems/commit/f56851743edc2f8ac55e5c72a94f76ef45ad1027), issue by [@Exzept1on](https://github.com/Exzept1on)]*
- Restructure mod support, fixes #17 patchouli bug *[commit by [@Rongmario](https://github.com/Rongmario) in [6f6bf7d](https://github.com/CleanroomMC/HadEnoughItems/commit/6f6bf7df8884ccea7acef012d85fd4ff14047bfe), issue by [@xemnes](https://github.com/xemnes)]*

### First-time Contributors

- **[@Asek3](https://github.com/Asek3) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.24.2...4.24.3

## 4.24.2 - 2022-11-24

### Other

- Bump to 4.24.2 *[commit by [@Rongmario](https://github.com/Rongmario) in [c9e735d](https://github.com/CleanroomMC/HadEnoughItems/commit/c9e735d3fdcc1ce89e5cef302f12baccd15339af)]*
- Fixed fluid rendering for large integer numbers *[PR by [@Srdjan-V](https://github.com/Srdjan-V) in [#40](https://github.com/CleanroomMC/HadEnoughItems/pull/40)]*
- Russian language *[PR by [@Romz24](https://github.com/Romz24) in [#39](https://github.com/CleanroomMC/HadEnoughItems/pull/39)]*

### First-time Contributors

- **[@Srdjan-V](https://github.com/Srdjan-V) made their first contribution!**
- **[@Romz24](https://github.com/Romz24) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.24.1...4.24.2

## 4.24.1 - 2022-11-13

### Other

- Add missing pop to runtime ingredients progress logic *[PR by [@embeddedt](https://github.com/embeddedt) in [#38](https://github.com/CleanroomMC/HadEnoughItems/pull/38)]*
- Russian language *[PR by [@Xikaro](https://github.com/Xikaro) in [#33](https://github.com/CleanroomMC/HadEnoughItems/pull/33)]*

### First-time Contributors

- **[@embeddedt](https://github.com/embeddedt) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.24.0...4.24.1

## 4.24.0 - 2022-08-29

### Other

- 4.24.0 - Supports transfers where ingredients have more than 1 count *[commit by [@Rongmario](https://github.com/Rongmario) in [fcc4e07](https://github.com/CleanroomMC/HadEnoughItems/commit/fcc4e076681490b963b42e8bf003426d6d7d23e6)]*
- Update zh_cn.lang *[PR by [@mczph](https://github.com/mczph) in [#28](https://github.com/CleanroomMC/HadEnoughItems/pull/28)]*
- State changes/features implemented in HEI *[commit by [@Rongmario](https://github.com/Rongmario) in [49c168b](https://github.com/CleanroomMC/HadEnoughItems/commit/49c168b27b98c76f0ce560a503b7bb516195aef7)]*

### First-time Contributors

- **[@mczph](https://github.com/mczph) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.23.0...4.24.0

## 4.23.0 - 2022-08-14

### Other

- Bump to 4.23 *[commit by [@Rongmario](https://github.com/Rongmario) in [55dac08](https://github.com/CleanroomMC/HadEnoughItems/commit/55dac08709977339ab454beefed9b1eebd0b6961)]*
- Fix discord invite in README *[commit by [@Rongmario](https://github.com/Rongmario) in [560468d](https://github.com/CleanroomMC/HadEnoughItems/commit/560468d6f05ee1868d4bb210b9748d5cb2202806)]*
- Update README.md *[PR by [@Exaxxion](https://github.com/Exaxxion) in [#30](https://github.com/CleanroomMC/HadEnoughItems/pull/30)]*
- Implement toggle for Recipe By in item tooltip *[PR by [@Caedis](https://github.com/Caedis) in [#29](https://github.com/CleanroomMC/HadEnoughItems/pull/29)]*

### First-time Contributors

- **[@Exaxxion](https://github.com/Exaxxion) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.22.2...4.23.0

## 4.22.2 - 2022-07-07

### Other

- Bump to 4.22.2 *[commit by [@Rongmario](https://github.com/Rongmario) in [05f41f7](https://github.com/CleanroomMC/HadEnoughItems/commit/05f41f7afd826cbe87833b7e1ee09d5723cb6786)]*
- Fix typo for getOrdinal *[commit by [@Rongmario](https://github.com/Rongmario) in [8725aec](https://github.com/CleanroomMC/HadEnoughItems/commit/8725aecca32e0aa38b2803530b416c9025d2cf22)]*
- Metadata -> ordinal, corrected javadoc for getOrdinal *[commit by [@Rongmario](https://github.com/Rongmario) in [1827f40](https://github.com/CleanroomMC/HadEnoughItems/commit/1827f403df435a57614df9253216da5545d14bae)]*
- Cleanup getIngredientListUncached *[commit by [@Rongmario](https://github.com/Rongmario) in [d191c72](https://github.com/CleanroomMC/HadEnoughItems/commit/d191c72403cc381f2465ace612012b363881cd6b)]*
- Order by metadata when orderIndex is the same *[PR by [@Caedis](https://github.com/Caedis) in [#27](https://github.com/CleanroomMC/HadEnoughItems/pull/27)]*

### First-time Contributors

- **[@Caedis](https://github.com/Caedis) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.22.1...4.22.2

## 4.22.1 - 2022-06-14

### Other

- Bump to 4.22.1 - updated ko_kr + ru_ru lang files *[commit by [@Rongmario](https://github.com/Rongmario) in [01e4336](https://github.com/CleanroomMC/HadEnoughItems/commit/01e433690e234eb68558f3db6ba3faaed6e5cd4d)]*
- Update ru_ru.lang *[PR by [@Xikaro](https://github.com/Xikaro) in [#19](https://github.com/CleanroomMC/HadEnoughItems/pull/19)]*
- Add missing entries for ko_kr.lang *[PR by [@yor42](https://github.com/yor42) in [#20](https://github.com/CleanroomMC/HadEnoughItems/pull/20)]*

### First-time Contributors

- **[@Xikaro](https://github.com/Xikaro) made their first contribution!**
- **[@yor42](https://github.com/yor42) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.22.0...4.22.1

## 4.22.0 - 2022-05-22

### Other

- Fix lang mentioning JEI *[commit by [@Rongmario](https://github.com/Rongmario) in [472506a](https://github.com/CleanroomMC/HadEnoughItems/commit/472506a9147d3732ef7ea881fc2e0c4212d6307b)]*
- Bump to 4.22 - also further emphasise in lang key *[commit by [@Rongmario](https://github.com/Rongmario) in [6ec95bf](https://github.com/CleanroomMC/HadEnoughItems/commit/6ec95bf813b80f2bab3741943b938673f80aeecd)]*
- Diacritical nonsense *[commit by [@Rongmario](https://github.com/Rongmario) in [a8ac896](https://github.com/CleanroomMC/HadEnoughItems/commit/a8ac896c830c4d60f3f831a24d4f36b2247377a2)]*
- Fixed search results being sorting twice *[commit by [@Rongmario](https://github.com/Rongmario) in [b78edab](https://github.com/CleanroomMC/HadEnoughItems/commit/b78edab187abfd1788227f1d4f30293a7aaf6bcf)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.21.1...4.22.0

## 4.21.1 - 2022-05-04

### Other

- 4.21.1 - Fixes NPE *[commit by [@Rongmario](https://github.com/Rongmario) in [c7ce8f2](https://github.com/CleanroomMC/HadEnoughItems/commit/c7ce8f20d3719887b4a375c59f2385e20a8015d9)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.21.0...4.21.1

## 4.21.0 - 2022-05-03

### Other

- Bump to 4.21.0 *[commit by [@Rongmario](https://github.com/Rongmario) in [32a585c](https://github.com/CleanroomMC/HadEnoughItems/commit/32a585c4dce73cc5fda6b66fd0c8a00e96d2b788)]*
- Move bookmark file location to instance root *[PR by [@WaitingIdly](https://github.com/WaitingIdly) in [#14](https://github.com/CleanroomMC/HadEnoughItems/pull/14)]*
- Zzz *[commit by [@Rongmario](https://github.com/Rongmario) in [b98c6f1](https://github.com/CleanroomMC/HadEnoughItems/commit/b98c6f14fe09fce76930c46029906e3f221edb30)]*
- Only add ingredients when applicable *[commit by [@Rongmario](https://github.com/Rongmario) in [d51f65a](https://github.com/CleanroomMC/HadEnoughItems/commit/d51f65a0a1a44080a8ddfe25aef94858ed7492c2)]*
- Group ingredients to add at runtime *[commit by [@Rongmario](https://github.com/Rongmario) in [21132c0](https://github.com/CleanroomMC/HadEnoughItems/commit/21132c04b69121a48fe0031726bb830dc825491b)]*
- It's been a while *[commit by [@Rongmario](https://github.com/Rongmario) in [921b3f5](https://github.com/CleanroomMC/HadEnoughItems/commit/921b3f54ac5a8768c2af1be51ecc627fd4cd4992)]*
- Deduplicate the string arrays as well *[commit by [@Rongmario](https://github.com/Rongmario) in [102acfc](https://github.com/CleanroomMC/HadEnoughItems/commit/102acfc419ee687eab0fd5f0bd54a6dc19d5203e)]*
- Decrease duplicate strings + small collections taking up memory *[commit by [@Rongmario](https://github.com/Rongmario) in [28b1a6d](https://github.com/CleanroomMC/HadEnoughItems/commit/28b1a6de972845eca946a6fbf65900489a72c385)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.20.3...4.21.0

## 4.20.3 - 2022-04-28

### Other

- Bump to 4.20.3 *[commit by [@Rongmario](https://github.com/Rongmario) in [7fc87dc](https://github.com/CleanroomMC/HadEnoughItems/commit/7fc87dcb539777680324da0ea089d3ff19d46ef6)]*
- Block threads before sending runtime state to plugins, fixes #8 *[commit by [@Rongmario](https://github.com/Rongmario) in [27abac6](https://github.com/CleanroomMC/HadEnoughItems/commit/27abac6bc6925fc73c8659105ed70cdbcede89c9), issue by [@freopt](https://github.com/freopt)]*
- Update zh_cn.lang *[commit by [@Tki-sor](https://github.com/Tki-sor) in [19854b8](https://github.com/CleanroomMC/HadEnoughItems/commit/19854b83396b1564990bab81921ed66221f3b9c0)]*
- Option controlling the position of new bookmarks *[commit by [@WaitingIdly](https://github.com/WaitingIdly) in [07a350e](https://github.com/CleanroomMC/HadEnoughItems/commit/07a350ecf02b1ba455f9ff3abd7d6729b328853b)]*
- Stuff here and there *[commit by [@Rongmario](https://github.com/Rongmario) in [6144c7a](https://github.com/CleanroomMC/HadEnoughItems/commit/6144c7a1b2c456b69b0911a87675ab263a31aa37)]*
- Update German translation *[commit by [@ACGaming](https://github.com/ACGaming) in [04cb0cb](https://github.com/CleanroomMC/HadEnoughItems/commit/04cb0cbd1b0bc41cfb87607069c22fe4d3257065)]*
- Sort search results using default ingredient comparator *[commit by [@Rongmario](https://github.com/Rongmario) in [6274dd9](https://github.com/CleanroomMC/HadEnoughItems/commit/6274dd9a300887a225120348af6a0bb9ba8be035)]*

### First-time Contributors

- **[@WaitingIdly](https://github.com/WaitingIdly) made their first contribution!**
- **[@Tki-sor](https://github.com/Tki-sor) made their first contribution!**
- **[@ACGaming](https://github.com/ACGaming) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.20.2...4.20.3

## 4.20.2 - 2022-04-24

### Other

- Bump to 4.20.2 *[commit by [@Rongmario](https://github.com/Rongmario) in [ec48238](https://github.com/CleanroomMC/HadEnoughItems/commit/ec48238f4a8d83fcbe13c9071bf9100d95cf4beb)]*
- Patchouli Support, Closes #9 *[commit by [@Rongmario](https://github.com/Rongmario) in [3470c55](https://github.com/CleanroomMC/HadEnoughItems/commit/3470c55ff2d52d244ac4ba3a0469502888201803), issue by [@freopt](https://github.com/freopt)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.20.1...4.20.2

## 4.20.1 - 2022-04-22

### Other

- Bump to 4.20.1 *[commit by [@Rongmario](https://github.com/Rongmario) in [58588e3](https://github.com/CleanroomMC/HadEnoughItems/commit/58588e3ec318cce8326113b4860b1d34037c1bc2)]*
- Catch errors when building search trees async, processing them later *[commit by [@Rongmario](https://github.com/Rongmario) in [857ea3f](https://github.com/CleanroomMC/HadEnoughItems/commit/857ea3f1b2217917370a7106b803f22dd887343f)]*
- Prioritize tooltips search tree *[commit by [@Rongmario](https://github.com/Rongmario) in [e31d424](https://github.com/CleanroomMC/HadEnoughItems/commit/e31d4249bcce2eeae0841f87d9e4461bc54ce64a)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.20.0...4.20.1

## 4.20.0 - 2022-04-21

### Other

- Bump to 4.20.0 *[commit by [@Rongmario](https://github.com/Rongmario) in [1ded6cc](https://github.com/CleanroomMC/HadEnoughItems/commit/1ded6cc60618abd398dcbc638060157dcbd3ee4f)]*
- Async all the way with sanity thread block when loading into a world *[commit by [@Rongmario](https://github.com/Rongmario) in [62c7dcd](https://github.com/CleanroomMC/HadEnoughItems/commit/62c7dcd9258861650a9490059defa5b67ec1c4d5)]*
- Amend indexing ingredient progress bar semantics *[commit by [@Rongmario](https://github.com/Rongmario) in [5b367a9](https://github.com/CleanroomMC/HadEnoughItems/commit/5b367a9f01253523f726ddb65fe2a8ea29afc025)]*
- Better ordering of executions + more accurate profiling *[commit by [@Rongmario](https://github.com/Rongmario) in [306a612](https://github.com/CleanroomMC/HadEnoughItems/commit/306a6120f1285d80921b3b7f3793f0417ee2f057)]*
- Submit/submitAll to IBuildable interface *[commit by [@Rongmario](https://github.com/Rongmario) in [2258a20](https://github.com/CleanroomMC/HadEnoughItems/commit/2258a2037dca0314f70df6c7112dd1b095d11161)]*
- Profile for all search trees, not just async ones *[commit by [@Rongmario](https://github.com/Rongmario) in [2c8f9d3](https://github.com/CleanroomMC/HadEnoughItems/commit/2c8f9d31eb285d2ba3c2dba2b8ee3876fbeb4823)]*
- Build search trees regardless of which search modes are enabled *[commit by [@Rongmario](https://github.com/Rongmario) in [6065fcf](https://github.com/CleanroomMC/HadEnoughItems/commit/6065fcfcff1b2c027b36bb1beeae51a8fb689538)]*
- Apply config *[commit by [@Rongmario](https://github.com/Rongmario) in [b336d16](https://github.com/CleanroomMC/HadEnoughItems/commit/b336d165ad0485a08c03db7e9a8df4780f3ad613)]*
- Configuration for asyncSearchTreeBuilding *[commit by [@Rongmario](https://github.com/Rongmario) in [2790df1](https://github.com/CleanroomMC/HadEnoughItems/commit/2790df1d6805d7e476a055997bbaabd1d8a14f7e)]*
- Change logging domain to HadEnoughItems *[commit by [@Rongmario](https://github.com/Rongmario) in [c794973](https://github.com/CleanroomMC/HadEnoughItems/commit/c794973f41d6de91f63746f14252e50e40f4748e)]*
- Batch instead of individually submitting tasks *[commit by [@Rongmario](https://github.com/Rongmario) in [9a2bfc7](https://github.com/CleanroomMC/HadEnoughItems/commit/9a2bfc7145f0da08206bab0ef4299aaebe10828b)]*
- Actually submit task to thread *[commit by [@Rongmario](https://github.com/Rongmario) in [b220670](https://github.com/CleanroomMC/HadEnoughItems/commit/b2206706ee828ac3c034fddb36ba75de7be4d7cf)]*
- Async building of search trees *[commit by [@Rongmario](https://github.com/Rongmario) in [13d5578](https://github.com/CleanroomMC/HadEnoughItems/commit/13d55785b2922cb9aed3b2eda77b849e9530c44c)]*
- LoggedTimer *[commit by [@Rongmario](https://github.com/Rongmario) in [985d360](https://github.com/CleanroomMC/HadEnoughItems/commit/985d3600e030dac20e3f143cf89db2b91b55bb2e)]*
- Changed more data structures, made LoggedTimer public *[commit by [@Rongmario](https://github.com/Rongmario) in [393a18e](https://github.com/CleanroomMC/HadEnoughItems/commit/393a18e78fe6439b5922bd48c53df8a27a931b7f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.19.0...4.20.0

## 4.19.0 - 2022-04-11

### Other

- Bump to 4.19.0 *[commit by [@Rongmario](https://github.com/Rongmario) in [7d77768](https://github.com/CleanroomMC/HadEnoughItems/commit/7d777681e446fc604d770515654a1fc56d4197ce)]*
- Add lang for new config *[commit by [@Rongmario](https://github.com/Rongmario) in [c65f50b](https://github.com/CleanroomMC/HadEnoughItems/commit/c65f50beeb6c007ddf640edbec4d9c3b60d660a0)]*
- Replace JEI => HEI *[commit by [@Rongmario](https://github.com/Rongmario) in [c3d6ecd](https://github.com/CleanroomMC/HadEnoughItems/commit/c3d6ecdee4cdb78ada4cc3f2197bc59500d74f57)]*
- Render buffering, no support for animated quads yet *[commit by [@Rongmario](https://github.com/Rongmario) in [c3e6336](https://github.com/CleanroomMC/HadEnoughItems/commit/c3e63362b4bdd490f5111d224f96f01f6f547452)]*
- Add new config for render buffering *[commit by [@Rongmario](https://github.com/Rongmario) in [5a4575b](https://github.com/CleanroomMC/HadEnoughItems/commit/5a4575b8d6b90f13a593e4b1e00551dedb06a081)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.18.2...4.19.0

## 4.18.2 - 2022-03-13

### Other

- Bump to 4.18.2 - Fixes #4, #5, #6 *[commit by [@Rongmario](https://github.com/Rongmario) in [cb15590](https://github.com/CleanroomMC/HadEnoughItems/commit/cb15590cd48a0fe3625cc9d9401dca90b90e6e84), issue by [@Krutoy242](https://github.com/Krutoy242)]*
- Eliminate usage of java Optional when querying SearchToken *[commit by [@Rongmario](https://github.com/Rongmario) in [424064a](https://github.com/CleanroomMC/HadEnoughItems/commit/424064a43d91da7c5e47954c292eb8466fa2e6c6)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.18.1...4.18.2

## 4.18.1 - 2022-03-03

### Other

- 4.18.1 *[commit by [@Rongmario](https://github.com/Rongmario) in [5c240da](https://github.com/CleanroomMC/HadEnoughItems/commit/5c240dab4b420a9e7044ec711dbe6f8daf72ff2a)]*
- Mouse-click to see recipe/usages now toggleable via config *[commit by [@Rongmario](https://github.com/Rongmario) in [bdbdbbb](https://github.com/CleanroomMC/HadEnoughItems/commit/bdbdbbbd6bff8f0cc9812b1c988dad300e3dd7da)]*
- Set SubtypeRegistry to Internal field *[commit by [@Rongmario](https://github.com/Rongmario) in [7de8aff](https://github.com/CleanroomMC/HadEnoughItems/commit/7de8aff7da5e9325d9b81e1b23d11939ccc5bfce)]*
- Dan's too busy playing among us to port his fluid subtype impl *[commit by [@Rongmario](https://github.com/Rongmario) in [3004411](https://github.com/CleanroomMC/HadEnoughItems/commit/30044116ea2e6aa793c7c022d63d2e64037f8ca0)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.18...4.18.1

## 4.18 - 2022-03-02

### Other

- Rename build + bump version *[commit by [@Rongmario](https://github.com/Rongmario) in [0df49cc](https://github.com/CleanroomMC/HadEnoughItems/commit/0df49cc333bea521e6284f81b73cab513145aeb5)]*
- Backported mezz's substring PR and added further optimizations *[commit by [@Rongmario](https://github.com/Rongmario) in [301c36f](https://github.com/CleanroomMC/HadEnoughItems/commit/301c36fb85676b54748fd15644fcfcc258423781)]*
    *[Fixes issue #2 by [@Krutoy242](https://github.com/Krutoy242)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.17.1...4.18

## 4.17.1 - 2022-03-02

### Other

- 4.17.1 - fix and restore cheat-mode item deletion behaviour *[commit by [@Rongmario](https://github.com/Rongmario) in [eef0a36](https://github.com/CleanroomMC/HadEnoughItems/commit/eef0a360d7c17f43c367fcf0728657f5bbbf6bb6)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/4.17...4.17.1

## 4.17 - 2022-03-01

> [!IMPORTANT]
> This is a new major version (v4.x → 4.x).

### Other

- 4.17 - fluid goodness *[commit by [@Rongmario](https://github.com/Rongmario) in [4858e26](https://github.com/CleanroomMC/HadEnoughItems/commit/4858e26ad499c1581c9fb04b009f1c0cf270ad9a)]*
- Cleanup + use fastutil data structures *[commit by [@Rongmario](https://github.com/Rongmario) in [0dddb4d](https://github.com/CleanroomMC/HadEnoughItems/commit/0dddb4d8bacb317559edae3cc9f3b7b8b3bd5059)]*
- Correct class' packages *[commit by [@Rongmario](https://github.com/Rongmario) in [15ff6a3](https://github.com/CleanroomMC/HadEnoughItems/commit/15ff6a3cd26029423ccea0e5a4899abf482e12dc)]*
- Compact Node's memory usage + ultra low memory mode (no search cache) *[commit by [@Rongmario](https://github.com/Rongmario) in [c0f02f4](https://github.com/CleanroomMC/HadEnoughItems/commit/c0f02f41da6b287fc8954257161795f9f9026811)]*
- Revert "Update to FG3" *[commit by [@mezz](https://github.com/mezz) in [1fa2459](https://github.com/CleanroomMC/HadEnoughItems/commit/1fa2459ee701590950c2f6a90f535fba2b662022)]*
- Revert "Add resources with Forge 1.12.2 and FG3" *[commit by [@mezz](https://github.com/mezz) in [8d69a82](https://github.com/CleanroomMC/HadEnoughItems/commit/8d69a82f7ad43c94af8cffef1deea14830cd4d05)]*

### First-time Contributors

- **[@Rongmario](https://github.com/Rongmario) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.16.1...4.17

## v4.16.1 - 2020-08-23

### Other

- Fix #2017 Exploit when transferring recipes in containers with locked slots *[commit by [@mezz](https://github.com/mezz) in [a677394](https://github.com/CleanroomMC/HadEnoughItems/commit/a67739408843a2e96348edcfd776895bbdba4bf9)]*
    *[Fixes issue #2017]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.16.0...v4.16.1

## v4.16.0 - 2020-08-02

### Other

- Version 4.16.0 *[commit by [@mezz](https://github.com/mezz) in [8f312c5](https://github.com/CleanroomMC/HadEnoughItems/commit/8f312c5000a2dfefaf72d15dd3dd994b9e101b4e)]*
- Add resources with Forge 1.12.2 and FG3 *[commit by [@basdxz](https://github.com/basdxz) in [4bde32a](https://github.com/CleanroomMC/HadEnoughItems/commit/4bde32ad9084bc67f85c4b195a901f156c0ba772)]*
- Update to FG3 *[commit by [@mezz](https://github.com/mezz) in [4e78539](https://github.com/CleanroomMC/HadEnoughItems/commit/4e78539d7b8424251c28f2df3c7451e6c922bff9)]*
- Improve Italian Translation *[commit by [@gdar463](https://github.com/gdar463) in [64dd48e](https://github.com/CleanroomMC/HadEnoughItems/commit/64dd48e817ccf3f901dcfbc777a256938005d34f)]*
- Update Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [cf826ac](https://github.com/CleanroomMC/HadEnoughItems/commit/cf826ac7e7ac55f27e61c0dec82f546ec3b5ccf8)]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [edc00f4](https://github.com/CleanroomMC/HadEnoughItems/commit/edc00f4dc545ec1be58db378fa47f5a2f78c13fd)]*
- Silence "Recipe has no output." log for dynamic recipes 1.12.2 *[commit by [@Davoleo](https://github.com/Davoleo) in [80faf3d](https://github.com/CleanroomMC/HadEnoughItems/commit/80faf3de599b968bb6bf5186c3b57699c0de283e)]*
- Initial memory usage optimization proposal *[commit by [@asiekierka](https://github.com/asiekierka) in [d68fbbe](https://github.com/CleanroomMC/HadEnoughItems/commit/d68fbbe29e66c9248f98dcbb5bbfec544f50679d)]*
- Update changelog plugin *[commit by [@mezz](https://github.com/mezz) in [b2ef23a](https://github.com/CleanroomMC/HadEnoughItems/commit/b2ef23a83b473a1312bdeb287b22ff25ae0155ae)]*
- Improve the render ingredient crash report *[commit by [@mezz](https://github.com/mezz) in [f0491aa](https://github.com/CleanroomMC/HadEnoughItems/commit/f0491aa3a630988e36cad2a8e77e6032c3ca38ff)]*
- Minor misc cleanup *[commit by [@mezz](https://github.com/mezz) in [3ce4dc0](https://github.com/CleanroomMC/HadEnoughItems/commit/3ce4dc010eab5b59fe037f387483528dc4395e77)]*
- Fix #1673 Treat GuiScreen#mc as nullable *[commit by [@mezz](https://github.com/mezz) in [5825bcc](https://github.com/CleanroomMC/HadEnoughItems/commit/5825bcc1e0d3fe7ed7646606df3c8da22dfb0306)]*
    *[Fixes issue #1673]*
- Fix #1651 Race condition during crash can cause NPE in InputHandler *[commit by [@mezz](https://github.com/mezz) in [39651b9](https://github.com/CleanroomMC/HadEnoughItems/commit/39651b904c10fd68d4d048e23a57cfd811af0953)]*
    *[Fixes issue #1651]*
- Fix #1635 Bookmark button leaks color state on hover *[commit by [@mezz](https://github.com/mezz) in [4d2dcb4](https://github.com/CleanroomMC/HadEnoughItems/commit/4d2dcb43bd0faee3f938823bad656df7400b93d3)]*
    *[Fixes issue #1635]*
- Fix #1621 Enchanted book tooltip compatibility with other mods *[commit by [@mezz](https://github.com/mezz) in [d7cfb76](https://github.com/CleanroomMC/HadEnoughItems/commit/d7cfb7616358245eb7d8502bc2945f6747766ce8)]*
    *[Fixes issue #1621]*
- Fix #1611 Rare crash when cycling items *[commit by [@mezz](https://github.com/mezz) in [25d0502](https://github.com/CleanroomMC/HadEnoughItems/commit/25d050276e553749dfcdb9b843bdaf17d26faf77)]*
    *[Fixes issue #1611]*
- Updated Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [b674e0d](https://github.com/CleanroomMC/HadEnoughItems/commit/b674e0df93f04fa7c5a63608b9a3139f503f5056)]*
- Fix #1576 Unable to view IE Metal Press recipes *[commit by [@mezz](https://github.com/mezz) in [2240604](https://github.com/CleanroomMC/HadEnoughItems/commit/2240604df56485d87f4edc6e41759e1d88e86654)]*
    *[Fixes issue #1576]*
- Fix typo in French localization *[commit by [@Neerwan](https://github.com/Neerwan) in [c843f4d](https://github.com/CleanroomMC/HadEnoughItems/commit/c843f4db4afc230dd27abce24ae93b5f7ae3ee59)]*
- Updated Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [674cb1a](https://github.com/CleanroomMC/HadEnoughItems/commit/674cb1ab39e0ecefa1bd5e1bd267aa74c1b49b8a)]*
- Fix #1567 Fix #1575 Improve display of wildcard items with no creative menu subtypes *[commit by [@mezz](https://github.com/mezz) in [d84c7b9](https://github.com/CleanroomMC/HadEnoughItems/commit/d84c7b99b0b9a41d08369a6707ef3b2e73b4c14e)]*
    *[Fixes issue #1567]*
    *[Fixes issue #1575]*
- Add warning log when a mod GUI does not draw the dark background layer *[commit by [@mezz](https://github.com/mezz) in [1ff6c8a](https://github.com/CleanroomMC/HadEnoughItems/commit/1ff6c8a04353d480dc870a458b17a9a1a886d8e1)]*
- Update French Localization *[commit by [@Neerwan](https://github.com/Neerwan) in [0446958](https://github.com/CleanroomMC/HadEnoughItems/commit/04469582b631818bdb245d66e3cd1a4ed1eb161d)]*
- Make defensive copies of gui exclusion areas to prevent a bug when they are mutated *[commit by [@mezz](https://github.com/mezz) in [b9eef16](https://github.com/CleanroomMC/HadEnoughItems/commit/b9eef167e7bf6eb561c07b5405fb51f545ab55a8)]*
- Fix #1549 Add support for Forge IRarity for item tooltip colors *[commit by [@mezz](https://github.com/mezz) in [4dc46ad](https://github.com/CleanroomMC/HadEnoughItems/commit/4dc46ad05c0a5ff67b31403f51bb9ad1cc94cf89)]*
    *[Fixes issue #1549]*
- Fix #1518 Add support for Crafttweaker removing brewing recipes *[commit by [@mezz](https://github.com/mezz) in [eb473f4](https://github.com/CleanroomMC/HadEnoughItems/commit/eb473f4b47bb86221298dd2a0682b2733d647654)]*
    *[Fixes issue #1518]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [4cc026a](https://github.com/CleanroomMC/HadEnoughItems/commit/4cc026a8b4b6d49233faf92b63dc20c01f13de39)]*
- Updated Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [8e79e05](https://github.com/CleanroomMC/HadEnoughItems/commit/8e79e055a743f92660289201f076acd2f46596fc)]*
- Add shortcut key for item edit/hide mode *[commit by Austin in [202132a](https://github.com/CleanroomMC/HadEnoughItems/commit/202132a13b9d6481c253d37c64fe1c93d3302566)]*
- Fix #1524 RecipeCategory tabs are not always sorted properly *[commit by [@mezz](https://github.com/mezz) in [9595c80](https://github.com/CleanroomMC/HadEnoughItems/commit/9595c804730520153e9da3282ac2ea3e39b37ee4)]*
    *[Fixes issue #1524]*
- Fix #1523 Recipe transfer button texture issues with transparency *[commit by [@mezz](https://github.com/mezz) in [f129536](https://github.com/CleanroomMC/HadEnoughItems/commit/f1295361f258dfcb075610f68e768a7c906dd980)]*
    *[Fixes issue #1523]*
- Update to latest Forge in dev *[commit by [@mezz](https://github.com/mezz) in [c90fe50](https://github.com/CleanroomMC/HadEnoughItems/commit/c90fe5070a1d82fab42d38989744e8ea95bc1786)]*
- Fix #1507 Memory is wasted by UID cache after loading *[commit by [@mezz](https://github.com/mezz) in [a43490c](https://github.com/CleanroomMC/HadEnoughItems/commit/a43490c42acd56062f05e12584b4ded7d6185f1c)]*
    *[Fixes issue #1507]*

### First-time Contributors

- **[@basdxz](https://github.com/basdxz) made their first contribution!**
- **[@gdar463](https://github.com/gdar463) made their first contribution!**
- **[@Davoleo](https://github.com/Davoleo) made their first contribution!**
- **[@asiekierka](https://github.com/asiekierka) made their first contribution!**
- **[@Neerwan](https://github.com/Neerwan) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.15.0...v4.16.0

## v4.15.0 - 2019-03-03

### Other

- Close #1491 Add API to get ingredients hovered in the bookmark overlay *[commit by [@mezz](https://github.com/mezz) in [650cf1e](https://github.com/CleanroomMC/HadEnoughItems/commit/650cf1e136a08981a594270b447a1081f05957b5)]*
    *[Fixes issue #1491]*
- Fix #1482 Enchanted Books not being hidden *[commit by [@mezz](https://github.com/mezz) in [48cadc2](https://github.com/CleanroomMC/HadEnoughItems/commit/48cadc25775f08dbd7d4810cec9dc76fb86a8d46)]*
    *[Fixes issue #1482]*
- Fix renamed recipe background texture *[commit by [@mezz](https://github.com/mezz) in [4bb2280](https://github.com/CleanroomMC/HadEnoughItems/commit/4bb22806307c9dcafa009e7b06336427d56ec98d)]*
- Fix #1497 Rename recipe_background to avoid texture name conflict *[commit by [@mezz](https://github.com/mezz) in [de54489](https://github.com/CleanroomMC/HadEnoughItems/commit/de54489611727fea23a11f34843b28f9f356d242)]*
    *[Fixes issue #1497]*
- Reduce memory used by anvil recipe wrappers *[commit by [@mezz](https://github.com/mezz) in [f2b0e4f](https://github.com/CleanroomMC/HadEnoughItems/commit/f2b0e4fed80be51269d744e7843752a6a64ddb0e)]*
- Fix #1473 Avoid posting texture stitching events from JeiTextureMap *[commit by [@mezz](https://github.com/mezz) in [7289a77](https://github.com/CleanroomMC/HadEnoughItems/commit/7289a77fab3023aceecfec5acab48b2d2e9f096b)]*
    *[Fixes issue #1473]*
- Fix #1471 Remove texture pack sizing restrictions *[commit by [@mezz](https://github.com/mezz) in [fe4ee85](https://github.com/CleanroomMC/HadEnoughItems/commit/fe4ee85d8173b3442530f330509568c58206018f)]*
    *[Fixes issue #1471]*
- Fix #1472 Crash when using recipe transfer into astral sorcery table *[commit by [@mezz](https://github.com/mezz) in [43f5f19](https://github.com/CleanroomMC/HadEnoughItems/commit/43f5f19e32f21ef07854a0b38516915b566751dc)]*
    *[Fixes issue #1472]*
- Fix #1464 Recipe transfer into Artisan Worktables voids items *[commit by [@codetaylor](https://github.com/codetaylor) in [545d032](https://github.com/CleanroomMC/HadEnoughItems/commit/545d0329858ac00ae46d2d3d208e3002dc22f58b)]*
    *[Fixes issue #1464]*
- Update pt_br.lang *[commit by Diego in [aa9542d](https://github.com/CleanroomMC/HadEnoughItems/commit/aa9542d00b393f69e0684d9215be36163a719924)]*
- Automatic code style reformatting *[commit by [@mezz](https://github.com/mezz) in [68242be](https://github.com/CleanroomMC/HadEnoughItems/commit/68242be874c3b3e2a48df1e33eae21d4ebb75591)]*
- Revert "Pass a null player to getTooltip" *[commit by [@mezz](https://github.com/mezz) in [6f191f6](https://github.com/CleanroomMC/HadEnoughItems/commit/6f191f65f1f2b55a095cb336f87b7f9487bb463b)]*
- Simplify texture scaling *[commit by [@mezz](https://github.com/mezz) in [bd24077](https://github.com/CleanroomMC/HadEnoughItems/commit/bd24077cb6f6b0e5f361286b7a025e84cceca60f)]*
- Show multiple columns of recipe catalysts when there are too many for one column *[commit by [@mezz](https://github.com/mezz) in [d310ab1](https://github.com/CleanroomMC/HadEnoughItems/commit/d310ab153f88885fdb09b88f3fcfb9e9525199d7)]*
- Fix #1463 Improve custom texture map to work with scaled resource packs *[commit by [@mezz](https://github.com/mezz) in [bf655f0](https://github.com/CleanroomMC/HadEnoughItems/commit/bf655f08a1e2e71a3848e9e7bd582a42648a9a64)]*
    *[Fixes issue #1463]*
- Move bookmarks out of the way of the recipe book *[commit by [@mezz](https://github.com/mezz) in [780bffd](https://github.com/CleanroomMC/HadEnoughItems/commit/780bffdb4117549e0837aaf8cca97684dccbe0c1)]*
- Fix #1412 Shift-clicking recipe into a Slice'N'Splice can void items *[commit by [@mezz](https://github.com/mezz) in [0b73c44](https://github.com/CleanroomMC/HadEnoughItems/commit/0b73c440a7f114333db267c1c283d3f3b135a83f)]*
    *[Fixes issue #1412]*
- Update de_de.lang *[commit by Sven G in [cec33b0](https://github.com/CleanroomMC/HadEnoughItems/commit/cec33b0506ec899f1d1d93fa5d6bb0ab79bbab18)]*
- Update ja_jp.lang *[commit by [@CrafterKina](https://github.com/CrafterKina) in [9c12417](https://github.com/CleanroomMC/HadEnoughItems/commit/9c12417b40524fb9ed81a8d85c4c28c08cd9947f)]*
- Fix recipe transfer button transparency *[commit by [@mezz](https://github.com/mezz) in [618f9c6](https://github.com/CleanroomMC/HadEnoughItems/commit/618f9c6c1ee58fb7dc7fb0b826520564e75d2623)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.14.4...v4.15.0

## v4.14.4 - 2019-01-12

### Other

- Convert texture atlas to a dynamic texture map with separate images *[commit by [@mezz](https://github.com/mezz) in [4a23a95](https://github.com/CleanroomMC/HadEnoughItems/commit/4a23a953ec99ae9344688f5c28dd6b308674e594)]*
- Improve bookmark icon (thanks @Gokuchan) *[commit by [@mezz](https://github.com/mezz) in [3a836d2](https://github.com/CleanroomMC/HadEnoughItems/commit/3a836d228dd50dad99ff644df44884b856c5630b)]*
- Fix #1452 stop deletion of items in cheat mode from closed bookmarks list *[commit by [@mezz](https://github.com/mezz) in [a5cf6db](https://github.com/CleanroomMC/HadEnoughItems/commit/a5cf6db708a0c38a0a047c79da92c4ba1d612c6e)]*
    *[Fixes issue #1452]*
- Updated Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [e5ec552](https://github.com/CleanroomMC/HadEnoughItems/commit/e5ec552114189aa814940c18624b12c4b8b8e6ab)]*
- Update zh_cn.lang *[commit by [@mc-kaishixiaxue](https://github.com/mc-kaishixiaxue) in [ec2fa0e](https://github.com/CleanroomMC/HadEnoughItems/commit/ec2fa0e879ef6fc201e260d95d28fc7e6705793c)]*
- Update zh_tw.lang *[commit by [@hugoalh](https://github.com/hugoalh) in [d433112](https://github.com/CleanroomMC/HadEnoughItems/commit/d433112cd0545d53edc36b29d2ef731d3074dbb1)]*
- Improve performance of "Indexing ingredients" progress bar *[commit by [@mezz](https://github.com/mezz) in [f2b0799](https://github.com/CleanroomMC/HadEnoughItems/commit/f2b07994eafe98df8505779dc00669d36a7770b9)]*
- Move bookmarks out of the way of potion effects in the inventory *[commit by [@mezz](https://github.com/mezz) in [e1672cb](https://github.com/CleanroomMC/HadEnoughItems/commit/e1672cbaf1f02a1a7d8beda7a1a7c312b8587ca5)]*
- Fix bookmarks opening when there are none to show *[commit by [@mezz](https://github.com/mezz) in [e41ae21](https://github.com/CleanroomMC/HadEnoughItems/commit/e41ae21ba7b60b34fd88c04548d46b01912e9743)]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [1c7d00f](https://github.com/CleanroomMC/HadEnoughItems/commit/1c7d00ffd0b8d4929b86b7cfe56fadf4ecb8783c)]*
- Update de_de.lang *[commit by Sven G in [ba1dc2a](https://github.com/CleanroomMC/HadEnoughItems/commit/ba1dc2ad4a5a1c6c24c88aaae80030b8c1a207f7)]*
- Minor improvement for Brazilian Portuguese localization *[commit by Diego Ramos in [a20a283](https://github.com/CleanroomMC/HadEnoughItems/commit/a20a28378b68920f5ff081b6abe2d0e1cb83ea84)]*
- Improve English localization *[commit by [@Greg-21](https://github.com/Greg-21) in [338d56b](https://github.com/CleanroomMC/HadEnoughItems/commit/338d56b324d63bd78bfd34d99322c0f522dd205f)]*
- Improve German translation *[commit by Sven G in [62b42c2](https://github.com/CleanroomMC/HadEnoughItems/commit/62b42c25b49e3eb81d3409f6f88626570c9e16f2)]*
- Update fr_fr.lang *[commit by Neerwan in [3b64419](https://github.com/CleanroomMC/HadEnoughItems/commit/3b64419ef635e88b3e081eeaf990a818cf0e4d25)]*

### First-time Contributors

- **[@mc-kaishixiaxue](https://github.com/mc-kaishixiaxue) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.14.3...v4.14.4

## v4.14.3 - 2018-12-10

### Other

- Fix #1202 Modded enchanted books are incorrect *[commit by [@naqaden](https://github.com/naqaden) in [82123bf](https://github.com/CleanroomMC/HadEnoughItems/commit/82123bf14c7189be7614ac9bb596a836a648bcaf)]*
    *[Fixes issue #1202]*

### First-time Contributors

- **[@naqaden](https://github.com/naqaden) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.14.2...v4.14.3

## v4.14.2 - 2018-12-09

### Other

- Move some specially-handled ItemStack cases into the vanilla plugin *[commit by [@mezz](https://github.com/mezz) in [92cf9db](https://github.com/CleanroomMC/HadEnoughItems/commit/92cf9dbe33d2a6dd42913506f76a770bfffa0c04)]*
- Organize ingredients into subfolders *[commit by [@mezz](https://github.com/mezz) in [2590a8b](https://github.com/CleanroomMC/HadEnoughItems/commit/2590a8b61506f91f5aead6a61e0b610914e9761c)]*
- Minor cleanup *[commit by [@mezz](https://github.com/mezz) in [37c3ea7](https://github.com/CleanroomMC/HadEnoughItems/commit/37c3ea7a04ecbcf5b6f0cae40809e64a21565d50)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.14.1...v4.14.2

## v4.14.1 - 2018-12-09

### Other

- Add support for anvil recipe left side being a list *[commit by [@tterrag1098](https://github.com/tterrag1098) in [7fb2b05](https://github.com/CleanroomMC/HadEnoughItems/commit/7fb2b05e490a68b1e4f86d3a5434cf095e116865)]*
- Updated Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [7aa957d](https://github.com/CleanroomMC/HadEnoughItems/commit/7aa957d048ce8cf3cb0d67a35cef5d77303a6c80)]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [5201c8b](https://github.com/CleanroomMC/HadEnoughItems/commit/5201c8b23d8d79e5d2d8c08cc28ba200b4246efa)]*
- Update ja_jp.lang *[commit by [@CrafterKina](https://github.com/CrafterKina) in [a1fafa1](https://github.com/CleanroomMC/HadEnoughItems/commit/a1fafa186ce0b0ee7a6da1b892565d9b7fc19667)]*
- Fix handling mouse input in config guis *[commit by [@mezz](https://github.com/mezz) in [a83ed89](https://github.com/CleanroomMC/HadEnoughItems/commit/a83ed89325c8e5a1c3dfc34a8f0eaf70db6c4b70)]*
- Fixes for live-updating gui exclusion areas *[commit by [@mezz](https://github.com/mezz) in [a885035](https://github.com/CleanroomMC/HadEnoughItems/commit/a885035762c6c8c8791505e03cd6367cf5230ff3)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.14.0...v4.14.1

## v4.14.0 - 2018-12-03

### Other

- Add API to allow utility mods to set areas where JEI should not draw *[commit by [@mezz](https://github.com/mezz) in [2d10205](https://github.com/CleanroomMC/HadEnoughItems/commit/2d102051e46ad4ff0a5533e46f9894af5aa30332)]*
- Update ru_ru.lang (Bookmarks) *[commit by [@vkutov1](https://github.com/vkutov1) in [b517f23](https://github.com/CleanroomMC/HadEnoughItems/commit/b517f2353a595e4899368c7bf121fe2fc301de46)]*
- Update(pt_BR) add bookmark strings *[commit by Diego Ramos in [0e62942](https://github.com/CleanroomMC/HadEnoughItems/commit/0e62942d7ca170104b5388e6bc16206385f0638f)]*
- Fixes for cleanup *[commit by [@mezz](https://github.com/mezz) in [2aec4bc](https://github.com/CleanroomMC/HadEnoughItems/commit/2aec4bc39d0dbea24f79f7b0326a2b29f6642b12)]*
- Minor cleanup *[commit by [@mezz](https://github.com/mezz) in [a485ffb](https://github.com/CleanroomMC/HadEnoughItems/commit/a485ffbdf540e16ffbf9241b2b3e5bda4a64e99f)]*
- Add a Bookmarks list to the left side of the screen *[commit by [@HenryLoenwind](https://github.com/HenryLoenwind) in [fe64557](https://github.com/CleanroomMC/HadEnoughItems/commit/fe6455753fbb78dd39469867e55d75b333646dc1)]*
- Fix #1405 Center search bar not centered after toggling overlay *[commit by [@mezz](https://github.com/mezz) in [4bea473](https://github.com/CleanroomMC/HadEnoughItems/commit/4bea4730254f5b5e152ab089d71e7687f580c403)]*
    *[Fixes issue #1405]*
- Get better error information from ErrorUtil#checkIsValidIngredient and ClickedIngredient creation *[commit by [@mezz](https://github.com/mezz) in [bd478c6](https://github.com/CleanroomMC/HadEnoughItems/commit/bd478c672d53c091213de965bc036d03219f6788)]*
- Pass a null player to getTooltip *[commit by [@josephcsible](https://github.com/josephcsible) in [e20c3a5](https://github.com/CleanroomMC/HadEnoughItems/commit/e20c3a588c20e41b44794b1909b11c7c840a497b)]*
- Update zh_cn.lang *[commit by [@3TUSK](https://github.com/3TUSK) in [fa69944](https://github.com/CleanroomMC/HadEnoughItems/commit/fa6994491f2e25601ef6b21ed991251bbd766a09)]*

### First-time Contributors

- **[@vkutov1](https://github.com/vkutov1) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.13.1...v4.14.0

## v4.13.1 - 2018-10-03

### Other

- Add a hook for getting the hovered ingredient in the recipe gui *[commit by [@Hubry](https://github.com/Hubry) in [73bd2d0](https://github.com/CleanroomMC/HadEnoughItems/commit/73bd2d0b37cb29f2b080955228a0559ce5f0fd62)]*
- Update to latest stable MCP mappings *[commit by [@mezz](https://github.com/mezz) in [034ec85](https://github.com/CleanroomMC/HadEnoughItems/commit/034ec8539d7eb4f6ad652b8448adff243211fdd2)]*

### First-time Contributors

- **[@Hubry](https://github.com/Hubry) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.13.0...v4.13.1

## v4.13.0 - 2018-09-30

### Other

- Close #1298 add API method for hiding recipe categories *[commit by [@mezz](https://github.com/mezz) in [4b483f7](https://github.com/CleanroomMC/HadEnoughItems/commit/4b483f7102af464c50a62b1f52d604975df32e23)]*
    *[Fixes issue #1298]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.12.1...v4.13.0

## v4.12.1 - 2018-09-27

### Other

- V4.12.1 *[commit by [@mezz](https://github.com/mezz) in [8aad20b](https://github.com/CleanroomMC/HadEnoughItems/commit/8aad20b75796c1260f689421036c21945a5b9e0c)]*
- Fix #1355 Stopwatch is not reset when measuring plugin method execution time *[commit by [@mezz](https://github.com/mezz) in [47e0117](https://github.com/CleanroomMC/HadEnoughItems/commit/47e011777906e1d14b4462412c85757dc7c56f38)]*
    *[Fixes issue #1355]*
- Small optimizations to startup time *[commit by [@mezz](https://github.com/mezz) in [d3123ed](https://github.com/CleanroomMC/HadEnoughItems/commit/d3123edfab3a44b6020d5a163fb72e8a1297e59b)]*
- Update uk_ua.lang *[commit by [@burunduk](https://github.com/burunduk) in [f5acb39](https://github.com/CleanroomMC/HadEnoughItems/commit/f5acb392ccdbc5ed8b6de6181f30bf0e42442957)]*
- Fix broken info recipes *[commit by [@mezz](https://github.com/mezz) in [8c07836](https://github.com/CleanroomMC/HadEnoughItems/commit/8c078368a12404011e03c1098f1868a0dcf0de86)]*

### First-time Contributors

- **[@burunduk](https://github.com/burunduk) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.12.0...v4.12.1

## v4.12.0 - 2018-08-13

### Other

- Use IIngredientType instead of raw ingredient Classes *[commit by [@mezz](https://github.com/mezz) in [3330e87](https://github.com/CleanroomMC/HadEnoughItems/commit/3330e8711830ae837aeb234c26a2963b99048e36)]*
- Improve performance of adding strings to a Suffix Tree *[commit by [@BloodWorkXGaming](https://github.com/BloodWorkXGaming) in [e57a772](https://github.com/CleanroomMC/HadEnoughItems/commit/e57a7729c85f384891d5beac92cd5bbd4ee21f2b)]*
- Catch and log crashes from IRecipeRegistryPlugins instead of crashing *[commit by [@mezz](https://github.com/mezz) in [f767af9](https://github.com/CleanroomMC/HadEnoughItems/commit/f767af9a4a6afc70905d1af26e7ae8a04b1a632d)]*
- Update MCP version *[commit by [@mezz](https://github.com/mezz) in [83618ab](https://github.com/CleanroomMC/HadEnoughItems/commit/83618ab02c75647ecae433389227a4756e64b127)]*
- Update(pt_br) Minor fixes *[commit by Diego Ramos in [caa61b3](https://github.com/CleanroomMC/HadEnoughItems/commit/caa61b3c9d49f7bfeaa0f0a34c2186629e1b97ae)]*
- Update zh_tw.lang *[commit by [@hugoalh](https://github.com/hugoalh) in [3284fc5](https://github.com/CleanroomMC/HadEnoughItems/commit/3284fc50cb025a259d6c9009eadaaeeb2ed9303c)]*
- Add more information when a rendering a recipe ingredient crashes *[commit by [@mezz](https://github.com/mezz) in [a063e7b](https://github.com/CleanroomMC/HadEnoughItems/commit/a063e7b880c9a5552bde61618cffde321d456377)]*
- Simplify ingredient focus code *[commit by [@mezz](https://github.com/mezz) in [d0042ad](https://github.com/CleanroomMC/HadEnoughItems/commit/d0042ad3de142da7b147fa1fe2dd587b6eb6b22c)]*
- Use singletonList for single subtypes *[commit by [@mezz](https://github.com/mezz) in [1f94189](https://github.com/CleanroomMC/HadEnoughItems/commit/1f94189ef5ec16939bf93f2fff3bdbd3ce9fee1f)]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [9d3ee43](https://github.com/CleanroomMC/HadEnoughItems/commit/9d3ee435c51dc06ea6fa45d5b521bd2e828fc7aa)]*
- Update ja_jp.lang *[commit by [@koh-gh](https://github.com/koh-gh) in [608e16a](https://github.com/CleanroomMC/HadEnoughItems/commit/608e16a61a590bcaf0972f49626b9ecec6e8bbe9)]*
- Updated Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [35a85ff](https://github.com/CleanroomMC/HadEnoughItems/commit/35a85ff18c1dacba0a345db7aa5c24555f903d21)]*
- Update(pt_BR) maxRecipeGuiHeight *[commit by Diego in [d8f520f](https://github.com/CleanroomMC/HadEnoughItems/commit/d8f520fdd460cab217d4da5ab16b7ba3c1499d70)]*
- Update ja_jp.lang *[commit by [@koh-gh](https://github.com/koh-gh) in [5ce630e](https://github.com/CleanroomMC/HadEnoughItems/commit/5ce630e81e6d76235f2424ea6666eaccb25763c8)]*

### First-time Contributors

- **[@BloodWorkXGaming](https://github.com/BloodWorkXGaming) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.11.0...v4.12.0

## v4.11.0 - 2018-07-02

### Other

- Fix handling clicks in modded gui exclusion areas *[commit by [@mezz](https://github.com/mezz) in [744573a](https://github.com/CleanroomMC/HadEnoughItems/commit/744573a9dee84bec5c2444675a135b1654c36bcb)]*
- Add config for the max height of the recipe gui *[commit by [@mezz](https://github.com/mezz) in [4e2db7d](https://github.com/CleanroomMC/HadEnoughItems/commit/4e2db7d0789bd7807bf109c6aee338fd5b7018e4)]*
- Fix shapeless icon glitches on small gui scales *[commit by [@mezz](https://github.com/mezz) in [91089fb](https://github.com/CleanroomMC/HadEnoughItems/commit/91089fba0969bf2b5d4de1a1f566ba062af9a203)]*
- Fix #1275 Prioritize showing relevant categories first when in a crafting gui *[commit by [@mezz](https://github.com/mezz) in [928341a](https://github.com/CleanroomMC/HadEnoughItems/commit/928341aa96efb4b0acb6674ff2be3c376959dda9)]*
    *[Fixes issue #1275]*
- Move tooltip debug and formatting into MinecraftForge-specific class *[commit by [@mezz](https://github.com/mezz) in [c6b1c0b](https://github.com/CleanroomMC/HadEnoughItems/commit/c6b1c0b11823dc9a2433bb12f2ada98e776d7764)]*
- Add IDrawableBuilder *[commit by [@mezz](https://github.com/mezz) in [e9be366](https://github.com/CleanroomMC/HadEnoughItems/commit/e9be366e4b2a51b48512d8533d0a332ae9d79887)]*
- Minor code cleanup *[commit by [@mezz](https://github.com/mezz) in [fd7b2fe](https://github.com/CleanroomMC/HadEnoughItems/commit/fd7b2fe1cc367345ee278eb7fcd2bed4e791e8d6)]*
- Update pt_BR lang *[commit by Diego in [ca421f9](https://github.com/CleanroomMC/HadEnoughItems/commit/ca421f9819c75681b431300471b5e05d6d1b2c6d)]*
- Updated Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [65bd9a8](https://github.com/CleanroomMC/HadEnoughItems/commit/65bd9a8ba53b69c0f9cfe0ee9ffb86d026ef2cc7)]*
- Fix spacing between search field and config button *[commit by [@mezz](https://github.com/mezz) in [f4bbe9e](https://github.com/CleanroomMC/HadEnoughItems/commit/f4bbe9e996e5afc00cc81d68519cf2ef5ba0473b)]*
- Fix support for adding/hiding recipes at runtime *[commit by [@mezz](https://github.com/mezz) in [a0d9af5](https://github.com/CleanroomMC/HadEnoughItems/commit/a0d9af5b08b530d0c55d8384f5b838e12c3dd2c5)]*
- Remove accidental file *[commit by [@mezz](https://github.com/mezz) in [3618092](https://github.com/CleanroomMC/HadEnoughItems/commit/361809288503d8cc9693720b5c3e67daf9ddc923)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.10.0...v4.11.0

## v4.10.0 - 2018-06-09

### Other

- GUI refactor. Draw borders around recipes. Recipes GUI scales to screen height. *[commit by [@mezz](https://github.com/mezz) in [b56816d](https://github.com/CleanroomMC/HadEnoughItems/commit/b56816d8baa06eed47d015d37411986bbffd9b74)]*
- Fix #1245 Ghost ingredient dragging continues after gui is closed, causing issues *[commit by [@mezz](https://github.com/mezz) in [4166f25](https://github.com/CleanroomMC/HadEnoughItems/commit/4166f257bdf4b4c72adb9b99cc2a44789b09c51f)]*
    *[Fixes issue #1245]*
- Fix #1186 Ghost items from JEI overlap items held on the player cursor *[commit by [@mezz](https://github.com/mezz) in [5ec8945](https://github.com/CleanroomMC/HadEnoughItems/commit/5ec8945cb671ea54a7466b442c7ca820825f9938)]*
    *[Fixes issue #1186]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.9.2...v4.10.0

## v4.9.2 - 2018-05-26

### Bug Fix

- Fix(pt-BR) "item list" to "ingredient list" *[commit by Diego in [07b333d](https://github.com/CleanroomMC/HadEnoughItems/commit/07b333dd6eeb7c3d00869725fb6121729267b4ae)]*

### Other

- Bump version to 4.9.2 *[commit by [@mezz](https://github.com/mezz) in [677d286](https://github.com/CleanroomMC/HadEnoughItems/commit/677d286ae25772e812f1938a24bac1be2fd7125e)]*
- Close #1184 Allow recipe category buttons to wrap between first and last pages *[commit by [@mezz](https://github.com/mezz) in [3de9742](https://github.com/CleanroomMC/HadEnoughItems/commit/3de9742b09adf867338783c6588e0a2e60a6405b)]*
    *[Fixes issue #1184]*
- Fix #1217 unhide recipes if they are added again *[commit by [@mezz](https://github.com/mezz) in [bbbaf24](https://github.com/CleanroomMC/HadEnoughItems/commit/bbbaf24a63bb4fa14c61bcc74e319296d2d2d6bd)]*
    *[Fixes issue #1217]*
- Fix #195 Simplify ingredient hiding, allow un-hiding individual ingredients. *[commit by [@mezz](https://github.com/mezz) in [6c262f1](https://github.com/CleanroomMC/HadEnoughItems/commit/6c262f160c678e83ae6a75dd5d09829b74a7134f), issue by [@RecursivePineapple](https://github.com/RecursivePineapple)]*
- Use FastUtil instead of Trove *[commit by [@mezz](https://github.com/mezz) in [576fb94](https://github.com/CleanroomMC/HadEnoughItems/commit/576fb94c73aaefd17d3385c6bd5efc0df4be64b5)]*
- Fix recipe errors when there is a null ingredient in a display rotation *[commit by [@mezz](https://github.com/mezz) in [499afdf](https://github.com/CleanroomMC/HadEnoughItems/commit/499afdf065a065519f7eecc78d19ce59a883ae09)]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [bd49408](https://github.com/CleanroomMC/HadEnoughItems/commit/bd49408b20153e8ad595fa3c952871b87f182412)]*
- Update ru_ru.lang *[commit by [@TimeConqueror](https://github.com/TimeConqueror) in [38d0e40](https://github.com/CleanroomMC/HadEnoughItems/commit/38d0e400dcf8adfbc04814feb29ddb4e43bb713e)]*
- Chang "item list" to "ingredient list", to make it consistent *[commit by [@Greg-21](https://github.com/Greg-21) in [d54a440](https://github.com/CleanroomMC/HadEnoughItems/commit/d54a4409914638cc31cf3319f052ff39e5cde018)]*
- Update Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [5d28414](https://github.com/CleanroomMC/HadEnoughItems/commit/5d28414c70a934af0cc376d7c525df30267add2e)]*
- Fix #1238 Mod Name drawn for recipe tabs when disabled *[commit by [@mezz](https://github.com/mezz) in [b28c2cb](https://github.com/CleanroomMC/HadEnoughItems/commit/b28c2cbc5cd8f4f1cd0206ecd787de0680b8974a)]*
    *[Fixes issue #1238]*
- Filter out hidden ingredients from recipe rotations where possible *[commit by [@mezz](https://github.com/mezz) in [bd8ff72](https://github.com/CleanroomMC/HadEnoughItems/commit/bd8ff72d0ded0cc90e715b5c476586b9acd879af)]*
- Add missing localization keys to lang files to make them easier to update *[commit by [@mezz](https://github.com/mezz) in [3251901](https://github.com/CleanroomMC/HadEnoughItems/commit/325190132a44ba69e2cb102420717ca3cc3f2ff0)]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [fa81652](https://github.com/CleanroomMC/HadEnoughItems/commit/fa81652d1daf96ab9b15e2e31350731cc99fd7b8)]*
- Update pt_BR.lang - Fix CTRL/CMD key localization *[commit by Diego in [7986404](https://github.com/CleanroomMC/HadEnoughItems/commit/7986404a2073b73d9a3d30156e2b058c02c0d021)]*
- Fix CTRL/CMD key localization for the new cheat-mode tooltip *[commit by [@mezz](https://github.com/mezz) in [e70cc70](https://github.com/CleanroomMC/HadEnoughItems/commit/e70cc70f84b0d6a4e1d4cd43482701f7b468c25e)]*
- Update (pt-BR) (lang) *[commit by Diego in [f91ac71](https://github.com/CleanroomMC/HadEnoughItems/commit/f91ac7194fb42917c300127d994bd3fec5423700)]*
- Remove unused localization key *[commit by [@mezz](https://github.com/mezz) in [7d48e78](https://github.com/CleanroomMC/HadEnoughItems/commit/7d48e784606fba0c108a260d1e91bb388c1da2da)]*
- Update ru_ru.lang *[commit by Konstantin in [d91f709](https://github.com/CleanroomMC/HadEnoughItems/commit/d91f709780dc5e7f6f3176dd477dda109ee034c8)]*
- Show JEI config button when ingredient list is hidden *[commit by [@mezz](https://github.com/mezz) in [737ba40](https://github.com/CleanroomMC/HadEnoughItems/commit/737ba40919bc8aa20e4a4893e6b8605027f3a52c)]*
- Fix #1224 Add better support for old IIngredientRenderer tooltip implementations *[commit by [@mezz](https://github.com/mezz) in [817025d](https://github.com/CleanroomMC/HadEnoughItems/commit/817025d495956fae1f277f379f602beae240cf46)]*
    *[Fixes issue #1224]*
- Fix implementation of deprecated IRecipeRegistry methods #1217 *[commit by [@mezz](https://github.com/mezz) in [7980563](https://github.com/CleanroomMC/HadEnoughItems/commit/79805634c817fa11410f216e6adf506b66ac0cfa)]*
- Update lang pt-BR *[commit by Diego in [f6c3491](https://github.com/CleanroomMC/HadEnoughItems/commit/f6c3491afb97ca63ad8d4c9bedcac0028f984608)]*
- French lang update *[commit by [@Xandoria](https://github.com/Xandoria) in [97fcc29](https://github.com/CleanroomMC/HadEnoughItems/commit/97fcc29524dd90a6fb1ea21b5ecb42c02bad3c8d)]*
- Update es_es.lang *[commit by [@LordKhaoss](https://github.com/LordKhaoss) in [86f9c00](https://github.com/CleanroomMC/HadEnoughItems/commit/86f9c00b679a84ee527bf1d95631ba07a3f9c9a1)]*
- Fix #1215 Crash when getting ItemStack rarity for tooltip *[commit by [@mezz](https://github.com/mezz) in [3057ad8](https://github.com/CleanroomMC/HadEnoughItems/commit/3057ad80dcc87b6145d3741707a1fda9355069ca)]*
    *[Fixes issue #1215]*
- Update Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [b7b6b2c](https://github.com/CleanroomMC/HadEnoughItems/commit/b7b6b2c9c5f66c91d2439e9cecf92ae822540f73)]*
- Update ja_jp.lang *[commit by [@koh-gh](https://github.com/koh-gh) in [582e72a](https://github.com/CleanroomMC/HadEnoughItems/commit/582e72a76a7156ba56a286e11f64c11a38e72157)]*
- Fix #1203 Duplicate fuel entries for items with multiple oredict names *[commit by [@mezz](https://github.com/mezz) in [adc0b63](https://github.com/CleanroomMC/HadEnoughItems/commit/adc0b638a242cd60e4ff4fe0b217fcf08a80d802)]*
    *[Fixes issue #1203]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [4f80ece](https://github.com/CleanroomMC/HadEnoughItems/commit/4f80ece85d26a448d93804896d2d38217e859149)]*
- Update pt_br:lang *[commit by [@erocha](https://github.com/erocha) in [43c7591](https://github.com/CleanroomMC/HadEnoughItems/commit/43c75914e2ec7c74e137086bec706663ecba6f3e)]*
- Update ru_ru.lang *[commit by [@Prosta4okua](https://github.com/Prosta4okua) in [9b54667](https://github.com/CleanroomMC/HadEnoughItems/commit/9b54667203eaaa5bfd99283cde570d09487aaa8d)]*
- Fix issues with items that crash with FluidSubtypeInterpreter *[commit by [@mezz](https://github.com/mezz) in [f78958c](https://github.com/CleanroomMC/HadEnoughItems/commit/f78958c575e23dbdde2dba7dbdb631b729d806ed)]*
- Fix #1197 Truncate long recipe category titles so they fit in the gui *[commit by [@mezz](https://github.com/mezz) in [6994209](https://github.com/CleanroomMC/HadEnoughItems/commit/6994209f472537570c461185922fc8dc2814d389)]*
    *[Fixes issue #1197]*

### First-time Contributors

- **[@TimeConqueror](https://github.com/TimeConqueror) made their first contribution!**
- **[@Xandoria](https://github.com/Xandoria) made their first contribution!**
- **[@LordKhaoss](https://github.com/LordKhaoss) made their first contribution!**
- **[@koh-gh](https://github.com/koh-gh) made their first contribution!**
- **[@erocha](https://github.com/erocha) made their first contribution!**
- **[@Prosta4okua](https://github.com/Prosta4okua) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.9.1...v4.9.2

## v4.9.1 - 2018-04-22

### Other

- Add built-in IDrawable for drawing basic ingredients *[commit by [@mezz](https://github.com/mezz) in [50d773f](https://github.com/CleanroomMC/HadEnoughItems/commit/50d773faf5661356d07107d1ae6288f8125fe449)]*
- Fix #1192 Fix hiding ingredients at runtime without a resource reload *[commit by [@mezz](https://github.com/mezz) in [bc646c4](https://github.com/CleanroomMC/HadEnoughItems/commit/bc646c45c0cddeb1fdbdde2a30c4d221cb378d1e)]*
    *[Fixes issue #1192]*
- Add "Recipe ID:" prefix for advanced tooltip on recipe outputs *[commit by [@mezz](https://github.com/mezz) in [5aad2a2](https://github.com/CleanroomMC/HadEnoughItems/commit/5aad2a23f813c76ec12f6c7e1bb5196f122fd31d)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.9.0...v4.9.1

## v4.9.0 - 2018-04-19

### Other

- Hide recipe categories when all their crafting catalysts are hidden *[commit by [@mezz](https://github.com/mezz) in [156f46e](https://github.com/CleanroomMC/HadEnoughItems/commit/156f46ed2be24d7f9d36bf515ded4d776fd223d7)]*
- Fix #1161 Empty Recipe Screen shows when all recipes in category are hidden *[commit by [@mezz](https://github.com/mezz) in [cb8ea93](https://github.com/CleanroomMC/HadEnoughItems/commit/cb8ea93f61efd0006def06303b1b7bb3f1798b98)]*
    *[Fixes issue #1161]*
- Fix in-game changes to blacklist and hidden ingredients *[commit by [@mezz](https://github.com/mezz) in [b8a4506](https://github.com/CleanroomMC/HadEnoughItems/commit/b8a4506f06922648cf77e760fbf3fd75e86b9d98)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.8.6...v4.9.0

## v4.8.6 - 2018-04-15

### Other

- Fix #1145 Blacklist not re-applying after Resource Reload *[commit by [@mezz](https://github.com/mezz) in [e694844](https://github.com/CleanroomMC/HadEnoughItems/commit/e694844d1d6e8153252f16f8a5d3f6877545e04c)]*
    *[Fixes issue #1145]*
- Fix resource reload listener in main menu *[commit by [@mezz](https://github.com/mezz) in [c03dfe9](https://github.com/CleanroomMC/HadEnoughItems/commit/c03dfe9dcdda2fc066881ac20e9fe795a95a9edd)]*
- Protect against wildcard items in the creative menu *[commit by [@mezz](https://github.com/mezz) in [71d90b3](https://github.com/CleanroomMC/HadEnoughItems/commit/71d90b3f4001b742d6886fee476e1cab361e1632)]*
- Show full recipe registry name on advanced tooltips for crafting recipes *[commit by [@mezz](https://github.com/mezz) in [83bb124](https://github.com/CleanroomMC/HadEnoughItems/commit/83bb12460b4a0881eb7937ead36919445ae1e8f2)]*
- Update README on Github *[commit by [@Greg-21](https://github.com/Greg-21) in [fb019d4](https://github.com/CleanroomMC/HadEnoughItems/commit/fb019d4c68e95baea6b6b97041c685c223f7031c)]*
- Fix #1095 remove maxSubtypes restriction for displaying items *[commit by [@mezz](https://github.com/mezz) in [d3727c0](https://github.com/CleanroomMC/HadEnoughItems/commit/d3727c0043de32d83977da1ed1945af9d45cb481)]*
    *[Fixes issue #1095]*
- Updated Ukrainian translation *[commit by [@pembem22](https://github.com/pembem22) in [b6f578a](https://github.com/CleanroomMC/HadEnoughItems/commit/b6f578ae2acc8c64eeb53962af67901d6c0be95a)]*
- Fix recipe lookups for enchanted books on servers *[commit by [@mezz](https://github.com/mezz) in [ff2d9de](https://github.com/CleanroomMC/HadEnoughItems/commit/ff2d9de6581b55f1288a660ead52cd60d7d6fe6b)]*
- Fix #1129 JEI responds to R and U keys when config gui is open *[commit by [@mezz](https://github.com/mezz) in [bd3754e](https://github.com/CleanroomMC/HadEnoughItems/commit/bd3754e46c1ce9f899b001a5b02960ddf0505d98)]*
    *[Fixes issue #1129]*
- Fix #1128 Prevent crashes when creating anvil recipes for broken Items *[commit by [@mezz](https://github.com/mezz) in [807b7c1](https://github.com/CleanroomMC/HadEnoughItems/commit/807b7c127555ca1e470e50d115f2090cb906d0db)]*
    *[Fixes issue #1128]*
- Create tr_tr.lang by RoCoKo & Emirhangg *[commit by [@RoCoKo](https://github.com/RoCoKo) in [cb9e461](https://github.com/CleanroomMC/HadEnoughItems/commit/cb9e4610a0a8aefa39d286694884c5d3c294b543)]*
- Use latest Forge getValuesCollection instead of getValues *[commit by [@josephcsible](https://github.com/josephcsible) in [a0aed6a](https://github.com/CleanroomMC/HadEnoughItems/commit/a0aed6a7c6cac9332f24221b720a4b11c321bffd)]*
- Depend on latest Forge version to allow JEI to crash properly *[commit by [@mezz](https://github.com/mezz) in [acd1c6d](https://github.com/CleanroomMC/HadEnoughItems/commit/acd1c6d3cd0cc4e2333aebf9271dc5f5b549833f)]*
- Fix crash with JEI Villagers and Primitive Mobs *[commit by [@mezz](https://github.com/mezz) in [ce6aac1](https://github.com/CleanroomMC/HadEnoughItems/commit/ce6aac12af057aaeefaf7e3e17a3726995b5daca)]*
- Improve zh_tw translation *[commit by [@hugoalh](https://github.com/hugoalh) in [e859c33](https://github.com/CleanroomMC/HadEnoughItems/commit/e859c33404aed65bff04ce70ab07f0d897773d76)]*
- Updated Russian translation *[commit by [@raspopov](https://github.com/raspopov) in [c6e8c12](https://github.com/CleanroomMC/HadEnoughItems/commit/c6e8c12e3da9d8fbb00487bfeb043dc6133057dc)]*
- Update Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [85ad016](https://github.com/CleanroomMC/HadEnoughItems/commit/85ad016b8d031cae09cc99d846fe2b28c5e9ac5c)]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [375c1cb](https://github.com/CleanroomMC/HadEnoughItems/commit/375c1cb1f30e1460d005da614f32d9eccd19323f)]*
- Add config for maximum width of the ingredient list *[commit by [@mezz](https://github.com/mezz) in [64b4e7b](https://github.com/CleanroomMC/HadEnoughItems/commit/64b4e7b8e5252c8824ca7e1d3338869abd0cb033)]*
- Fix Error Info for null fluids *[commit by [@mezz](https://github.com/mezz) in [a3ceb51](https://github.com/CleanroomMC/HadEnoughItems/commit/a3ceb5142d5c4e7ab056c47632dbdafbb7bae293)]*
- Boolean to ignore set restriction when transferring recipe items. *[commit by [@codetaylor](https://github.com/codetaylor) in [e9dae5c](https://github.com/CleanroomMC/HadEnoughItems/commit/e9dae5c0a3198fa35b6e21e1973422fd096280e3)]*
- Update pl_PL *[commit by [@Greg-21](https://github.com/Greg-21) in [f1f52c2](https://github.com/CleanroomMC/HadEnoughItems/commit/f1f52c275caabf899594d246b8e5a97254950d21)]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [2450926](https://github.com/CleanroomMC/HadEnoughItems/commit/2450926e13228a4257ca0073e12ee4cc6646456d)]*
- Update ja_jp.lang *[commit by [@CrafterKina](https://github.com/CrafterKina) in [e7cfe6e](https://github.com/CleanroomMC/HadEnoughItems/commit/e7cfe6e3da57829283ad747398d854d7b9a10270)]*
- Improve error message when a recipeHandler.getRecipeWrapper fails *[commit by [@mezz](https://github.com/mezz) in [4a676ae](https://github.com/CleanroomMC/HadEnoughItems/commit/4a676ae917af4b3815be8d3e0989c2d5a1b30a41)]*
- Update zh_cn.lang *[commit by [@Snownee](https://github.com/Snownee) in [5009f24](https://github.com/CleanroomMC/HadEnoughItems/commit/5009f241df4fd1871e7764d7aac759660369b706)]*
- Improve tooltip message when item can't be crafted in player inventory *[commit by [@mezz](https://github.com/mezz) in [cd06a22](https://github.com/CleanroomMC/HadEnoughItems/commit/cd06a223be5fca2fa930c44687a6bec4792a3d96)]*
- Fix #1077 packet handler issue with latest Forge (14.23.1.2574+) *[commit by [@mezz](https://github.com/mezz) in [5c2ab0d](https://github.com/CleanroomMC/HadEnoughItems/commit/5c2ab0d261b88d2e40ac9ce71f335e11b516d571)]*
    *[Fixes issue #1077]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [bb28133](https://github.com/CleanroomMC/HadEnoughItems/commit/bb28133b3645936823631f898b7fc6c7a54f3525)]*
- Fix #1066 Item Hiding Mode not working with mouse clicks *[commit by [@mezz](https://github.com/mezz) in [9a024e2](https://github.com/CleanroomMC/HadEnoughItems/commit/9a024e25c6415279399748a68b6ff49644344173)]*
    *[Fixes issue #1066]*
- Use ClientConnectedToServerEvent instead of EntityJoinWorldEvent *[commit by [@mezz](https://github.com/mezz) in [0099699](https://github.com/CleanroomMC/HadEnoughItems/commit/0099699e144c847107aad810a0bd0f682067240a)]*
- Check for disabled brewing recipes using a BrewingRecipeRegistry#hasOutput *[commit by [@kindlich](https://github.com/kindlich) in [570f499](https://github.com/CleanroomMC/HadEnoughItems/commit/570f4996bb6048fd5f86ed206b6f778a8519f547)]*

### First-time Contributors

- **[@pembem22](https://github.com/pembem22) made their first contribution!**
- **[@RoCoKo](https://github.com/RoCoKo) made their first contribution!**
- **[@josephcsible](https://github.com/josephcsible) made their first contribution!**
- **[@hugoalh](https://github.com/hugoalh) made their first contribution!**
- **[@codetaylor](https://github.com/codetaylor) made their first contribution!**
- **[@Snownee](https://github.com/Snownee) made their first contribution!**
- **[@kindlich](https://github.com/kindlich) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.8.5...v4.8.6

## v4.8.5 - 2017-12-03

### Other

- Close #953 Hide item from client if it doesn't exist in the server *[commit by [@mezz](https://github.com/mezz) in [de7f7c9](https://github.com/CleanroomMC/HadEnoughItems/commit/de7f7c9bcbf4f34920f35752ad4946dd190fa486)]*
    *[Fixes issue #953]*
- Only subscribe to ClientTickEvent when needed *[commit by [@mezz](https://github.com/mezz) in [c5ea39f](https://github.com/CleanroomMC/HadEnoughItems/commit/c5ea39fbfb065b914cb1bc594dddc06dc9423181)]*
- Update Polish translation *[commit by [@Greg-21](https://github.com/Greg-21) in [25ed3b8](https://github.com/CleanroomMC/HadEnoughItems/commit/25ed3b86150f2fcd33fa1fb6e45e49e3a5b9493d)]*
- Fix #1055 Crash when searching using OR(|) operator *[commit by [@mezz](https://github.com/mezz) in [e2351c9](https://github.com/CleanroomMC/HadEnoughItems/commit/e2351c981572d0abd0902cf89281d9e0dac11e8b)]*
    *[Fixes issue #1055]*

### First-time Contributors

- **[@Greg-21](https://github.com/Greg-21) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.8.4...v4.8.5

## v4.8.4 - 2017-11-26

### Other

- Cleanup *[commit by [@mezz](https://github.com/mezz) in [2e3c1b7](https://github.com/CleanroomMC/HadEnoughItems/commit/2e3c1b7deb52b4089ae52ece8a76539bbc8fb5cd)]*
- Prevent duplicate ingredients in the list when using an | (or) search *[commit by [@mezz](https://github.com/mezz) in [f04ac59](https://github.com/CleanroomMC/HadEnoughItems/commit/f04ac5960d5ba050183babc0879eaf37850cbfb0)]*
- Add support for GuiScreen and for dragging ghost items *[commit by [@mezz](https://github.com/mezz) in [d53e9e5](https://github.com/CleanroomMC/HadEnoughItems/commit/d53e9e5ea0f839e88a5ac76fdab9943f81a93e88)]*
- Updated Russian translation *[commit by [@raspopov](https://github.com/raspopov) in [d308937](https://github.com/CleanroomMC/HadEnoughItems/commit/d30893729e3bebd9d658c7595428f341421ad717)]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [c7760e1](https://github.com/CleanroomMC/HadEnoughItems/commit/c7760e1c5dc8b2963e9ecab9a33da9d6ca46cbf8)]*
- Improve detection of other mods that add mod names to tooltips *[commit by [@mezz](https://github.com/mezz) in [ca48415](https://github.com/CleanroomMC/HadEnoughItems/commit/ca4841574e1fdded27ea7ae049e7314737c410f8)]*
- Fix mouse-pickup when in the creative inventory gui *[commit by [@mezz](https://github.com/mezz) in [cd82bfe](https://github.com/CleanroomMC/HadEnoughItems/commit/cd82bfe69834bd8b45296a23454c7e49cd564ddf)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.8.3...v4.8.4

## v4.8.3 - 2017-11-23

### Other

- Close #1051 Use hotkeys to spawn to hotbar slots *[commit by [@mezz](https://github.com/mezz) in [99cd293](https://github.com/CleanroomMC/HadEnoughItems/commit/99cd293c279d240a6a6b2877ce3c5046d3ea7063)]*
    *[Fixes issue #1051]*
- Fix wrong type on new methods, fix IngredientSet.removeAll *[commit by [@mezz](https://github.com/mezz) in [e50e505](https://github.com/CleanroomMC/HadEnoughItems/commit/e50e505328a0fe6dc1939edac541067c2a376d5a)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.8.2...v4.8.3

## v4.8.2 - 2017-11-22

### Other

- Help performance for mods adding and removing items *[commit by [@mezz](https://github.com/mezz) in [be435cb](https://github.com/CleanroomMC/HadEnoughItems/commit/be435cbcbf6773b6fec6748ebb09614503e1300c)]*
- Fix #1050 Messages in "inventory" give mode always logs items as "air" *[commit by [@mezz](https://github.com/mezz) in [eb5d8ab](https://github.com/CleanroomMC/HadEnoughItems/commit/eb5d8ab97e32a2800e01c899e1ad69f293715379)]*
    *[Fixes issue #1050]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.8.1...v4.8.2

## v4.8.1 - 2017-11-21

### Other

- Version 4.8.1 *[commit by [@mezz](https://github.com/mezz) in [fabf1c6](https://github.com/CleanroomMC/HadEnoughItems/commit/fabf1c606bdca8ab9f15094f86e204a4b8bb092e)]*
- Cheat items to the mouse, like the creative menu. (with config option) *[commit by [@mezz](https://github.com/mezz) in [e0a4fae](https://github.com/CleanroomMC/HadEnoughItems/commit/e0a4fae562d0c0a040f1d42a13e96ccab640adff)]*
- Updated Russian translation *[commit by [@raspopov](https://github.com/raspopov) in [efaf359](https://github.com/CleanroomMC/HadEnoughItems/commit/efaf3597477a49d67621da32460dc0de322d2743)]*
- Close #749 Log better recipe information for broken recipes *[commit by [@mezz](https://github.com/mezz) in [ee125d5](https://github.com/CleanroomMC/HadEnoughItems/commit/ee125d5748ea098cde86c279777fcd4415046fb6)]*
    *[Fixes issue #749]*
- Add settings for probot-stale on github *[commit by [@mezz](https://github.com/mezz) in [97307f0](https://github.com/CleanroomMC/HadEnoughItems/commit/97307f0d693425666d9121aacc497dabe9cd6c38)]*
- Fix #1048 visual issue with JEI Description recipes for FluidStacks *[commit by [@mezz](https://github.com/mezz) in [9029917](https://github.com/CleanroomMC/HadEnoughItems/commit/90299178d1e7042965cfaf62a19a459d98d9f7d1)]*
    *[Fixes issue #1048]*
- Fix #1046 Can’t use mouse button for key bind *[commit by [@mezz](https://github.com/mezz) in [882449b](https://github.com/CleanroomMC/HadEnoughItems/commit/882449be058f031ca2725b83e126e7e894078145)]*
    *[Fixes issue #1046]*
- Fix #1038 Fix client crash when Minecraft language is null *[commit by [@mezz](https://github.com/mezz) in [5bac2c1](https://github.com/CleanroomMC/HadEnoughItems/commit/5bac2c13d61b34173e6e19f7fb2d2bf0c2181b87)]*
    *[Fixes issue #1038]*
- Throw exception if some JEI API methods are called from the wrong thread *[commit by [@mezz](https://github.com/mezz) in [c6e4329](https://github.com/CleanroomMC/HadEnoughItems/commit/c6e4329b8cf85df9c9a9719dc783a829f45e9e54)]*
- Fix #1037 Rendering issues with mods that reuse baked models for items *[commit by [@mezz](https://github.com/mezz) in [c7a3627](https://github.com/CleanroomMC/HadEnoughItems/commit/c7a3627a8c84825412f4c4e78fe57ecd24c489e2)]*
    *[Fixes issue #1037]*
- Fix #1037 Rendering issues with mods that reuse baked models for items *[commit by [@mezz](https://github.com/mezz) in [ec8743c](https://github.com/CleanroomMC/HadEnoughItems/commit/ec8743c90b3917306bc7fccb1b2e677be3742a8b)]*
    *[Fixes issue #1037]*
- Close #820 Exclude search words using - (minus) before a word *[commit by [@mezz](https://github.com/mezz) in [09cebb1](https://github.com/CleanroomMC/HadEnoughItems/commit/09cebb18a779e7a7e49e8ec0cc9e997ec07ad1b7)]*
    *[Fixes issue #820]*
- Fix duplicate items when they are added by a mod at runtime from the API *[commit by [@mezz](https://github.com/mezz) in [4937b44](https://github.com/CleanroomMC/HadEnoughItems/commit/4937b44c5d747600ae076b7c5f895bba2553ddf9)]*
- Use simpler Table and MultiMap instead of Guava's *[commit by [@mezz](https://github.com/mezz) in [48c6e11](https://github.com/CleanroomMC/HadEnoughItems/commit/48c6e1178460c957b1947ec5f5740f87e9cf5a5b)]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [da91b3f](https://github.com/CleanroomMC/HadEnoughItems/commit/da91b3f6a6968bac06024cf98acd43afda0b7a47)]*
- Add Discord badge to README on Github *[commit by [@mezz](https://github.com/mezz) in [8425f3f](https://github.com/CleanroomMC/HadEnoughItems/commit/8425f3ff607a8e64b6670c11177dc878de69831c)]*
- Fix a bug where recipes could be shown in the wrong category *[commit by [@mezz](https://github.com/mezz) in [5f6159e](https://github.com/CleanroomMC/HadEnoughItems/commit/5f6159e88d05d573ea2be1ac898f5080123134ef)]*
- Update zh_cn.lang *[commit by [@3TUSK](https://github.com/3TUSK) in [0f156cd](https://github.com/CleanroomMC/HadEnoughItems/commit/0f156cdf54d8950a275d5c59030ed077529c1015)]*
- Fix ability to hide recipes from the API *[commit by [@mezz](https://github.com/mezz) in [14714b2](https://github.com/CleanroomMC/HadEnoughItems/commit/14714b2181471d5d95c6d84b8e176c7e128ec5c1)]*
- Fix #1011 Fluid itemstacks are not visible *[commit by [@mezz](https://github.com/mezz) in [65b0089](https://github.com/CleanroomMC/HadEnoughItems/commit/65b00897b2ecf2b445fdf57cc0a788d5e3801313)]*
    *[Fixes issue #1011]*

### First-time Contributors

- **[@raspopov](https://github.com/raspopov) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.8.0...v4.8.1

## v4.8.0 - 2017-10-03

### Other

- Use new Forge item.getCreatorModId feature *[commit by [@mezz](https://github.com/mezz) in [0f4c4a5](https://github.com/CleanroomMC/HadEnoughItems/commit/0f4c4a50d2a0305a3172a7bd2ee812b89a7ba834)]*
- Improve item rendering optimizations *[commit by [@mezz](https://github.com/mezz) in [4f82726](https://github.com/CleanroomMC/HadEnoughItems/commit/4f82726ab72e35baa250227c98172665fd17c6ee)]*
- Fix #999 Improve mod name tooltip detection *[commit by [@mezz](https://github.com/mezz) in [ccecfae](https://github.com/CleanroomMC/HadEnoughItems/commit/ccecfae2449f71b82e9332a3cc62efe22248a6b9)]*
    *[Fixes issue #999]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.7.11...v4.8.0

## v4.7.11 - 2017-09-24

### Other

- Add ISlowRenderItem to let advanced mods skip JEI's render optimizations *[commit by [@mezz](https://github.com/mezz) in [8a8c254](https://github.com/CleanroomMC/HadEnoughItems/commit/8a8c25448c126decefe8f12f65fc88cae94d4012)]*
- Improve rendering performance of ItemStacks in ingredient list *[commit by [@mezz](https://github.com/mezz) in [782ba8c](https://github.com/CleanroomMC/HadEnoughItems/commit/782ba8cca6b0e8f20c60474606df3c09685b5dd8)]*
- Fix missing mod name on tooltip for non-ItemStack ingredients *[commit by [@mezz](https://github.com/mezz) in [6763587](https://github.com/CleanroomMC/HadEnoughItems/commit/6763587ba40e375a9c541302b6bf04abeba34638)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.7.10...v4.7.11

## v4.7.10 - 2017-09-21

### Other

- Close #964 Move crafting recipe info to the output item's tooltip *[commit by [@mezz](https://github.com/mezz) in [96768b3](https://github.com/CleanroomMC/HadEnoughItems/commit/96768b3904de4a335dd6fa168e12241e6fd1ee67)]*
    *[Fixes issue #964]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.7.9...v4.7.10

## v4.7.9 - 2017-09-19

### Other

- Update for 1.12.2 *[commit by [@mezz](https://github.com/mezz) in [a339af3](https://github.com/CleanroomMC/HadEnoughItems/commit/a339af3fceb142be5398ef856f81e3c89413349e)]*
- Fix #932 Make mod name tooltip format match with other mods that add it *[commit by [@mezz](https://github.com/mezz) in [7f4160e](https://github.com/CleanroomMC/HadEnoughItems/commit/7f4160ed969fad85e8c4a14809c66402c51592b2)]*
    *[Fixes issue #932]*
- Improve startup logging *[commit by [@mezz](https://github.com/mezz) in [cfb1f1d](https://github.com/CleanroomMC/HadEnoughItems/commit/cfb1f1d2911d1d2fbb0be14f616ca51526a759ba)]*
- Fix showing multiple category tabs for mods using IRecipeRegistryPlugin *[commit by [@mezz](https://github.com/mezz) in [aa9288d](https://github.com/CleanroomMC/HadEnoughItems/commit/aa9288d4f4848ea819157c3f2d0cc3aad855cfc9)]*
- Fix #988 Stop showing oredict recipes when an ingredient isn't available *[commit by [@mezz](https://github.com/mezz) in [91dcb11](https://github.com/CleanroomMC/HadEnoughItems/commit/91dcb11df5ae0009d1601dc9e5888a1297a9ea38)]*
    *[Fixes issue #988]*
- Fix division by 0 crash from invalid fuels in the fuel registry. *[commit by [@mezz](https://github.com/mezz) in [cbb2ee5](https://github.com/CleanroomMC/HadEnoughItems/commit/cbb2ee5f04cead94c3883b74c4f969526ec75411)]*
- Clarify API for ISubtypeInterpreter *[commit by [@mezz](https://github.com/mezz) in [251bd0a](https://github.com/CleanroomMC/HadEnoughItems/commit/251bd0a62883c3a0a3fdf264e163665c719fdf72)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.7.7...v4.7.9

## v4.7.7 - 2017-08-25

### Other

- Add API to hide and unhide recipes *[commit by [@mezz](https://github.com/mezz) in [64e9f32](https://github.com/CleanroomMC/HadEnoughItems/commit/64e9f321bf0297f4101105ce526b2567b698b1b7)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.7.6...v4.7.7

## v4.7.6 - 2017-08-24

### Other

- Close #981 API request: get recipe category in recipe layout *[commit by [@mezz](https://github.com/mezz) in [af02d15](https://github.com/CleanroomMC/HadEnoughItems/commit/af02d15f4f78b210ac1175b6110cad5261072cbb)]*
    *[Fixes issue #981]*
- Allow recipe categories to return the ModID or Mod Name for the tooltip *[commit by [@mezz](https://github.com/mezz) in [b3c73f5](https://github.com/CleanroomMC/HadEnoughItems/commit/b3c73f5ead10e81084232ca89e190229272bc286)]*
- Update dependencies, add explicit support for 1.12.1 *[commit by [@mezz](https://github.com/mezz) in [e1a1524](https://github.com/CleanroomMC/HadEnoughItems/commit/e1a1524c9cd9ce17f847be468dcd58950fa10f9f)]*
- Cleanup *[commit by [@mezz](https://github.com/mezz) in [6bce08e](https://github.com/CleanroomMC/HadEnoughItems/commit/6bce08ef068fc0d7ce80ef07512caf85ccd4cab4)]*
- Fix crash when removing ingredients at runtime *[commit by [@mezz](https://github.com/mezz) in [078ce5e](https://github.com/CleanroomMC/HadEnoughItems/commit/078ce5e9477af5bd6cf967c854dc2dcf1f9812be)]*
- FIx minor GL issue with fluid rendering while holding an item *[commit by [@mezz](https://github.com/mezz) in [79fb73d](https://github.com/CleanroomMC/HadEnoughItems/commit/79fb73d0daa0c556a48f6e2c6807ee3e6c3c6105)]*
- Fix item hiding mode so it updates hidden item in-game *[commit by [@mezz](https://github.com/mezz) in [390e6ab](https://github.com/CleanroomMC/HadEnoughItems/commit/390e6abd431de9f981ac46a240f2f26c76f759f6)]*
- Remove ingredient lookup memory *[commit by [@mezz](https://github.com/mezz) in [73f98c7](https://github.com/CleanroomMC/HadEnoughItems/commit/73f98c74604050d0a1a907630386fb06893e1013)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.7.5...v4.7.6

## v4.7.5 - 2017-08-07

### Other

- Version 4.7.5 *[commit by [@mezz](https://github.com/mezz) in [8c5bcb4](https://github.com/CleanroomMC/HadEnoughItems/commit/8c5bcb4ea2f7856cd9764ad8d9aa4ecb2d9bddb6)]*
- Fix ingredients with subtypes missing from the ingredient list *[commit by [@mezz](https://github.com/mezz) in [6a74708](https://github.com/CleanroomMC/HadEnoughItems/commit/6a7470899ffe625d47b943bb094da369624bd47c)]*
- Fix scrolling the item list when mouse is in the gaps between elements *[commit by [@mezz](https://github.com/mezz) in [9fd1680](https://github.com/CleanroomMC/HadEnoughItems/commit/9fd168037c508d69354e9a8576758490346eb06f)]*
- Fix some minor OpenGL rendering issues *[commit by [@mezz](https://github.com/mezz) in [99e6a96](https://github.com/CleanroomMC/HadEnoughItems/commit/99e6a965c28de7b90067396eaf5f5ac127c37adf)]*
- Fix filter text appears blank until the filter box is selected *[commit by [@mezz](https://github.com/mezz) in [6fb57a2](https://github.com/CleanroomMC/HadEnoughItems/commit/6fb57a276e6ad9cfe4cb56aab2a8cf9dce4bc1e9)]*
- Fix #967 Fix graphical issues with recipe animations *[commit by [@mezz](https://github.com/mezz) in [a828497](https://github.com/CleanroomMC/HadEnoughItems/commit/a8284971f4eb89ae036fca72db3b5b0fba24ad21)]*
    *[Fixes issue #967]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.7.4...v4.7.5

## v4.7.4 - 2017-07-30

### Other

- Added separate overlay draw call to IRecipeLayoutDrawable *[commit by [@mezz](https://github.com/mezz) in [3452328](https://github.com/CleanroomMC/HadEnoughItems/commit/345232838313cfd034112dc3649bc47a5eb06b76)]*
- Fix #963 Filter curser always jumps to the end when you type *[commit by [@mezz](https://github.com/mezz) in [70c1b04](https://github.com/CleanroomMC/HadEnoughItems/commit/70c1b0480ba14bc43b25375111414714bb16c8cf)]*
    *[Fixes issue #963]*
- Add logs for some unhandled cases *[commit by [@mezz](https://github.com/mezz) in [87ced4c](https://github.com/CleanroomMC/HadEnoughItems/commit/87ced4cf26212b098ab2f770cce3c81c992a996f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.7.3...v4.7.4

## v4.7.3 - 2017-07-29

### Other

- Deprecate adding and removing at runtime, MC1.12 does not support it *[commit by [@mezz](https://github.com/mezz) in [3c2c307](https://github.com/CleanroomMC/HadEnoughItems/commit/3c2c30797b2f8e28669ac89a6c5a711b69835ed3)]*
- Fix recipe transfer tooltip not updating when the language changes *[commit by [@mezz](https://github.com/mezz) in [f71dd44](https://github.com/CleanroomMC/HadEnoughItems/commit/f71dd447b30d00c62339ef8f4a71f26e5f406d20)]*
- Fix #309 Use default textures instead of vanilla's with a texture pack applied *[commit by [@mezz](https://github.com/mezz) in [2a4778a](https://github.com/CleanroomMC/HadEnoughItems/commit/2a4778a969d91481634a5549150c34997a526d2b)]*
    *[Fixes issue #309]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.7.2...v4.7.3

## v4.7.2 - 2017-07-15

### Other

- Cleanup *[commit by [@mezz](https://github.com/mezz) in [a08d5a0](https://github.com/CleanroomMC/HadEnoughItems/commit/a08d5a0b3e5491408bfd13751b7f93eedddaf8fd)]*
- Use new FluidUtil method for getting universal buckets *[commit by [@mezz](https://github.com/mezz) in [c84422d](https://github.com/CleanroomMC/HadEnoughItems/commit/c84422dab0ca2d5dfc138ed550fea42a8f380175)]*
- Update Forge and MCP *[commit by [@mezz](https://github.com/mezz) in [6e81073](https://github.com/CleanroomMC/HadEnoughItems/commit/6e810731ee93930470a254a694015a31a6d2a479)]*
- Fix #934 Crash when looking up ingredients in ExU2 Indexer *[commit by [@mezz](https://github.com/mezz) in [4294abe](https://github.com/CleanroomMC/HadEnoughItems/commit/4294abe901b3edf9fefc3dfe92d312fe1cd78c55)]*
    *[Fixes issue #934]*
- Load tooltips early again, since vanilla does it in 1.12 *[commit by [@mezz](https://github.com/mezz) in [c321ae4](https://github.com/CleanroomMC/HadEnoughItems/commit/c321ae4ea6ad2d6153225b75d2cbe3366db810fe)]*
- Only show the recipe's name if advanced tooltips are on or shift is held *[commit by [@mezz](https://github.com/mezz) in [c713f58](https://github.com/CleanroomMC/HadEnoughItems/commit/c713f58a861313d14a64744824a4f31b592b139c)]*
- Improve placement of the recipe info icon *[commit by [@mezz](https://github.com/mezz) in [0458878](https://github.com/CleanroomMC/HadEnoughItems/commit/0458878bd64627897722ed033fcb453b63f37c5d)]*
- Add info icon to show which mod added a crafting table recipe *[commit by [@mezz](https://github.com/mezz) in [8374fe3](https://github.com/CleanroomMC/HadEnoughItems/commit/8374fe39590cab6ec0f2c868cdad7bdb59e3b877)]*
- Update Forge and MCP *[commit by [@mezz](https://github.com/mezz) in [3988b42](https://github.com/CleanroomMC/HadEnoughItems/commit/3988b428704ca24246a675291ea70234ef10cc46)]*
- Update gradle to 4.0 *[commit by [@mezz](https://github.com/mezz) in [ca957e1](https://github.com/CleanroomMC/HadEnoughItems/commit/ca957e1d880d4979099180b254c07997dac88f98)]*
- Fix next/previous page localization *[commit by [@mezz](https://github.com/mezz) in [df25ff8](https://github.com/CleanroomMC/HadEnoughItems/commit/df25ff8222b1ca2eb776cae98156c5e01722a957)]*
- Update ja_jp.lang *[commit by [@CrafterKina](https://github.com/CrafterKina) in [c0d2a5e](https://github.com/CleanroomMC/HadEnoughItems/commit/c0d2a5e3a4d4f70e7f5af3bdae731fbc04e8bac1)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.7.1...v4.7.2

## v4.7.1 - 2017-06-30

### Other

- Update Forge and MCP *[commit by [@mezz](https://github.com/mezz) in [6431332](https://github.com/CleanroomMC/HadEnoughItems/commit/643133267e8aa02a300b21818d7b5878c56f2d18)]*
- Fix rendering by guis that do not draw the default background FIx #914 *[commit by [@mezz](https://github.com/mezz) in [63d973e](https://github.com/CleanroomMC/HadEnoughItems/commit/63d973e1bc689b54b01a7665faf9cf54706d4f69)]*
    *[Fixes issue #914]*
- Update Forge and MCP *[commit by [@mezz](https://github.com/mezz) in [7550910](https://github.com/CleanroomMC/HadEnoughItems/commit/7550910c4f48d9c99f8c948278915b50d3bd11ce)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.7.0...v4.7.1

## v4.7.0 - 2017-06-24

### Other

- Update for Forge registry change *[commit by [@mezz](https://github.com/mezz) in [aab5438](https://github.com/CleanroomMC/HadEnoughItems/commit/aab5438e27482807fea0328a7ec52de1e8996b4c)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.6.0...v4.7.0

## v4.6.0 - 2017-06-24

### Other

- Do not auto-blacklist broken ingredients *[commit by [@mezz](https://github.com/mezz) in [caaa47b](https://github.com/CleanroomMC/HadEnoughItems/commit/caaa47bdafef33256c5c1419e57fbe1d5311cdb4)]*
- Fix displaying items that have no creative tabs *[commit by [@mezz](https://github.com/mezz) in [b0c1b84](https://github.com/CleanroomMC/HadEnoughItems/commit/b0c1b843d8ca7735ea2d975712ba9b6bb71216ce)]*
- Update Forge and MCP *[commit by [@mezz](https://github.com/mezz) in [ce3eb90](https://github.com/CleanroomMC/HadEnoughItems/commit/ce3eb90c942c5d9eb6110a065c634981f6b2efa9)]*
- Update cursegradle plugin *[commit by [@mezz](https://github.com/mezz) in [0d136ff](https://github.com/CleanroomMC/HadEnoughItems/commit/0d136ffced9c6a0f9cc89aeaa7363eaa183db7b2)]*
- Fix #905 Crashes on crafting recipes with no ingredients *[commit by [@mezz](https://github.com/mezz) in [b4303a7](https://github.com/CleanroomMC/HadEnoughItems/commit/b4303a7fc5459272747873a3b8b3893582705bcf)]*
    *[Fixes issue #905]*
- Fix #895, re-add support for oredict strings for IStackHelper functions *[commit by [@mezz](https://github.com/mezz) in [ee8a477](https://github.com/CleanroomMC/HadEnoughItems/commit/ee8a477b6e6e50df30f51380e07cb35565eda13e)]*
    *[Fixes issue #895]*
- Update to latest Forge *[commit by [@mezz](https://github.com/mezz) in [9530982](https://github.com/CleanroomMC/HadEnoughItems/commit/95309820b8bdd658cd6d5869a1d514663285fb84)]*
- Revert "Skip over broken creative tabs". Fix #894 *[commit by [@mezz](https://github.com/mezz) in [f48dbb8](https://github.com/CleanroomMC/HadEnoughItems/commit/f48dbb8fcbb2b103bb2611d2cf2311c7ee645232)]*
    *[Fixes issue #894]*
- Increase the default value for maxSubtypes from 100 to 300 *[commit by [@mezz](https://github.com/mezz) in [e67698b](https://github.com/CleanroomMC/HadEnoughItems/commit/e67698bcf6cbd70b912fa17e8c25abf4c46b6adc)]*
- Clean up imports *[commit by [@mezz](https://github.com/mezz) in [73a3c70](https://github.com/CleanroomMC/HadEnoughItems/commit/73a3c7046b4aeea83ab43b34c0f5268e52ff6683)]*
- Clean up crafting recipe wrappers *[commit by [@mezz](https://github.com/mezz) in [4a762a5](https://github.com/CleanroomMC/HadEnoughItems/commit/4a762a5f21fcd2d4223f6701913e2ba0c468bd66)]*
- Fix up CraftingRecipeChecker *[commit by [@mezz](https://github.com/mezz) in [a63839c](https://github.com/CleanroomMC/HadEnoughItems/commit/a63839cc0f4f405db21eec5250a83173893cfd5e)]*
- Use default methods for the API where appropriate *[commit by [@mezz](https://github.com/mezz) in [5952da1](https://github.com/CleanroomMC/HadEnoughItems/commit/5952da16e4d4730b808d21c8a3c48a357cdae8ca)]*
- Fix default implementations of IIngredientRenderer.getTooltip *[commit by [@mezz](https://github.com/mezz) in [2746a1c](https://github.com/CleanroomMC/HadEnoughItems/commit/2746a1c49d3e1d80ca2ba841b5113f861635d6f2)]*
- Refactor logging *[commit by [@mezz](https://github.com/mezz) in [ce936ba](https://github.com/CleanroomMC/HadEnoughItems/commit/ce936bab57420534b7e07d0c5132ed27ed08742b)]*
- Skip over broken creative tabs *[commit by [@mezz](https://github.com/mezz) in [e2ac768](https://github.com/CleanroomMC/HadEnoughItems/commit/e2ac7687212fb961347ca07cd1e943a31d97c523)]*
- Rely on new vanilla inventory behavior instead of #690 *[commit by [@mezz](https://github.com/mezz) in [db705dd](https://github.com/CleanroomMC/HadEnoughItems/commit/db705ddf880a8e7c0245cace554feb618ae1a2d6)]*
- Clean up using Java 8 features *[commit by [@mezz](https://github.com/mezz) in [59c0ca3](https://github.com/CleanroomMC/HadEnoughItems/commit/59c0ca35599149cd57955568734f7f82f6ac4f8f)]*
- First 1.12 update with real Forge *[commit by [@mezz](https://github.com/mezz) in [a9266d8](https://github.com/CleanroomMC/HadEnoughItems/commit/a9266d84a120cc27a388000079fb6f83f980d5c0)]*
- Initial compile on 1.12 *[commit by [@mezz](https://github.com/mezz) in [542b2b3](https://github.com/CleanroomMC/HadEnoughItems/commit/542b2b3af0d24a4d7cc03f162db8095afe49b328)]*
- Minor cleanup *[commit by [@mezz](https://github.com/mezz) in [8f994e6](https://github.com/CleanroomMC/HadEnoughItems/commit/8f994e6560c28a31c8906d76d740708316bbb202)]*
- Fix ingredientFilter#setFilterText *[commit by [@mezz](https://github.com/mezz) in [f27d81c](https://github.com/CleanroomMC/HadEnoughItems/commit/f27d81c110692d66010b17b04a64a4bad7b2a1c5)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.5.0...v4.6.0

## v4.5.0 - 2017-06-07

### Other

- Organize API better, use more general ingredients instead of ItemStack *[commit by [@mezz](https://github.com/mezz) in [19f6086](https://github.com/CleanroomMC/HadEnoughItems/commit/19f6086722b86b7e54e84f0e6c1c44e37ad30592)]*
- Hide maxSubtypes from the in-game config gui (it requries a restart) *[commit by [@mezz](https://github.com/mezz) in [cf7c945](https://github.com/CleanroomMC/HadEnoughItems/commit/cf7c945c09ea4caa214052eb28169b09aa310caa)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.4.1...v4.5.0

## v4.4.1 - 2017-06-04

### Other

- Version 4.4.1 *[commit by [@mezz](https://github.com/mezz) in [d7b3090](https://github.com/CleanroomMC/HadEnoughItems/commit/d7b30905827265ce01f1a731d57b9b07431bb20d)]*
- Block items with too many subtypes from being added to the item list *[commit by [@mezz](https://github.com/mezz) in [96b66f6](https://github.com/CleanroomMC/HadEnoughItems/commit/96b66f6788f464fd77445a38166e6a1ad722d9ff)]*
- Cache tooltips to file *[commit by [@mezz](https://github.com/mezz) in [12c41c5](https://github.com/CleanroomMC/HadEnoughItems/commit/12c41c5ce957b5ccd6f794e2c30487c9a33c8dfd)]*
- Add back the progress bars for adding and indexing ingredients *[commit by [@mezz](https://github.com/mezz) in [e1abfba](https://github.com/CleanroomMC/HadEnoughItems/commit/e1abfbae7bceb1597b00c344f405a7ad01f89629)]*
- Use the game's locale for toLowercase where needed *[commit by [@mezz](https://github.com/mezz) in [6106e11](https://github.com/CleanroomMC/HadEnoughItems/commit/6106e11019c1ac9c094c8797c9d79a2ad77caf1b)]*
- Remove broken recipe layouts instead of displaying a blank one. *[commit by [@mezz](https://github.com/mezz) in [877b294](https://github.com/CleanroomMC/HadEnoughItems/commit/877b2946efcddfc04d69430eb8df7d9f86d49c2e)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.4.0...v4.4.1

## v4.4.0 - 2017-06-02

### Other

- Refactor ingredient list search. *[commit by [@mezz](https://github.com/mezz) in [a8306ab](https://github.com/CleanroomMC/HadEnoughItems/commit/a8306ab894ded0665d7acb464cd1465aa4eb995c)]*
    *[Fixes issue #785]*
    *[Fixes issue #843]*
    *[Fixes issue #828]*
- Made unique identifiers care more about wildcard metadata *[commit by [@GoryMoon](https://github.com/GoryMoon) in [ee29c99](https://github.com/CleanroomMC/HadEnoughItems/commit/ee29c99f83ccbe9d935ce01a36c0626824b6fb63)]*
- Fix #870 Config loading crash *[commit by [@mezz](https://github.com/mezz) in [0cbc686](https://github.com/CleanroomMC/HadEnoughItems/commit/0cbc686826d8574eaff3769ba3b0fc88a644b7d8)]*
    *[Fixes issue #870]*
- Fix #863 Crash when looking through recipes (tooltips) *[commit by [@mezz](https://github.com/mezz) in [c77d091](https://github.com/CleanroomMC/HadEnoughItems/commit/c77d0916b8def18549540b449fae3970ba6d63cf)]*
    *[Fixes issue #863]*
- Further reduce memory pressure during startup *[commit by [@mezz](https://github.com/mezz) in [df18cc0](https://github.com/CleanroomMC/HadEnoughItems/commit/df18cc034aa492add79621d5b703730588a69b7a)]*
- Fix tooltip searching *[commit by [@mezz](https://github.com/mezz) in [7de3091](https://github.com/CleanroomMC/HadEnoughItems/commit/7de30918384d165d9e41dc70a011d96892758f4a)]*
- Auto-reformat code *[commit by [@mezz](https://github.com/mezz) in [1ed2666](https://github.com/CleanroomMC/HadEnoughItems/commit/1ed26665a681ec505cfbe87852e9f50ef1aee8a5)]*
- Move legacy API handling to LegacyUtil *[commit by [@mezz](https://github.com/mezz) in [43f11c5](https://github.com/CleanroomMC/HadEnoughItems/commit/43f11c5773296fba8f72e538f23b0dcc2004ae0c)]*
- Reduce memory pressure during startup *[commit by [@mezz](https://github.com/mezz) in [65de179](https://github.com/CleanroomMC/HadEnoughItems/commit/65de179af12d038f5826ee007769c32491d44f15)]*
- Automatically config-blacklist broken ingredients when detected *[commit by [@mezz](https://github.com/mezz) in [3b25ed3](https://github.com/CleanroomMC/HadEnoughItems/commit/3b25ed3b917ccfad4a00cb9ad2d6b8d140db3b11)]*
- Add finer startup time logging *[commit by [@mezz](https://github.com/mezz) in [ace23d5](https://github.com/CleanroomMC/HadEnoughItems/commit/ace23d572f366b1a300154cec2a6a94030bb12a2)]*
- Lower required Forge to stop reports from people with recommended forge *[commit by [@mezz](https://github.com/mezz) in [bf4161c](https://github.com/CleanroomMC/HadEnoughItems/commit/bf4161c847beabddd5d2d5fbf68d0046661ee513)]*

### First-time Contributors

- **[@GoryMoon](https://github.com/GoryMoon) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.3.5...v4.4.0

## v4.3.5 - 2017-05-10

### Other

- Fix #855 add method removeIngredientsAtRuntime *[commit by [@mezz](https://github.com/mezz) in [5b4d0d3](https://github.com/CleanroomMC/HadEnoughItems/commit/5b4d0d32202cc7b2d88310be30d28d41049a6c81)]*
    *[Fixes issue #855]*
- #842 avoid loops in potion steps calculation *[commit by [@mezz](https://github.com/mezz) in [a8a74bb](https://github.com/CleanroomMC/HadEnoughItems/commit/a8a74bb7821507dffa6cb48432d7ddc895713d03)]*
- Improve null checks *[commit by [@mezz](https://github.com/mezz) in [3d48c60](https://github.com/CleanroomMC/HadEnoughItems/commit/3d48c60e88ae358445d7a784af2aa13d70722219)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.3.4...v4.3.5

## v4.3.4 - 2017-05-03

### Other

- Add method to create brewing recipes #834 *[commit by [@mezz](https://github.com/mezz) in [bc2877f](https://github.com/CleanroomMC/HadEnoughItems/commit/bc2877f65a80a5ee15b35dafc9eb01d1689315dd)]*
- Fix #837 search text is always lowercase *[commit by [@mezz](https://github.com/mezz) in [13964bf](https://github.com/CleanroomMC/HadEnoughItems/commit/13964bf213917b72cc456c4d4c4492391f34bb60)]*
    *[Fixes issue #837]*
- Update MCP mappings *[commit by [@mezz](https://github.com/mezz) in [4cfa615](https://github.com/CleanroomMC/HadEnoughItems/commit/4cfa615988d40ce4c4f60b54abc6c0e424da115f)]*
- Fix IRecipeRegistry#removeRecipe #833 *[commit by [@mezz](https://github.com/mezz) in [48fea48](https://github.com/CleanroomMC/HadEnoughItems/commit/48fea48ed107f055f2f8196d0ba3a2de33187a4f)]*
- Add more log info to LinkageError exceptions during item rendering *[commit by [@mezz](https://github.com/mezz) in [ce0f2e9](https://github.com/CleanroomMC/HadEnoughItems/commit/ce0f2e93c57c5bc804a6c9e65e68ab3b95a1f911)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.3.3...v4.3.4

## v4.3.3 - 2017-04-19

### Other

- [API] Add methods to create smelting and anvil recipes *[commit by [@Mohron](https://github.com/Mohron) in [acd6390](https://github.com/CleanroomMC/HadEnoughItems/commit/acd6390e91c196e96942bcfa5ef4f98996164a37)]*
- Loosen the restriction on adding an empty collection of recipes to JEI *[commit by [@mezz](https://github.com/mezz) in [57261d0](https://github.com/CleanroomMC/HadEnoughItems/commit/57261d0c2c4333bf309557a0fac5e8fe57e4cac4)]*
- Fix #817 JEI can't be enabled if it was disabled when the game started *[commit by [@mezz](https://github.com/mezz) in [a9b9043](https://github.com/CleanroomMC/HadEnoughItems/commit/a9b9043478c3e650edd9fa89947808d881fa022a)]*
    *[Fixes issue #817]*
- Fix ingredient history going to a blank page if a mod is removed *[commit by [@mezz](https://github.com/mezz) in [ce2b686](https://github.com/CleanroomMC/HadEnoughItems/commit/ce2b6867d29250aeeed3522b2548d7c795457b4c)]*
- Update required Forge to 13.20.0.2282 to fix loading screen lag *[commit by [@mezz](https://github.com/mezz) in [6e112f5](https://github.com/CleanroomMC/HadEnoughItems/commit/6e112f5a5cb1ae0882405654eeeb9db9cbb470b9)]*
- Update zh_TW *[commit by [@NatsuArashi](https://github.com/NatsuArashi) in [54d14c5](https://github.com/CleanroomMC/HadEnoughItems/commit/54d14c583ca0dc316164c8a23abd2f8cb90f3c64)]*
- Fix #810 JEI SessionData not updating when connecting to vanilla server *[commit by [@mezz](https://github.com/mezz) in [5689fa1](https://github.com/CleanroomMC/HadEnoughItems/commit/5689fa1392e70d6d0bfb5f6fda24f8afab939d41)]*
    *[Fixes issue #810]*
- Prefer using /give when possible on vanilla servers *[commit by [@mezz](https://github.com/mezz) in [5a24782](https://github.com/CleanroomMC/HadEnoughItems/commit/5a24782c09f42350223928071f24cf34745d4ea8)]*
- Support Creative Inventory Action on vanilla servers Close #343 *[commit by [@way2muchnoise](https://github.com/way2muchnoise) in [c5bb5cd](https://github.com/CleanroomMC/HadEnoughItems/commit/c5bb5cd9afa09049330a6d27d6bb499e3c057c9a)]*
    *[Fixes issue #343]*

### First-time Contributors

- **[@Mohron](https://github.com/Mohron) made their first contribution!**
- **[@NatsuArashi](https://github.com/NatsuArashi) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.3.2...v4.3.3

## v4.3.2 - 2017-04-12

### Other

- Add search filter for resource ids, Implements #202 *[commit by [@way2muchnoise](https://github.com/way2muchnoise) in [0bf2114](https://github.com/CleanroomMC/HadEnoughItems/commit/0bf211457fdf27ff53cb0df8bfe1c6e57afd93df)]*
- Use page up and page down to scroll pages Close #200 *[commit by [@way2muchnoise](https://github.com/way2muchnoise) in [3dd91ee](https://github.com/CleanroomMC/HadEnoughItems/commit/3dd91eeea3a07c3cc47b7c1be5de9ba98425976e), issue by [@Goldenlion5648](https://github.com/Goldenlion5648)]*
- Fix #797 Recipe transfer tooltip can be drawn under other elements *[commit by [@mezz](https://github.com/mezz) in [e5b303e](https://github.com/CleanroomMC/HadEnoughItems/commit/e5b303eade83aa16788df8041485a401ab888f13)]*
    *[Fixes issue #797]*
- Fix #795 Crash on dedicated server at startup *[commit by [@mezz](https://github.com/mezz) in [db1c229](https://github.com/CleanroomMC/HadEnoughItems/commit/db1c229480015ec32f2b652e8706848a01a8bf0a)]*
    *[Fixes issue #795]*
- Fix getRecipeWrapper to use existing ones when they already exist *[commit by [@mezz](https://github.com/mezz) in [5a7fb81](https://github.com/CleanroomMC/HadEnoughItems/commit/5a7fb815940cb10807439049850aa00178fe6c63)]*
- Create crash report instead of logging severe render errors *[commit by [@mezz](https://github.com/mezz) in [6df7b39](https://github.com/CleanroomMC/HadEnoughItems/commit/6df7b39fb39638e88cfcbe4e916b9fdc78b1fb17)]*
- Fix #792 keyboard inputs are broken after window resize *[commit by [@mezz](https://github.com/mezz) in [1e0b821](https://github.com/CleanroomMC/HadEnoughItems/commit/1e0b82115edffebacfec531a3a947933546bbf8a)]*
    *[Fixes issue #792]*
- #791 Catch and log LinkageErrors from plugin initialization *[commit by [@mezz](https://github.com/mezz) in [3799be1](https://github.com/CleanroomMC/HadEnoughItems/commit/3799be1d593bcacf4fbe61127ac5a86cdc7b88d0)]*
- Color small button icons to match the ones on large buttons *[commit by [@mezz](https://github.com/mezz) in [f1b53f1](https://github.com/CleanroomMC/HadEnoughItems/commit/f1b53f107b527e31622938f76862d2b897b78ab8)]*

### First-time Contributors

- **[@way2muchnoise](https://github.com/way2muchnoise) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.3.1...v4.3.2

## v4.3.1 - 2017-04-04

### Other

- Add method for setting an ingredient background drawable *[commit by [@mezz](https://github.com/mezz) in [40cea5e](https://github.com/CleanroomMC/HadEnoughItems/commit/40cea5e7652964f0cdb05be3a4669212d00a2581)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.3.0...v4.3.1

## v4.3.0 - 2017-04-03

### Other

- Deprecate IRecipeHandler, fix methods for handling recipes by category *[commit by [@mezz](https://github.com/mezz) in [97b047d](https://github.com/CleanroomMC/HadEnoughItems/commit/97b047d7b61aa805c900ec5aa7ba464a0bbbcde5)]*
- Fix gui key handling bug introduced in refactor *[commit by [@mezz](https://github.com/mezz) in [62c2034](https://github.com/CleanroomMC/HadEnoughItems/commit/62c2034f5c72c440b2d8ab28e1cea824d829fbdf)]*
- Move JEI API into separate source set *[commit by [@mezz](https://github.com/mezz) in [0359a11](https://github.com/CleanroomMC/HadEnoughItems/commit/0359a11820e86171eb63bf7ee1986da0e711c053)]*
- Reorganize project structure *[commit by [@mezz](https://github.com/mezz) in [b4aac3a](https://github.com/CleanroomMC/HadEnoughItems/commit/b4aac3a8ae5d0c4642b10698683bdfbe4d6501c4)]*
- Refactor Ingredient List to allow multiple modes *[commit by [@mezz](https://github.com/mezz) in [a48fb4b](https://github.com/CleanroomMC/HadEnoughItems/commit/a48fb4b3e99228b2fbdfd299f83ba3c1ff2298d9)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.2.11...v4.3.0

## v4.2.11 - 2017-03-29

### Other

- Add IItemListOverlay#hasKeyboardFocus method *[commit by [@mezz](https://github.com/mezz) in [4eac89c](https://github.com/CleanroomMC/HadEnoughItems/commit/4eac89c784502eaa54c5b14c07e81f3660b5cc60)]*
- Fix #770 Anvil recipes show some invalid recipes *[commit by [@mezz](https://github.com/mezz) in [fa8c3d2](https://github.com/CleanroomMC/HadEnoughItems/commit/fa8c3d2c2dcbf7163c787781e68b34f49d22ce9d)]*
    *[Fixes issue #770]*
- Fix #769 support AbstractBrewingRecipe with uncraftable potion input *[commit by [@mezz](https://github.com/mezz) in [d42e699](https://github.com/CleanroomMC/HadEnoughItems/commit/d42e699472331e568d5aaf700bfe543ac4705d32)]*
    *[Fixes issue #769]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.2.10...v4.2.11

## v4.2.10 - 2017-03-13

### Other

- Fix #764 Empty ItemStack Crash when looking up items *[commit by [@mezz](https://github.com/mezz) in [1b5ad14](https://github.com/CleanroomMC/HadEnoughItems/commit/1b5ad14863e967c31a8cb86d6747f999cdc9e9e0)]*
    *[Fixes issue #764]*
- Improve look of small buttons *[commit by [@mezz](https://github.com/mezz) in [01a4c43](https://github.com/CleanroomMC/HadEnoughItems/commit/01a4c435d9e59075d68bde7f73532519a025ce83)]*
- Minor cleanup *[commit by [@mezz](https://github.com/mezz) in [7e1bc05](https://github.com/CleanroomMC/HadEnoughItems/commit/7e1bc05d9337dc3d8d907d4fc56873f44d4e4ac9)]*
- #764 Add extra validation for focus parameters *[commit by [@mezz](https://github.com/mezz) in [f3061c7](https://github.com/CleanroomMC/HadEnoughItems/commit/f3061c74e76e13060bf8244fb75554ad0056965f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.2.9...v4.2.10

## v4.2.9 - 2017-03-13

### Other

- Fix #766 Crash when looking at broken Anvil recipe *[commit by [@mezz](https://github.com/mezz) in [f3ffbbe](https://github.com/CleanroomMC/HadEnoughItems/commit/f3ffbbe4c3299ca4d2db0104c6161e4de4748374)]*
    *[Fixes issue #766]*
- Add API for handling cheating in custom ingredients *[commit by [@mezz](https://github.com/mezz) in [0160347](https://github.com/CleanroomMC/HadEnoughItems/commit/016034772f7edc8fd86ed89193ed4427db4770cb)]*
- #764 Add earlier checks for empty ItemStacks *[commit by [@mezz](https://github.com/mezz) in [22cc782](https://github.com/CleanroomMC/HadEnoughItems/commit/22cc782a516923b2fd66fafb87de46c6a8015438)]*
- Use icons for button labels instead of text (better for unicode) *[commit by [@mezz](https://github.com/mezz) in [1863ee8](https://github.com/CleanroomMC/HadEnoughItems/commit/1863ee89a7cd8d700a1f2c862f60fb7387d631c7)]*
- Move recipe category tab arrows up to their own buttons (show more tabs) *[commit by [@mezz](https://github.com/mezz) in [0c64c23](https://github.com/CleanroomMC/HadEnoughItems/commit/0c64c23e37c19ac4f873f35bf82b8be68e4145a5)]*
- Prioritize lookups to show categories handled by the currently-open gui *[commit by [@mezz](https://github.com/mezz) in [d7ed84c](https://github.com/CleanroomMC/HadEnoughItems/commit/d7ed84c6c729e9aea32fa3aad56385862a66fff3)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.2.8...v4.2.9

## v4.2.8 - 2017-03-07

### Other

- Cleanup *[commit by [@mezz](https://github.com/mezz) in [962dc11](https://github.com/CleanroomMC/HadEnoughItems/commit/962dc11f7fe604c41e85a624e4e2ccb98573a78c)]*
- Do not focus on recipe crafting category items, show them all *[commit by [@mezz](https://github.com/mezz) in [7e257f0](https://github.com/CleanroomMC/HadEnoughItems/commit/7e257f067696c333cc44f74ab09d9ce2ccb9d38f)]*
- Make all ingredients in a recipe cycle with the same offset *[commit by [@mezz](https://github.com/mezz) in [f9a2e9a](https://github.com/CleanroomMC/HadEnoughItems/commit/f9a2e9ac4a253525162ea4260fe537f7b5c90bac)]*
- Add ingredient lookup memory to remember where players were last looking *[commit by [@mezz](https://github.com/mezz) in [b260c5f](https://github.com/CleanroomMC/HadEnoughItems/commit/b260c5f4448ce2359cb276a2e99e521babc20921)]*
- Add IRC link to README *[commit by [@mezz](https://github.com/mezz) in [10aee20](https://github.com/CleanroomMC/HadEnoughItems/commit/10aee208e78e9a5ee9206661375459657b30c71a)]*
- Fix #728 Properly report items given by JEI, for server admins *[commit by [@mezz](https://github.com/mezz) in [41a5dd6](https://github.com/CleanroomMC/HadEnoughItems/commit/41a5dd6ace08f9c9415a5abaf84d4f6f721a1acf)]*
    *[Fixes issue #728]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.2.7...v4.2.8

## v4.2.7 - 2017-02-19

### Other

- Add method to create smelting recipes at runtime *[commit by [@mezz](https://github.com/mezz) in [6ea6b5b](https://github.com/CleanroomMC/HadEnoughItems/commit/6ea6b5ba444b40a93819c7d2e66a4816da1f9a44)]*
- Cleanup formetting *[commit by [@mezz](https://github.com/mezz) in [357657d](https://github.com/CleanroomMC/HadEnoughItems/commit/357657d2a2a378d53eef1874f1ec9f0e94da73a9)]*
- [1.11] Update de_de.lang *[commit by [@Vexatos](https://github.com/Vexatos) in [da53984](https://github.com/CleanroomMC/HadEnoughItems/commit/da53984f88b2c121e31994a7f09f315ab4e0fcf1)]*
- Check that plugin's IRecipeHandler.getRecipeClass() is valid *[commit by [@mezz](https://github.com/mezz) in [50b83df](https://github.com/CleanroomMC/HadEnoughItems/commit/50b83df71b8d1101e2e1eb44c6e034544f447a8e)]*
- Fix a null ItemStack issue in TooltipRenderer *[commit by [@mezz](https://github.com/mezz) in [2083077](https://github.com/CleanroomMC/HadEnoughItems/commit/2083077b8dd747991e64c73d0d905d0ae184ad24)]*
- Update ISSUE_TEMPLATE.md *[commit by [@mezz](https://github.com/mezz) in [a80f41f](https://github.com/CleanroomMC/HadEnoughItems/commit/a80f41f6606e4e9c6c4db68a94c93a1893640d90)]*
- Add support for anvil recipes *[commit by [@gigaherz](https://github.com/gigaherz) in [9891cbc](https://github.com/CleanroomMC/HadEnoughItems/commit/9891cbca2abb17764138fa985d9c906363352167)]*
- Fix #731 Client crash in render while looking at recipe from Reliquary *[commit by [@mezz](https://github.com/mezz) in [88c9405](https://github.com/CleanroomMC/HadEnoughItems/commit/88c940501cde90d968e47bd0d72f0a258b0df451)]*
    *[Fixes issue #731]*
- Fix TickTimer implementation *[commit by [@mezz](https://github.com/mezz) in [602db73](https://github.com/CleanroomMC/HadEnoughItems/commit/602db73ac0b3d1294f16183db88fe8c35ea2bc3a)]*

### First-time Contributors

- **[@gigaherz](https://github.com/gigaherz) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.2.5...v4.2.7

## v4.2.5 - 2017-02-12

### Other

- Close #729 add IRecipeCategory#getTooltipStrings *[commit by [@mezz](https://github.com/mezz) in [0730218](https://github.com/CleanroomMC/HadEnoughItems/commit/073021824ccc19cb8571e6a7039cbedd841d8b19)]*
    *[Fixes issue #729]*
- Fix #727 Recipes issues in previous commit *[commit by [@mezz](https://github.com/mezz) in [1ff0551](https://github.com/CleanroomMC/HadEnoughItems/commit/1ff05516b109c0d2c97110340aa22912359914e8)]*
    *[Fixes issue #727]*
- Fix crash from empty categories that have recipes added by CraftTweaker *[commit by [@mezz](https://github.com/mezz) in [34a3cda](https://github.com/CleanroomMC/HadEnoughItems/commit/34a3cda3e7fbb320723e5685b1ddd19cdae7dc67)]*
- Refactor itemListDisplay *[commit by [@mezz](https://github.com/mezz) in [4657a36](https://github.com/CleanroomMC/HadEnoughItems/commit/4657a36d14a7931e56d8ec1b1a16b52916947cf4)]*
- Refactor ItemListOverlay *[commit by [@mezz](https://github.com/mezz) in [4629c5e](https://github.com/CleanroomMC/HadEnoughItems/commit/4629c5ebc2c82c1623c6eb96c3f511622080cb00)]*
- Close #650 Add support for searching with quotes around terms with space *[commit by [@mezz](https://github.com/mezz) in [8f58e42](https://github.com/CleanroomMC/HadEnoughItems/commit/8f58e42200c04b366d8b05aa4eca11f873fdcf78)]*
    *[Fixes issue #650]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.2.4...v4.2.5

## v4.2.4 - 2017-01-20

### Other

- Version 4.2.4 *[commit by [@mezz](https://github.com/mezz) in [97863c0](https://github.com/CleanroomMC/HadEnoughItems/commit/97863c01a4d97e0ba378f35f0a931231ff5c5e73)]*
- Fix cursor held item and player inventory craft items desyncing when opening RecipesGui *[commit by [@pau101](https://github.com/pau101) in [f462261](https://github.com/CleanroomMC/HadEnoughItems/commit/f46226101cdcbc8163ca754393f47d1fa935ca29)]*
- Fix #702 Item deletion with recipe transfer *[commit by [@mezz](https://github.com/mezz) in [4205c10](https://github.com/CleanroomMC/HadEnoughItems/commit/4205c101f8a6baa1380bd76ab944c31b202075bd)]*
    *[Fixes issue #702]*
- Update required Forge to 13.20.0.2222 *[commit by [@mezz](https://github.com/mezz) in [f2f6486](https://github.com/CleanroomMC/HadEnoughItems/commit/f2f64860773d51341905ab246ba2a21f49b03716)]*
- Fix recipe transfer for items that take damage and have subtypes *[commit by [@mezz](https://github.com/mezz) in [0e17b96](https://github.com/CleanroomMC/HadEnoughItems/commit/0e17b964d6dcda98b410c3db6c8b251d5d99cb28)]*
- Update Forge and mcp *[commit by [@mezz](https://github.com/mezz) in [dec0bbe](https://github.com/CleanroomMC/HadEnoughItems/commit/dec0bbe346bda86dbc9cd39d1a5f0c4adf9c5ce6)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.2.3...v4.2.4

## v4.2.3 - 2017-01-12

### Other

- Fix #697 Deprecate ICraftingRecipeWrapper *[commit by [@mezz](https://github.com/mezz) in [cb75bdf](https://github.com/CleanroomMC/HadEnoughItems/commit/cb75bdf49427bfd643d46d1aab3f680f32d2860b)]*
    *[Fixes issue #697]*
- Fix #692 Missing item overlay glitch when stack size is greater than 1 *[commit by [@mezz](https://github.com/mezz) in [d45bd11](https://github.com/CleanroomMC/HadEnoughItems/commit/d45bd1167d7183a57901643bdc187d842ccf3b0b)]*
    *[Fixes issue #692]*
- Add recommended travis settings from yueh *[commit by [@mezz](https://github.com/mezz) in [62af58f](https://github.com/CleanroomMC/HadEnoughItems/commit/62af58fb3ea0e6c15bdcf25cd857595aa4cbed57)]*
- Try to fix travis ci script *[commit by [@mezz](https://github.com/mezz) in [e7c5aa8](https://github.com/CleanroomMC/HadEnoughItems/commit/e7c5aa886d4c72feb4a4a47e6dfde0253903dd06)]*
- Try to fix travis ci script *[commit by [@mezz](https://github.com/mezz) in [6e8ef46](https://github.com/CleanroomMC/HadEnoughItems/commit/6e8ef469643fd3312903c23166afa94ec2246681)]*
- Try to fix travis ci script *[commit by [@mezz](https://github.com/mezz) in [1295a14](https://github.com/CleanroomMC/HadEnoughItems/commit/1295a14c9dd86eefdabce75132253049f0c93f59)]*
- Add a .travis.yml to try to test travis ci *[commit by [@mezz](https://github.com/mezz) in [4163f28](https://github.com/CleanroomMC/HadEnoughItems/commit/4163f28cda56dd88c568895bd54c0ce023de2a6e)]*
- Make Show Recipes area in player inventory smaller (to avoid misclicks) *[commit by [@mezz](https://github.com/mezz) in [34ccacd](https://github.com/CleanroomMC/HadEnoughItems/commit/34ccacdff1baa7caa6a816877297859349da2a11)]*
- Fix PlayerRecipeTransferHandler not seeing last 4 slots in inventory *[commit by [@mezz](https://github.com/mezz) in [6d49f81](https://github.com/CleanroomMC/HadEnoughItems/commit/6d49f81c7c4cff5e7dccfc5c78466fd6a172628d)]*
- Fix item list click-through with Simple Achievements book *[commit by [@mezz](https://github.com/mezz) in [51d09ec](https://github.com/CleanroomMC/HadEnoughItems/commit/51d09ecd6959089c16487854da9caeaec1775011)]*
- Fix IndexOutOfBoundsException in player transfer handler *[commit by [@mezz](https://github.com/mezz) in [9b4455d](https://github.com/CleanroomMC/HadEnoughItems/commit/9b4455d948fa3ef0801268a354dcda995f99e982)]*
- Catch ExceptionInInitializerError from plugins *[commit by [@mezz](https://github.com/mezz) in [271a4d8](https://github.com/CleanroomMC/HadEnoughItems/commit/271a4d89f496ed7fe52a309202c61472bb7994c6)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.2.2...v4.2.3

## v4.2.2 - 2017-01-01

### Other

- Add IRecipeRegistry.removeRecipe to the API, disable reload() *[commit by [@mezz](https://github.com/mezz) in [98d8ebf](https://github.com/CleanroomMC/HadEnoughItems/commit/98d8ebf0432d3b46e71ed96a0b27484934ecdf45)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.2.1...v4.2.2

## v4.2.1 - 2017-01-01

### Other

- Add IngredientBlacklist *[commit by SnakeFang in [9f3dd11](https://github.com/CleanroomMC/HadEnoughItems/commit/9f3dd11ec17055a3f18887ccd7a75f690df0152c)]*
- Update fi_fi.lang *[commit by [@Juuxel](https://github.com/Juuxel) in [b3fc0fc](https://github.com/CleanroomMC/HadEnoughItems/commit/b3fc0fc62917f3bc541d3c4345159dfc7931ea83)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.2.0...v4.2.1

## v4.2.0 - 2016-12-27

### Other

- "update" for 1.11.2 *[commit by [@mezz](https://github.com/mezz) in [72c7ea7](https://github.com/CleanroomMC/HadEnoughItems/commit/72c7ea7cf2e7f5243e1d7179aaa10fad038574bf)]*
- Update uk_UA.lang *[commit by [@zubiden](https://github.com/zubiden) in [c9fcc36](https://github.com/CleanroomMC/HadEnoughItems/commit/c9fcc36ff0effec2b5239eebd2c9133da04df4bb)]*
- Update sv_se.lang *[commit by [@Regnander](https://github.com/Regnander) in [d48e085](https://github.com/CleanroomMC/HadEnoughItems/commit/d48e085b97da94ba6f43c524271c0ca91929e6a7)]*
- Improve search algorithm (use Generalized Suffix Trees) *[commit by [@mezz](https://github.com/mezz) in [341f1b8](https://github.com/CleanroomMC/HadEnoughItems/commit/341f1b8bc8cd0107497d3cb9c22f58d3fd28316e)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.1.1...v4.2.0

## v4.1.1 - 2016-12-18

### Other

- Fix 1.11 subtype interpreter for liquid-holding items *[commit by [@mezz](https://github.com/mezz) in [ce9176c](https://github.com/CleanroomMC/HadEnoughItems/commit/ce9176c81963f7266ea7991acdb07cff4b55b90a)]*
- Fix searching by modId *[commit by [@mezz](https://github.com/mezz) in [1c63020](https://github.com/CleanroomMC/HadEnoughItems/commit/1c630204fa6d2d4401c3bda1a8f2bf6574b61d10)]*
- Remove progress bars for ingredients (it was making load time longer) *[commit by [@mezz](https://github.com/mezz) in [622a848](https://github.com/CleanroomMC/HadEnoughItems/commit/622a84866ffa2f5fdbcbbd25dee6d06f927e4b96)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.1.0...v4.1.1

## v4.1.0 - 2016-12-13

### Other

- Fix edge case of fluid containers with subtypes being mashed together *[commit by [@HenryLoenwind](https://github.com/HenryLoenwind) in [bff847c](https://github.com/CleanroomMC/HadEnoughItems/commit/bff847c6922a8da9f83e0fbc590cf6ff4a8198a6)]*
- Minor code cleanup and stricter API argument checking *[commit by [@mezz](https://github.com/mezz) in [9097e16](https://github.com/CleanroomMC/HadEnoughItems/commit/9097e16723308d79acf9fef5cdb54604231502a5)]*
- Rename lt_LT.lang to lt_lt.lang *[commit by [@xbony2](https://github.com/xbony2) in [04d5824](https://github.com/CleanroomMC/HadEnoughItems/commit/04d5824c2d9baf5f8803fa2a8c44d9dc21b43376)]*
- Fix #656 IRecipeLayout#setRecipeTransferButton() does not work *[commit by [@mezz](https://github.com/mezz) in [7865f21](https://github.com/CleanroomMC/HadEnoughItems/commit/7865f215dd2ea10abf7626795cea52c84068c924)]*
    *[Fixes issue #656]*
- Add better logging for broken crafting recipes *[commit by [@mezz](https://github.com/mezz) in [9d94799](https://github.com/CleanroomMC/HadEnoughItems/commit/9d94799e38281069bf4367fb9eb509ea55d33f8b)]*
- Update build status README badge to point to 1.11 *[commit by [@mezz](https://github.com/mezz) in [48d886c](https://github.com/CleanroomMC/HadEnoughItems/commit/48d886c6a067bd2aeb3d4407f3daff4a1d92d6df)]*

### First-time Contributors

- **[@HenryLoenwind](https://github.com/HenryLoenwind) made their first contribution!**
- **[@xbony2](https://github.com/xbony2) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.0.5...v4.1.0

## v4.0.5 - 2016-12-06

### Other

- Version 4.0.5 first Beta for 1.11 on recommended Forge *[commit by [@mezz](https://github.com/mezz) in [c87c56e](https://github.com/CleanroomMC/HadEnoughItems/commit/c87c56ebd69e310cbfd6dc2053cf32523d8e7ae1)]*
- Fix #634 Add a way for JEI to ignore key inputs *[commit by [@mezz](https://github.com/mezz) in [721f504](https://github.com/CleanroomMC/HadEnoughItems/commit/721f504a8559141006e156a259a73d4dcf9aafeb)]*
    *[Fixes issue #634]*
- Update to latest Forge and MCP *[commit by [@mezz](https://github.com/mezz) in [e023d50](https://github.com/CleanroomMC/HadEnoughItems/commit/e023d501ed5ae956c37d56d91731f5876ad1abf4)]*
- Fix implementation of focus override *[commit by [@mezz](https://github.com/mezz) in [a460bbb](https://github.com/CleanroomMC/HadEnoughItems/commit/a460bbb8dc91f79824db097baa99dc365874017b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.0.4...v4.0.5

## v3.13.6 - 2016-11-26

> [!IMPORTANT]
> This is a new major version (v4.x → v3.x).

### Other

- Add API to override the displayed focus of a gui ingredient group *[commit by [@mezz](https://github.com/mezz) in [8659c34](https://github.com/CleanroomMC/HadEnoughItems/commit/8659c3413ad9cbd7617274b2ae69344c6affa8b0)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.0.3...v3.13.6

## v4.0.3 - 2016-11-26

> [!IMPORTANT]
> This is a new major version (v3.x → v4.x).

### Other

- Version 4.0.3 *[commit by [@mezz](https://github.com/mezz) in [e2c3009](https://github.com/CleanroomMC/HadEnoughItems/commit/e2c30097b8d817d75762a3b07d2671ec69168fe4)]*
- Fix interfering with keys for disabled (read-only) text fields *[commit by [@mezz](https://github.com/mezz) in [860f919](https://github.com/CleanroomMC/HadEnoughItems/commit/860f9190d4c1eaceacea119dde3fd5f0f455df7f)]*
- Make IModRegistry.addRecipes take a Collection *[commit by [@mezz](https://github.com/mezz) in [a02ff21](https://github.com/CleanroomMC/HadEnoughItems/commit/a02ff21498c5823769b66874851114035ebd12e5)]*
- Make IModRegistry.addRecipes take a Collection *[commit by [@mezz](https://github.com/mezz) in [66b6345](https://github.com/CleanroomMC/HadEnoughItems/commit/66b6345fc35308e52d4c76b82933302106420903)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.13.5...v4.0.3

## v3.13.5 - 2016-11-26

### Other

- Add ICustomCraftingRecipeWrapper *[commit by [@mezz](https://github.com/mezz) in [3352279](https://github.com/CleanroomMC/HadEnoughItems/commit/33522799b67d74119eb7df78e4940df1931fc492)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.13.4...v3.13.5

## v3.13.4 - 2016-11-24

> [!IMPORTANT]
> This is a new major version (v4.x → v3.x).

### Other

- Add IStackHelper.containsAnyStack and isEquivalent to the API *[commit by [@mezz](https://github.com/mezz) in [7a1368a](https://github.com/CleanroomMC/HadEnoughItems/commit/7a1368adc1360c73c4e4db79410add8ef8d0118e)]*
- Lithuanian language added *[commit by [@zygimantus](https://github.com/zygimantus) in [3e0a50a](https://github.com/CleanroomMC/HadEnoughItems/commit/3e0a50ae4df7329b3b3bc43a9ea7ca08071ec994)]*
- Update zh_TW.lang *[commit by [@HeartyYF](https://github.com/HeartyYF) in [76e3954](https://github.com/CleanroomMC/HadEnoughItems/commit/76e3954cb34b1699d0d0f3d2769007dd15b8d0a8)]*
- Update zh_CN.lang *[commit by [@HeartyYF](https://github.com/HeartyYF) in [6019c6a](https://github.com/CleanroomMC/HadEnoughItems/commit/6019c6a4c9a9214cb71be18c9e0a2970e670ef67)]*

### First-time Contributors

- **[@zygimantus](https://github.com/zygimantus) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.0.2...v3.13.4

## v4.0.2 - 2016-11-20

### Other

- Use IdentityHashMap for HashMaps with unique keys *[commit by [@mezz](https://github.com/mezz) in [eac510b](https://github.com/CleanroomMC/HadEnoughItems/commit/eac510b45f3233bfa894ace26ac524bd6c0ce6d3)]*
- Close #617 Add a way to add ItemStacks to JEI during runtime *[commit by [@mezz](https://github.com/mezz) in [d18a76f](https://github.com/CleanroomMC/HadEnoughItems/commit/d18a76f3683971b0fea06dea1fc91d56a96c0bd2)]*
    *[Fixes issue #617]*
- Close #616 Add simpler default init method for IGuiIngredientGroup *[commit by [@mezz](https://github.com/mezz) in [d568452](https://github.com/CleanroomMC/HadEnoughItems/commit/d5684529761e15f510d68d44591944e6be0542c8)]*
    *[Fixes issue #616]*
- Fix #614 ICraftingGridHelper does not support custom ingredients *[commit by [@mezz](https://github.com/mezz) in [7d4b4ae](https://github.com/CleanroomMC/HadEnoughItems/commit/7d4b4ae9aca3b12219b81af466b124377f1727c8)]*
    *[Fixes issue #614]*
- Close #543 Enable Showing the Shapeless Icon on Custom Shapeless Recipes *[commit by [@mezz](https://github.com/mezz) in [a9c53d2](https://github.com/CleanroomMC/HadEnoughItems/commit/a9c53d241f7e6a82db45c8c8fface6b1c3db38a9)]*
    *[Fixes issue #543]*
- Close #398 check the container instance in IRecipeTransferInfo *[commit by [@mezz](https://github.com/mezz) in [039b762](https://github.com/CleanroomMC/HadEnoughItems/commit/039b762de7eeff41ba1e27e5a6296566a01070b1)]*
    *[Fixes issue #398]*
- Protect against crashes in plugin's isRecipeValid call *[commit by [@mezz](https://github.com/mezz) in [c588e8c](https://github.com/CleanroomMC/HadEnoughItems/commit/c588e8c923f56d2fbb0f468526fea04e224ee9b4)]*
- Relax item checking when deleting items in cheat mode *[commit by [@mezz](https://github.com/mezz) in [871ad7c](https://github.com/CleanroomMC/HadEnoughItems/commit/871ad7c70d1ec3f0cd501c68c53967dc55463f1b)]*
- Fix #621 Add tab button sounds *[commit by [@mezz](https://github.com/mezz) in [d0349e4](https://github.com/CleanroomMC/HadEnoughItems/commit/d0349e4ce425a35d12b7578ce7ba898e61787b04)]*
    *[Fixes issue #621]*
- Fix #610 Blank description category *[commit by [@mezz](https://github.com/mezz) in [a966a07](https://github.com/CleanroomMC/HadEnoughItems/commit/a966a07053dd4832c1c64208182c5b68c5cd68c7)]*
    *[Fixes issue #610]*
- Fix #629 Properly detect when GuiTextField are focused *[commit by [@mezz](https://github.com/mezz) in [d9778c4](https://github.com/CleanroomMC/HadEnoughItems/commit/d9778c41fbb818bb0223280163bfe9eea83a4ab2)]*
    *[Fixes issue #629]*
- Update MCP to 1.11 names *[commit by [@mezz](https://github.com/mezz) in [c07689c](https://github.com/CleanroomMC/HadEnoughItems/commit/c07689c8fce55889476e747cb3021064a3455ee0)]*
- Fix #626 Crash after new Forge Ore Dictionary binary changes *[commit by [@mezz](https://github.com/mezz) in [76e4e21](https://github.com/CleanroomMC/HadEnoughItems/commit/76e4e214a9712cb4970b414ac757531eb3266191)]*
    *[Fixes issue #626]*
- Log a stack trace when restarting JEI *[commit by [@mezz](https://github.com/mezz) in [ad2ad63](https://github.com/CleanroomMC/HadEnoughItems/commit/ad2ad635c9c881119a96388daf046606fcb94d90)]*
- Update ja_JP.lang *[commit by [@CrafterKina](https://github.com/CrafterKina) in [8a13683](https://github.com/CleanroomMC/HadEnoughItems/commit/8a136833a14309fd4a7bb3017103653f30f86c0b)]*
- Update ja_JP.lang *[commit by [@CrafterKina](https://github.com/CrafterKina) in [58369bc](https://github.com/CleanroomMC/HadEnoughItems/commit/58369bcf432417a7f63003a45f47380cefbb27c3)]*
- Fix missing localization *[commit by [@mezz](https://github.com/mezz) in [7da9c05](https://github.com/CleanroomMC/HadEnoughItems/commit/7da9c05abc343d3097dc12f3101ca9b1ba34887d)]*
- Fix API javadoc *[commit by [@mezz](https://github.com/mezz) in [7645ffe](https://github.com/CleanroomMC/HadEnoughItems/commit/7645ffebd069ea7f50d6158b21f8f69869a3a51b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.0.1...v4.0.2

## v4.0.1 - 2016-11-16

### Other

- Add support for creating drawables with custom sized textures *[commit by [@mezz](https://github.com/mezz) in [b85fd73](https://github.com/CleanroomMC/HadEnoughItems/commit/b85fd73bf64c0ab4576a409c23057b17a82d1aab)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v4.0.0...v4.0.1

## v4.0.0 - 2016-11-16

> [!IMPORTANT]
> This is a new major version (v3.x → v4.x).

### Other

- Rename assets to use all lowercase *[commit by [@mezz](https://github.com/mezz) in [1949954](https://github.com/CleanroomMC/HadEnoughItems/commit/1949954d7a4094e684ae114e48f17791d86d59c2)]*
- Fixes for "Use null focus instead of having focus mode NONE" *[commit by [@mezz](https://github.com/mezz) in [7d2aaec](https://github.com/CleanroomMC/HadEnoughItems/commit/7d2aaec3b310dfa83a62444e237afd8c89822dba)]*
- Update to 1.11 *[commit by [@mezz](https://github.com/mezz) in [a2b5aea](https://github.com/CleanroomMC/HadEnoughItems/commit/a2b5aea6641cb583e87145b0cbf44bae34b6a40c)]*
- Fixes for "Use null focus instead of having focus mode NONE" *[commit by [@mezz](https://github.com/mezz) in [a862273](https://github.com/CleanroomMC/HadEnoughItems/commit/a862273a886bd5830a510f69e5cfabd71b378ca0)]*
- Protect against mods reloading JEI from the network thread *[commit by [@mezz](https://github.com/mezz) in [798dd7a](https://github.com/CleanroomMC/HadEnoughItems/commit/798dd7ace55f7c9aad6e404959ff7dfb8e568115)]*
- Use IdentityHashMap for the uid cache used for startup *[commit by [@mezz](https://github.com/mezz) in [efe6648](https://github.com/CleanroomMC/HadEnoughItems/commit/efe66487d358ef707b8b86e8e1c9daabd1d50d0a)]*
- Create uk_UA.lang *[commit by [@zubiden](https://github.com/zubiden) in [2aabc7b](https://github.com/CleanroomMC/HadEnoughItems/commit/2aabc7ba545897fdb88914a65f08ac4a926b80db)]*
- Update Forge and MCP *[commit by [@mezz](https://github.com/mezz) in [56f80b6](https://github.com/CleanroomMC/HadEnoughItems/commit/56f80b6b81b1d4415b3e1be5d5df13e7e46a79bf)]*
- Remove incorrect nullable annotation *[commit by [@mezz](https://github.com/mezz) in [0c22798](https://github.com/CleanroomMC/HadEnoughItems/commit/0c2279833b0ba303ac692c803480f3bf67dc11af)]*
- Use null focus instead of having focus mode NONE *[commit by [@mezz](https://github.com/mezz) in [ddc30b0](https://github.com/CleanroomMC/HadEnoughItems/commit/ddc30b029b7de989e3b2f52b75f54f67fd80c2ab)]*
- Remove deprecated or unused internals *[commit by [@mezz](https://github.com/mezz) in [5de84f6](https://github.com/CleanroomMC/HadEnoughItems/commit/5de84f64d861593d08a7d032e55ae650a9047956)]*
- Misc cleanup *[commit by [@mezz](https://github.com/mezz) in [77068cf](https://github.com/CleanroomMC/HadEnoughItems/commit/77068cf42c58a71ace581caad6daa9653857d012)]*
- Remove remaining deprecated methods *[commit by [@mezz](https://github.com/mezz) in [49114dd](https://github.com/CleanroomMC/HadEnoughItems/commit/49114ddd79226ea79536a4fe7d4b873af72910fa)]*
- Fix broken JavaDocs *[commit by [@mezz](https://github.com/mezz) in [7807adc](https://github.com/CleanroomMC/HadEnoughItems/commit/7807adce3d3ede1b1bdd90d1c53d7660de26f741)]*
- Remove deprecated methods in IGuiIngredientGroup and related *[commit by [@mezz](https://github.com/mezz) in [460f6fb](https://github.com/CleanroomMC/HadEnoughItems/commit/460f6fbc6257dbe86e2a3b679338172b612f860a)]*
- Remove deprecated methods form ICraftingGridHelper *[commit by [@mezz](https://github.com/mezz) in [22528d8](https://github.com/CleanroomMC/HadEnoughItems/commit/22528d854a46ac0cbbb107ab9e25c036c6489d35)]*
- Remove deprecated methods from IRecipesGui *[commit by [@mezz](https://github.com/mezz) in [0663966](https://github.com/CleanroomMC/HadEnoughItems/commit/0663966bddc28a3195073a1b95f28f08175b74bd)]*
- Remove deprecated methods from IRecipeRegistry *[commit by [@mezz](https://github.com/mezz) in [6fe06f0](https://github.com/CleanroomMC/HadEnoughItems/commit/6fe06f023f87c734a16302435065ffce4e475f4e)]*
- Remove deprecated INbtIgnoreList and INbtRegistry *[commit by [@mezz](https://github.com/mezz) in [4ef4cb0](https://github.com/CleanroomMC/HadEnoughItems/commit/4ef4cb01c020616a7bd4e2ee73b7dc5051e6dff3)]*
- Remove deprecated IItemRegistry *[commit by [@mezz](https://github.com/mezz) in [6b13bd5](https://github.com/CleanroomMC/HadEnoughItems/commit/6b13bd5cfa544ceefbd8cf43097f11efcdde7cc3)]*
- Remove deprecated recipe wrapper, handler, and category methods *[commit by [@mezz](https://github.com/mezz) in [5992ec2](https://github.com/CleanroomMC/HadEnoughItems/commit/5992ec2f537dfca07e84fa542b4b2738862ff1dc)]*
- Make IIngredients outputs a List<List>> *[commit by [@mezz](https://github.com/mezz) in [2100e79](https://github.com/CleanroomMC/HadEnoughItems/commit/2100e79b1c0d199a4180ddf75fb95f7da4728354)]*
- Allow chat messages up to 256 chars for vanilla /give command *[commit by [@mezz](https://github.com/mezz) in [5a4c3e7](https://github.com/CleanroomMC/HadEnoughItems/commit/5a4c3e747690b8293e0df81055195bbbd6ccf7d0)]*
- Convert ModId to lowecase *[commit by [@mezz](https://github.com/mezz) in [9a2dba8](https://github.com/CleanroomMC/HadEnoughItems/commit/9a2dba818a7d0839c12ccc0b4d2efc37c02c701f)]*

### First-time Contributors

- **[@zubiden](https://github.com/zubiden) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.13.3...v4.0.0

## v3.13.3 - 2016-11-13

### Other

- Version 3.13.3 *[commit by [@mezz](https://github.com/mezz) in [f8f25f4](https://github.com/CleanroomMC/HadEnoughItems/commit/f8f25f4ac4c5599f2a240a39899b7a021ca8bc38)]*
- Fix text field search history (up arrow) *[commit by [@mezz](https://github.com/mezz) in [f81fb83](https://github.com/CleanroomMC/HadEnoughItems/commit/f81fb8398086c34a5644bf0c71693816fc83727a)]*
- Fix #601 One key press causes a double movement of the text cursor *[commit by [@mezz](https://github.com/mezz) in [7bf5573](https://github.com/CleanroomMC/HadEnoughItems/commit/7bf5573985848e8adee7852714cb6a08f3e515a9)]*
    *[Fixes issue #601]*
- Improve search config options *[commit by Alexey Krainev in [7968441](https://github.com/CleanroomMC/HadEnoughItems/commit/79684410506222b3328b62ae60f85c521b509215)]*
- Set ingredient list to the first page when toggling edit mode *[commit by [@mezz](https://github.com/mezz) in [00a201b](https://github.com/CleanroomMC/HadEnoughItems/commit/00a201b47298c5255f0c5b9c0c9415d405c4671b)]*
- Revert "Allow mods to refresh ingredients when their tooltips change" *[commit by [@mezz](https://github.com/mezz) in [fdd43c9](https://github.com/CleanroomMC/HadEnoughItems/commit/fdd43c99eed22e817b27f21c03d2eeb8d503d711)]*
- Allow mods to refresh ingredients when their tooltips change *[commit by [@mezz](https://github.com/mezz) in [ba905df](https://github.com/CleanroomMC/HadEnoughItems/commit/ba905dfb97a2e1c05e369a35c213c2d68a914e11)]*
- Update ISSUE_TEMPLATE.md *[commit by [@mezz](https://github.com/mezz) in [ef91491](https://github.com/CleanroomMC/HadEnoughItems/commit/ef914911bb29adf9f0ed92d1a5a1f572f1953f57)]*
- Fix #598 Cheat keybind not updating GUI config *[commit by [@mezz](https://github.com/mezz) in [f6f354e](https://github.com/CleanroomMC/HadEnoughItems/commit/f6f354eb30ed6fd7e59f9f632acc583b802f9a69)]*
    *[Fixes issue #598]*
- Speed up building the item filter on reload *[commit by [@mezz](https://github.com/mezz) in [fb4f3ca](https://github.com/CleanroomMC/HadEnoughItems/commit/fb4f3cac3f72d958704ef5e14fd481b857486a8c)]*
- Improve search config options *[commit by [@mezz](https://github.com/mezz) in [d66a438](https://github.com/CleanroomMC/HadEnoughItems/commit/d66a4384a9bbf63608962859cae84cda9169f0ab)]*
- Added "Mod Name Format, Control Keys, Smelt Count,..." *[commit by Alexey Krainev in [872ab5f](https://github.com/CleanroomMC/HadEnoughItems/commit/872ab5f35ab10ff3d59a077414730484bcc0e3ee)]*
- Improve mod name tooltip config and allow disabling *[commit by [@mezz](https://github.com/mezz) in [237aa67](https://github.com/CleanroomMC/HadEnoughItems/commit/237aa67b16689a9f9b2e74271c4d10091cfc1074)]*
- Allow configuration of mod name tooltip *[commit by [@TehNut](https://github.com/TehNut) in [2531c35](https://github.com/CleanroomMC/HadEnoughItems/commit/2531c35ec5b7cde0a036067028ad46492d37e7b4)]*
- Close #470 Automatically disable cheat mode if it is not permitted *[commit by [@mezz](https://github.com/mezz) in [5c1f1ea](https://github.com/CleanroomMC/HadEnoughItems/commit/5c1f1ea34607f9d93ac6669d5e222c77679dd93a)]*
    *[Fixes issue #470]*
- Add more error checking to ingredient rendering *[commit by [@mezz](https://github.com/mezz) in [9c0da42](https://github.com/CleanroomMC/HadEnoughItems/commit/9c0da42134f16bf6caab01853516209e1d9e1d77)]*
- Fix #582 Item List Visibility Toggle requries opening a new gui *[commit by [@mezz](https://github.com/mezz) in [f5e2d93](https://github.com/CleanroomMC/HadEnoughItems/commit/f5e2d9347dfb40075b7e245822c2d822d1451134)]*
    *[Fixes issue #582]*
- Close #575 Add support for AbstractBrewingRecipe *[commit by [@mezz](https://github.com/mezz) in [db5c845](https://github.com/CleanroomMC/HadEnoughItems/commit/db5c84583b707d86ae834390c36dab79f054b528)]*
    *[Fixes issue #575]*
- Update zh_CN.lang *[commit by [@HeartyYF](https://github.com/HeartyYF) in [681d9bc](https://github.com/CleanroomMC/HadEnoughItems/commit/681d9bcf3a417e6c14a2fd1aa3e9d51955f39d1e)]*
- Update zh_TW.lang *[commit by [@HeartyYF](https://github.com/HeartyYF) in [1ae1ba9](https://github.com/CleanroomMC/HadEnoughItems/commit/1ae1ba9dc126c3320a961fc053cf96d14cbe7d84)]*
- Use localized string for tooltip error *[commit by [@mezz](https://github.com/mezz) in [4672bc9](https://github.com/CleanroomMC/HadEnoughItems/commit/4672bc9a249bb6e233f9151dad24c761d5bcc788)]*
- Fix #579 Crash on item tooltip *[commit by [@mezz](https://github.com/mezz) in [e6ef001](https://github.com/CleanroomMC/HadEnoughItems/commit/e6ef001ea91e962b391b31124c8b08c5f509aded)]*
    *[Fixes issue #579]*
- Update 'Description' tab icon *[commit by [@gr8pefish](https://github.com/gr8pefish) in [f64372c](https://github.com/CleanroomMC/HadEnoughItems/commit/f64372ccf128c4bb1a5a2aaa88568731ec9cc32e)]*
- Fix crafting item overflow on the left side of the recipes gui *[commit by [@mezz](https://github.com/mezz) in [7160685](https://github.com/CleanroomMC/HadEnoughItems/commit/7160685a78308f92a47aeb2111f7ff6d5e513e39)]*
- Improve tooltip gathering *[commit by [@mezz](https://github.com/mezz) in [35cd6bb](https://github.com/CleanroomMC/HadEnoughItems/commit/35cd6bb0a22778025cd46d30cc65beb24aafb6c1)]*
- Fix #573 Crash on middle clicking an inventory when JEI is hidden *[commit by [@mezz](https://github.com/mezz) in [5be19a3](https://github.com/CleanroomMC/HadEnoughItems/commit/5be19a36b560433a8526d344d21c5f2af705575f)]*
    *[Fixes issue #573]*
- Fix #572 crash on reloading JEI *[commit by [@mezz](https://github.com/mezz) in [e324f05](https://github.com/CleanroomMC/HadEnoughItems/commit/e324f0565f11af976d45e861407e7bdaeccd5b80)]*
    *[Fixes issue #572]*
- Fix input handling issues on GUIs  with advanced GUI handlers *[commit by [@mezz](https://github.com/mezz) in [da7207e](https://github.com/CleanroomMC/HadEnoughItems/commit/da7207eb0101ca9628f91700096dd13c9657b727)]*
- Breaking fixes for the new getIngredientUnderMouse feature *[commit by [@mezz](https://github.com/mezz) in [5cf11c1](https://github.com/CleanroomMC/HadEnoughItems/commit/5cf11c13bb8d87e003f4f609dc2df356f0b467e8)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.13.2...v3.13.3

## v3.13.2 - 2016-11-04

### Other

- Close #536 Expose "itemstack under mouse" internal API *[commit by [@mezz](https://github.com/mezz) in [25aa7ea](https://github.com/CleanroomMC/HadEnoughItems/commit/25aa7eae3bab38079c1dac337d467ad698917a40)]*
    *[Fixes issue #536]*
- Close #105 and #439 Support Recipe Rendering via the API *[commit by [@mezz](https://github.com/mezz) in [0c64e94](https://github.com/CleanroomMC/HadEnoughItems/commit/0c64e94d9819ae354404804a4e0d5ec24099cddc), issue by [@DHJComical](https://github.com/DHJComical)]*
- Revert "Log gradle timings per task (debugging build server times)" *[commit by [@mezz](https://github.com/mezz) in [a6229df](https://github.com/CleanroomMC/HadEnoughItems/commit/a6229df975086bbdf1c7a7f5d21f891d00ed242e)]*
- Refactor for nonnull fields *[commit by [@mezz](https://github.com/mezz) in [732888d](https://github.com/CleanroomMC/HadEnoughItems/commit/732888d21e804487a7f8fd7718fe1b0f09e6689a)]*
- Refactor itemListOverlay for better null handling *[commit by [@mezz](https://github.com/mezz) in [1b10a27](https://github.com/CleanroomMC/HadEnoughItems/commit/1b10a27ec851e7a00e5ac33903b0afedc4e99dde)]*
- Close #285 Expose registered recipe transfer handlers through API *[commit by [@mezz](https://github.com/mezz) in [e7a67fd](https://github.com/CleanroomMC/HadEnoughItems/commit/e7a67fdf2f24848a2639de63e2befdc556aae7ba)]*
    *[Fixes issue #285]*
- Simplify RecipeGuiLogic slightly *[commit by [@mezz](https://github.com/mezz) in [5e72d62](https://github.com/CleanroomMC/HadEnoughItems/commit/5e72d621c1b44158e43a6ed6d7608ac37d857128)]*
- Add percentages to the loading progress bars *[commit by [@fry-mojang](https://github.com/fry-mojang) in [210789c](https://github.com/CleanroomMC/HadEnoughItems/commit/210789c5dd0145896f0eb1b0d3f8244c97205bec)]*
- Fix #564 Missing textures *[commit by [@mezz](https://github.com/mezz) in [a103e92](https://github.com/CleanroomMC/HadEnoughItems/commit/a103e9240bab5d16eac995cbd8af716ce6673854)]*
    *[Fixes issue #564]*

### First-time Contributors

- **[@fry-mojang](https://github.com/fry-mojang) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.13.1...v3.13.2

## v3.13.1 - 2016-11-03

### Other

- Add recipe category tabs *[commit by [@mezz](https://github.com/mezz) in [7593f01](https://github.com/CleanroomMC/HadEnoughItems/commit/7593f016aa7d0bb83baa57a76abb55912ada3af6)]*
- Deprecate the redundant drawAnimations methods *[commit by [@mezz](https://github.com/mezz) in [c4c03e0](https://github.com/CleanroomMC/HadEnoughItems/commit/c4c03e0f116fcc0d6d9d03745b61c3a77650c1ad)]*
- Draw recipe category crafting items on the left side *[commit by [@mezz](https://github.com/mezz) in [4ad356a](https://github.com/CleanroomMC/HadEnoughItems/commit/4ad356a2b8b11199ff20ec67591d053b86b77958)]*
- Fix #563 Catch and log errors from broken item.getItemModelWithOverrides *[commit by [@mezz](https://github.com/mezz) in [905d67e](https://github.com/CleanroomMC/HadEnoughItems/commit/905d67ecd9b755ce9fdcc63ffa1502615982d600)]*
    *[Fixes issue #563]*
- Fix #558 Crash from progress bar on JEI reload *[commit by [@mezz](https://github.com/mezz) in [33858ac](https://github.com/CleanroomMC/HadEnoughItems/commit/33858ac9b05f123a1f9b4b225c6b450747b0ca2a)]*
    *[Fixes issue #558]*
- Fix #558 Crash from progress bar on JEI reload *[commit by [@mezz](https://github.com/mezz) in [450dd9e](https://github.com/CleanroomMC/HadEnoughItems/commit/450dd9e34042c8ae328d92e9e89f31ba9ab6d179)]*
    *[Fixes issue #558]*
- Fix #538 Long load times with splash screen,  vsync, and certain mods *[commit by [@mezz](https://github.com/mezz) in [018b915](https://github.com/CleanroomMC/HadEnoughItems/commit/018b915db5dad7f0436041f199718facc4a87273)]*
    *[Fixes issue #538]*
- Remove DebugItem *[commit by [@mezz](https://github.com/mezz) in [5dbdbd2](https://github.com/CleanroomMC/HadEnoughItems/commit/5dbdbd213ca41a5581be7c87db9eb13e22f953f7)]*
- Fix #553 Improve stability of tooltip gathering at startup. *[commit by [@mezz](https://github.com/mezz) in [6501bef](https://github.com/CleanroomMC/HadEnoughItems/commit/6501bef0b61b9b67d1ccf000297ebda4ffbb2c50)]*
    *[Fixes issue #553]*
- Remove DebugRecipeRegistryPlugin *[commit by [@mezz](https://github.com/mezz) in [4da735e](https://github.com/CleanroomMC/HadEnoughItems/commit/4da735e65b0277dbae8d65bbbf2106ea6682eab5)]*
- Minor cleanup *[commit by [@mezz](https://github.com/mezz) in [6edb5bf](https://github.com/CleanroomMC/HadEnoughItems/commit/6edb5bf5bd9f793e0974eafe0ad5b6b01bc4d279)]*
- Fix input handling of recipes opened directly from the API *[commit by [@mezz](https://github.com/mezz) in [b31385a](https://github.com/CleanroomMC/HadEnoughItems/commit/b31385a1444877ddfb2066427d1b6ecbd1807a34)]*
- Fix reloading for CraftTweaker & Crafting Harmonics #537 #547 *[commit by [@mezz](https://github.com/mezz) in [ef2f5b9](https://github.com/CleanroomMC/HadEnoughItems/commit/ef2f5b96a724618df964adecde44b4e2a890b58e)]*
- Brazillian portuguese translation *[commit by [@JCMais](https://github.com/JCMais) in [04db141](https://github.com/CleanroomMC/HadEnoughItems/commit/04db14110427894979cece943a2c914730a36c20)]*
- Close #259 Support recipe tranfer to player 2x2 inventory *[commit by [@mezz](https://github.com/mezz) in [6eb539f](https://github.com/CleanroomMC/HadEnoughItems/commit/6eb539f9f00ea94df820491ca52ea5e157e275ab), issue by [@MomentariyModder](https://github.com/MomentariyModder)]*
- Move JEI loading to FMLLoadCompleteEvent *[commit by [@mezz](https://github.com/mezz) in [e238a19](https://github.com/CleanroomMC/HadEnoughItems/commit/e238a1935aca99f1f217dc945d6727d188533d09)]*
- Update README with link to Developer WIki *[commit by [@mezz](https://github.com/mezz) in [a41e7be](https://github.com/CleanroomMC/HadEnoughItems/commit/a41e7bea50ce10a2547f5706eaae7829c5b560b6)]*
- Simplify README *[commit by [@mezz](https://github.com/mezz) in [1e01262](https://github.com/CleanroomMC/HadEnoughItems/commit/1e012620b5675366cb8ca75383f118261d2fee21)]*

### First-time Contributors

- **[@JCMais](https://github.com/JCMais) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.13.0...v3.13.1

## v3.13.0 - 2016-10-23

### Other

- Version 3.13.0 *[commit by [@mezz](https://github.com/mezz) in [f94b7d4](https://github.com/CleanroomMC/HadEnoughItems/commit/f94b7d41c9984060d18ebf9b51b52c0ac58898da)]*
- Load plugins during postInit *[commit by [@mezz](https://github.com/mezz) in [85b4c51](https://github.com/CleanroomMC/HadEnoughItems/commit/85b4c51ba6b5837642b40ff1bf804cf547404f94)]*
- Remove config to hide items with missing models. *[commit by [@mezz](https://github.com/mezz) in [6be170e](https://github.com/CleanroomMC/HadEnoughItems/commit/6be170e7046d5d3ed919dffd19c3a47c74ed49b8)]*
- Remove getItemListForModId *[commit by [@mezz](https://github.com/mezz) in [db32893](https://github.com/CleanroomMC/HadEnoughItems/commit/db328932d422336d32d66abfdd8653681fd3110f)]*
- Fix JavaDoc *[commit by [@mezz](https://github.com/mezz) in [ee2d2c0](https://github.com/CleanroomMC/HadEnoughItems/commit/ee2d2c01baa892e5100574a9ac908171e01087fd)]*
- Fix #530 Log ItemBlacklist errors when an itemstack has a null item *[commit by [@mezz](https://github.com/mezz) in [48c7ec4](https://github.com/CleanroomMC/HadEnoughItems/commit/48c7ec44e6729ec0bddcde6bbd1f0555285fd20d)]*
    *[Fixes issue #530]*
- Greek minor fix *[commit by [@sokratis12GR](https://github.com/sokratis12GR) in [8f673a9](https://github.com/CleanroomMC/HadEnoughItems/commit/8f673a954ced878c22150e34315984439a0686fa)]*
- Make item list buttons work better with vanilla texture packs *[commit by [@mezz](https://github.com/mezz) in [f842e4a](https://github.com/CleanroomMC/HadEnoughItems/commit/f842e4aaf07941630b07c50e62a6507eed480d4b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.12.8...v3.13.0

## v3.12.8 - 2016-10-15

### Other

- Version 3.12.8 *[commit by [@mezz](https://github.com/mezz) in [1a0cefe](https://github.com/CleanroomMC/HadEnoughItems/commit/1a0cefe3e58eb608612f4de4241389fe223c5eb4)]*
- Create he_IL.lang *[commit by [@Mipsters](https://github.com/Mipsters) in [024d2bb](https://github.com/CleanroomMC/HadEnoughItems/commit/024d2bb114b4838eb85828fccf51edcdc1a28b7a)]*
- Allow searching mod names without spaces *[commit by [@mezz](https://github.com/mezz) in [986c6d6](https://github.com/CleanroomMC/HadEnoughItems/commit/986c6d664f5e14ba01e5faf2cac0afd9b60ba702)]*
- Catch and log crashes from broken getSubBlocks *[commit by [@mezz](https://github.com/mezz) in [667701f](https://github.com/CleanroomMC/HadEnoughItems/commit/667701fceae765325c7409d37e462150e3d8dc9f)]*
- Completely translate to Koraan *[commit by [@XiNiHa](https://github.com/XiNiHa) in [e7b313f](https://github.com/CleanroomMC/HadEnoughItems/commit/e7b313ff4c071ba9fd3943ce4211ea4995b15d8f)]*
- Log gradle timings per task (debugging build server times) *[commit by [@mezz](https://github.com/mezz) in [e48af13](https://github.com/CleanroomMC/HadEnoughItems/commit/e48af13c372de0f1859b4593348b60d143b8e253)]*
- Fix #319 Incorrect tooltip in item list edit mode on Mac *[commit by [@mezz](https://github.com/mezz) in [5418457](https://github.com/CleanroomMC/HadEnoughItems/commit/54184570f30003341694f98c471e9982ab2e418f)]*
    *[Fixes issue #319]*
- Added greek translation (el_GR.lang) *[commit by ELChris414 in [46a1f35](https://github.com/CleanroomMC/HadEnoughItems/commit/46a1f35130e2b95951fcb1cbb182b8bd743358de)]*

### First-time Contributors

- **[@Mipsters](https://github.com/Mipsters) made their first contribution!**
- **[@XiNiHa](https://github.com/XiNiHa) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.12.7...v3.12.8

## v3.12.7 - 2016-10-10

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [56d17c0](https://github.com/CleanroomMC/HadEnoughItems/commit/56d17c0aa62a353d58469027805e07706ad4c42b)]*
- Catch and log tooltips that would crash *[commit by [@mezz](https://github.com/mezz) in [5dacc83](https://github.com/CleanroomMC/HadEnoughItems/commit/5dacc83b3d377c56b151b8d4cd4c2816b4fb8bbe)]*
- Add better handling for recipe transfer into restricted slots *[commit by [@mezz](https://github.com/mezz) in [b3a0559](https://github.com/CleanroomMC/HadEnoughItems/commit/b3a055925059061ac3a315148040950bc82b2f66)]*
- Fix #513 Shift-[+] can result in lost items on restricted inventories *[commit by [@mezz](https://github.com/mezz) in [ce47226](https://github.com/CleanroomMC/HadEnoughItems/commit/ce47226cd6e8a77df54cf709659777eed743979f)]*
    *[Fixes issue #513]*
- Minor cleanup *[commit by [@mezz](https://github.com/mezz) in [54b251d](https://github.com/CleanroomMC/HadEnoughItems/commit/54b251d37a8a2c9d882136f29f2d5bc734892867)]*
- Update MCP and Forge *[commit by [@mezz](https://github.com/mezz) in [0d902cd](https://github.com/CleanroomMC/HadEnoughItems/commit/0d902cd3a58b4103c41c33926066739a9589a58f)]*
- Fix missing mod name on items with names that match the mod name *[commit by [@mezz](https://github.com/mezz) in [d1b1703](https://github.com/CleanroomMC/HadEnoughItems/commit/d1b17031e759a404ab194546b5a26ae5eea306d3)]*
- Added polish (pl_PL) translation *[commit by [@maciekmm](https://github.com/maciekmm) in [e586090](https://github.com/CleanroomMC/HadEnoughItems/commit/e5860906d4a5939ef1bdd4968fdcf02f0b0ff200)]*
- Add ar_SA.lan *[commit by [@EZtouch](https://github.com/EZtouch) in [096f7f0](https://github.com/CleanroomMC/HadEnoughItems/commit/096f7f07cf50efdb7bff2560c24f0d778d3c7ffc)]*
- Update de_DE.lang *[commit by Manuel Kracht in [a242cbd](https://github.com/CleanroomMC/HadEnoughItems/commit/a242cbdd8a500b4f2b0598725dbdf4af6642b05c)]*
- Italian lang *[commit by [@zabi94](https://github.com/zabi94) in [08cbff6](https://github.com/CleanroomMC/HadEnoughItems/commit/08cbff66bbe7e3cd1acd075bcbe59f787b44a2d8)]*
- Add en_AU translation *[commit by [@AtomicBlom](https://github.com/AtomicBlom) in [dc71301](https://github.com/CleanroomMC/HadEnoughItems/commit/dc7130157ce7399cbf69d507ca25a82876c6e51d)]*
- Add back missing search config keys for cs_CZ localization *[commit by [@mezz](https://github.com/mezz) in [ae5beb4](https://github.com/CleanroomMC/HadEnoughItems/commit/ae5beb4e9e24aa2c90f47b326a7f4472eca03f0b)]*
- Fix a missing nullable annotation *[commit by [@mezz](https://github.com/mezz) in [717734c](https://github.com/CleanroomMC/HadEnoughItems/commit/717734c3643b5bada2586ac4730c66d846107266)]*

### First-time Contributors

- **[@maciekmm](https://github.com/maciekmm) made their first contribution!**
- **[@EZtouch](https://github.com/EZtouch) made their first contribution!**
- **[@zabi94](https://github.com/zabi94) made their first contribution!**
- **[@AtomicBlom](https://github.com/AtomicBlom) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.12.6...v3.12.7

## v3.12.6 - 2016-10-08

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [47afa1a](https://github.com/CleanroomMC/HadEnoughItems/commit/47afa1a9f57e85060c363db447eca023ed378717)]*
- Reformat code and javadocs *[commit by [@mezz](https://github.com/mezz) in [0b3ecde](https://github.com/CleanroomMC/HadEnoughItems/commit/0b3ecde10db7b37a77ab2c4b3ea8af72c3e9de58)]*
- Reload ItemList after config changes instead of reloading everything *[commit by [@mezz](https://github.com/mezz) in [eff4127](https://github.com/CleanroomMC/HadEnoughItems/commit/eff412772285de47aeafd8b8a41136bbc0d94fbb)]*
- Organize the JEI startup code *[commit by [@mezz](https://github.com/mezz) in [6e16fb2](https://github.com/CleanroomMC/HadEnoughItems/commit/6e16fb2b193f437af3adedbd32e2e4bfa75da8f4)]*
- Add back the search options *[commit by [@mezz](https://github.com/mezz) in [bb40fe5](https://github.com/CleanroomMC/HadEnoughItems/commit/bb40fe52c88286915bc6c449f29953360789607c)]*
- Protect against ItemStack crashes in ErrorUtil logging *[commit by [@mezz](https://github.com/mezz) in [225f10c](https://github.com/CleanroomMC/HadEnoughItems/commit/225f10cdc8cf33c04a65e5cabe7c839bd231a2a8)]*
- Protect against more ItemStack crashes *[commit by [@mezz](https://github.com/mezz) in [2a28633](https://github.com/CleanroomMC/HadEnoughItems/commit/2a286330bebddb67daa2e0419a328a220f3de858)]*
- Update ErrorUtil for printing errors by using the new ingredient methods *[commit by [@mezz](https://github.com/mezz) in [e47d5e6](https://github.com/CleanroomMC/HadEnoughItems/commit/e47d5e6668d5ea802b4c5733f4d9db4807c5e68a)]*
- Protect against more ItemStack crashes *[commit by [@mezz](https://github.com/mezz) in [f14302d](https://github.com/CleanroomMC/HadEnoughItems/commit/f14302dbc52c358596a86b35d882f1f922f72159)]*
- Fix #500 Crash from broken itemStacks *[commit by [@mezz](https://github.com/mezz) in [27468ce](https://github.com/CleanroomMC/HadEnoughItems/commit/27468cea09937824574e1a774ebf5e62e80f2111)]*
    *[Fixes issue #500]*
- Add log to detect broken ingredient registration *[commit by [@mezz](https://github.com/mezz) in [a3014cc](https://github.com/CleanroomMC/HadEnoughItems/commit/a3014ccc68b112bc25bf2acd6e3e5795eb40b1ae)]*
- Add log times for sending the runtime to plugins *[commit by [@mezz](https://github.com/mezz) in [4ae984d](https://github.com/CleanroomMC/HadEnoughItems/commit/4ae984df9717562ba0e7df8d5823e6c0b392e89f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.12.5...v3.12.6

## v3.12.5 - 2016-10-04

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [9eee457](https://github.com/CleanroomMC/HadEnoughItems/commit/9eee4571d8b5ca463f732dfd40b191401f60c478)]*
- Fix #493 Prevent race condition where JEI gets loaded twice *[commit by [@mezz](https://github.com/mezz) in [cac8d77](https://github.com/CleanroomMC/HadEnoughItems/commit/cac8d77c824a4106603e6f94dd1a305c615f5bd0)]*
    *[Fixes issue #493]*
- Update sv_SE.lang *[commit by [@Regnander](https://github.com/Regnander) in [6d3ca37](https://github.com/CleanroomMC/HadEnoughItems/commit/6d3ca37ee6218b6bfd656a1e1c42bdd282cd0876)]*
- Defend against crashes from recipes (#488, #491, #497) *[commit by [@mezz](https://github.com/mezz) in [f0463ac](https://github.com/CleanroomMC/HadEnoughItems/commit/f0463ac52dd8dcb6f91625dfbc216d13dad65dc2)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.12.4...v3.12.5

## v3.12.4 - 2016-10-03

### Other

- Add "universal" recipe transfer helper for mods with auto-crafting *[commit by [@mezz](https://github.com/mezz) in [34abb1a](https://github.com/CleanroomMC/HadEnoughItems/commit/34abb1a05ac72b233066d4831ba6a0f19ef11c62)]*
- Clean up missing nullable and deprecated annotations *[commit by [@mezz](https://github.com/mezz) in [97a7e25](https://github.com/CleanroomMC/HadEnoughItems/commit/97a7e257a4ecfe6c2ecf51d91bae74020b247624)]*
- Update mod examples in README *[commit by [@mezz](https://github.com/mezz) in [071d4c5](https://github.com/CleanroomMC/HadEnoughItems/commit/071d4c52f1de4abe272880e54469408df36c3524)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.12.3...v3.12.4

## v3.12.3 - 2016-10-02

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [ea4c088](https://github.com/CleanroomMC/HadEnoughItems/commit/ea4c088c51eae9450e102f2edd289f6a3d4b5ff9)]*
- Fix the item subtypeRegistry *[commit by [@mezz](https://github.com/mezz) in [fa8b37e](https://github.com/CleanroomMC/HadEnoughItems/commit/fa8b37e82b0a68c08d20e35ccdbc7267a1494a2d)]*
- Update MCP mappings *[commit by [@mezz](https://github.com/mezz) in [684b1f0](https://github.com/CleanroomMC/HadEnoughItems/commit/684b1f04c7eb7e3701f25f8e6b7e2de903c49106)]*
- Ctrl-Click the config button to toggle cheat mode *[commit by [@mezz](https://github.com/mezz) in [f754f87](https://github.com/CleanroomMC/HadEnoughItems/commit/f754f872d86c75a4876b2a529b2bdcc28cd2176a)]*
- Small fix to allow looking up similar items with IRecipeRegistryPlugins *[commit by [@mezz](https://github.com/mezz) in [d32e879](https://github.com/CleanroomMC/HadEnoughItems/commit/d32e87910987797b5c476b7bf8dd4d56f46e5656)]*
- Fix #473 Keep recipe category items in order of registration *[commit by [@mezz](https://github.com/mezz) in [516ce1d](https://github.com/CleanroomMC/HadEnoughItems/commit/516ce1d0b6011e135f25b72048fe2982167e92fc)]*
    *[Fixes issue #473]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.12.2...v3.12.3

## v3.12.2 - 2016-09-30

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [447fbf7](https://github.com/CleanroomMC/HadEnoughItems/commit/447fbf72861fe26db690eadfef3be936574574d5)]*
- Stop intercepting clicks at the top of tall GUIs *[commit by [@mezz](https://github.com/mezz) in [1f753ff](https://github.com/CleanroomMC/HadEnoughItems/commit/1f753fff7d79fed6eeb64eb228a4a59c742e5a45)]*
- Fix recipe transfer when connected to a server *[commit by [@mezz](https://github.com/mezz) in [447210e](https://github.com/CleanroomMC/HadEnoughItems/commit/447210e61aaf7d4c60c9bdeee65047b0ae6caeb4)]*
- Fix #475 Item list not responding to keyboard inputs *[commit by [@mezz](https://github.com/mezz) in [008321f](https://github.com/CleanroomMC/HadEnoughItems/commit/008321fb8e3df6fab84f257596b511e66b26f3a7)]*
    *[Fixes issue #475]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.12.1...v3.12.2

## v3.12.1 - 2016-09-30

### Other

- Fix #472 item blacklist loading. Small refactor to reduce global state. *[commit by [@mezz](https://github.com/mezz) in [d9de4a9](https://github.com/CleanroomMC/HadEnoughItems/commit/d9de4a993c881fc3257fd7ecd431a720546b2272)]*
    *[Fixes issue #472]*
- Allow IGuiIngredientGroup.set(null) to make implementation logic easier *[commit by [@mezz](https://github.com/mezz) in [10c791d](https://github.com/CleanroomMC/HadEnoughItems/commit/10c791de79c36840b00266a9da8defb7b086e529)]*
- Add more startup time logging to help diagnose issues *[commit by [@mezz](https://github.com/mezz) in [40f69a3](https://github.com/CleanroomMC/HadEnoughItems/commit/40f69a343822340a9dcd537d6a4d1e5bf37bdf3f)]*
- Catch more crashes during recipe registry startup *[commit by [@mezz](https://github.com/mezz) in [bb1f40d](https://github.com/CleanroomMC/HadEnoughItems/commit/bb1f40df3e8ad598d8e9e9de77155f6a310be49a)]*
- Fix #468 Cheating mode is not working in Survival on Servers *[commit by [@mezz](https://github.com/mezz) in [c0b5128](https://github.com/CleanroomMC/HadEnoughItems/commit/c0b51285ec6e8c683b47e8374a539b99347a8677)]*
    *[Fixes issue #468]*
- Update ja_JP.lang *[commit by [@CrafterKina](https://github.com/CrafterKina) in [058d7f2](https://github.com/CleanroomMC/HadEnoughItems/commit/058d7f22055ec03bce26b5f15ed80f7f81b12b6b)]*
- Close #451 Show "Smelts # items" for furnace fuels *[commit by [@mezz](https://github.com/mezz) in [532dedf](https://github.com/CleanroomMC/HadEnoughItems/commit/532dedfeefa37e323e7dccf330963b7c0835ece3)]*
    *[Fixes issue #451]*
- Fix a crash in ErrorUtil from other broken mods *[commit by [@mezz](https://github.com/mezz) in [4b666cd](https://github.com/CleanroomMC/HadEnoughItems/commit/4b666cdfbb50ea6398b7a2dfe4b82810da9617d5)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.12.0...v3.12.1

## v3.12.0 - 2016-09-28

### Other

- Close #203 Add IRecipeRegistryPlugin for full control of recipe lookups *[commit by [@mezz](https://github.com/mezz) in [4d06d87](https://github.com/CleanroomMC/HadEnoughItems/commit/4d06d87fd392a52d29419ff29e6cb3fd69a9f751), issue by [@Rsslone](https://github.com/Rsslone)]*
- Delete translation keys for config options that were removed *[commit by [@mezz](https://github.com/mezz) in [fe43a59](https://github.com/CleanroomMC/HadEnoughItems/commit/fe43a59808959ce5a48adeb85aed9a1ac10f5346)]*
- Fix item descriptions not showing all the item variations *[commit by [@mezz](https://github.com/mezz) in [863d2d6](https://github.com/CleanroomMC/HadEnoughItems/commit/863d2d62fc57d1a71a10e73cb4b64ba3b10d23dd)]*
- Fix #463 Unable to transfer recipes that have a null ingredient *[commit by [@mezz](https://github.com/mezz) in [79579d1](https://github.com/CleanroomMC/HadEnoughItems/commit/79579d13bcdcdc5fe355f57987fafa031a2e62d0)]*
    *[Fixes issue #463]*
- Create cs_CZ.lang *[commit by Astra3 in [be6290c](https://github.com/CleanroomMC/HadEnoughItems/commit/be6290cb3ea198ed2a313675515daab2702007e9)]*
- Add brewing step information for modded potions *[commit by [@mezz](https://github.com/mezz) in [e1e4440](https://github.com/CleanroomMC/HadEnoughItems/commit/e1e4440962cb4a85609878bc7973e696c4cc5b8f)]*
- Try to make IGuiIngredientGroup.set(IIngredients) work for more cases *[commit by [@mezz](https://github.com/mezz) in [1939894](https://github.com/CleanroomMC/HadEnoughItems/commit/193989445b82ab3377d264f2d352381f47ae6d04)]*
- Deprecate IGuiIngredientGroup.setFromRecipe *[commit by [@mezz](https://github.com/mezz) in [08a6be2](https://github.com/CleanroomMC/HadEnoughItems/commit/08a6be2e1b69556ba6c9d38dfbcf16f752724550)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.11.2...v3.12.0

## v3.11.2 - 2016-09-27

### Other

- Add type-safe methods to ICraftingGridHelper *[commit by [@mezz](https://github.com/mezz) in [fc87a51](https://github.com/CleanroomMC/HadEnoughItems/commit/fc87a51a04806e5c5aa38fb548f1ce92502cf75f)]*
- Add a singular "setInput" method to IIngredients *[commit by [@mezz](https://github.com/mezz) in [469fd82](https://github.com/CleanroomMC/HadEnoughItems/commit/469fd8216b774f6fa60b4d58b511e5e94418cdae)]*
- Fix item list highlight OpenGL issue *[commit by [@mezz](https://github.com/mezz) in [3d4b37e](https://github.com/CleanroomMC/HadEnoughItems/commit/3d4b37e8c760df6a6765c1017316671dc28bdbd1)]*
- Match vanilla highlight code exactly *[commit by [@mezz](https://github.com/mezz) in [6a42897](https://github.com/CleanroomMC/HadEnoughItems/commit/6a42897b84c3d37175e43d33a1ff82f209690ce8)]*
- Fix some items disappearing when highlighted in the item list *[commit by [@mezz](https://github.com/mezz) in [42dde94](https://github.com/CleanroomMC/HadEnoughItems/commit/42dde94c25cc63ec18943247118a4df4c878fd6d)]*
- Fix #445 Make cheat mode respect canceled give CommandEvents *[commit by [@mezz](https://github.com/mezz) in [edbbfc2](https://github.com/CleanroomMC/HadEnoughItems/commit/edbbfc2fe6b40ac75ef51949af497a16795736f7)]*
    *[Fixes issue #445]*
- Fix #194 Allow null in item rotations *[commit by [@mezz](https://github.com/mezz) in [5768121](https://github.com/CleanroomMC/HadEnoughItems/commit/57681213c8486015bc59bf78a68b76f79a056b97), issue by [@Goldenlion5648](https://github.com/Goldenlion5648)]*
- Fix #454 Crash when viewing all recipes *[commit by [@mezz](https://github.com/mezz) in [c1d0e54](https://github.com/CleanroomMC/HadEnoughItems/commit/c1d0e5453509d114b8bde39d3d6e63c72d587632)]*
    *[Fixes issue #454]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.11.1...v3.11.2

## v3.11.1 - 2016-09-26

### Other

- Prevent returning null from IIngredients *[commit by [@mezz](https://github.com/mezz) in [3fe305f](https://github.com/CleanroomMC/HadEnoughItems/commit/3fe305fe122f32ff499349f3b903c29fd4e1f94a)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.11.0...v3.11.1

## v3.11.0 - 2016-09-25

### Other

- Close #282 Allow non-item/fluid ingredients. BIG BIG BIG refactor *[commit by [@mezz](https://github.com/mezz) in [35ad02e](https://github.com/CleanroomMC/HadEnoughItems/commit/35ad02efa0a7407fe05c8c1ad3b433ad0acaa4b0), issue by [@witz1345](https://github.com/witz1345)]*
- Fix recipe lookups for filled fluid containers *[commit by [@mezz](https://github.com/mezz) in [85d763d](https://github.com/CleanroomMC/HadEnoughItems/commit/85d763d776c52ec2d9513ce7d7470bb84c1d3b1c)]*
- Create zh_TW.lang *[commit by [@HeartyYF](https://github.com/HeartyYF) in [f189dd9](https://github.com/CleanroomMC/HadEnoughItems/commit/f189dd98903212e82fc062bf709ab82e35b46561)]*
- Fix Readme badge hyperlink *[commit by [@mezz](https://github.com/mezz) in [75a237e](https://github.com/CleanroomMC/HadEnoughItems/commit/75a237e672eea90edd5d7b68785d94fdbc223726)]*
- Make the Build status badge style match the others *[commit by [@mezz](https://github.com/mezz) in [0090822](https://github.com/CleanroomMC/HadEnoughItems/commit/00908225b6d026636389656479a0a5d1388cef18)]*
- Rearrange Readme badges *[commit by [@mezz](https://github.com/mezz) in [ba25b5d](https://github.com/CleanroomMC/HadEnoughItems/commit/ba25b5d9cd52f2fe82fa1afe8c54f5a56789eeb7)]*
- Add fancy Curse badges to the Readme *[commit by [@mezz](https://github.com/mezz) in [77d69ec](https://github.com/CleanroomMC/HadEnoughItems/commit/77d69ec92bf19bfa14c97119b4546a6ceb871c77)]*
- Add Iron Backpacks's JEI integration to ReadMe examples *[commit by [@gr8pefish](https://github.com/gr8pefish) in [8f99e14](https://github.com/CleanroomMC/HadEnoughItems/commit/8f99e143c74bfba6c351ba0297723f55c54719de)]*
- Fix recipe handlers for recipes that inherit from vanilla recipe classes *[commit by [@mezz](https://github.com/mezz) in [97f4d60](https://github.com/CleanroomMC/HadEnoughItems/commit/97f4d6092270c3ca9ceebb41fb40489ae21ab673)]*
- Create sv_SE.lang *[commit by [@Regnander](https://github.com/Regnander) in [5a60d11](https://github.com/CleanroomMC/HadEnoughItems/commit/5a60d1167f7e27d53da530963645e4e1af4d36e0)]*
- Create ja_JP.lang *[commit by [@CrafterKina](https://github.com/CrafterKina) in [9313252](https://github.com/CleanroomMC/HadEnoughItems/commit/931325260f356d48121b44737eb0feaf43788ba6)]*
- Update ru_RU.lang *[commit by Alexey Krainev in [0c744a6](https://github.com/CleanroomMC/HadEnoughItems/commit/0c744a60781eb90b5680ebc32c35233583455fcb)]*
- Fix #444 Crash from color search tooltip *[commit by [@mezz](https://github.com/mezz) in [5808b7f](https://github.com/CleanroomMC/HadEnoughItems/commit/5808b7f5406a7d317116b180c0cefc8b061e22a1)]*
    *[Fixes issue #444]*
- Move background texture strings to Constants *[commit by [@mezz](https://github.com/mezz) in [a860ced](https://github.com/CleanroomMC/HadEnoughItems/commit/a860ced1638c199e54786396489fe4635166cb01)]*
- Update ru_RU.lang *[commit by [@mezz](https://github.com/mezz) in [98c3f17](https://github.com/CleanroomMC/HadEnoughItems/commit/98c3f17a2c635fc6aff8d3b108c84b9a256a97b8)]*

### First-time Contributors

- **[@HeartyYF](https://github.com/HeartyYF) made their first contribution!**
- **[@gr8pefish](https://github.com/gr8pefish) made their first contribution!**
- **[@Regnander](https://github.com/Regnander) made their first contribution!**
- **[@CrafterKina](https://github.com/CrafterKina) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.10.0...v3.11.0

## v3.10.0 - 2016-09-20

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [1df4410](https://github.com/CleanroomMC/HadEnoughItems/commit/1df44108f4e0472109681069ba0e3277d7ed3e34)]*
- Add package annotations for default Nonnull, fix up inspection warnings *[commit by [@mezz](https://github.com/mezz) in [9bb4147](https://github.com/CleanroomMC/HadEnoughItems/commit/9bb41476be968ea211592094e58e17f447058c2f)]*
- Update ISSUE_TEMPLATE to include note about FEI *[commit by [@mezz](https://github.com/mezz) in [b48c2ac](https://github.com/CleanroomMC/HadEnoughItems/commit/b48c2acb7f92292d68fb33dc67c76c647e0d79ee)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.9.7...v3.10.0

## v3.9.7 - 2016-09-19

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [5bdc9c9](https://github.com/CleanroomMC/HadEnoughItems/commit/5bdc9c97c1ac3470ed38446e064d1c957ffdbb1c)]*
- #433 Stop the ItemList's base list from unloading under memory pressure *[commit by [@mezz](https://github.com/mezz) in [f5f267e](https://github.com/CleanroomMC/HadEnoughItems/commit/f5f267e0b7e30e77df3cc7028cf90c12d04c7dae)]*
- #433 Prevent log spam from Color Search *[commit by [@mezz](https://github.com/mezz) in [8ed97ad](https://github.com/CleanroomMC/HadEnoughItems/commit/8ed97ad223d22e574911214f376e694030f98ed9)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.9.6...v3.9.7

## v3.9.6 - 2016-09-19

### Other

- Add an API method to get the filtered item list from IItemListOverlay *[commit by [@mezz](https://github.com/mezz) in [a70eac9](https://github.com/CleanroomMC/HadEnoughItems/commit/a70eac9c91a6c7ab33c13abcba0b7c934e65756b)]*
- Simplify github ISSUE_TEMPLATE *[commit by [@mezz](https://github.com/mezz) in [329ea4b](https://github.com/CleanroomMC/HadEnoughItems/commit/329ea4b8a929c2f107fc3a68ee5a4f916651ead2)]*
- #391 Fix recipe lookup for creating basic banners *[commit by [@mezz](https://github.com/mezz) in [5153836](https://github.com/CleanroomMC/HadEnoughItems/commit/5153836e2e9fcdef378e5e1ef2811ac51296a64a)]*
- Fix #429 Crash when a recipeCategory is missing *[commit by [@mezz](https://github.com/mezz) in [f5ff94b](https://github.com/CleanroomMC/HadEnoughItems/commit/f5ff94b09a2cd2e09addf0a1bba069fb5a2d7505)]*
    *[Fixes issue #429]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.9.5...v3.9.6

## v3.9.5 - 2016-09-16

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [fb588d9](https://github.com/CleanroomMC/HadEnoughItems/commit/fb588d94d52d94a0aa5755e6312e231f72bf35e9)]*
- Fix #428 Recipe transfer not working *[commit by [@mezz](https://github.com/mezz) in [b19042a](https://github.com/CleanroomMC/HadEnoughItems/commit/b19042a5a645bb321a5074279dbc4cdd833f97ab)]*
    *[Fixes issue #428]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.9.4...v3.9.5

## v3.9.4 - 2016-09-16

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [0a5829b](https://github.com/CleanroomMC/HadEnoughItems/commit/0a5829bc12d002f034a8d095e2e8711de807ae1f)]*
- Split the BasicRecipeTransferHandler into client and server-side parts *[commit by [@mezz](https://github.com/mezz) in [701a720](https://github.com/CleanroomMC/HadEnoughItems/commit/701a720ac83dbfcacb72ab0ad7faa4acdf6cb103)]*
- Fix #419 Recipe transfer to brewing stand unbrews potions *[commit by [@mezz](https://github.com/mezz) in [e1303fc](https://github.com/CleanroomMC/HadEnoughItems/commit/e1303fce0b04457825f9022dd42a1f7b0c41bedd)]*
    *[Fixes issue #419]*
- #419 Fix off-by-one issue with transferring recipes in the brewing stand *[commit by [@mezz](https://github.com/mezz) in [fa8ef7d](https://github.com/CleanroomMC/HadEnoughItems/commit/fa8ef7d6a83fbc1b09445642c20b47fe8020b681)]*
- Use ForgeRegistries instead of the Block and Item ones *[commit by [@mezz](https://github.com/mezz) in [3033ece](https://github.com/CleanroomMC/HadEnoughItems/commit/3033ece842f9fdecd4e5cd6e6ab9d7065c09ed1d)]*
- Get ModName from items more efficiently *[commit by [@mezz](https://github.com/mezz) in [4c448fe](https://github.com/CleanroomMC/HadEnoughItems/commit/4c448fe9d91337d243e1461a5197641dcc3fddb8)]*
- Fix a broken javadoc *[commit by [@mezz](https://github.com/mezz) in [0fbd364](https://github.com/CleanroomMC/HadEnoughItems/commit/0fbd36439c853a60305a75f7ceb539a9562d1068)]*
- Defend against some more common modded item crashes *[commit by [@mezz](https://github.com/mezz) in [0eb067f](https://github.com/CleanroomMC/HadEnoughItems/commit/0eb067f5522b5f45199dfee932e81f2b9affbe43)]*
- Update zh_CN.lang *[commit by [@3TUSK](https://github.com/3TUSK) in [a2ede31](https://github.com/CleanroomMC/HadEnoughItems/commit/a2ede317e88e6b7cb7589dac60b3ebe1033dadd8)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.9.3...v3.9.4

## v3.9.3 - 2016-09-11

### Other

- Bump Version *[commit by [@mezz](https://github.com/mezz) in [0b48a04](https://github.com/CleanroomMC/HadEnoughItems/commit/0b48a047e6f9704d4a00a0500b9f3839ec51f015)]*
- Display multiple Recipe Category Crafting Items at the top *[commit by [@mezz](https://github.com/mezz) in [6746010](https://github.com/CleanroomMC/HadEnoughItems/commit/674601075a6068cf3017689bf0ec61a4792d41a0)]*
- Add better null check for Recipe Category Crafting Item registration *[commit by [@mezz](https://github.com/mezz) in [79e9b20](https://github.com/CleanroomMC/HadEnoughItems/commit/79e9b20ad2c5c2322eace83a1ee57f7451e46f13)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.9.2...v3.9.3

## v3.9.2 - 2016-09-11

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [72003ff](https://github.com/CleanroomMC/HadEnoughItems/commit/72003ff1849236d0f7db829d45e6df4dac951f99)]*
- Close #111 Add config option to center the search bar *[commit by [@mezz](https://github.com/mezz) in [e6f14f2](https://github.com/CleanroomMC/HadEnoughItems/commit/e6f14f2f42c95b393bacb1ef4e951af11adfcf32), issue by [@IntegerLimit](https://github.com/IntegerLimit)]*
- Change "Config" tooltip to "JEI Config" *[commit by [@mezz](https://github.com/mezz) in [6e4e8ed](https://github.com/CleanroomMC/HadEnoughItems/commit/6e4e8ed6453d73751b7f0ace4f74f5d54c1bac11)]*
- Log plugin load times in milliseconds instead of seconds *[commit by [@mezz](https://github.com/mezz) in [9f10e29](https://github.com/CleanroomMC/HadEnoughItems/commit/9f10e2939dfe58faeea3fc204bb2367aac7d88c4)]*
- Remove a couple never-used config options *[commit by [@mezz](https://github.com/mezz) in [c2bac8c](https://github.com/CleanroomMC/HadEnoughItems/commit/c2bac8ca45783e13fd52745ad27edae2ffb61c6b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.9.1...v3.9.2

## v3.9.1 - 2016-09-11

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [eec72f0](https://github.com/CleanroomMC/HadEnoughItems/commit/eec72f09429212959eb3785813ba08424ef1e547)]*
- Add hotkey to toggle item cheating mode *[commit by [@mezz](https://github.com/mezz) in [ea8d951](https://github.com/CleanroomMC/HadEnoughItems/commit/ea8d9516024454b5763ad9c874edf5612802df04)]*
- Close #301 When viewing a recipe, disable cheating items *[commit by [@mezz](https://github.com/mezz) in [9e6c480](https://github.com/CleanroomMC/HadEnoughItems/commit/9e6c48077358ee1ac5cc5b0c37439548c6710102)]*
    *[Fixes issue #301]*
- Fix a bug that changes the NbtTagCombound of the original ItemStack if it has capabilities *[commit by [@Nedelosk](https://github.com/Nedelosk) in [92348d7](https://github.com/CleanroomMC/HadEnoughItems/commit/92348d7d98c3c7297ce169ead5d60a90c8d35e68)]*
- Prevent ForgeCaps from being set with zero size *[commit by [@droidicus](https://github.com/droidicus) in [9bd0ee5](https://github.com/CleanroomMC/HadEnoughItems/commit/9bd0ee5598e8a8a83319aa375124e666a91db0a3)]*
- Add Bulgarian Localization *[commit by [@sokratis12GR](https://github.com/sokratis12GR) in [ecba234](https://github.com/CleanroomMC/HadEnoughItems/commit/ecba234a91a9ec17631b83975326e6f2c88bd8ac)]*
- Create a proper SubtypeInterpreter for potion items *[commit by [@mezz](https://github.com/mezz) in [69c19f6](https://github.com/CleanroomMC/HadEnoughItems/commit/69c19f69ca0cd3d6a28ea803e71e3ce44fc8b083)]*
- Create es_ES.lang *[commit by [@xlicer](https://github.com/xlicer) in [6139821](https://github.com/CleanroomMC/HadEnoughItems/commit/6139821e664b0ba44c4e1d6b6cf1cf0513501575)]*

### First-time Contributors

- **[@Nedelosk](https://github.com/Nedelosk) made their first contribution!**
- **[@droidicus](https://github.com/droidicus) made their first contribution!**
- **[@sokratis12GR](https://github.com/sokratis12GR) made their first contribution!**
- **[@xlicer](https://github.com/xlicer) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.9.0...v3.9.1

## v3.9.0 - 2016-08-15

### Other

- Close #393 Support Java 6 *[commit by [@mezz](https://github.com/mezz) in [b917fad](https://github.com/CleanroomMC/HadEnoughItems/commit/b917fad46e2af4aeb2793d7ed99f1ee0c519a34c)]*
    *[Fixes issue #393]*
- Update issue template to include NEI feature spreadsheet *[commit by [@mezz](https://github.com/mezz) in [ddc617c](https://github.com/CleanroomMC/HadEnoughItems/commit/ddc617c55cec8d5c4f11d68f89be6ce16d2a1023)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.8.1...v3.9.0

## v3.8.1 - 2016-08-13

### Other

- Fix drawing order of the recipe transfer tooltip again *[commit by [@mezz](https://github.com/mezz) in [2add61f](https://github.com/CleanroomMC/HadEnoughItems/commit/2add61fc9c60ab4eeae7e0c323f35d9d9e49b16e)]*
- Close #388 Provide ItemStack context in drawHoveringText calls *[commit by [@mezz](https://github.com/mezz) in [311c538](https://github.com/CleanroomMC/HadEnoughItems/commit/311c5386075c4c35b76021cbb3656b06c2ab47b1)]*
    *[Fixes issue #388]*
- Update ru_RU.lang *[commit by Alexey Krainev in [cf5aa48](https://github.com/CleanroomMC/HadEnoughItems/commit/cf5aa48b62b87b8dc3c32aa2d530cae1c1c143c2)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.8.0...v3.8.1

## v3.8.0 - 2016-08-11

### Other

- Add generics for RecipeTransfer API *[commit by [@mezz](https://github.com/mezz) in [c77b514](https://github.com/CleanroomMC/HadEnoughItems/commit/c77b5144ec7798e5b32d7db4c648680e84000f46)]*
- Fix #284 Improve recipe transfer error messages *[commit by [@mezz](https://github.com/mezz) in [7503b98](https://github.com/CleanroomMC/HadEnoughItems/commit/7503b981cfcd7ab3d06bfe32d1b8e7848b746cff)]*
    *[Fixes issue #284]*
- Fix drawing order of the recipe transfer tooltip *[commit by [@mezz](https://github.com/mezz) in [c01bbf9](https://github.com/CleanroomMC/HadEnoughItems/commit/c01bbf9e17f2f68becec6f7dc78f1d96afc0fc37)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.12...v3.8.0

## v3.7.12 - 2016-08-11

### Other

- Update Forge *[commit by [@mezz](https://github.com/mezz) in [a504336](https://github.com/CleanroomMC/HadEnoughItems/commit/a504336b651f728ab97d8c46c2f2550f1af5fa38)]*
- Fix documentation typo *[commit by [@mezz](https://github.com/mezz) in [ced7bee](https://github.com/CleanroomMC/HadEnoughItems/commit/ced7bee7835d28910c217506e7e0a93694c9faae)]*
- Minor cleanup of previous commit *[commit by [@mezz](https://github.com/mezz) in [8aa5183](https://github.com/CleanroomMC/HadEnoughItems/commit/8aa5183808b74dfa3f965b93eb27e02d6009bb86)]*
- Fix arbitrary item creation and server freeze vulnerability *[commit by [@pau101](https://github.com/pau101) in [32a0163](https://github.com/CleanroomMC/HadEnoughItems/commit/32a016370cfe5d53966be7b8133ef4c4fe469afe)]*

### First-time Contributors

- **[@pau101](https://github.com/pau101) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.11...v3.7.12

## v3.7.11 - 2016-08-07

### Other

- Fix #375 Fix lookup of fluids in recipes when clicking them *[commit by [@mezz](https://github.com/mezz) in [5689608](https://github.com/CleanroomMC/HadEnoughItems/commit/568960886949d3e1ed65bcfd68699f0717a44980)]*
    *[Fixes issue #375]*
- Update Forge *[commit by [@mezz](https://github.com/mezz) in [d13a0c7](https://github.com/CleanroomMC/HadEnoughItems/commit/d13a0c7f98db526e2a8ae7a2a15d1f7658a140a8)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.10...v3.7.11

## v3.7.10 - 2016-08-05

### Other

- Fix #374 Crash from broken error message on startup *[commit by [@mezz](https://github.com/mezz) in [a99b49c](https://github.com/CleanroomMC/HadEnoughItems/commit/a99b49c4576705cf7fa73225a0b5bb533abe5f61)]*
    *[Fixes issue #374]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.9...v3.7.10

## v3.7.9 - 2016-08-02

### Other

- Automatically differentiate fluid container items *[commit by [@mezz](https://github.com/mezz) in [9835032](https://github.com/CleanroomMC/HadEnoughItems/commit/983503201e1fa0e5c793f297aa4cb06b8e4897c1)]*
- Fix #327 ISubtypeRegistry cannot be used for damageable items *[commit by [@mezz](https://github.com/mezz) in [f8e5dec](https://github.com/CleanroomMC/HadEnoughItems/commit/f8e5dec448d3cce3c7d002114914975b149f715f)]*
    *[Fixes issue #327]*
- Improve API documentation *[commit by [@mezz](https://github.com/mezz) in [dafbdbc](https://github.com/CleanroomMC/HadEnoughItems/commit/dafbdbc06b5195a2662aae0b7070cbff82dae5c6)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.8...v3.7.9

## v3.7.8 - 2016-07-18

### Other

- Fix #362 NoClassDefFoundError realmsclient/gui/ChatFormatting *[commit by [@mezz](https://github.com/mezz) in [797301f](https://github.com/CleanroomMC/HadEnoughItems/commit/797301f52fc04d328165ed92bf1293ed6cac31e6)]*
    *[Fixes issue #362]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.7...v3.7.8

## v3.7.7 - 2016-07-17

### Other

- Add ItemList stack highlighting from API *[commit by [@Vexatos](https://github.com/Vexatos) in [7852d4b](https://github.com/CleanroomMC/HadEnoughItems/commit/7852d4bc747912b01cb1dfa7764489f899d14f6c)]*
- Update ru_RU.lang *[commit by Alexey Krainev in [2d50e6a](https://github.com/CleanroomMC/HadEnoughItems/commit/2d50e6a08ba8ccab756b0e8bb0f2d1e4bcaaad63)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.6...v3.7.7

## v3.7.6 - 2016-07-14

### Other

- Fix #358 Protect against crash from broken smelting recipes *[commit by [@mezz](https://github.com/mezz) in [91c2e0f](https://github.com/CleanroomMC/HadEnoughItems/commit/91c2e0f6917f2be4df69750249985bc574deca3e)]*
    *[Fixes issue #358]*
- Update README *[commit by [@mezz](https://github.com/mezz) in [605d356](https://github.com/CleanroomMC/HadEnoughItems/commit/605d3560ddff89864b29b2a7ece3767510aa4a7f)]*
- Add better logging for startup crash #352 *[commit by [@mezz](https://github.com/mezz) in [a9b1232](https://github.com/CleanroomMC/HadEnoughItems/commit/a9b1232a2b57e299c5dfa1326fb121c18ed10b71)]*
- Fix subtype registry documentation *[commit by [@mezz](https://github.com/mezz) in [834c492](https://github.com/CleanroomMC/HadEnoughItems/commit/834c492f1b00007c38b44c60c02eec75f3ddad47)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.5...v3.7.6

## v3.7.5 - 2016-07-07

### Other

- Fix #347 API Filtering does not properly set the itemlist to page 1 *[commit by [@mezz](https://github.com/mezz) in [87a98f7](https://github.com/CleanroomMC/HadEnoughItems/commit/87a98f7510f5647c66799a72f8f75e35cea18dc5)]*
    *[Fixes issue #347]*
- Fix subtypes for items with empty NBT tags *[commit by [@P3pp3rF1y](https://github.com/P3pp3rF1y) in [ded810d](https://github.com/CleanroomMC/HadEnoughItems/commit/ded810d8a424ed1e959c2999a8a0161372046f40)]*

### First-time Contributors

- **[@P3pp3rF1y](https://github.com/P3pp3rF1y) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.4...v3.7.5

## v3.7.4 - 2016-07-06

### Other

- Fix #199 Correctly restore Keyboard.areRepeatEventsEnabled *[commit by [@mezz](https://github.com/mezz) in [cd1b6c8](https://github.com/CleanroomMC/HadEnoughItems/commit/cd1b6c8feb9a3f580324a5b498267431faaae70c), issue by [@WaitingIdly](https://github.com/WaitingIdly)]*
- Fix #344 Add config to hide player skulls (on by default) to prevent lag *[commit by [@mezz](https://github.com/mezz) in [f542e86](https://github.com/CleanroomMC/HadEnoughItems/commit/f542e8639ce2ae7b69595393c0552b8223765990)]*
    *[Fixes issue #344]*
- Fix #340 Allow creative-mode players to cheat in items *[commit by [@mezz](https://github.com/mezz) in [62c77cd](https://github.com/CleanroomMC/HadEnoughItems/commit/62c77cd82f0bb445d4bf47d41827835e70a11c46)]*
    *[Fixes issue #340]*
- Update ru_RU.lang *[commit by Alexey Krainev in [fbf7d4a](https://github.com/CleanroomMC/HadEnoughItems/commit/fbf7d4a3ec25f61e44a0a6e8506b429129b70dc4)]*
- Fix #336 Change text for "Crafting Table" recipes to "Crafting" *[commit by Prospector in [a9fdfbe](https://github.com/CleanroomMC/HadEnoughItems/commit/a9fdfbe5ba7763f7872a414c0bcd16dfe210939b)]*
    *[Fixes issue #336]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.3...v3.7.4

## v3.7.3 - 2016-06-30

### Other

- Fix crash when using filter text and the ItemListOverlay is not open *[commit by [@mezz](https://github.com/mezz) in [5d08b63](https://github.com/CleanroomMC/HadEnoughItems/commit/5d08b63e91139fbaeeb4e1a26969297e9e6871cf)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.2...v3.7.3

## v3.7.2 - 2016-06-29

### Other

- Update for Minecraft 1.10.2 *[commit by [@mezz](https://github.com/mezz) in [c88aa6c](https://github.com/CleanroomMC/HadEnoughItems/commit/c88aa6c5c078586fa23abaa83309d293cd72ea61)]*
- Minor cleanup *[commit by [@mezz](https://github.com/mezz) in [7f4e95d](https://github.com/CleanroomMC/HadEnoughItems/commit/7f4e95d5b7620a0d304aa73243cd9b3f9737e247)]*
- Exclude broken brewing recipes *[commit by [@mezz](https://github.com/mezz) in [257d985](https://github.com/CleanroomMC/HadEnoughItems/commit/257d985d539c7a9af9f136012eb3122ed32169de)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.1...v3.7.2

## v3.7.1 - 2016-06-27

### Other

- Fix #328 Render fluids in tanks using alpha *[commit by [@mezz](https://github.com/mezz) in [c670ad1](https://github.com/CleanroomMC/HadEnoughItems/commit/c670ad1fe3f05916a65ab18523aee5034baa87c5)]*
    *[Fixes issue #328]*
- Update Forge *[commit by [@mezz](https://github.com/mezz) in [56029e6](https://github.com/CleanroomMC/HadEnoughItems/commit/56029e65b186281c7ba31d74deabe84381c248a0)]*
- Update README for the new JEI API jar *[commit by [@mezz](https://github.com/mezz) in [7a8ae41](https://github.com/CleanroomMC/HadEnoughItems/commit/7a8ae4151ba25c32c241a653d65fd7479fc999a5)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.7.0...v3.7.1

## v3.7.0 - 2016-06-23

### Other

- Update for Minecraft 1.10 *[commit by [@mezz](https://github.com/mezz) in [662ebe3](https://github.com/CleanroomMC/HadEnoughItems/commit/662ebe378b442d223673f5b2be836119a20c5eb5)]*
- Fix API references to internal classes, add API jar *[commit by [@mezz](https://github.com/mezz) in [b63f5d9](https://github.com/CleanroomMC/HadEnoughItems/commit/b63f5d9c46ae1dcd2ba4497a1e4d6b1904541791)]*
- Close #196 Add access to Focus in IRecipeLayout *[commit by [@mezz](https://github.com/mezz) in [82fe1dd](https://github.com/CleanroomMC/HadEnoughItems/commit/82fe1dda063c5d799bf65687943a2ef7e161307c), issue by [@Rsslone](https://github.com/Rsslone)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.6.7...v3.7.0

## v3.6.7 - 2016-06-18

### Other

- Fix #300 Add support for Chinese character input *[commit by [@mezz](https://github.com/mezz) in [7b7b0af](https://github.com/CleanroomMC/HadEnoughItems/commit/7b7b0afcbacd64a6a29d263ba72b5cb363a177de)]*
    *[Fixes issue #300]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.6.6...v3.6.7

## v3.6.6 - 2016-06-18

### Other

- Fix hotkeys not working after resizing screen with a recipe open *[commit by [@mezz](https://github.com/mezz) in [a4ff37b](https://github.com/CleanroomMC/HadEnoughItems/commit/a4ff37bf0285dc5e2da48ee6c6e2aecf81a101c7)]*
- Fix "back" logic bug when moving between recipes of different sizes *[commit by [@mezz](https://github.com/mezz) in [118203a](https://github.com/CleanroomMC/HadEnoughItems/commit/118203acdd2fb002b5925b26d739630a8f402dbf)]*
- Update ru_RU.lang *[commit by Alexey Krainev in [1a7aef5](https://github.com/CleanroomMC/HadEnoughItems/commit/1a7aef553820a497f7266f295ce4f5f92897245c)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.6.5...v3.6.6

## v3.6.5 - 2016-06-17

### Other

- Fix cheating in items with capabilities *[commit by [@mezz](https://github.com/mezz) in [d1d8df2](https://github.com/CleanroomMC/HadEnoughItems/commit/d1d8df2661adcdc696a66af6496ef9f414e9c0fd)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.6.4...v3.6.5

## v3.6.4 - 2016-06-17

### Other

- Fix differentiating items that use capabilities *[commit by [@mezz](https://github.com/mezz) in [0a1994c](https://github.com/CleanroomMC/HadEnoughItems/commit/0a1994cec70cbf511f3cf7238a5fb3be236198cc)]*
- Update ISSUE_TEMPLATE.md *[commit by [@mezz](https://github.com/mezz) in [020dd1f](https://github.com/CleanroomMC/HadEnoughItems/commit/020dd1f8dc99ee74e5d6a81cc47a07b5ed93dbfa)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.6.3...v3.6.4

## v3.6.3 - 2016-06-10

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [12e56ff](https://github.com/CleanroomMC/HadEnoughItems/commit/12e56ffed60f3d1839cfbcfb10d7375e8903a4a7)]*
- Update README example links *[commit by [@mezz](https://github.com/mezz) in [b3fce05](https://github.com/CleanroomMC/HadEnoughItems/commit/b3fce056000ce917ea17f1dcd25b2efa37c27eb8)]*
- Improve error messages *[commit by [@mezz](https://github.com/mezz) in [1d7a7cc](https://github.com/CleanroomMC/HadEnoughItems/commit/1d7a7cc076d4afdbec771932753955f117bbd9ff)]*
- #310 Add better crash message when getting a null bakedModel *[commit by [@mezz](https://github.com/mezz) in [ab8bb32](https://github.com/CleanroomMC/HadEnoughItems/commit/ab8bb32e7d9407161b3bceb0b89f0c424c736abd)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.6.2...v3.6.3

## v3.6.2 - 2016-06-09

### Other

- Fix #298 BasicRecipeTransferHandler ignores slot stack size limit *[commit by [@mezz](https://github.com/mezz) in [61c64b3](https://github.com/CleanroomMC/HadEnoughItems/commit/61c64b305ae88946b895e11a0562fd30c42d4770)]*
    *[Fixes issue #298]*
- Fix #308 "+" button does not work on servers *[commit by [@mezz](https://github.com/mezz) in [4f94866](https://github.com/CleanroomMC/HadEnoughItems/commit/4f948661acfc33718a612bd3e06c7d67b0b6985c)]*
    *[Fixes issue #308]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.6.1...v3.6.2

## v3.6.1 - 2016-06-08

### Other

- Make IRecipeCategory generic to remove the need to cast recipeWrappers *[commit by [@mezz](https://github.com/mezz) in [86a1315](https://github.com/CleanroomMC/HadEnoughItems/commit/86a1315df36d21b8b7ab8593e8a03328ca7a651d)]*
- Remove 1.9 tag from Curse uploads *[commit by [@mezz](https://github.com/mezz) in [85ed6f1](https://github.com/CleanroomMC/HadEnoughItems/commit/85ed6f10301199ae1127f17856f6766709b94e55)]*
- Register resource reload handler later, to let mods reload first *[commit by [@mezz](https://github.com/mezz) in [0a51c76](https://github.com/CleanroomMC/HadEnoughItems/commit/0a51c7638bc4eddf28222a5c6498d080e1aacfaf)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.6.0...v3.6.1

## v3.6.0 - 2016-06-08

### Other

- Make sure helpers are cleared when reloaded *[commit by [@mezz](https://github.com/mezz) in [c7b045a](https://github.com/CleanroomMC/HadEnoughItems/commit/c7b045a30288ff372fbd17c9bead3227e067b14f)]*
- Add INbtRegistry to use instead of INbtIgnoreList *[commit by [@mezz](https://github.com/mezz) in [d2f6610](https://github.com/CleanroomMC/HadEnoughItems/commit/d2f66104544c6902f0bfbc1f0c6c5d40d9a6e457)]*
- Stop potions from being looked up as water containers *[commit by [@mezz](https://github.com/mezz) in [b4b341d](https://github.com/CleanroomMC/HadEnoughItems/commit/b4b341d2c996d0e4554b2d11a0e31ef45922975f)]*
- Show item NBT in error messages *[commit by [@mezz](https://github.com/mezz) in [95a3997](https://github.com/CleanroomMC/HadEnoughItems/commit/95a3997252480f0718bcb2f22159319fc0ef9203)]*
- Set item list to page 1 when searching *[commit by [@mezz](https://github.com/mezz) in [08b4868](https://github.com/CleanroomMC/HadEnoughItems/commit/08b486895d6f76695c0574ff1830f5e30cbf9c57)]*
- Fix #191 Page number can go out of bounds when scrolling back *[commit by [@mezz](https://github.com/mezz) in [4767eb1](https://github.com/CleanroomMC/HadEnoughItems/commit/4767eb14069c06984e0b58129649c1d59e7018c2), issue by [@Rsslone](https://github.com/Rsslone)]*
- Move debugItem to its own config setting separate from debugMode *[commit by [@mezz](https://github.com/mezz) in [90ddf61](https://github.com/CleanroomMC/HadEnoughItems/commit/90ddf61bdc50880c6d300d1e9e4942e4ef5cfd4a)]*
- Fix #306 update required Forge version *[commit by [@mezz](https://github.com/mezz) in [39976e1](https://github.com/CleanroomMC/HadEnoughItems/commit/39976e1c9da8fca880cbdc29c77b3a65cac562e1)]*
    *[Fixes issue #306]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.5.0...v3.6.0

## v3.5.0 - 2016-06-07

### Other

- Close #209 Add support for recipe classes used for multiple categories *[commit by [@mezz](https://github.com/mezz) in [4cd04d1](https://github.com/CleanroomMC/HadEnoughItems/commit/4cd04d1cbc884d8cf4c225311e396499be630e4b), issue by [@MauritzFunke](https://github.com/MauritzFunke)]*
- Use FluidUtil to detect fluid in an ItemStack *[commit by [@mezz](https://github.com/mezz) in [47a29a4](https://github.com/CleanroomMC/HadEnoughItems/commit/47a29a4321edbbbd12a47c1efcea289028ca227b)]*
- Improve error messages and plugin logging *[commit by [@mezz](https://github.com/mezz) in [4996933](https://github.com/CleanroomMC/HadEnoughItems/commit/49969334031750c2a6b5069fd50839ddcb77d02b)]*
- Update Forge *[commit by [@mezz](https://github.com/mezz) in [03aa795](https://github.com/CleanroomMC/HadEnoughItems/commit/03aa7954fc5b003ac1f37c0d6f0d58764cfc7af1)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.4.4...v3.5.0

## v3.4.4 - 2016-06-07

### Other

- Close #270 Stop logging errors about empty lists in oreDict recipes *[commit by [@mezz](https://github.com/mezz) in [7f780de](https://github.com/CleanroomMC/HadEnoughItems/commit/7f780de00cbbe820bae585ecb1f69e6bddca3567), issue by [@FlashyGuitar603](https://github.com/FlashyGuitar603)]*
- Log errors when someone adds a null CraftingRecipeItem in the API *[commit by [@mezz](https://github.com/mezz) in [6793749](https://github.com/CleanroomMC/HadEnoughItems/commit/67937490030bdb4e47646841d902374805dbe28a)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.4.3...v3.4.4

## v3.4.3 - 2016-06-02

### Other

- Fix #177 Fix #277 Use custom give command when installed on the server *[commit by [@mezz](https://github.com/mezz) in [237d865](https://github.com/CleanroomMC/HadEnoughItems/commit/237d865245a67d2c50275c31f3db1fc8f3598842), issue by [@Rsslone](https://github.com/Rsslone), [@TheFriedEgg618](https://github.com/TheFriedEgg618)]*
- Tweak changelog formatting *[commit by [@mezz](https://github.com/mezz) in [93dbb81](https://github.com/CleanroomMC/HadEnoughItems/commit/93dbb81fc04acfe128d2d5b5d402bf984a196562)]*
- Update Forge *[commit by [@mezz](https://github.com/mezz) in [fc8462c](https://github.com/CleanroomMC/HadEnoughItems/commit/fc8462c50fc33f4b21479338d04e0bb7645cbedf)]*
- Fix a potential bug when using DebugItem *[commit by [@mezz](https://github.com/mezz) in [4fea04f](https://github.com/CleanroomMC/HadEnoughItems/commit/4fea04f4fb4b3053234d954c1b24329642ddfd4b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.4.2...v3.4.3

## v3.4.2 - 2016-06-01

### Other

- Show red "Cheat Mode" text on Config-Wrench tooltip when enabled *[commit by [@mezz](https://github.com/mezz) in [1eec8e4](https://github.com/CleanroomMC/HadEnoughItems/commit/1eec8e45043732dfaf5cb6b0ef8129820600c460)]*
- Fix #274 only reload when necessary (not when toggling cheat mode) *[commit by [@mezz](https://github.com/mezz) in [577087b](https://github.com/CleanroomMC/HadEnoughItems/commit/577087bc93cce7b93142b47ad31e19d408d22810), issue by [@ZZZank](https://github.com/ZZZank)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.4.1...v3.4.2

## v3.4.1 - 2016-06-01

### Other

- Fix #280 JEI disabling keyboard repeat ability in Command Block GUI *[commit by [@mezz](https://github.com/mezz) in [28da8ca](https://github.com/CleanroomMC/HadEnoughItems/commit/28da8ca2a475afeffa32cc66b007b77f1dfdb0fd), issue by [@TheFriedEgg618](https://github.com/TheFriedEgg618)]*
- Close #299 allow registration of extra gui areas from multiple sources *[commit by [@mezz](https://github.com/mezz) in [1004bb6](https://github.com/CleanroomMC/HadEnoughItems/commit/1004bb64e9e466c3b96acb50ad9e7322b7ff7fc9)]*
    *[Fixes issue #299]*
- Create changelog automatically from git commits *[commit by [@mezz](https://github.com/mezz) in [f2061f4](https://github.com/CleanroomMC/HadEnoughItems/commit/f2061f4eeaa8d41336053d6cf086cdae4937f11b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.4.0...v3.4.1

## v3.4.0 - 2016-05-20

### Other

- Update ForgeGradle *[commit by [@mezz](https://github.com/mezz) in [94312f8](https://github.com/CleanroomMC/HadEnoughItems/commit/94312f80a44ff1b0e7448725da45a5501f7fd9ca)]*
- Update Forge version *[commit by [@mezz](https://github.com/mezz) in [a376f0c](https://github.com/CleanroomMC/HadEnoughItems/commit/a376f0c2b71bac35982d8a96741e5e9921a3e631)]*
- Update zh_CN.lang *[commit by [@3TUSK](https://github.com/3TUSK) in [aeccc43](https://github.com/CleanroomMC/HadEnoughItems/commit/aeccc430d158591c7a8e116c3ced6ffbb50453f1)]*
- Update accepted minecraft versions to allow 1.9.4 *[commit by [@mezz](https://github.com/mezz) in [a4191b9](https://github.com/CleanroomMC/HadEnoughItems/commit/a4191b91e14da71e2b089bfd41136068ce645c78)]*
- Minecraft 1.9.4: update Forge and MCP mappings *[commit by [@mezz](https://github.com/mezz) in [d6b11a0](https://github.com/CleanroomMC/HadEnoughItems/commit/d6b11a003a4a10702a36f8a97fa28cae883c9360)]*
- Update README to include API examples from 1.9 mods *[commit by [@mezz](https://github.com/mezz) in [b2ffe6b](https://github.com/CleanroomMC/HadEnoughItems/commit/b2ffe6bd7734d093006de99f9dc99b2b77ce780d)]*
- Create nb_NO.lang *[commit by [@kimfy](https://github.com/kimfy) in [ac57d4b](https://github.com/CleanroomMC/HadEnoughItems/commit/ac57d4bccb2d9bc655700627eb0aba9d0f688f61)]*
- French translation file for the mod *[commit by [@jorys-paulin](https://github.com/jorys-paulin) in [5c13416](https://github.com/CleanroomMC/HadEnoughItems/commit/5c134168cbd438b22c59ca58e340db3434e2baac)]*

### First-time Contributors

- **[@kimfy](https://github.com/kimfy) made their first contribution!**
- **[@jorys-paulin](https://github.com/jorys-paulin) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.3.3...v3.4.0

## v3.3.3 - 2016-05-01

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [474cfe2](https://github.com/CleanroomMC/HadEnoughItems/commit/474cfe250aa0510646ffb296c846c01aadbb8557)]*
- Allow recipes of height 60px (standard tank height) to fit two-per-page *[commit by [@mezz](https://github.com/mezz) in [eee16af](https://github.com/CleanroomMC/HadEnoughItems/commit/eee16af0ff2cfd233f9275e231cefc62b74ad06a)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.3.2...v3.3.3

## v3.3.2 - 2016-05-01

### Other

- Fix #263 Show recipes that use a crafting category item first *[commit by [@mezz](https://github.com/mezz) in [713d9c5](https://github.com/CleanroomMC/HadEnoughItems/commit/713d9c58e7f56d1d22ec2601cce352457d2dc18f), issue by [@MagmaSlime123](https://github.com/MagmaSlime123)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.3.1...v3.3.2

## v3.3.1 - 2016-04-29

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [7996861](https://github.com/CleanroomMC/HadEnoughItems/commit/7996861b57bb77f2d4dbbfbffbd8bfda39ce8bef)]*
- #204 Fix render when multiple items are registered for crafting category *[commit by [@mezz](https://github.com/mezz) in [1ecbad6](https://github.com/CleanroomMC/HadEnoughItems/commit/1ecbad6ee36ac5427503eaf62c553eea65c71734)]*
- Fix OpenGL colors bleeding into other elements *[commit by [@mezz](https://github.com/mezz) in [3ee67d3](https://github.com/CleanroomMC/HadEnoughItems/commit/3ee67d38f0d637c9be65fa664056dcfd42e9a6ff)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.3.0...v3.3.1

## v3.3.0 - 2016-04-29

### Other

- Improve the look of the crafting item tab at the top of the recipes gui *[commit by [@mezz](https://github.com/mezz) in [b013843](https://github.com/CleanroomMC/HadEnoughItems/commit/b0138432af0fb01f1efb1ec9b2fc2888bfa0444d)]*
- Close #204 Add recipe lookup for what an item can craft. *[commit by [@mezz](https://github.com/mezz) in [6ffdee5](https://github.com/CleanroomMC/HadEnoughItems/commit/6ffdee5ca6ef36211df122f66ef3245384d5f511), issue by [@gberguy](https://github.com/gberguy)]*
- Revert "Add API jar creation + maven uploading" *[commit by [@mezz](https://github.com/mezz) in [adec0fc](https://github.com/CleanroomMC/HadEnoughItems/commit/adec0fcafac02730ec21315a061a0efcec01afe1)]*
- Add API jar creation + maven uploading *[commit by [@TehNut](https://github.com/TehNut) in [f5fd420](https://github.com/CleanroomMC/HadEnoughItems/commit/f5fd42094c4580fdf6bf9c1559f891a32283d958)]*

### First-time Contributors

- **[@TehNut](https://github.com/TehNut) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.14...v3.3.0

## v3.2.14 - 2016-04-21

### Other

- Updated Gradle for local build *[commit by Patrick Gustaevel in [5469298](https://github.com/CleanroomMC/HadEnoughItems/commit/546929824d397baac39bc7bf400d0dc30c06dab7)]*
- Update to latest forge and MCP Snapshot 20160421 *[commit by Patrick Gustaevel in [969a3c6](https://github.com/CleanroomMC/HadEnoughItems/commit/969a3c650c69977f619562c3243efcf115cf6e50)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.13...v3.2.14

## v3.2.13 - 2016-04-21

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [e384fe8](https://github.com/CleanroomMC/HadEnoughItems/commit/e384fe83547a8dc57b278c133a8fa5a420aa90a8)]*
- Add better error checking and logging for invalid recipes *[commit by [@mezz](https://github.com/mezz) in [510927a](https://github.com/CleanroomMC/HadEnoughItems/commit/510927a3395b86251ff8ef24413c0f3eda3373f1)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.12...v3.2.13

## v3.2.12 - 2016-04-21

### Other

- Fix Recipes Gui not always showing "Show All Recipes" tooltip properly *[commit by [@mezz](https://github.com/mezz) in [9c8eff6](https://github.com/CleanroomMC/HadEnoughItems/commit/9c8eff6195c005cba16ad84a9f73941c174efb02)]*
- Close #255 API to open the Recipes Gui for items, fluids, and categories *[commit by [@mezz](https://github.com/mezz) in [1779fc2](https://github.com/CleanroomMC/HadEnoughItems/commit/1779fc2112964d92ae265e09769f4b47e72b7144), issue by [@GitNell](https://github.com/GitNell)]*
- Update ISSUE_TEMPLATE.md *[commit by [@mezz](https://github.com/mezz) in [02b0e30](https://github.com/CleanroomMC/HadEnoughItems/commit/02b0e30a9cb0156d19dadf8cda0f803cb2797f5b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.11...v3.2.12

## v3.2.11 - 2016-04-17

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [28a0c73](https://github.com/CleanroomMC/HadEnoughItems/commit/28a0c73fe721c234526a93b24be63a81138b35ed)]*
- Close #252 Add indicator icon for shapeless crafting recipes *[commit by [@mezz](https://github.com/mezz) in [0f73328](https://github.com/CleanroomMC/HadEnoughItems/commit/0f7332874073a8611db9dfd02567e6a67b7cef07), issue by [@ZZZank](https://github.com/ZZZank)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.10...v3.2.11

## v3.2.10 - 2016-04-10

### Other

- Stop gui from moving when effects are active and item list is open *[commit by [@mezz](https://github.com/mezz) in [8b8ca69](https://github.com/CleanroomMC/HadEnoughItems/commit/8b8ca69dd33af029159f4224c754ea3ce83b8160)]*
- Use better stack info for logs *[commit by [@mezz](https://github.com/mezz) in [fbd6b0e](https://github.com/CleanroomMC/HadEnoughItems/commit/fbd6b0e898b1addfbcdad1c94ed93499521ecbd5)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.9...v3.2.10

## v3.2.9 - 2016-04-09

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [340be0a](https://github.com/CleanroomMC/HadEnoughItems/commit/340be0a7a9adc6b8f747186be2e8679c27a9f17b)]*
- Add better error catching and logging *[commit by [@mezz](https://github.com/mezz) in [70897d9](https://github.com/CleanroomMC/HadEnoughItems/commit/70897d9e6e708b095e01d1cf6d4b3bd7b29ea3cf)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.8...v3.2.9

## v3.2.8 - 2016-04-06

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [64c490c](https://github.com/CleanroomMC/HadEnoughItems/commit/64c490cc631dd8959fba083b275cd022d6b6202b)]*
- Fix #238 tooltips from getTooltipStrings are drawn below other assets *[commit by [@mezz](https://github.com/mezz) in [090aaf9](https://github.com/CleanroomMC/HadEnoughItems/commit/090aaf9e0016e0087c8a32857ea9c57ce9afaba4), issue by [@FlashyGuitar603](https://github.com/FlashyGuitar603)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.7...v3.2.8

## v3.2.7 - 2016-04-06

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [ee9fb67](https://github.com/CleanroomMC/HadEnoughItems/commit/ee9fb6771050b8cb29d11c92432bc321e907fa45)]*
- Fix #242 Unable to open JEI config from main menu *[commit by [@mezz](https://github.com/mezz) in [ec12595](https://github.com/CleanroomMC/HadEnoughItems/commit/ec12595512233a0a3beb36283fb321bd34307947), issue by [@FlashyGuitar603](https://github.com/FlashyGuitar603)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.6...v3.2.7

## v3.2.6 - 2016-04-06

### Other

- Fix #240 Update to latest Forge *[commit by [@mezz](https://github.com/mezz) in [18aa309](https://github.com/CleanroomMC/HadEnoughItems/commit/18aa30904e575c0c25f36103c0607a4b16d237b2), issue by [@MaGeBZz](https://github.com/MaGeBZz)]*
- Update required forge version *[commit by [@mezz](https://github.com/mezz) in [9e1bc07](https://github.com/CleanroomMC/HadEnoughItems/commit/9e1bc07e3fe4531625f3d32c30d6b41596047c26)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.5...v3.2.6

## v3.2.5 - 2016-04-03

### Other

- Update for new Forge keybindings with modifiers *[commit by [@mezz](https://github.com/mezz) in [8993960](https://github.com/CleanroomMC/HadEnoughItems/commit/8993960fd02b2a5dd8ec400b163a50ee00ab9fff)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.4...v3.2.5

## v3.2.4 - 2016-04-03

### Other

- Use RenderItem.renderModel for item list instead of copying the method *[commit by [@mezz](https://github.com/mezz) in [e08892e](https://github.com/CleanroomMC/HadEnoughItems/commit/e08892e89ffee7ec0ca213832c718c680691cdf2)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.3...v3.2.4

## v3.2.3 - 2016-04-02

### Other

- Fix #231 Filter not updating when set from API *[commit by [@mezz](https://github.com/mezz) in [75afb22](https://github.com/CleanroomMC/HadEnoughItems/commit/75afb2284f8f2689e99c23fd73d0d10cb4cefd57), issue by [@Rongmario](https://github.com/Rongmario)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.2...v3.2.3

## v3.2.2 - 2016-04-02

### Other

- Update to use newer Registry methods *[commit by [@mezz](https://github.com/mezz) in [ff8af2c](https://github.com/CleanroomMC/HadEnoughItems/commit/ff8af2c7f1e62a2bb5fe2111d8fb192096554916)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.1...v3.2.2

## v3.2.1 - 2016-04-02

### Other

- Force exit on exceptions during startup to stop Ticking entity exception. *[commit by [@mezz](https://github.com/mezz) in [d94de78](https://github.com/CleanroomMC/HadEnoughItems/commit/d94de782d834c39a7aaab18b13f4f4e4fd7807d3)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.2.0...v3.2.1

## v3.2.0 - 2016-04-02

### Other

- Fix for Forge registry changes *[commit by [@mezz](https://github.com/mezz) in [9601f83](https://github.com/CleanroomMC/HadEnoughItems/commit/9601f83056c556c1c00fad05ecb10a8d984cc19c)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.1.2...v3.2.0

## v2.28.12 - 2016-03-28

### Other

- Fix #227 "+" button is in the wrong place *[commit by [@mezz](https://github.com/mezz) in [5038f93](https://github.com/CleanroomMC/HadEnoughItems/commit/5038f93db3d0e5799f0578a37cfcf9a283459b52), issue by [@default-dx](https://github.com/default-dx)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.11...v2.28.12

## v2.28.11 - 2016-03-28

> [!IMPORTANT]
> This is a new major version (v3.x → v2.x).

### Other

- Improve loading performance. *[commit by [@mezz](https://github.com/mezz) in [babff87](https://github.com/CleanroomMC/HadEnoughItems/commit/babff872c8aec0759f8209cfdcefa706d10eed79)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.1.1...v2.28.11

## v3.1.1 - 2016-03-28

> [!IMPORTANT]
> This is a new major version (v2.x → v3.x).

### Other

- Update for improved tooltip methods in Forge. *[commit by [@mezz](https://github.com/mezz) in [98dd45f](https://github.com/CleanroomMC/HadEnoughItems/commit/98dd45f9e92d27b43695c550f15c3d329d484c60)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.10...v3.1.1

## v2.28.10 - 2016-03-28

> [!IMPORTANT]
> This is a new major version (v3.x → v2.x).

### Other

- Update for improved tooltip methods in Forge. *[commit by [@mezz](https://github.com/mezz) in [3bbb423](https://github.com/CleanroomMC/HadEnoughItems/commit/3bbb423743934aed1f5830b2cf664f5fe25fcfae)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.1.0...v2.28.10

## v3.1.0 - 2016-03-24

### Other

- Update for Forge 12.16.0.1805 *[commit by [@mezz](https://github.com/mezz) in [e19734c](https://github.com/CleanroomMC/HadEnoughItems/commit/e19734c57f9c089fcd6265efeed5c929a4d02b04)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.0.6...v3.1.0

## v3.0.6 - 2016-03-23

### Other

- Close #220 Make wrench icon red when in cheat mode *[commit by [@mezz](https://github.com/mezz) in [4167ad8](https://github.com/CleanroomMC/HadEnoughItems/commit/4167ad869b6b412ae3a97f18f8aee3b020c69a11), issue by [@Krutoy242](https://github.com/Krutoy242)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.0.5...v3.0.6

## v3.0.5 - 2016-03-22

> [!IMPORTANT]
> This is a new major version (v2.x → v3.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [a99c4fd](https://github.com/CleanroomMC/HadEnoughItems/commit/a99c4fd4cd14f0afa50426040e375f507fb4ab36)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.9...v3.0.5

## v2.28.9 - 2016-03-22

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [c14f261](https://github.com/CleanroomMC/HadEnoughItems/commit/c14f261afadf9605b8163aade1a6a2bffbb06409)]*
- Close #219 Improve Broken Recipe Reporting *[commit by [@mezz](https://github.com/mezz) in [b4561a2](https://github.com/CleanroomMC/HadEnoughItems/commit/b4561a249e04052197dc52a6659ddf9bf9e4fa24), issue by [@Krutoy242](https://github.com/Krutoy242)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.8...v2.28.9

## v2.28.8 - 2016-03-21

> [!IMPORTANT]
> This is a new major version (v3.x → v2.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [42cb0f6](https://github.com/CleanroomMC/HadEnoughItems/commit/42cb0f6bcaf52674c459525064adad958f4d55f2)]*
- Fix #217 catch errors from unregistered itemStacks on start *[commit by [@mezz](https://github.com/mezz) in [b4e75f3](https://github.com/CleanroomMC/HadEnoughItems/commit/b4e75f38fd3961ca4182464a199cfe5207f4328c), issue by [@Romz24](https://github.com/Romz24)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.0.4...v2.28.8

## v3.0.4 - 2016-03-21

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [e44845e](https://github.com/CleanroomMC/HadEnoughItems/commit/e44845e2878e00c11ec054e8c57127120500c5b7)]*
- Fix #217 catch errors from unregistered itemStacks on start *[commit by [@mezz](https://github.com/mezz) in [70b4739](https://github.com/CleanroomMC/HadEnoughItems/commit/70b4739ce4119a961ceb3eaabe0b4357c2f6e666), issue by [@Romz24](https://github.com/Romz24)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.0.3...v3.0.4

## v3.0.3 - 2016-03-19

### Other

- Check item model overrides for crashes before adding to item list *[commit by [@mezz](https://github.com/mezz) in [9c8b55d](https://github.com/CleanroomMC/HadEnoughItems/commit/9c8b55d7d58fddb0064f175072ae7580076774eb)]*
- Fixed more ItemOverrides *[commit by [@Elec332](https://github.com/Elec332) in [64dd92e](https://github.com/CleanroomMC/HadEnoughItems/commit/64dd92effa42168ed2cf70fd9b4882e0e8395615)]*

### First-time Contributors

- **[@Elec332](https://github.com/Elec332) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.0.2...v3.0.3

## v3.0.2 - 2016-03-19

### Other

- Fix item rendering for items with item state overrides. *[commit by [@mezz](https://github.com/mezz) in [1b9c019](https://github.com/CleanroomMC/HadEnoughItems/commit/1b9c01996909ae8cdf555fd673deae4a755a909e)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v3.0.1...v3.0.2

## v3.0.1 - 2016-03-18

> [!IMPORTANT]
> This is a new major version (v2.x → v3.x).

### Other

- Fix #51 Make compass and clocks useless in item list and recipes *[commit by [@mezz](https://github.com/mezz) in [d9d695a](https://github.com/CleanroomMC/HadEnoughItems/commit/d9d695a5901304f4e96a70604099e0554ad3fadd), issue by [@MagmaSlime123](https://github.com/MagmaSlime123)]*
- Cleanup *[commit by [@mezz](https://github.com/mezz) in [bbf9e5f](https://github.com/CleanroomMC/HadEnoughItems/commit/bbf9e5f6294239ddab386ab83c17eeb93a7c0ef3)]*
- Set hasSubtypes on vanilla items that are missing it *[commit by [@mezz](https://github.com/mezz) in [676a358](https://github.com/CleanroomMC/HadEnoughItems/commit/676a3586daf84a2f49d52ed59c827204872bb141)]*
- Revert "Try to detect subtypes on items that do not set hasSubtypes (potions)" *[commit by [@mezz](https://github.com/mezz) in [22ccd50](https://github.com/CleanroomMC/HadEnoughItems/commit/22ccd50d7374386642c89b02ebe5ce553cd3da65)]*
- Use official forge *[commit by [@modmuss50](https://github.com/modmuss50) in [691a524](https://github.com/CleanroomMC/HadEnoughItems/commit/691a524587bbd4a127bcb91cf901d1c84178e1b0)]*
- Fix fast item list rendering *[commit by [@mezz](https://github.com/mezz) in [19607f0](https://github.com/CleanroomMC/HadEnoughItems/commit/19607f0e04e9deaa6dd0b0f197f6a677ddbc2ce9)]*
- Add tipped arrow recipes *[commit by [@mezz](https://github.com/mezz) in [87cac9d](https://github.com/CleanroomMC/HadEnoughItems/commit/87cac9da85e1c0c48ec6a4bf8da415cc99fe99dd)]*
- Try to detect subtypes on items that do not set hasSubtypes (potions) *[commit by [@mezz](https://github.com/mezz) in [0d686eb](https://github.com/CleanroomMC/HadEnoughItems/commit/0d686ebd8ca5756fb73a8444113691f94880252b)]*
- Fix potion recipes *[commit by [@mezz](https://github.com/mezz) in [a9c1b6d](https://github.com/CleanroomMC/HadEnoughItems/commit/a9c1b6d2125a25ef2f696874969aaedb115a1f38)]*
- Remove deprecated API methods *[commit by [@mezz](https://github.com/mezz) in [43d201a](https://github.com/CleanroomMC/HadEnoughItems/commit/43d201a238a52bd5a775fb0c4f350b367aa26e0f)]*
- Update for 1.9 *[commit by [@mezz](https://github.com/mezz) in [b1d2dd2](https://github.com/CleanroomMC/HadEnoughItems/commit/b1d2dd29b73f4e3e474a823649d2b82cb8e00019)]*

### First-time Contributors

- **[@modmuss50](https://github.com/modmuss50) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.7...v3.0.1

## v2.28.7 - 2016-03-05

### Other

- Do not open JEI on guiContainers that have no inventory *[commit by [@mezz](https://github.com/mezz) in [e4481f5](https://github.com/CleanroomMC/HadEnoughItems/commit/e4481f551b508ceb41e9d1c559ee377161409ae9)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.6...v2.28.7

## v2.28.6 - 2016-02-27

### Other

- Make recipe errors easier to debug *[commit by [@mezz](https://github.com/mezz) in [6aacda5](https://github.com/CleanroomMC/HadEnoughItems/commit/6aacda5782de9a4e4f2a150fcac11d744377b44d)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.5...v2.28.6

## v2.28.5 - 2016-02-25

### Other

- Fix startup crash when getting sub-items from broken item. *[commit by [@mezz](https://github.com/mezz) in [d334750](https://github.com/CleanroomMC/HadEnoughItems/commit/d33475072bc9785c2f6378c195c3061766debb70)]*
- Fix startup crash when getting items from broken creative tabs. *[commit by [@mezz](https://github.com/mezz) in [61e054c](https://github.com/CleanroomMC/HadEnoughItems/commit/61e054c4999fc489e389db1405cd5c595278f7e7)]*
- Remove "issues closed in ___ hours" badge, not that useful *[commit by [@mezz](https://github.com/mezz) in [51ee6c5](https://github.com/CleanroomMC/HadEnoughItems/commit/51ee6c5b112f21069ec4b08256e5ae3d1a603052)]*
- Update README with a couple status badges *[commit by [@mezz](https://github.com/mezz) in [ac1e620](https://github.com/CleanroomMC/HadEnoughItems/commit/ac1e6206cdc1fbda14db09753d23b84189e74004)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.4...v2.28.5

## v2.28.4 - 2016-02-24

### Other

- Fix #190 Creative tab search does not work correctly for all tabs *[commit by [@mezz](https://github.com/mezz) in [8f77ef0](https://github.com/CleanroomMC/HadEnoughItems/commit/8f77ef037ee06de1f3cdedd84d40956ce8c53b0c), issue by [@WaitingIdly](https://github.com/WaitingIdly)]*
- Fix #189 Allow drawing tooltips when there is no currentScreen set *[commit by [@mezz](https://github.com/mezz) in [6c619cb](https://github.com/CleanroomMC/HadEnoughItems/commit/6c619cb8cb023b4827831cbe7f985635455a1035), issue by [@WaitingIdly](https://github.com/WaitingIdly)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.3...v2.28.4

## v2.28.3 - 2016-02-24

### Other

- Improve startup times when there are many broken items *[commit by [@mezz](https://github.com/mezz) in [9c64fcf](https://github.com/CleanroomMC/HadEnoughItems/commit/9c64fcf6bf4e56f160eb132e733b57c873767b33)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.2...v2.28.3

## v2.28.2 - 2016-02-22

### Other

- Fix #185 crash logs with 'java.lang.NullPointerException: Ticking entity' *[commit by [@mezz](https://github.com/mezz) in [52d1aa1](https://github.com/CleanroomMC/HadEnoughItems/commit/52d1aa1dd6fd8201a0d8a69193de2108470016ea), issue by [@WaitingIdly](https://github.com/WaitingIdly)]*
- Fix #184 Fix crash when mods have null items in their creative tabs *[commit by [@mezz](https://github.com/mezz) in [ad79351](https://github.com/CleanroomMC/HadEnoughItems/commit/ad7935183d57984e02e2780b75121035dbf779b1), issue by [@WaitingIdly](https://github.com/WaitingIdly)]*
- Add github issue template *[commit by [@mezz](https://github.com/mezz) in [d6a9301](https://github.com/CleanroomMC/HadEnoughItems/commit/d6a9301d8661f676f53e001c99cf1338dd1583ba)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.1...v2.28.2

## v2.28.1 - 2016-02-20

### Other

- Fix #181 Setup RecipesGui in initGui instead of setWorldAndResolution *[commit by [@mezz](https://github.com/mezz) in [9b2e68b](https://github.com/CleanroomMC/HadEnoughItems/commit/9b2e68bc9d891257676ff1d91710cd4cb437acc8), issue by [@tttsaurus](https://github.com/tttsaurus)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.28.0...v2.28.1

## v2.28.0 - 2016-02-20

### Other

- Fix #173 Allow recipe types to be specified by interfaces *[commit by [@mezz](https://github.com/mezz) in [28866e5](https://github.com/CleanroomMC/HadEnoughItems/commit/28866e58c1a042b60a95e1da2b407729aa72bf7a), issue by [@skaviouz](https://github.com/skaviouz)]*
- #179 Make search option names more clear *[commit by [@mezz](https://github.com/mezz) in [b90925a](https://github.com/CleanroomMC/HadEnoughItems/commit/b90925a23dc0ea6fc29889519d27fd6dc123fa00)]*
- Close #169 Save search filter text between restarts per-world *[commit by [@mezz](https://github.com/mezz) in [f08c5b1](https://github.com/CleanroomMC/HadEnoughItems/commit/f08c5b18209c2ca0460eba2c6317f79accaa9501), issue by [@NuanKi](https://github.com/NuanKi)]*
- Close #164 Show JEI description pages last *[commit by [@mezz](https://github.com/mezz) in [d5d3f5e](https://github.com/CleanroomMC/HadEnoughItems/commit/d5d3f5eb73bf72009642c96d4e3a4f23a848797c), issue by [@ProTriforcer](https://github.com/ProTriforcer)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.27.2...v2.28.0

## v2.27.2 - 2016-02-19

### Other

- Fix support for custom item tooltip fonts in the item list *[commit by [@mezz](https://github.com/mezz) in [2af3326](https://github.com/CleanroomMC/HadEnoughItems/commit/2af3326e982f6228d30da24090d23107787d4c82)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.27.1...v2.27.2

## v2.27.1 - 2016-02-19

### Other

- Fix server error when filling crafting area *[commit by [@mezz](https://github.com/mezz) in [239b292](https://github.com/CleanroomMC/HadEnoughItems/commit/239b2925e8ddef249cb05f30efa274a0733f5f0d)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.27.0...v2.27.1

## v2.27.0 - 2016-02-18

### Other

- Clean up API, simplify IModPlugin to have fewer methods *[commit by [@mezz](https://github.com/mezz) in [91b6a8e](https://github.com/CleanroomMC/HadEnoughItems/commit/91b6a8edbe3fd5b517d0c305b5e4ae96c5e39c6f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.26.2...v2.27.0

## v2.26.2 - 2016-02-18

### Other

- Fix #170 IItemListOverlay.setFilterText does not update text field *[commit by [@mezz](https://github.com/mezz) in [c82ffa5](https://github.com/CleanroomMC/HadEnoughItems/commit/c82ffa56dd0dd4c7625eee95a06b80b98d5ed1ae), issue by [@Monniasza](https://github.com/Monniasza)]*
- Fix #174 Held ItemStacks are rendered behind the hover highlight *[commit by [@mezz](https://github.com/mezz) in [31b7689](https://github.com/CleanroomMC/HadEnoughItems/commit/31b76898e3a431351a61d2e1cb2de980d59fa4e6), issue by [@Shiver211](https://github.com/Shiver211)]*
- Fix #172 Smelting EXP text extends past the right edge of the recipe *[commit by [@mezz](https://github.com/mezz) in [12ed561](https://github.com/CleanroomMC/HadEnoughItems/commit/12ed561d558b2f22856528f313aaa8082c1654a8), issue by [@FlashyGuitar603](https://github.com/FlashyGuitar603)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.26.1...v2.26.2

## v2.26.1 - 2016-02-18

### Other

- Fix #171 Item List does not resize when recipe view is open *[commit by [@mezz](https://github.com/mezz) in [5f5df4a](https://github.com/CleanroomMC/HadEnoughItems/commit/5f5df4a2781c60998deb1b7909cd088e4a91b6f6), issue by [@kacperoo29](https://github.com/kacperoo29)]*
- Update Blood Magic URL in README *[commit by [@mezz](https://github.com/mezz) in [2d32f7a](https://github.com/CleanroomMC/HadEnoughItems/commit/2d32f7a1bcd780dc4fa2ddd0c433b14bb5923831)]*
- Update changelog *[commit by [@mezz](https://github.com/mezz) in [7ea7cae](https://github.com/CleanroomMC/HadEnoughItems/commit/7ea7cae2b8ca88d01fd9744439f664976ddf0b66)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.26.0...v2.26.1

## v2.26.0 - 2016-02-15

### Other

- Add feature to search items by color (config option) *[commit by [@mezz](https://github.com/mezz) in [e9e818e](https://github.com/CleanroomMC/HadEnoughItems/commit/e9e818e7896f0edf46ef162d6fa9f64d3d28afa3)]*
- Use html in changelog *[commit by [@mezz](https://github.com/mezz) in [42af21e](https://github.com/CleanroomMC/HadEnoughItems/commit/42af21e41ba6a071ececb0d7d50bab86e8fba237)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.25.12...v2.26.0

## v2.25.12 - 2016-02-14

### Other

- Update changelog *[commit by [@mezz](https://github.com/mezz) in [8c3b74a](https://github.com/CleanroomMC/HadEnoughItems/commit/8c3b74ab895f47116e8647c6391ecf3d957ed9e2)]*
- Get items from creative tabs for better compatibility with custom tabs *[commit by [@mezz](https://github.com/mezz) in [9c408aa](https://github.com/CleanroomMC/HadEnoughItems/commit/9c408aa0314347d7a42ba8732affa3ac1a3069f7)]*
- Add changelog.txt *[commit by [@mezz](https://github.com/mezz) in [cc637a0](https://github.com/CleanroomMC/HadEnoughItems/commit/cc637a0a64db35262d4abb78758e4e3d02f74581)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.25.11...v2.25.12

## v2.25.11 - 2016-02-11

### Other

- Fix #165 [+] button does not work on items with NBT that is ignored *[commit by [@mezz](https://github.com/mezz) in [0de3ad0](https://github.com/CleanroomMC/HadEnoughItems/commit/0de3ad076aeeb22a175ad6613e45fdcf9ccee2ce), issue by [@Monniasza](https://github.com/Monniasza)]*
- Add more ignored vanilla NBT tags *[commit by [@mezz](https://github.com/mezz) in [9426e38](https://github.com/CleanroomMC/HadEnoughItems/commit/9426e383a9f81d5999b729d68885aa8fab77bc73)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.25.10...v2.25.11

## v2.25.10 - 2016-02-10

### Other

- Close #161 Add $ Ore Dictionary and % Creative Tab Name search *[commit by [@mezz](https://github.com/mezz) in [abc83ac](https://github.com/CleanroomMC/HadEnoughItems/commit/abc83ac73192d601eb181b8d412afa87ca29aa9f), issue by [@IntegerLimit](https://github.com/IntegerLimit)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.25.9...v2.25.10

## v2.25.9 - 2016-02-10

### Other

- Remove old recipe transfer api since it was accidentally broken anyway *[commit by [@mezz](https://github.com/mezz) in [24a0fdb](https://github.com/CleanroomMC/HadEnoughItems/commit/24a0fdb9fd907166f7ea62287ed99eb91504c9d1)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.25.8...v2.25.9

## v2.25.8 - 2016-02-09

### Other

- Allow multiple recipe click areas on a GuiContainer *[commit by [@mezz](https://github.com/mezz) in [86a8541](https://github.com/CleanroomMC/HadEnoughItems/commit/86a854163feaaf283bcd5ac586876fc6e428539b)]*
- Update README *[commit by [@mezz](https://github.com/mezz) in [bd1be4d](https://github.com/CleanroomMC/HadEnoughItems/commit/bd1be4d60ba0a10d0f96ebe608f82b6d73c02c15)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.25.7...v2.25.8

## v2.25.7 - 2016-02-07

### Other

- Fix some item subtypes are missing from the item list *[commit by [@mezz](https://github.com/mezz) in [ea6212c](https://github.com/CleanroomMC/HadEnoughItems/commit/ea6212cbb31d5bfc1d99154ef5121f3c5b2dfd92)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.25.6...v2.25.7

## v2.25.6 - 2016-02-05

### Other

- Fix #156 visual glitches when cheating items with the recipe view open *[commit by [@mezz](https://github.com/mezz) in [936e526](https://github.com/CleanroomMC/HadEnoughItems/commit/936e52675f010a343b3df4753edea2bf4d80f610), issue by [@EdwinYoungSteve](https://github.com/EdwinYoungSteve)]*
- Only allow cheating items from the item list, not recipes view *[commit by [@mezz](https://github.com/mezz) in [2c7b2c1](https://github.com/CleanroomMC/HadEnoughItems/commit/2c7b2c1b0600adb1c1b39f3d6f634c94ff1f656f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.25.4...v2.25.6

## v2.25.4 - 2016-02-05

### Other

- Fix "back" function for recipe navigation *[commit by [@mezz](https://github.com/mezz) in [458c338](https://github.com/CleanroomMC/HadEnoughItems/commit/458c338afe202cbab7c1f54f012c7e3eda73c063)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.25.3...v2.25.4

## v2.25.3 - 2016-02-04

### Other

- Simplify In-Game Config, save some options in per-world configs *[commit by [@mezz](https://github.com/mezz) in [8b31836](https://github.com/CleanroomMC/HadEnoughItems/commit/8b318360cacf21db602855fb2933c07aa030eff2)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.25.2...v2.25.3

## v2.25.2 - 2016-02-03

### Other

- Close #100, Close #120 Allow blacklisting an entire mod's items *[commit by [@mezz](https://github.com/mezz) in [998b9a2](https://github.com/CleanroomMC/HadEnoughItems/commit/998b9a24117ba572d49db90a730c1e9c8ca7bce8), issue by [@brokestar233](https://github.com/brokestar233), [@cpq456y](https://github.com/cpq456y)]*
- #100 save item blacklist to separate file (JEI-itemBlacklist.cfg) *[commit by [@mezz](https://github.com/mezz) in [540cbcd](https://github.com/CleanroomMC/HadEnoughItems/commit/540cbcdfd05c27b7bb745cc28516167fa8ef46a7)]*
- Remove nbtKeyIgnoreList from config (not used or necessary) *[commit by [@mezz](https://github.com/mezz) in [9361640](https://github.com/CleanroomMC/HadEnoughItems/commit/9361640b57026dd6fb2a17d16dac6b40fbc08479)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.24.6...v2.25.2

## v2.24.6 - 2016-02-03

### Other

- Close #150 sort item list by Mod Name *[commit by [@mezz](https://github.com/mezz) in [ac4ae8a](https://github.com/CleanroomMC/HadEnoughItems/commit/ac4ae8acf3126aa590409eba9fddc076e7de5c8c), issue by [@daveytan1117](https://github.com/daveytan1117)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.24.5...v2.24.6

## v2.24.5 - 2016-02-03

### Other

- Close #153 Show accepted oreDict on tooltip for rotating items in recipe *[commit by [@mezz](https://github.com/mezz) in [b9348d0](https://github.com/CleanroomMC/HadEnoughItems/commit/b9348d0da2b062c9c8fcb7b7000ca427f8dcc68c), issue by [@IntegerLimit](https://github.com/IntegerLimit)]*
- Fix #149 Show description recipes when using U as well as R *[commit by [@mezz](https://github.com/mezz) in [ac41120](https://github.com/CleanroomMC/HadEnoughItems/commit/ac41120e3d85ed3259ab45db07b075ee70613853), issue by [@Exaxxion](https://github.com/Exaxxion)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.24.3...v2.24.5

## v2.24.3 - 2016-02-01

### Other

- Load after minecraft.thePlayer has been set *[commit by [@mezz](https://github.com/mezz) in [159bd71](https://github.com/CleanroomMC/HadEnoughItems/commit/159bd71af22390e7e9c8c1bb42cc1254df731331)]*
- Fix item list paging while searching *[commit by [@mezz](https://github.com/mezz) in [fa8acc7](https://github.com/CleanroomMC/HadEnoughItems/commit/fa8acc7fd81b78b256ff779b20e5fde1381f5e55)]*
- Add developer FAQ and Plugin Examples to README *[commit by [@mezz](https://github.com/mezz) in [78e2200](https://github.com/CleanroomMC/HadEnoughItems/commit/78e2200c66351b3d248a7c27eca51ece6f9cfad0)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.24.2...v2.24.3

## v2.24.2 - 2016-01-31

### Other

- Fix cheat mode "delete items" does not respect gui tab areas *[commit by [@mezz](https://github.com/mezz) in [ae8ee96](https://github.com/CleanroomMC/HadEnoughItems/commit/ae8ee9682b6dba2dfa3934cb26837aa9fd931a62)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.24.1...v2.24.2

## v2.24.1 - 2016-01-31

### Other

- Fix #148 Divide By Zero when Panel is hidden *[commit by [@mezz](https://github.com/mezz) in [eb1af4a](https://github.com/CleanroomMC/HadEnoughItems/commit/eb1af4a4401d56edcc067364aa736b5904218380), issue by [@Exaxxion](https://github.com/Exaxxion)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.24.0...v2.24.1

## v2.24.0 - 2016-01-29

### Other

- Close #119 API to define areas that guis might intersect with item list *[commit by [@mezz](https://github.com/mezz) in [a9eb9f9](https://github.com/CleanroomMC/HadEnoughItems/commit/a9eb9f970d301fcc8716c2e4b7643bf28258cf29), issue by [@bruberu](https://github.com/bruberu)]*
- Better error checking for subItems and subBlocks *[commit by [@mezz](https://github.com/mezz) in [7d0fafb](https://github.com/CleanroomMC/HadEnoughItems/commit/7d0fafb706d6c47e736deb254af707ff89c1a462)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.23.0...v2.24.0

## v2.23.0 - 2016-01-28

### Other

- Close #88 Close #142 API for search bar and getting hovered item stack *[commit by [@mezz](https://github.com/mezz) in [7799087](https://github.com/CleanroomMC/HadEnoughItems/commit/77990871ab3525a689a52056c7ea989114de1e31), issue by [@ReiDaTecnologia](https://github.com/ReiDaTecnologia), [@Circulate233](https://github.com/Circulate233)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.22.5...v2.23.0

## v2.22.5 - 2016-01-28

### Other

- Fix #145 TC Aspects show through on Recipes gui *[commit by [@mezz](https://github.com/mezz) in [ad8d488](https://github.com/CleanroomMC/HadEnoughItems/commit/ad8d4886c64d0d9943b74d3459c5b3b246f1b521), issue by [@bruberu](https://github.com/bruberu)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.22.4...v2.22.5

## v2.22.4 - 2016-01-25

### Other

- Fix #141 long loading time when gathering tooltips that require a player *[commit by [@mezz](https://github.com/mezz) in [3f1e644](https://github.com/CleanroomMC/HadEnoughItems/commit/3f1e644e337f3881e6428ddf71fbf6f2548d9bdb), issue by [@Apis035](https://github.com/Apis035)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.22.3...v2.22.4

## v2.22.3 - 2016-01-23

### Other

- Add tooltip search *[commit by [@mezz](https://github.com/mezz) in [2407217](https://github.com/CleanroomMC/HadEnoughItems/commit/24072178b66ecadf4fd75f55c6ee3c4fddf1c31e)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.22.2...v2.22.3

## v2.22.2 - 2016-01-23

### Other

- Unify item list button sizes, add click sound *[commit by [@mezz](https://github.com/mezz) in [b94d324](https://github.com/CleanroomMC/HadEnoughItems/commit/b94d324f43d4396eba4509edcadfc69caed54e81)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.22.1...v2.22.2

## v2.22.1 - 2016-01-23

### Other

- Fix #139 hide the debug setting, give it a better description *[commit by [@mezz](https://github.com/mezz) in [5e44f03](https://github.com/CleanroomMC/HadEnoughItems/commit/5e44f03932d1e98085327b4bd423f08afe31fd46), issue by [@ghost](https://github.com/ghost)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.22.0...v2.22.1

## v2.22.0 - 2016-01-23

### Other

- Ignore NBT on items that have no subtypes *[commit by [@mezz](https://github.com/mezz) in [3eb4df2](https://github.com/CleanroomMC/HadEnoughItems/commit/3eb4df2abe2952ef8bead87d2df3991aed596259)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.21.2...v2.22.0

## v2.21.2 - 2016-01-23

### Other

- Close #134 Show vanilla categories first *[commit by [@mezz](https://github.com/mezz) in [10476dc](https://github.com/CleanroomMC/HadEnoughItems/commit/10476dcf4457d7751bbddf222ff06043a1273840), issue by [@MagmaSlime123](https://github.com/MagmaSlime123)]*
- Close #136 Add Shift+R to lookup uses *[commit by [@mezz](https://github.com/mezz) in [de0738c](https://github.com/CleanroomMC/HadEnoughItems/commit/de0738c1a6067281b40f2b29a050d37ca2cdc9a6), issue by [@Circulate233](https://github.com/Circulate233)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.21.1...v2.21.2

## v2.21.1 - 2016-01-22

### Other

- Fix #133 Unable to edit search query when there are no results *[commit by [@mezz](https://github.com/mezz) in [227237f](https://github.com/CleanroomMC/HadEnoughItems/commit/227237f7c97a4940b3bdf1a89697a56957de988d), issue by [@damian2603](https://github.com/damian2603)]*
- Updated fi_FI.lang *[commit by [@Juuxel](https://github.com/Juuxel) in [8248f79](https://github.com/CleanroomMC/HadEnoughItems/commit/8248f79c223f465a953cc89a3c99b8134fc1f273)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.21.0...v2.21.1

## v2.21.0 - 2016-01-20

### Other

- Close #81 add clickable gui areas to jump to a machine's recipes *[commit by [@mezz](https://github.com/mezz) in [a0645c4](https://github.com/CleanroomMC/HadEnoughItems/commit/a0645c41159189bcbcd671b1e0d240248486a66c), issue by [@rlnt](https://github.com/rlnt)]*
- Close #126 Configurable Keybind for previous recipe pages *[commit by [@mezz](https://github.com/mezz) in [1e0db8b](https://github.com/CleanroomMC/HadEnoughItems/commit/1e0db8b5e1556a8da643407228f1461623eae99a), issue by [@crunkazcanbe](https://github.com/crunkazcanbe)]*
- Unfocus the search bar when enter is pressed *[commit by [@mezz](https://github.com/mezz) in [0063ebb](https://github.com/CleanroomMC/HadEnoughItems/commit/0063ebba6c8f2ed59b020b7439f08b4bb0c58715)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.20.0...v2.21.0

## v2.20.0 - 2016-01-20

### Other

- Close #65 Shift-click the [+] to move many sets of items *[commit by [@mezz](https://github.com/mezz) in [c44f5cc](https://github.com/CleanroomMC/HadEnoughItems/commit/c44f5ccc8ed68538d307107def606929b8abcc83), issue by [@Krutoy242](https://github.com/Krutoy242)]*
- Fix furnace recipe transfer handler putting items in wrong slots *[commit by [@mezz](https://github.com/mezz) in [2f5764c](https://github.com/CleanroomMC/HadEnoughItems/commit/2f5764c72fb1695d817ffe906d4aaaf1570ecff3)]*
- Fix gray text on recipes changing to black when a tooltip is on screen *[commit by [@mezz](https://github.com/mezz) in [6392836](https://github.com/CleanroomMC/HadEnoughItems/commit/63928362abdfc1d519da8f6c9ab4d97551c33dde)]*
- Fix #99 Item transfer handler misreporting missing items *[commit by [@mezz](https://github.com/mezz) in [d855317](https://github.com/CleanroomMC/HadEnoughItems/commit/d8553178665f7e4f1b6f4a6ebd32bc2f17479ce0), issue by [@tttsaurus](https://github.com/tttsaurus)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.19.1...v2.20.0

## v2.19.1 - 2016-01-19

### Other

- Fix #130 Crash from lambda obfuscation issue in ItemModels *[commit by [@mezz](https://github.com/mezz) in [497794c](https://github.com/CleanroomMC/HadEnoughItems/commit/497794c7347a3c083a39252403c142225798ed43), issue by [@bruberu](https://github.com/bruberu)]*
- Add curseforge integration for jenkins *[commit by [@mezz](https://github.com/mezz) in [b2b7646](https://github.com/CleanroomMC/HadEnoughItems/commit/b2b7646e1a1ee11ca2f9bfa1e168bef38481ebf3)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.19.0...v2.19.1

## v2.19.0 - 2016-01-16

### Other

- Fix #109 stop log spam and crashes from modded item models crashing *[commit by [@mezz](https://github.com/mezz) in [f65a034](https://github.com/CleanroomMC/HadEnoughItems/commit/f65a0343be630415199743a661698189ef393654), issue by [@Exaxxion](https://github.com/Exaxxion)]*
- Add API support for adding clickable buttons in recipe wrappers *[commit by [@mezz](https://github.com/mezz) in [928d7f1](https://github.com/CleanroomMC/HadEnoughItems/commit/928d7f1b9124407e8d7e4ed6d5c0b64b491e4b08)]*
- Fix size of highlight on hovered ingredients *[commit by [@mezz](https://github.com/mezz) in [b4dc8ad](https://github.com/CleanroomMC/HadEnoughItems/commit/b4dc8ad04df305aae4ae266a8a7da3fcae039ede)]*
- Fix nullability of IStackHelper.toItemStackList *[commit by [@mezz](https://github.com/mezz) in [58891da](https://github.com/CleanroomMC/HadEnoughItems/commit/58891dad4b91e79a7f5c9a4a74fdd786bb83fc29)]*
- Fix API documentation for init on recipe ingredients *[commit by [@mezz](https://github.com/mezz) in [928ea7b](https://github.com/CleanroomMC/HadEnoughItems/commit/928ea7b7b9a33be096afb1fbb644c44ca84ec17a)]*
- Better null checking for IStackHelper in the API *[commit by [@mezz](https://github.com/mezz) in [348de45](https://github.com/CleanroomMC/HadEnoughItems/commit/348de45e0d7be42fc5a37bb39fcf2c3cfd7ee7bb)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.18.1...v2.19.0

## v2.18.1 - 2016-01-15

### Other

- Fix a crash on small screens with large GUIs *[commit by [@mezz](https://github.com/mezz) in [a99655d](https://github.com/CleanroomMC/HadEnoughItems/commit/a99655de93426da6232bbc743ae713871c884d41)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.18.0...v2.18.1

## v2.18.0 - 2016-01-15

### Other

- Add IStackHelper to API *[commit by [@mezz](https://github.com/mezz) in [09ca045](https://github.com/CleanroomMC/HadEnoughItems/commit/09ca0458f7c26cd65e31709dd211ee97030bc286)]*
- Prevent localized caches from becoming out of date *[commit by [@tterrag1098](https://github.com/tterrag1098) in [8c830f1](https://github.com/CleanroomMC/HadEnoughItems/commit/8c830f1de0a54014b69cd3853cf1d2663d3c5d2f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.17.4...v2.18.0

## v2.17.4 - 2016-01-14

### Other

- Fix #107 Items with wrong damage value in item list *[commit by [@mezz](https://github.com/mezz) in [f9f81fb](https://github.com/CleanroomMC/HadEnoughItems/commit/f9f81fb1904e06b03113cfde3814b5a1aa4a700c), issue by [@DHJComical](https://github.com/DHJComical)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.17.3...v2.17.4

## v2.17.3 - 2016-01-14

### Other

- Fix #115 Crash when holding shift and viewing recipe *[commit by [@mezz](https://github.com/mezz) in [39dd144](https://github.com/CleanroomMC/HadEnoughItems/commit/39dd144617124eca863959957a7d0038a6b3538c), issue by [@bruberu](https://github.com/bruberu)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.17.2...v2.17.3

## v2.17.2 - 2016-01-14

### Other

- Fix F2 is blocked when search field is focused *[commit by [@mezz](https://github.com/mezz) in [0abf7c2](https://github.com/CleanroomMC/HadEnoughItems/commit/0abf7c2f2509567d4ff8367954c6b0051fd0a6e0)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.17.1...v2.17.2

## v2.17.1 - 2016-01-14

### Other

- Fix creating itemstacks in the item list with wildcard metadata *[commit by [@mezz](https://github.com/mezz) in [79eed89](https://github.com/CleanroomMC/HadEnoughItems/commit/79eed89a5c3806bdb638627b685417d48965cd10)]*
- Reduce log size from getUniqueIdentifierForStack exceptions *[commit by [@mezz](https://github.com/mezz) in [056b11e](https://github.com/CleanroomMC/HadEnoughItems/commit/056b11e9ccddcb407858e4943349251dc1edea77)]*
- Fix OpenGL issue with rendering item list next to modded GUIs *[commit by [@mezz](https://github.com/mezz) in [ad9304d](https://github.com/CleanroomMC/HadEnoughItems/commit/ad9304d043cd0a808a8cbe48cf47bf20724e4bf0)]*
- Fix #69 Fix recipe lookup of items with meta or damage and no subItems *[commit by [@mezz](https://github.com/mezz) in [570c53f](https://github.com/CleanroomMC/HadEnoughItems/commit/570c53fdf90ea7811b3e911f982f0598f8285589), issue by [@Darkaken](https://github.com/Darkaken)]*
- Use shift to stop item rotation. *[commit by [@mezz](https://github.com/mezz) in [6cc423d](https://github.com/CleanroomMC/HadEnoughItems/commit/6cc423d2afdf8767142f106a9a804961f4cb5dd3)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.17.0...v2.17.1

## v2.17.0 - 2016-01-14

### Other

- Close #112 Remember if item list overlay has been disabled, add config *[commit by [@mezz](https://github.com/mezz) in [00ef1d8](https://github.com/CleanroomMC/HadEnoughItems/commit/00ef1d8eb18eed605774a3bb18765bd96871dfae), issue by [@IntegerLimit](https://github.com/IntegerLimit)]*
- Update de_DE.lang *[commit by copyyy in [4334ef7](https://github.com/CleanroomMC/HadEnoughItems/commit/4334ef730ca57779d7e7c2c2bcda6c05f7cb7dc7)]*
- Fix #86 Drawing Order Issues with Tooltips (requires latest forge) *[commit by [@mezz](https://github.com/mezz) in [c2ed0d2](https://github.com/CleanroomMC/HadEnoughItems/commit/c2ed0d22c18abf02eeab969e267bd26887cce03b), issue by [@tttsaurus](https://github.com/tttsaurus)]*
- Improve item cheating config description *[commit by [@mezz](https://github.com/mezz) in [5a02270](https://github.com/CleanroomMC/HadEnoughItems/commit/5a02270a10c6b6a39c0292695dc9c11c82d5de83)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.16.2...v2.17.0

## v2.16.2 - 2016-01-12

### Other

- Fix #106 Many Sub-Items not showing in Item List *[commit by [@mezz](https://github.com/mezz) in [e8cc21d](https://github.com/CleanroomMC/HadEnoughItems/commit/e8cc21d3b816d72ef2f95487153d463d0d5750ae), issue by [@JustNikoth](https://github.com/JustNikoth)]*
- Clean up suppressed unchecked warnings from 1.8 *[commit by [@mezz](https://github.com/mezz) in [375c717](https://github.com/CleanroomMC/HadEnoughItems/commit/375c717c167515102fb1ddc8c87c9afedacefb5d)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.16.1...v2.16.2

## v2.16.1 - 2016-01-12

### Other

- Preserve stack size when expanding item subtypes *[commit by [@mezz](https://github.com/mezz) in [db05925](https://github.com/CleanroomMC/HadEnoughItems/commit/db059250c2b5e841d9e750a59bc7604af880d555)]*
- Fix #101 Damage bars are missing from items in the item list *[commit by [@mezz](https://github.com/mezz) in [af11ce7](https://github.com/CleanroomMC/HadEnoughItems/commit/af11ce7832713e537d7d004cb6e16eb92b183084), issue by [@mahghuuuls](https://github.com/mahghuuuls)]*
- Avoid reloading when game stops *[commit by [@mezz](https://github.com/mezz) in [fc6c7be](https://github.com/CleanroomMC/HadEnoughItems/commit/fc6c7beab1c9b0d71a758c5121d34d5da81cc307)]*
- Add more API warnings for NbtIgnoreList *[commit by [@mezz](https://github.com/mezz) in [d7985c1](https://github.com/CleanroomMC/HadEnoughItems/commit/d7985c19afb1f4415b6fbae083b8c97fa25ab7e6)]*
- Cleanup and reduce log spam *[commit by [@mezz](https://github.com/mezz) in [60fea0a](https://github.com/CleanroomMC/HadEnoughItems/commit/60fea0a72ac5a7c2c7483159ef32ee92327476dd)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.16.0...v2.16.1

## v2.16.0 - 2016-01-11

### Other

- Add a way to ignore specific NBT on specific items *[commit by [@mezz](https://github.com/mezz) in [03770c4](https://github.com/CleanroomMC/HadEnoughItems/commit/03770c43d0792a634a92b98d5e85e086b968ecc8)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.15.3...v2.16.0

## v2.15.3 - 2016-01-11

### Other

- Fix #95 Item hover overlay is being rendered behind the items. *[commit by [@mezz](https://github.com/mezz) in [ff1b865](https://github.com/CleanroomMC/HadEnoughItems/commit/ff1b865c77026182f8f8dea2c72d2ec683db05fd), issue by [@tttsaurus](https://github.com/tttsaurus)]*
- Fix #83 Recipe & Use appearing when using vanilla's Creative Search Menu *[commit by [@mezz](https://github.com/mezz) in [444074d](https://github.com/CleanroomMC/HadEnoughItems/commit/444074da09aa0af494cf7227f5e5e0676ce76266), issue by [@callumjo](https://github.com/callumjo)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.15.1...v2.15.3

## v2.15.1 - 2016-01-09

### Other

- Fix #98 crash when looking up recipe for empty fluid containers *[commit by [@mezz](https://github.com/mezz) in [fc72791](https://github.com/CleanroomMC/HadEnoughItems/commit/fc727911777707189ce2d09df52c774144fef817), issue by [@akirapriva](https://github.com/akirapriva)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.15.0...v2.15.1

## v2.15.0 - 2016-01-09

### Other

- Fix rendering recipes that have textures with alpha *[commit by [@mezz](https://github.com/mezz) in [318e4dc](https://github.com/CleanroomMC/HadEnoughItems/commit/318e4dc17b0c27a0fc3f93dac41d77a2217e9087)]*
- Fix broken version number *[commit by [@mezz](https://github.com/mezz) in [063b691](https://github.com/CleanroomMC/HadEnoughItems/commit/063b691523f2fd3cb4df39fc8d9dfea7b6c038ce)]*
- Add tooltip callback for item and fluid recipe ingredients *[commit by [@mezz](https://github.com/mezz) in [ee849c1](https://github.com/CleanroomMC/HadEnoughItems/commit/ee849c10c7d5a6d753a4201a92bcba6895a97083)]*
- Fix missing import *[commit by [@mezz](https://github.com/mezz) in [f0a0547](https://github.com/CleanroomMC/HadEnoughItems/commit/f0a0547695bb558cb4a4a51b5730a7594d94acda)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.14.0...v2.15.0

## v2.14.0 - 2016-01-05

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Change Millibucket notation *[commit by [@wlhlm](https://github.com/wlhlm) in [cea07b4](https://github.com/CleanroomMC/HadEnoughItems/commit/cea07b4c68b17620d3820e6c0130ef33f8539fab)]*
- Update German translation *[commit by [@wlhlm](https://github.com/wlhlm) in [c32c565](https://github.com/CleanroomMC/HadEnoughItems/commit/c32c5651217583256619fbf3e0bdc3c2cd7e4996)]*
- Update ru_RU.lang *[commit by Anton in [e446ab5](https://github.com/CleanroomMC/HadEnoughItems/commit/e446ab50ec6f7ec38db09307b65ae29099685cf5)]*
- Update Finnish translation *[commit by [@Juuxel](https://github.com/Juuxel) in [02d4ecb](https://github.com/CleanroomMC/HadEnoughItems/commit/02d4ecb8e448305abb01ffb56edf611c9beb1616)]*
- Fix #85 Item list does not adapt to Potion effects when gui is open *[commit by [@mezz](https://github.com/mezz) in [d72d8b0](https://github.com/CleanroomMC/HadEnoughItems/commit/d72d8b01154b23ff86aa850fe3e8e2b9314c7d2c), issue by [@Goldenlion5648](https://github.com/Goldenlion5648)]*
- Fix missing import *[commit by [@mezz](https://github.com/mezz) in [ca173ee](https://github.com/CleanroomMC/HadEnoughItems/commit/ca173ee85b6381e9c7bcba348dc6b985bc22fd9a)]*
- Add method to reload JEI in the API *[commit by [@mezz](https://github.com/mezz) in [9dbac3f](https://github.com/CleanroomMC/HadEnoughItems/commit/9dbac3fefd2b20b26621ec0029c7056f602a467b)]*
- Close #84 Add recipe tooltip method *[commit by [@mezz](https://github.com/mezz) in [60010da](https://github.com/CleanroomMC/HadEnoughItems/commit/60010dabfa1fd86e6bced4ba62475ed5236ac3f1), issue by [@FlashyGuitar603](https://github.com/FlashyGuitar603)]*
- Cleanup, remove deprecated API methods, match 1.8 and 1.8.9 versions #s *[commit by [@mezz](https://github.com/mezz) in [f949630](https://github.com/CleanroomMC/HadEnoughItems/commit/f949630c22e460dceadf5a67d34f8caae3e824fd)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.13.7...v2.14.0

## v1.13.7 - 2016-01-04

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [722311b](https://github.com/CleanroomMC/HadEnoughItems/commit/722311baa433fb0a9a600a747d4a4c5083b401e4)]*
- Add better diagnostic message for broken recipes *[commit by [@mezz](https://github.com/mezz) in [9bbd8f4](https://github.com/CleanroomMC/HadEnoughItems/commit/9bbd8f4a4c835fca7c11c5e230e45dccbb0a7ff4)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.13.7...v1.13.7

## v2.13.7 - 2016-01-04

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [c5bdaeb](https://github.com/CleanroomMC/HadEnoughItems/commit/c5bdaebd36037599013179f3f9a388ff13db8420)]*
- Add better diagnostic message for broken recipes *[commit by [@mezz](https://github.com/mezz) in [3a064a7](https://github.com/CleanroomMC/HadEnoughItems/commit/3a064a75097aec76879a9057e5a1b3e6344f3a87)]*
- Fix JEI not starting in some cases *[commit by [@mezz](https://github.com/mezz) in [1ec84ce](https://github.com/CleanroomMC/HadEnoughItems/commit/1ec84ce5b042300f4e12489e7a7e332f6559d8ef)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.13.6...v2.13.7

## v1.13.6 - 2016-01-03

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Fix item tooltips rendering under tanks *[commit by [@mezz](https://github.com/mezz) in [0c9cf02](https://github.com/CleanroomMC/HadEnoughItems/commit/0c9cf02d71a6f40ae8b22c568d7ca9a60774628d)]*
- Add checks to help debug item errors *[commit by [@mezz](https://github.com/mezz) in [77cceb0](https://github.com/CleanroomMC/HadEnoughItems/commit/77cceb0b327d5019b89546d0f2cdbd169bc6723c)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.13.5...v1.13.6

## v2.13.5 - 2016-01-02

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Fix cheat item command on server with very large NBT *[commit by [@mezz](https://github.com/mezz) in [73f929e](https://github.com/CleanroomMC/HadEnoughItems/commit/73f929e37efd67a62ea30e45f59b18e38d8dc25f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.13.5...v2.13.5

## v1.13.5 - 2016-01-02

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Fix cheat item command on server with very large NBT *[commit by [@mezz](https://github.com/mezz) in [66e7dbb](https://github.com/CleanroomMC/HadEnoughItems/commit/66e7dbbaede82406faf01be68e5ac808dcf7e5ff)]*
- Bump version *[commit by [@mezz](https://github.com/mezz) in [e893498](https://github.com/CleanroomMC/HadEnoughItems/commit/e893498aeb549c837c2a71f7d925623cfa156e9e)]*
- Fix a crash when opening GUI *[commit by [@mezz](https://github.com/mezz) in [bccabd9](https://github.com/CleanroomMC/HadEnoughItems/commit/bccabd9b0a78687c405adedbe41ad4ec8a25b68f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.13.4...v1.13.5

## v2.13.4 - 2016-01-02

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Allow wildcard hiding of different-nbt items in edit mode *[commit by [@mezz](https://github.com/mezz) in [3cad74a](https://github.com/CleanroomMC/HadEnoughItems/commit/3cad74aa2704cd78d9ffd90d1c82768e2f0900ed)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.13.4...v2.13.4

## v1.13.4 - 2016-01-01

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Fix item list items overlapping search bar *[commit by [@mezz](https://github.com/mezz) in [463be23](https://github.com/CleanroomMC/HadEnoughItems/commit/463be23e1d781ce0d16f0f6f0486596fd80f40c3)]*
- Allow wildcard hiding of different-nbt items in edit mode *[commit by [@mezz](https://github.com/mezz) in [0d5be82](https://github.com/CleanroomMC/HadEnoughItems/commit/0d5be829196031eb0fdfa064316dcdc6bb47441b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.13.3...v1.13.4

## v1.13.3 - 2015-12-31

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Improve debugging and error messages *[commit by [@mezz](https://github.com/mezz) in [e3d0345](https://github.com/CleanroomMC/HadEnoughItems/commit/e3d0345a6c329494fdda0352aa09ffab3efbe7d6)]*
- Close #79 Detect fluid from fluid block stacks *[commit by [@mezz](https://github.com/mezz) in [32dc9b9](https://github.com/CleanroomMC/HadEnoughItems/commit/32dc9b937242e9dcf57368fb359e0e7021818799), issue by [@al-wei](https://github.com/al-wei)]*
- #79 Fix up openGL blending *[commit by [@mezz](https://github.com/mezz) in [1682025](https://github.com/CleanroomMC/HadEnoughItems/commit/168202572e18cfad1824fb2960a02425261d9323)]*
- #79 1 allow displaying fluids without capacity in the tooltip *[commit by [@mezz](https://github.com/mezz) in [0c47de7](https://github.com/CleanroomMC/HadEnoughItems/commit/0c47de784cc3288947dc90784b42eed76b0e17d2)]*
- #79 2, 3, 5, fix tank overlays having the wrong color *[commit by [@mezz](https://github.com/mezz) in [b8dda26](https://github.com/CleanroomMC/HadEnoughItems/commit/b8dda26104ea0f3530d3fa296e904b1633569554)]*
- Add better debugging for tanks *[commit by [@mezz](https://github.com/mezz) in [86d47bf](https://github.com/CleanroomMC/HadEnoughItems/commit/86d47bf99328a709c6afc9c639eac182bc5260a1)]*
- #79 4 Ensure tiny amounts of fluid in tanks are still visible *[commit by [@mezz](https://github.com/mezz) in [d516c16](https://github.com/CleanroomMC/HadEnoughItems/commit/d516c16b471c0adca3d3d463df4cc41d1d3612b4)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.13.2...v1.13.3

## v1.13.2 - 2015-12-31

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Render tank overlays even if there is no fluid *[commit by [@mezz](https://github.com/mezz) in [2f43d72](https://github.com/CleanroomMC/HadEnoughItems/commit/2f43d72616d51cf7e2bd97ce113ed74cc2a5a577)]*
- Fix non-square hovering highlights *[commit by [@mezz](https://github.com/mezz) in [c964459](https://github.com/CleanroomMC/HadEnoughItems/commit/c96445902c0c3d993015d3e4b7574e2fa6a47cb2)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.13.1...v1.13.2

## v1.13.1 - 2015-12-31

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Prevent crash when rendering fluids with no sprite *[commit by [@mezz](https://github.com/mezz) in [fd7033a](https://github.com/CleanroomMC/HadEnoughItems/commit/fd7033ad88d38d7adb1a2d821d89aaa13cbb69c9)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.13.0...v1.13.1

## v2.13.0 - 2015-12-30

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Update for Minecraft 1.8.9 *[commit by [@mezz](https://github.com/mezz) in [b509f6c](https://github.com/CleanroomMC/HadEnoughItems/commit/b509f6cd291a979698c9e6913e0028308541c595)]*
- Do not reload JEI when disconnecting from world/server *[commit by [@mezz](https://github.com/mezz) in [2254350](https://github.com/CleanroomMC/HadEnoughItems/commit/2254350947ff3bddbb0f7e506a0e7d703d34c938)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.13.0...v2.13.0

## v1.13.0 - 2015-12-30

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [5a4e808](https://github.com/CleanroomMC/HadEnoughItems/commit/5a4e808407cd1479e698a4dfd51bf3b99a9af1ca)]*
- Close #74 Disable Item List if the open GUI is too large *[commit by [@mezz](https://github.com/mezz) in [abce816](https://github.com/CleanroomMC/HadEnoughItems/commit/abce816eb41173ed279b002c5984b4eb5a6fd23d), issue by [@Krutoy242](https://github.com/Krutoy242)]*
- Add conveneince function for adding description to a single ItemStack *[commit by [@mezz](https://github.com/mezz) in [ec9c244](https://github.com/CleanroomMC/HadEnoughItems/commit/ec9c24492622a2b6ac89336d0c711c7b45e0daeb)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.12.0...v1.13.0

## v1.12.0 - 2015-12-22

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [1b409e4](https://github.com/CleanroomMC/HadEnoughItems/commit/1b409e4a4a432129c7e308f515cb28815a189a65)]*
- Close #55 delete items from cheat mode (requires server) *[commit by [@mezz](https://github.com/mezz) in [532680a](https://github.com/CleanroomMC/HadEnoughItems/commit/532680a11281e4479ae72a75fdd54eaf3edf9340), issue by [@Mysticpasta1](https://github.com/Mysticpasta1)]*
- Improve search performance on crazy-huge packs *[commit by [@mezz](https://github.com/mezz) in [3a9b51a](https://github.com/CleanroomMC/HadEnoughItems/commit/3a9b51ade1cb2b4bb78a394e39875b54371874c8)]*
- Close #61 Config option: Search for mod name without @ in front. *[commit by [@mezz](https://github.com/mezz) in [f484f09](https://github.com/CleanroomMC/HadEnoughItems/commit/f484f093fbb424791db6e26faf99cf6d8a51527b), issue by [@ArnauGames](https://github.com/ArnauGames)]*
- Allow multiple searches by using | character *[commit by [@mezz](https://github.com/mezz) in [ce65804](https://github.com/CleanroomMC/HadEnoughItems/commit/ce658044198c11d361989c07d102ed9847417dc4)]*
- Fix #53 Recipe Gui Title goes black when Thaumcraft Arcane Bore is shown *[commit by [@mezz](https://github.com/mezz) in [2f543ad](https://github.com/CleanroomMC/HadEnoughItems/commit/2f543ad21bc4743c27380511fc7bdba9f5ff1f23), issue by [@xJon](https://github.com/xJon)]*
- Update README *[commit by [@mezz](https://github.com/mezz) in [0212412](https://github.com/CleanroomMC/HadEnoughItems/commit/0212412576d1b68515f9c60b4f16ee8a2c9386b1)]*
- Update German translation *[commit by [@wlhlm](https://github.com/wlhlm) in [e67f62f](https://github.com/CleanroomMC/HadEnoughItems/commit/e67f62fca3ce25cc66c18eba863d89a06b65de16)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.11.3...v1.12.0

## v1.11.3 - 2015-12-21

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Fix rendering for some ISmartItemModels *[commit by [@mezz](https://github.com/mezz) in [7b3e854](https://github.com/CleanroomMC/HadEnoughItems/commit/7b3e85432724561ffce8c4bb5acac8752e3514e1)]*
- Handle /give for items with very long dataTags *[commit by [@mezz](https://github.com/mezz) in [432f1eb](https://github.com/CleanroomMC/HadEnoughItems/commit/432f1eb4ba5cc1cbd78a39ba038987d478ea65fd)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.11.2...v1.11.3

## v1.11.2 - 2015-12-20

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Fix rendering of ISmartItemModel items *[commit by [@mezz](https://github.com/mezz) in [579107c](https://github.com/CleanroomMC/HadEnoughItems/commit/579107c352d3d02bb8cf8c8a336844c1c0669cdb)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.11.1...v1.11.2

## v2.11.1 - 2015-12-20

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Merge v1.11.0 *[commit by [@mezz](https://github.com/mezz) in [89e075c](https://github.com/CleanroomMC/HadEnoughItems/commit/89e075c7605abb31bdf1b4499d040ff27c2c407c)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.11.1...v2.11.1

## v1.11.1 - 2015-12-20

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [04253d7](https://github.com/CleanroomMC/HadEnoughItems/commit/04253d7d48fadd8acd7f31f8771ec40812a6eb15)]*
- Find more sub-items *[commit by [@mezz](https://github.com/mezz) in [1488e10](https://github.com/CleanroomMC/HadEnoughItems/commit/1488e104776fe4b593c7c09e278778e274a937f2)]*
- Cleanup *[commit by [@mezz](https://github.com/mezz) in [fb42edc](https://github.com/CleanroomMC/HadEnoughItems/commit/fb42edca44f85fda2291da6e19648d502c7ba436)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.11.0...v1.11.1

## v1.11.0 - 2015-12-20

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Bug Fix

- Fix build *[commit by [@mezz](https://github.com/mezz) in [f8db48c](https://github.com/CleanroomMC/HadEnoughItems/commit/f8db48ca2b4d061ce4a5c6b416451d3126f64e03)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.11.0...v1.11.0

## v2.11.0 - 2015-12-20

### Other

- Close #70 Allow custom container logic when "+" button is pressed *[commit by [@mezz](https://github.com/mezz) in [35f5aa3](https://github.com/CleanroomMC/HadEnoughItems/commit/35f5aa3d33ca6644134f3f4c15428650f6da1951), issue by [@yum13241](https://github.com/yum13241)]*
- Fix recipe transfer *[commit by [@mezz](https://github.com/mezz) in [d50d8b4](https://github.com/CleanroomMC/HadEnoughItems/commit/d50d8b4256f4d93838a50bf81692ebc4f43f5539)]*
- Cleanup *[commit by [@mezz](https://github.com/mezz) in [33cf86b](https://github.com/CleanroomMC/HadEnoughItems/commit/33cf86bbbd9b933d67bfc022a6168c12d2ab61ab)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.10.0...v2.11.0

## v1.10.0 - 2015-12-19

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Cleanup *[commit by [@mezz](https://github.com/mezz) in [9c4453a](https://github.com/CleanroomMC/HadEnoughItems/commit/9c4453a97ce99a809422713c6dc1b9729290e3ca)]*
- Fix edit-mode rendering *[commit by [@mezz](https://github.com/mezz) in [9ce0e45](https://github.com/CleanroomMC/HadEnoughItems/commit/9ce0e45eb9e2f1329ff27acca3775b2d03dfb289)]*
- Cleanup / refactoring *[commit by [@mezz](https://github.com/mezz) in [6e80b2c](https://github.com/CleanroomMC/HadEnoughItems/commit/6e80b2c8411106144c721d1542226a16b5c80bab)]*
- Clean up API to depend on using IModPlugin. Add errors for API misuse *[commit by [@mezz](https://github.com/mezz) in [b04ff3a](https://github.com/CleanroomMC/HadEnoughItems/commit/b04ff3a4beccd0808b1a811598076f53d4a7fe96)]*
- Fix crafting recipes with itemstacks of 0 size *[commit by [@mezz](https://github.com/mezz) in [25a51ca](https://github.com/CleanroomMC/HadEnoughItems/commit/25a51ca35eb37bcbc1eb1c45b054d4ee469ed174)]*
- Add some fluid tanks in debug mode *[commit by [@mezz](https://github.com/mezz) in [18673b8](https://github.com/CleanroomMC/HadEnoughItems/commit/18673b80f543c7e43f3428ad36af75c02bc85e9a)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.9.0...v1.10.0

## v2.9.0 - 2015-12-18

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Fix command sender name *[commit by [@mezz](https://github.com/mezz) in [e2b5b8f](https://github.com/CleanroomMC/HadEnoughItems/commit/e2b5b8fc1119864db1382cc0cb10c4e88c0fd4f6)]*
- Add some fluid tanks in debug mode *[commit by [@mezz](https://github.com/mezz) in [44b549f](https://github.com/CleanroomMC/HadEnoughItems/commit/44b549f0ac1ef813222f9a0e63b0b30873a78fd2)]*
- Update Forge *[commit by [@mezz](https://github.com/mezz) in [7c46ecb](https://github.com/CleanroomMC/HadEnoughItems/commit/7c46ecbbd21c0052250952e2a8ec1202bda7bde8)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.9.0...v2.9.0

## v1.9.0 - 2015-12-18

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version for first Release *[commit by [@mezz](https://github.com/mezz) in [a7359b6](https://github.com/CleanroomMC/HadEnoughItems/commit/a7359b6da3a40a4e920bda91a57a2554974f78b9)]*
- Close #62 Add "description pages" for items *[commit by [@mezz](https://github.com/mezz) in [e692c4b](https://github.com/CleanroomMC/HadEnoughItems/commit/e692c4bf554ed7f90a5f15f3bbd536a74f6b3260), issue by [@Atricos](https://github.com/Atricos)]*
- Remove unused tooltipModName translation keys *[commit by [@mezz](https://github.com/mezz) in [9c0ab6c](https://github.com/CleanroomMC/HadEnoughItems/commit/9c0ab6c700e27ed72e17cbcadf89ad1a5c85f943)]*
- Cleanup *[commit by [@mezz](https://github.com/mezz) in [8b5ef46](https://github.com/CleanroomMC/HadEnoughItems/commit/8b5ef468433c22483aad471f12e74fed831b1f56)]*
- Close #57 Add fluid rendering and fluid searching *[commit by [@mezz](https://github.com/mezz) in [84ce494](https://github.com/CleanroomMC/HadEnoughItems/commit/84ce494d23cbaa2d8862895006e4f4991a12c01a), issue by [@embeddedt](https://github.com/embeddedt)]*
- Extend German translation *[commit by [@wlhlm](https://github.com/wlhlm) in [9433725](https://github.com/CleanroomMC/HadEnoughItems/commit/9433725dcdd209dc2e399474c14e447db63fcfff)]*

### First-time Contributors

- **[@wlhlm](https://github.com/wlhlm) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.8.3...v1.9.0

## v2.8.3 - 2015-12-15

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Fix rendering for 1.8.8 *[commit by [@mezz](https://github.com/mezz) in [53c551b](https://github.com/CleanroomMC/HadEnoughItems/commit/53c551b3b292395a4433b077c21f791d39e01157)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.8.3...v2.8.3

## v1.8.3 - 2015-12-15

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [a7ec626](https://github.com/CleanroomMC/HadEnoughItems/commit/a7ec626027e3aea6db80e315dd08d39fde03dc61)]*
- Fix #66 NPE on world reload *[commit by [@mezz](https://github.com/mezz) in [4e0024e](https://github.com/CleanroomMC/HadEnoughItems/commit/4e0024eb1f60e207c939535378ca5202a1710e4a), issue by [@ChromaPIE](https://github.com/ChromaPIE)]*
- Close #64 keep search history (use up and down keys) *[commit by [@mezz](https://github.com/mezz) in [4921de8](https://github.com/CleanroomMC/HadEnoughItems/commit/4921de82898fcd0ec9c5bc5cd8da4410338b8b0a), issue by [@OnlySole-IN](https://github.com/OnlySole-IN)]*
- Experiment with faster item list rendering *[commit by [@mezz](https://github.com/mezz) in [e40c461](https://github.com/CleanroomMC/HadEnoughItems/commit/e40c461556702a55d20e0a709c998677efdc4d6d)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.8.2...v1.8.3

## v1.8.2 - 2015-12-13

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [adc7961](https://github.com/CleanroomMC/HadEnoughItems/commit/adc79615028573309f8118ccdd6dc95d0ded6fbb)]*
- Close recipe GUI when config changes *[commit by [@mezz](https://github.com/mezz) in [9b9ab84](https://github.com/CleanroomMC/HadEnoughItems/commit/9b9ab84cc3fd2d8a4ddc5d7b101f3415102c45a7)]*
- Keep item filter text after changing config *[commit by [@mezz](https://github.com/mezz) in [4506284](https://github.com/CleanroomMC/HadEnoughItems/commit/45062843a8fa12a5efdb1401c4165bcf3bc862ca)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.8.1...v1.8.2

## v1.8.1 - 2015-12-13

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [6fa582a](https://github.com/CleanroomMC/HadEnoughItems/commit/6fa582af1825881ab96d51969ea81160064ffeba)]*
- Make compatible with Java 7 *[commit by [@mezz](https://github.com/mezz) in [e80b360](https://github.com/CleanroomMC/HadEnoughItems/commit/e80b360983ab42fa567dad6af816dc9f78f47cea)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.8.0...v1.8.1

## v1.8.0 - 2015-12-13

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Fix JEI blocking backspace in creative tab *[commit by [@mezz](https://github.com/mezz) in [d0056e3](https://github.com/CleanroomMC/HadEnoughItems/commit/d0056e3d7caaef7dfffe52200545f71e6f7c3dac)]*
- Make "hide missing item models" a config option instead of always on *[commit by [@mezz](https://github.com/mezz) in [47c06c4](https://github.com/CleanroomMC/HadEnoughItems/commit/47c06c4d2d17ddfa37002469eec7a5af2a901424)]*
- Add enchanted books *[commit by [@mezz](https://github.com/mezz) in [81b4a15](https://github.com/CleanroomMC/HadEnoughItems/commit/81b4a15544542abf0e95f3ed0fef0f10c31901d1)]*
- Reload stuff when the config changes *[commit by [@mezz](https://github.com/mezz) in [9617178](https://github.com/CleanroomMC/HadEnoughItems/commit/961717898982e5ff9d6a8dd688efc1d5487229db)]*
- Improve FPS in the item list *[commit by [@mezz](https://github.com/mezz) in [45a66fd](https://github.com/CleanroomMC/HadEnoughItems/commit/45a66fd76071b724d91071e8f34107beca06ffbd)]*
- Close #59 Add recipe animations *[commit by [@mezz](https://github.com/mezz) in [3b8dfdc](https://github.com/CleanroomMC/HadEnoughItems/commit/3b8dfdc9a6c7a26bd02ab666e0f65410c13419db), issue by [@xJon](https://github.com/xJon)]*
- Fix fuel recipe transfer helper *[commit by [@mezz](https://github.com/mezz) in [129d1d2](https://github.com/CleanroomMC/HadEnoughItems/commit/129d1d2a955a0bb5cd859687bc09434a2a55a6d6)]*
- Make code more similar between 1.8 and 1.8.8 versions *[commit by [@mezz](https://github.com/mezz) in [9cff918](https://github.com/CleanroomMC/HadEnoughItems/commit/9cff918e52f828b4120e4284787534468bbb77e4)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.7.1...v1.8.0

## v1.7.1 - 2015-12-11

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [b320979](https://github.com/CleanroomMC/HadEnoughItems/commit/b32097937960d1b7bba227a00870ff975ce55c4d)]*
- Remove mod name tooltip. *[commit by [@mezz](https://github.com/mezz) in [a1b1baf](https://github.com/CleanroomMC/HadEnoughItems/commit/a1b1bafbd0b9642cab6d6d7592f6e7fba306372d)]*
- Allow JEI to run client-only, without recipe transfer *[commit by [@mezz](https://github.com/mezz) in [e6bb24b](https://github.com/CleanroomMC/HadEnoughItems/commit/e6bb24b02e47199f978043e0f9c84bde2d66c322)]*
- Fix NPE when changing config in-game *[commit by [@mezz](https://github.com/mezz) in [9d0be35](https://github.com/CleanroomMC/HadEnoughItems/commit/9d0be3522cc95d52f70da841e9c0670cff2f6236)]*
- Fix NPE when changing config in-game *[commit by [@mezz](https://github.com/mezz) in [ee16159](https://github.com/CleanroomMC/HadEnoughItems/commit/ee16159c4aba2c6d7d7c0b813c80142f149f744f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.7.0...v1.7.1

## v1.7.0 - 2015-12-11

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [fa4c1cc](https://github.com/CleanroomMC/HadEnoughItems/commit/fa4c1cc0e919c1b0b837f7a38f4b07d5e0bc2009)]*
- Highlight missing items when hovering over the recipe transfer button *[commit by [@mezz](https://github.com/mezz) in [dc3def9](https://github.com/CleanroomMC/HadEnoughItems/commit/dc3def97ef6b784f482ef1a3fc6506d67391c3be)]*
- Use arrows for Back and Next buttons in Item List *[commit by [@mezz](https://github.com/mezz) in [6445f32](https://github.com/CleanroomMC/HadEnoughItems/commit/6445f32fb020057a90304340b82db6284c043e9a)]*
- Enable JEI in item list creative mode *[commit by [@mezz](https://github.com/mezz) in [1cea1b9](https://github.com/CleanroomMC/HadEnoughItems/commit/1cea1b9ba8493a1b12d2a900a1981fb47373cec1)]*
- Less cramped item list, bigger buttons, center items vertically *[commit by [@mezz](https://github.com/mezz) in [1e7e6c7](https://github.com/CleanroomMC/HadEnoughItems/commit/1e7e6c789ed3333416883e1c3ccd25727c16716b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.6.0...v1.7.0

## v2.6.0 - 2015-12-10

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Add config button to GUI, improve config, improve localization fallback *[commit by [@mezz](https://github.com/mezz) in [d51ac02](https://github.com/CleanroomMC/HadEnoughItems/commit/d51ac02db9433b7cb7c929a9f93fc6a3bf74a275)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.6.0...v2.6.0

## v1.6.0 - 2015-12-10

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Only allow wildcard blacklising for items with subitems (no point to) *[commit by [@mezz](https://github.com/mezz) in [7120c55](https://github.com/CleanroomMC/HadEnoughItems/commit/7120c5508f0f020e2fdeb58fbf569948d3d6d42d)]*
- Localize the new tooltips, limit tooltip line width *[commit by [@mezz](https://github.com/mezz) in [9de7b22](https://github.com/CleanroomMC/HadEnoughItems/commit/9de7b2276a5166258593ffe22c8a6b936ce95bca)]*
- Update readme *[commit by [@mezz](https://github.com/mezz) in [9d276f4](https://github.com/CleanroomMC/HadEnoughItems/commit/9d276f415d1300f4e9ecd440c81b4db9a668dac1)]*
- Display config category for addons in the in-game gui *[commit by [@mezz](https://github.com/mezz) in [68ae3e8](https://github.com/CleanroomMC/HadEnoughItems/commit/68ae3e804fc09a2ffcb98722e8a2b87cca00032b)]*
- Bump version *[commit by [@mezz](https://github.com/mezz) in [ea00acc](https://github.com/CleanroomMC/HadEnoughItems/commit/ea00acc555956b7c146b8d2aee7b0519f491a8b1)]*
- Add config category for JEI addon mods to use *[commit by [@mezz](https://github.com/mezz) in [cd138ce](https://github.com/CleanroomMC/HadEnoughItems/commit/cd138ced1190a8355b9d3e468c5f1428396ba19b)]*
- Add config button to GUI, improve config, improve localization fallback *[commit by [@mezz](https://github.com/mezz) in [3bded01](https://github.com/CleanroomMC/HadEnoughItems/commit/3bded014e1e4c25ea3d8ee7af8b956b194396940)]*
- Update zh_CN.lang *[commit by [@3TUSK](https://github.com/3TUSK) in [6531633](https://github.com/CleanroomMC/HadEnoughItems/commit/65316338e808e431f3a12b0dce027e2a9467f3cf)]*
- Remove misc forge MDK txt files *[commit by [@mezz](https://github.com/mezz) in [269c73f](https://github.com/CleanroomMC/HadEnoughItems/commit/269c73f34f849b97c721773d53a97724a902ba3c)]*

### First-time Contributors

- **[@3TUSK](https://github.com/3TUSK) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.5.0...v1.6.0

## v2.5.0 - 2015-12-09

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Update forge *[commit by [@mezz](https://github.com/mezz) in [0b0e13d](https://github.com/CleanroomMC/HadEnoughItems/commit/0b0e13d891576b4a0d73b48fb57fcf0f0cefe01f)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.5.0...v2.5.0

## v1.5.0 - 2015-12-09

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [b0474ec](https://github.com/CleanroomMC/HadEnoughItems/commit/b0474ec0427c5a6afee8ccc8e89c38d9cdb84ff0)]*
- Save recipe viewing history, go back with backspace *[commit by [@mezz](https://github.com/mezz) in [7e4eabf](https://github.com/CleanroomMC/HadEnoughItems/commit/7e4eabf8c220c294942bbbda8da5cf4a9f850842)]*
- Make "all recipes" click area smaller *[commit by [@mezz](https://github.com/mezz) in [7ddebe7](https://github.com/CleanroomMC/HadEnoughItems/commit/7ddebe753e3005c25719607a5253fc4b00cbe586)]*
- Center the item stack list in the available space next to the gui *[commit by [@mezz](https://github.com/mezz) in [e7dec50](https://github.com/CleanroomMC/HadEnoughItems/commit/e7dec50621da79d4b93ee47487513159276cf55a)]*
- Fix bottom row of items is hidden when item page is slightly past full *[commit by [@mezz](https://github.com/mezz) in [7250547](https://github.com/CleanroomMC/HadEnoughItems/commit/7250547e056dc4ed7ed12f5288b0c32bbfb2d10d)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.4.0...v1.5.0

## v1.4.0 - 2015-12-08

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [bc9c1bd](https://github.com/CleanroomMC/HadEnoughItems/commit/bc9c1bd6be66f9d563b5b4f78820fe4642017341)]*
- Set focused item from a rotation based on request type (input/output) *[commit by [@mezz](https://github.com/mezz) in [631cb26](https://github.com/CleanroomMC/HadEnoughItems/commit/631cb262ce80450720e6f509833a89a8f0796dca)]*
- Ignore empty recipe categories *[commit by [@mezz](https://github.com/mezz) in [14353d8](https://github.com/CleanroomMC/HadEnoughItems/commit/14353d88cb2af6407f21266a776b4535fbf9b9c3)]*
- Add recipe width and height to drawInfo for easier text alignment *[commit by [@mezz](https://github.com/mezz) in [2c97382](https://github.com/CleanroomMC/HadEnoughItems/commit/2c9738202a6a7fdc32f4deda3c2db814cb42c5de)]*
- Use error log instead of FMLLog.bigWarning (stack trace is already huge) *[commit by [@mezz](https://github.com/mezz) in [f98998e](https://github.com/CleanroomMC/HadEnoughItems/commit/f98998ef2e87393d4b9773688cf1f037e9127a36)]*
- Combine IRecipeCategory.init and IRecipeCategory.setRecipe *[commit by [@mezz](https://github.com/mezz) in [c9e4c42](https://github.com/CleanroomMC/HadEnoughItems/commit/c9e4c42f48ea4ea5d55c0f9dfc4454cb4195699e)]*
- Update readme to include using ATs from JEI with gradle *[commit by [@mezz](https://github.com/mezz) in [ad579dc](https://github.com/CleanroomMC/HadEnoughItems/commit/ad579dc0902cf3bcb8e4aabbc5c61827f5ec401b)]*
- Add support for Version Checker ( 1.8 or 1.8.8 ) *[commit by [@AlgorithmX2](https://github.com/AlgorithmX2) in [08881c8](https://github.com/CleanroomMC/HadEnoughItems/commit/08881c85527eea72602f4f5e8ccf972e67210bae)]*
- Fix a bug in handling oreDict recipes *[commit by [@mezz](https://github.com/mezz) in [dd25cd0](https://github.com/CleanroomMC/HadEnoughItems/commit/dd25cd06659fc392a439fd9c7d673b04ea3707d9)]*

### First-time Contributors

- **[@AlgorithmX2](https://github.com/AlgorithmX2) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.3.1...v1.4.0

## v1.3.1 - 2015-12-07

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [a6d8100](https://github.com/CleanroomMC/HadEnoughItems/commit/a6d81000ce3f9fec9680a126c9f76da7d5ff31af)]*
- Fix NPE when resetting item filter cache *[commit by [@mezz](https://github.com/mezz) in [6737da7](https://github.com/CleanroomMC/HadEnoughItems/commit/6737da7e67d328a88e128dfaa0968282db895bf8)]*
- Log exceptions correctly (with stack trace) *[commit by [@mezz](https://github.com/mezz) in [0e2b4e8](https://github.com/CleanroomMC/HadEnoughItems/commit/0e2b4e8e43c09ad9638e91f87416a72af7bd0785)]*
- Reset item filter cache when the item blacklist changes *[commit by [@mezz](https://github.com/mezz) in [164e7c8](https://github.com/CleanroomMC/HadEnoughItems/commit/164e7c8ce04c876b5da6220d055d0614614d0f7e)]*
- Add NBT ignore-list to the API *[commit by [@mezz](https://github.com/mezz) in [6628424](https://github.com/CleanroomMC/HadEnoughItems/commit/662842498f453341dc768770a73c67f69b9a75e9)]*
- Add a way to ignore classes of unhandled recipes *[commit by [@mezz](https://github.com/mezz) in [900b144](https://github.com/CleanroomMC/HadEnoughItems/commit/900b144273c2b917c157ebd858e4abed7720ce9a)]*
- Fix #52 tooltip errors on bukkit/spigot *[commit by [@mezz](https://github.com/mezz) in [09a50ba](https://github.com/CleanroomMC/HadEnoughItems/commit/09a50ba46733b02c96697594c9b79cf6bfc48c51), issue by [@RuiXuqi](https://github.com/RuiXuqi)]*
- Add getItemListForModId(String modId) to IItemRegistry *[commit by [@mezz](https://github.com/mezz) in [5d80896](https://github.com/CleanroomMC/HadEnoughItems/commit/5d8089691da1be70e9e3535eb7c79d40fec5b7c8)]*
- Fire RecipesGuiInitEvent instead of firing a duplicate GuiInitEvent *[commit by [@mezz](https://github.com/mezz) in [069c623](https://github.com/CleanroomMC/HadEnoughItems/commit/069c623b809d829c41d4729e472bb2ae7e323b7b)]*
- Allow removing items from the blacklist *[commit by [@mezz](https://github.com/mezz) in [5c794c1](https://github.com/CleanroomMC/HadEnoughItems/commit/5c794c1801cf996b7d8ebc434de56219e6f163d4)]*
- Tidy up config *[commit by [@mezz](https://github.com/mezz) in [a581b1f](https://github.com/CleanroomMC/HadEnoughItems/commit/a581b1f7baeb5bf96038a27cb5c8f858e7eb92d7)]*
- Allow the InitGuiEvent for the RecipesGui *[commit by [@mezz](https://github.com/mezz) in [0c4989c](https://github.com/CleanroomMC/HadEnoughItems/commit/0c4989c2c89fa62716c457ed5c42fff37e73a81f)]*
- Change "loaded plugin" to "registered plugin" *[commit by [@mezz](https://github.com/mezz) in [db657d9](https://github.com/CleanroomMC/HadEnoughItems/commit/db657d9b4ea894e7b29a7ba35a167afd921d68e0)]*
- Add "Loaded plugin" console message *[commit by [@mezz](https://github.com/mezz) in [b039864](https://github.com/CleanroomMC/HadEnoughItems/commit/b03986424488adff15b38086875dab4c4e86fd86)]*
- Make server-side API useless instead of crashing *[commit by [@mezz](https://github.com/mezz) in [9a25340](https://github.com/CleanroomMC/HadEnoughItems/commit/9a2534030a941735055d76bfc6daa6297f71f58b)]*
- Allow adding new recipes while the game is running *[commit by [@mezz](https://github.com/mezz) in [f0c123e](https://github.com/CleanroomMC/HadEnoughItems/commit/f0c123ec3db520b94d0f1efaa498c02d91260799)]*
- Update license date *[commit by [@mezz](https://github.com/mezz) in [570c31c](https://github.com/CleanroomMC/HadEnoughItems/commit/570c31c13dd4ff6deafc46f3b2af0e6ccbc05486)]*
- Fix #50 Remove permissions check and rely on /give behavior *[commit by [@mezz](https://github.com/mezz) in [9afbfd4](https://github.com/CleanroomMC/HadEnoughItems/commit/9afbfd4d62d74f5937d40b31f1d2d336e41159b0), issue by [@Shazuli](https://github.com/Shazuli)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.3.0...v1.3.1

## v1.3.0 - 2015-12-05

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- #49 Defend against NPE on Spigot/Bukkit servers *[commit by [@mezz](https://github.com/mezz) in [2dbed52](https://github.com/CleanroomMC/HadEnoughItems/commit/2dbed523a6c209019ab113ef521beca537a6e094)]*
- Fix multiple mod names in tooltip after relogging *[commit by [@mezz](https://github.com/mezz) in [8327abc](https://github.com/CleanroomMC/HadEnoughItems/commit/8327abcf86ba66ea42cffc734f75037cf2d601bc)]*
- Open recipes for current gui first if it has a recipe transfer helper *[commit by [@mezz](https://github.com/mezz) in [92c7323](https://github.com/CleanroomMC/HadEnoughItems/commit/92c73236f536791083008ad90cb609669a0113c9)]*
- Fix bug with recipe transfer for modded crafting tables *[commit by [@mezz](https://github.com/mezz) in [65b5751](https://github.com/CleanroomMC/HadEnoughItems/commit/65b575157a50e8e33c125cc867f11187c1c6c528)]*
- Add back patch version *[commit by [@mezz](https://github.com/mezz) in [0519306](https://github.com/CleanroomMC/HadEnoughItems/commit/05193061a1aca3d295bf51be7f208369cef55f34)]*
- Use Major version zero for the JEI API version, according to semver *[commit by [@mezz](https://github.com/mezz) in [ca37b38](https://github.com/CleanroomMC/HadEnoughItems/commit/ca37b38ce0ce3ba32dbb30b54502fb9ccd6dd11d)]*
- Bump version, remove patch version since it's basically added by jenkins *[commit by [@mezz](https://github.com/mezz) in [8f8f35d](https://github.com/CleanroomMC/HadEnoughItems/commit/8f8f35d994629d434d5e79dba22c2d496671a059)]*
- Formatting *[commit by [@mezz](https://github.com/mezz) in [f709571](https://github.com/CleanroomMC/HadEnoughItems/commit/f709571b8b77f146b94633119f0d51c4a5bf0578)]*
- Change mod registration to allow extending it in the future *[commit by [@mezz](https://github.com/mezz) in [7624170](https://github.com/CleanroomMC/HadEnoughItems/commit/762417018b3371a9727cf8490e32d87d210d98cb)]*
- Fix mod version *[commit by [@mezz](https://github.com/mezz) in [fece2d2](https://github.com/CleanroomMC/HadEnoughItems/commit/fece2d2b1be3ac08ffe4400e81c018f2a4c78a86)]*
- Spread out the potion layout more *[commit by [@mezz](https://github.com/mezz) in [fbb21d2](https://github.com/CleanroomMC/HadEnoughItems/commit/fbb21d2d6f221c8602814fbfd528d111e352b1d8)]*
- Remove warning about not handling VanillaBrewingRecipe *[commit by [@mezz](https://github.com/mezz) in [8fd2b0d](https://github.com/CleanroomMC/HadEnoughItems/commit/8fd2b0d33295f105fe22af86c03379d16d884a40)]*
- Fix #48 Clicks are not blocked from underlying GUI *[commit by [@mezz](https://github.com/mezz) in [0379169](https://github.com/CleanroomMC/HadEnoughItems/commit/037916902cafe6863154b6916e2844670d91b262), issue by [@SRabbelier](https://github.com/SRabbelier)]*
- Use getCanonicalName instead of magic string *[commit by [@mezz](https://github.com/mezz) in [b7c2c9b](https://github.com/CleanroomMC/HadEnoughItems/commit/b7c2c9b321b6a42b12e64f529ce98f55df840f3e)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.2.0...v1.3.0

## v2.2.0 - 2015-12-04

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Only close item overlay when the GUI is actually closed *[commit by [@tterrag1098](https://github.com/tterrag1098) in [ec1fd2a](https://github.com/CleanroomMC/HadEnoughItems/commit/ec1fd2a249a0a427980b39718f069d8dcc2f8e8e)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.2.0...v2.2.0

## v1.2.0 - 2015-12-04

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [bc84de8](https://github.com/CleanroomMC/HadEnoughItems/commit/bc84de8a0d422b2ca8c88840d81ee8a9d8488290)]*
- Fix crash in 1.8 when cheating items *[commit by [@mezz](https://github.com/mezz) in [36ba587](https://github.com/CleanroomMC/HadEnoughItems/commit/36ba587e3a8f244fb1a38de4882ab927162a2fc9)]*
- Use an annotation to load plugins at FMLModIdMappingEvent (thanks cpw) *[commit by [@mezz](https://github.com/mezz) in [c5692e5](https://github.com/CleanroomMC/HadEnoughItems/commit/c5692e52a246e09d43e66cba39f45457a69ee4ba)]*
- Add potion support *[commit by [@mezz](https://github.com/mezz) in [4eef272](https://github.com/CleanroomMC/HadEnoughItems/commit/4eef27233b2a2bcffbe833af92429dc529ac0615)]*
- Update ru_RU.lang *[commit by Anton in [c1eb166](https://github.com/CleanroomMC/HadEnoughItems/commit/c1eb166dad1ec7d3a1ca092862c8adca2d06a93f)]*
- Move fuel "burn time" string down, to vertically center it more *[commit by [@mezz](https://github.com/mezz) in [e290999](https://github.com/CleanroomMC/HadEnoughItems/commit/e290999da916951eef72824c41402fa40ecc8862)]*
- Ctrl-F focuses search bar *[commit by [@mezz](https://github.com/mezz) in [0a9f2cf](https://github.com/CleanroomMC/HadEnoughItems/commit/0a9f2cf452ae286c949988ebc1a623aa38c76cd4)]*
- Fix #46 Require Control to be pressed to toggle item list overlay *[commit by [@mezz](https://github.com/mezz) in [653152b](https://github.com/CleanroomMC/HadEnoughItems/commit/653152b6dacfa962b34986aca56f6eb732ed6644), issue by [@Xetaxheb](https://github.com/Xetaxheb)]*
- Only close item overlay when the GUI is actually closed *[commit by [@tterrag1098](https://github.com/tterrag1098) in [1b63ad2](https://github.com/CleanroomMC/HadEnoughItems/commit/1b63ad23305d33818284bebe1e92d8f7c7e26529)]*
- Fix config defaults becoming too big when using blacklist *[commit by [@mezz](https://github.com/mezz) in [2c0b507](https://github.com/CleanroomMC/HadEnoughItems/commit/2c0b507373b1775a02ac382d84e9fd2aab088c9e)]*
- Bump version *[commit by [@mezz](https://github.com/mezz) in [7bd8f24](https://github.com/CleanroomMC/HadEnoughItems/commit/7bd8f24147821c7474cf13e32e8d9b691a4eebda)]*
- Close #2 Easily hide items/blocks from JEI (Edit Mode, API, and config) *[commit by [@mezz](https://github.com/mezz) in [9bc99d8](https://github.com/CleanroomMC/HadEnoughItems/commit/9bc99d8efd8d2b551023edd30554746064598ea3), issue by [@Krutoy242](https://github.com/Krutoy242)]*
- Improve config name  for "Add Mod Name to Tooltip" option *[commit by [@mezz](https://github.com/mezz) in [3518fc6](https://github.com/CleanroomMC/HadEnoughItems/commit/3518fc60d15aed7cc31f0c6e3bf9b55ebce44dec)]*
- Close #44 click recipe category title to view all recipes *[commit by [@mezz](https://github.com/mezz) in [9b5b6f8](https://github.com/CleanroomMC/HadEnoughItems/commit/9b5b6f89864ce72577953926c7f2f8c3e69af1fb), issue by [@Lonelyxiya](https://github.com/Lonelyxiya)]*
- Split furnace recipes into fuel and smelting *[commit by [@mezz](https://github.com/mezz) in [7d7d361](https://github.com/CleanroomMC/HadEnoughItems/commit/7d7d361e83e664973b0cca29cf043bce3ebd3683)]*
- Improve the look of fuel recipes, add padding ability to backgrounds *[commit by [@mezz](https://github.com/mezz) in [5ab20d3](https://github.com/CleanroomMC/HadEnoughItems/commit/5ab20d3e3305851fefcb50605c92c7a9f5579c7d)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.1.2...v1.2.0

## v1.1.2 - 2015-12-02

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [009e2f7](https://github.com/CleanroomMC/HadEnoughItems/commit/009e2f76c63d966612200b43c4f507e3151400d9)]*
- Fix missing items in item list *[commit by [@mezz](https://github.com/mezz) in [fa24a67](https://github.com/CleanroomMC/HadEnoughItems/commit/fa24a670d3926e3d82e32f1433daedbe0b25ca00)]*
- Add checks to recipe transfer to make sure slots can be altered *[commit by [@mezz](https://github.com/mezz) in [9d50900](https://github.com/CleanroomMC/HadEnoughItems/commit/9d50900c4bd0b10dd8e67b1eb77fa05724a42df0)]*
- Add a good default location for the recipe transfer button *[commit by [@mezz](https://github.com/mezz) in [573cfe3](https://github.com/CleanroomMC/HadEnoughItems/commit/573cfe3fbe81be4887ded74dee329a6f7dc361ad)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.1.1...v1.1.2

## v2.1.1 - 2015-12-02

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Add a configurable NBT key blacklist *[commit by [@mezz](https://github.com/mezz) in [6490ca8](https://github.com/CleanroomMC/HadEnoughItems/commit/6490ca8adcbfca738d3d62b657e8e8700ffc7edd)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.1.1...v2.1.1

## v1.1.1 - 2015-12-02

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [e65b23c](https://github.com/CleanroomMC/HadEnoughItems/commit/e65b23c07f73c3a8fb132e2f496d12aabec21c7e)]*
- Add a configurable NBT key blacklist *[commit by [@mezz](https://github.com/mezz) in [86943ce](https://github.com/CleanroomMC/HadEnoughItems/commit/86943ce1754a01b98ebae2164e3588e6e0ee550b)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.1.0...v1.1.1

## v2.1.0 - 2015-12-02

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Update to latest Forge *[commit by [@mezz](https://github.com/mezz) in [0c4592f](https://github.com/CleanroomMC/HadEnoughItems/commit/0c4592fed0856badfcbcd02e6f52117d6b6ae734)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.1.0...v2.1.0

## v1.1.0 - 2015-12-02

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [93e4a96](https://github.com/CleanroomMC/HadEnoughItems/commit/93e4a9604e691f62358c09df18d14a5f1af73c24)]*
- Fix client crash *[commit by [@mezz](https://github.com/mezz) in [28e075a](https://github.com/CleanroomMC/HadEnoughItems/commit/28e075a00db8652cc3932c0e89c5afbe58a696ec)]*
- Fix #4 Fix #43 Add support for recipe transfer-to-crafting-area feature *[commit by [@mezz](https://github.com/mezz) in [a16a862](https://github.com/CleanroomMC/HadEnoughItems/commit/a16a862eb183a98a5b8149a31de5e081750df6b4), issue by [@Krutoy242](https://github.com/Krutoy242)]*
    *[Fixes issue #43]*
- Tidy ItemStackElement *[commit by [@mezz](https://github.com/mezz) in [6b10b77](https://github.com/CleanroomMC/HadEnoughItems/commit/6b10b77f4521f9ee08bdfe2db0b0b94737ad128b)]*
- Improve doc *[commit by [@mezz](https://github.com/mezz) in [bea7426](https://github.com/CleanroomMC/HadEnoughItems/commit/bea74269d7c82bb72c640bbacd92e085471748cc)]*
- Modularize widgets, rename things with "ingredient" as a concept *[commit by [@mezz](https://github.com/mezz) in [5665785](https://github.com/CleanroomMC/HadEnoughItems/commit/566578559939cb0400dcc961b4c5d38c74a27049)]*
- Make mod name tooltip italic *[commit by [@mezz](https://github.com/mezz) in [84e6295](https://github.com/CleanroomMC/HadEnoughItems/commit/84e6295f27c44e1aacc0f76bd8c5144a5789477e)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.0.5...v1.1.0

## v1.0.5 - 2015-11-27

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Bug Fix

- Fix method name *[commit by [@mezz](https://github.com/mezz) in [07b3ec4](https://github.com/CleanroomMC/HadEnoughItems/commit/07b3ec4fb9f81a54a14f2c126808623401cec604)]*

### Other

- Update README.md *[commit by [@mezz](https://github.com/mezz) in [384b3ae](https://github.com/CleanroomMC/HadEnoughItems/commit/384b3ae944004929a7da95383456f7d7084064b0)]*
- Reformat gradle *[commit by [@mezz](https://github.com/mezz) in [783e5cf](https://github.com/CleanroomMC/HadEnoughItems/commit/783e5cf229fd0bfedab29efb3ffd2af6111b909a)]*
- Fix #41 Crash when an item in an itemStack is null *[commit by [@mezz](https://github.com/mezz) in [f1e4916](https://github.com/CleanroomMC/HadEnoughItems/commit/f1e491647b814cdee619a82ea1ded4e12451252f), issue by [@IAmNotGEM](https://github.com/IAmNotGEM)]*
- Add more fluid handling infrastructure *[commit by [@mezz](https://github.com/mezz) in [ac5cc06](https://github.com/CleanroomMC/HadEnoughItems/commit/ac5cc06188cb7a4d4c079daa319d635d0386e0e7)]*
- Fix startup issue when there are no selected recipe categories *[commit by [@mezz](https://github.com/mezz) in [73c473d](https://github.com/CleanroomMC/HadEnoughItems/commit/73c473d499c392c664c64570c1a88ce5cfdb42a4)]*
- Bump version *[commit by [@mezz](https://github.com/mezz) in [dacce93](https://github.com/CleanroomMC/HadEnoughItems/commit/dacce93faf039a6a3a2aed2c5b3900dcd83ee5f3)]*
- Add more support structure for liquid handling *[commit by [@mezz](https://github.com/mezz) in [aabc9ac](https://github.com/CleanroomMC/HadEnoughItems/commit/aabc9ac8f71ec3e6771b0b2c3186d686c876b924)]*
- Fix usage and recipes hotkeys on recipes gui *[commit by [@mezz](https://github.com/mezz) in [e8739df](https://github.com/CleanroomMC/HadEnoughItems/commit/e8739df254123eb3f3170fde491277f2d45b4099)]*
- Remove duplicate categories in recipe list *[commit by [@mezz](https://github.com/mezz) in [b02dc78](https://github.com/CleanroomMC/HadEnoughItems/commit/b02dc786ce2c36afc4c01c2f77bcc310a66db357)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.0.4...v1.0.5

## v2.0.4 - 2015-11-25

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Add maven upload support, source & javadocs jars for developers *[commit by [@progwml6](https://github.com/progwml6) in [4282aa7](https://github.com/CleanroomMC/HadEnoughItems/commit/4282aa7ffd20328f55b5f798d1c550776a40b523)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.0.4...v2.0.4

## v1.0.4 - 2015-11-25

### Other

- Minor cleanup *[commit by [@mezz](https://github.com/mezz) in [4dc0993](https://github.com/CleanroomMC/HadEnoughItems/commit/4dc0993071b7078a02de97071f8de7cd12e54b73)]*
- Fix scrolling direction *[commit by [@mezz](https://github.com/mezz) in [3d7a0b2](https://github.com/CleanroomMC/HadEnoughItems/commit/3d7a0b2ea22427b98ff94f3c7f4f5177d58a78ad)]*
- Do a better job of getting an item's mod name *[commit by [@mezz](https://github.com/mezz) in [70fa820](https://github.com/CleanroomMC/HadEnoughItems/commit/70fa8201c64442c6b4e8f3c786b0c89eeb7186b6)]*
- Fix recipe lookup issue with wildcard metadata *[commit by [@mezz](https://github.com/mezz) in [4783115](https://github.com/CleanroomMC/HadEnoughItems/commit/47831153b56a9ee9ddd953d2725b15b38a5b6342)]*
- Bump version *[commit by [@mezz](https://github.com/mezz) in [4051e7a](https://github.com/CleanroomMC/HadEnoughItems/commit/4051e7a6db69dc0f66537f30d1bfa7b195110d46)]*
- Stop JEI from loading multiple times when reloading a world *[commit by [@mezz](https://github.com/mezz) in [b31fb79](https://github.com/CleanroomMC/HadEnoughItems/commit/b31fb79394463b329a02f66d6062ba2746d61a1b)]*
- Unfocus the search box when you click away anywhere *[commit by [@mezz](https://github.com/mezz) in [009dc08](https://github.com/CleanroomMC/HadEnoughItems/commit/009dc0809b12af2b0ddd9f48b3e288955a48e238)]*
- Cut down on debug log spam *[commit by [@mezz](https://github.com/mezz) in [ea23614](https://github.com/CleanroomMC/HadEnoughItems/commit/ea23614c9f9fd564886b8325c8c169fc0d95c0b6)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.0.3...v1.0.4

## v1.0.3 - 2015-11-25

### Bug Fix

- Fix cheat mode behavior when inventory is full *[commit by [@mezz](https://github.com/mezz) in [002b730](https://github.com/CleanroomMC/HadEnoughItems/commit/002b730d734d77a192f9e48b3c6304715b629f00)]*

### Other

- Add mod names to item tooltips (with config option to disable) *[commit by [@mezz](https://github.com/mezz) in [d563339](https://github.com/CleanroomMC/HadEnoughItems/commit/d56333928ebfe1bc66a21564324e2abe5ee22661)]*
- Add maven upload support, source & javadocs jars for developers *[commit by [@progwml6](https://github.com/progwml6) in [7c2ef24](https://github.com/CleanroomMC/HadEnoughItems/commit/7c2ef24c250dbbd063097c74f85b70ad68eb2147)]*
- Bump version *[commit by [@mezz](https://github.com/mezz) in [132afe9](https://github.com/CleanroomMC/HadEnoughItems/commit/132afe966f301525f550775e64ff3d99f98a6523)]*
- Close #37 Search by mod name/id *[commit by [@mezz](https://github.com/mezz) in [e1c5be1](https://github.com/CleanroomMC/HadEnoughItems/commit/e1c5be1c05440854afad8bb148559a45918a5cb6)]*
    *[Fixes issue #37]*
- Prevent displaying recipes that are invalid *[commit by [@mezz](https://github.com/mezz) in [bd27689](https://github.com/CleanroomMC/HadEnoughItems/commit/bd27689d16107e5400312c6028cdb921eb95426a)]*
- Update project settings *[commit by [@mezz](https://github.com/mezz) in [fd7721b](https://github.com/CleanroomMC/HadEnoughItems/commit/fd7721b3dbc460e1154853bf9d9cac2fcaeaf1cc)]*
- Fix item list missing items that initialize their rendering late *[commit by [@mezz](https://github.com/mezz) in [86dee4e](https://github.com/CleanroomMC/HadEnoughItems/commit/86dee4eafcf02a068c106162df3b1ca09b8db9dd)]*
- Fix #38 add scroll wheel support for recipes and item list *[commit by [@mezz](https://github.com/mezz) in [324da8b](https://github.com/CleanroomMC/HadEnoughItems/commit/324da8b94a9398df1f70b1897ecae6c98dec217d), issue by [@embeddedt](https://github.com/embeddedt)]*
- Fix #39 search bar should unfocus after clicking an item *[commit by [@mezz](https://github.com/mezz) in [bc1231d](https://github.com/CleanroomMC/HadEnoughItems/commit/bc1231d4c6d8a48926bd3526f8e667e6823f8057), issue by [@Romz24](https://github.com/Romz24)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.0.2...v1.0.3

## v1.0.2 - 2015-11-24

> [!IMPORTANT]
> This is a new major version (v2.x → v1.x).

### Other

- Fix #36 Crash With Butterfly Mania installed *[commit by [@mezz](https://github.com/mezz) in [728e71e](https://github.com/CleanroomMC/HadEnoughItems/commit/728e71eccfbdf17443a1887050859d2aa9c2afb4)]*
    *[Fixes issue #36]*
- Fix logging *[commit by [@mezz](https://github.com/mezz) in [ff83b41](https://github.com/CleanroomMC/HadEnoughItems/commit/ff83b41b1e6d2d0f3aa5e5fad4595e3c89b65e8a)]*
- Bump version *[commit by [@mezz](https://github.com/mezz) in [99f9f9d](https://github.com/CleanroomMC/HadEnoughItems/commit/99f9f9da2ea5cc394432e54834c23c36cfa56119)]*
- Cleanup GUIs all around: *[commit by [@tterrag1098](https://github.com/tterrag1098) in [c6a0f8b](https://github.com/CleanroomMC/HadEnoughItems/commit/c6a0f8b08ac122cf993f1df475f448b5a22cef96)]*
- Fix item cheating function for 1.8 *[commit by [@mezz](https://github.com/mezz) in [60c1887](https://github.com/CleanroomMC/HadEnoughItems/commit/60c188782767713e200404ca6330d65c85b7896f)]*
- Include gradle-wrapper.jar *[commit by [@mezz](https://github.com/mezz) in [a2dea10](https://github.com/CleanroomMC/HadEnoughItems/commit/a2dea108cce2404f80d53a4fefda9ecb5bd322a5)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.0.1...v1.0.2

## v2.0.1 - 2015-11-24

### Other

- Bump version *[commit by [@mezz](https://github.com/mezz) in [12fd0e7](https://github.com/CleanroomMC/HadEnoughItems/commit/12fd0e77f45fa5dbe9abcd73e9e6be8534b24f7f)]*
- Cleanup GUIs all around: *[commit by [@tterrag1098](https://github.com/tterrag1098) in [6147a96](https://github.com/CleanroomMC/HadEnoughItems/commit/6147a96240664a9bf564e8a00c9d9198f3ae174c)]*
- Fix item cheating function for 1.8 *[commit by [@mezz](https://github.com/mezz) in [9746cdf](https://github.com/CleanroomMC/HadEnoughItems/commit/9746cdf4f2a1582e7ee8520d54beaf42ffbd82ed)]*
- Include gradle-wrapper.jar *[commit by [@mezz](https://github.com/mezz) in [fb2184a](https://github.com/CleanroomMC/HadEnoughItems/commit/fb2184a50211a8cac22a79ab12fba240cd5da5e4)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v2.0.0...v2.0.1

## v2.0.0 - 2015-11-23

> [!IMPORTANT]
> This is a new major version (v1.x → v2.x).

### Other

- Update to Minecraft 1.8.8 *[commit by [@mezz](https://github.com/mezz) in [eeb803f](https://github.com/CleanroomMC/HadEnoughItems/commit/eeb803ffa991e969a4f7dc545aef36bec58ff94e)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/v1.0.1...v2.0.0

## v1.0.1 - 2015-11-23

> [!IMPORTANT]
> This is a new major version (1.x → v1.x).

### Other

- Minor cleanup *[commit by [@mezz](https://github.com/mezz) in [de5bb76](https://github.com/CleanroomMC/HadEnoughItems/commit/de5bb76f56706df172db483c4c08169eb84f0c3a)]*
- Begin fluid support *[commit by [@mezz](https://github.com/mezz) in [d0a5628](https://github.com/CleanroomMC/HadEnoughItems/commit/d0a5628bc9662bdc317c19c9dd45eb7cb28a7438)]*
- Rename RecipeGui to RecipeWidget *[commit by [@mezz](https://github.com/mezz) in [de2601e](https://github.com/CleanroomMC/HadEnoughItems/commit/de2601e9808c56a3e9ad3dc01cc711291a802c77)]*
- Enable repeat key events (holding a key down, like backspace) *[commit by [@mezz](https://github.com/mezz) in [7d52f4b](https://github.com/CleanroomMC/HadEnoughItems/commit/7d52f4b6c1f787a29824a35c4713e13d192c44f5)]*
- Fix typing in chat getting picked up by hotkey handler *[commit by [@mezz](https://github.com/mezz) in [96b013c](https://github.com/CleanroomMC/HadEnoughItems/commit/96b013c3f8d4589bf7038e03375077e02aac30e5)]*
- Unfocus the search bar when clicking away *[commit by [@mezz](https://github.com/mezz) in [58ac57d](https://github.com/CleanroomMC/HadEnoughItems/commit/58ac57d1dd6e15e0b758e457013086edcb8c3d9e)]*
- Update to recommended Forge *[commit by [@mezz](https://github.com/mezz) in [0b80808](https://github.com/CleanroomMC/HadEnoughItems/commit/0b80808ee30bdb3cb23b78bf1d41e7c149980d97)]*

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/1.0.0...v1.0.1

## 1.0.0 - 2015-11-11

> [!IMPORTANT]
> This is a new major version (master.x → 1.x).

### Bug Fix

- Fix access transforms *[commit by [@mezz](https://github.com/mezz) in [3a3e825](https://github.com/CleanroomMC/HadEnoughItems/commit/3a3e8253be9f70b6e3c8b55a3c22609ecc19dbf5)]*
- Fix issue with GameData registry ID changing *[commit by [@mezz](https://github.com/mezz) in [d9c59e3](https://github.com/CleanroomMC/HadEnoughItems/commit/d9c59e3e73673eabd0a6a75e588096881e234eae)]*

### Refactor

- Refactor to use GuiItemStacks *[commit by [@mezz](https://github.com/mezz) in [99fe5cd](https://github.com/CleanroomMC/HadEnoughItems/commit/99fe5cd767429ca1c946f4427d6f48fc5f905cc6)]*

### Other

- Fix the 'O' hotkey to toggle item overlay *[commit by [@mezz](https://github.com/mezz) in [5317fe4](https://github.com/CleanroomMC/HadEnoughItems/commit/5317fe49f4de0c8b924d01a466b4710378a2179c)]*
- Fix creative mode gui handling *[commit by [@mezz](https://github.com/mezz) in [b3f2901](https://github.com/CleanroomMC/HadEnoughItems/commit/b3f29015bfe6ef6b0b7a3bf63974d9ef6db19be4)]*
- Update to ForgeGradle 2.0 and Forge 11.14.3.1559 *[commit by [@mezz](https://github.com/mezz) in [64507ed](https://github.com/CleanroomMC/HadEnoughItems/commit/64507ed3f10539cc0f2998e6c42cb6a17ae06bf8)]*
- Fix large tooltips being drawn under other recipes *[commit by [@mezz](https://github.com/mezz) in [6986a54](https://github.com/CleanroomMC/HadEnoughItems/commit/6986a54af7763384605c0dbe2a02e175730b6af5)]*
- Fix vanilla recipes that require itemStacks with size > 1 *[commit by [@mezz](https://github.com/mezz) in [d5c8d48](https://github.com/CleanroomMC/HadEnoughItems/commit/d5c8d48be49d54eba0196e562a95178e97d4d04b)]*
- Exclude items that can't be rendered *[commit by [@mezz](https://github.com/mezz) in [18b3935](https://github.com/CleanroomMC/HadEnoughItems/commit/18b393572635ac916a26229c644d4dec73f8b601)]*
- Add right-click to clear search box *[commit by [@mezz](https://github.com/mezz) in [2ab6a20](https://github.com/CleanroomMC/HadEnoughItems/commit/2ab6a203fcf2e0d79859883dbffc1677b5ba845a)]*
- Fix items with wildcard metadata and no subitems showing no texture *[commit by [@mezz](https://github.com/mezz) in [4e6e7d5](https://github.com/CleanroomMC/HadEnoughItems/commit/4e6e7d5908c8e5126334c0a64e2139fcf2fada3b)]*
- Fix #23 Update mouse and keyboard handling for new Forge *[commit by [@mezz](https://github.com/mezz) in [5cee364](https://github.com/CleanroomMC/HadEnoughItems/commit/5cee3646a25efc197b62bc24845e5ae341460bc6), issue by [@HowardZHY](https://github.com/HowardZHY)]*
- Fix too many recipes being drawn per page *[commit by [@mezz](https://github.com/mezz) in [cdb211c](https://github.com/CleanroomMC/HadEnoughItems/commit/cdb211c377dc6a50951086612b50be529cbc57bc)]*
- Update for 1.8 *[commit by [@mezz](https://github.com/mezz) in [7bbc597](https://github.com/CleanroomMC/HadEnoughItems/commit/7bbc597ebc8be2f4cc5c40bddfa8373da6982e4b)]*
- Organize imports, minor cleanup *[commit by [@mezz](https://github.com/mezz) in [8138e20](https://github.com/CleanroomMC/HadEnoughItems/commit/8138e208be24c56e12943958cd7ce3370fe2a9ac)]*
- Simply getRecipeClass now that we have isModLoaded() *[commit by [@mezz](https://github.com/mezz) in [2216f2a](https://github.com/CleanroomMC/HadEnoughItems/commit/2216f2a711546df2f593b19745693d88d202e318)]*
- Prevent exceptions from broken tooltips *[commit by [@mezz](https://github.com/mezz) in [3dcba74](https://github.com/CleanroomMC/HadEnoughItems/commit/3dcba74700c5efb4c5537d8788125c460672c29c)]*
- Add basic support for forestry fabricator #26 *[commit by [@mezz](https://github.com/mezz) in [94874ff](https://github.com/CleanroomMC/HadEnoughItems/commit/94874ff10eae4c3c42f8006ffcb609586daf2df3)]*
- Rearrange furnace files *[commit by [@mezz](https://github.com/mezz) in [92822e8](https://github.com/CleanroomMC/HadEnoughItems/commit/92822e8c96d4b182aed75c02ecaf9357e3f42011)]*
- Move mod loaded check to IModPlugin *[commit by [@mezz](https://github.com/mezz) in [676f473](https://github.com/CleanroomMC/HadEnoughItems/commit/676f47350707e610f5c03ed5921907de7c5ca234)]*
- Fix hover text displaying under info text *[commit by [@mezz](https://github.com/mezz) in [f7ca26e](https://github.com/CleanroomMC/HadEnoughItems/commit/f7ca26eede4819fd8a921e700432e340b03ce07c)]*
- Use GuiUtils instead of extending Gui *[commit by [@mezz](https://github.com/mezz) in [c5a929f](https://github.com/CleanroomMC/HadEnoughItems/commit/c5a929f2bb52ac6683279e8353db58f7064ae54b)]*
- Fix error message *[commit by [@mezz](https://github.com/mezz) in [1046cf9](https://github.com/CleanroomMC/HadEnoughItems/commit/1046cf9a25c7a34e3cebae738f7f88d5b63413e5)]*
- Refactor to combine IRecipeGui and IRecipeType into IRecipeCategory *[commit by [@mezz](https://github.com/mezz) in [8008e36](https://github.com/CleanroomMC/HadEnoughItems/commit/8008e364a37caf97651aac4d5128d46f9a04dc36)]*
- Cleanup *[commit by [@mezz](https://github.com/mezz) in [b3ee498](https://github.com/CleanroomMC/HadEnoughItems/commit/b3ee49847293081ed5f2d6d85de421095a746f2b)]*
- Make RecipeRegistry more immutable *[commit by [@mezz](https://github.com/mezz) in [b73af46](https://github.com/CleanroomMC/HadEnoughItems/commit/b73af464c7e311b725f580be4b3afd4c912b7328)]*
- Remove duplicates from recipe types list *[commit by [@mezz](https://github.com/mezz) in [cdf82ac](https://github.com/CleanroomMC/HadEnoughItems/commit/cdf82ac3088c92b917f3ef9493c8c16a1122e41d)]*
- Cleanup *[commit by [@mezz](https://github.com/mezz) in [55c458b](https://github.com/CleanroomMC/HadEnoughItems/commit/55c458b25cd2f669a06cdae2505aa789ede56d01)]*
- No real need to expose the furnace recipe types since they're built-in *[commit by [@mezz](https://github.com/mezz) in [2cbd8b4](https://github.com/CleanroomMC/HadEnoughItems/commit/2cbd8b4b5ef294d56419b9419f9bbb4d647709cd)]*
- Clarification in ItemFilter *[commit by [@mezz](https://github.com/mezz) in [4197943](https://github.com/CleanroomMC/HadEnoughItems/commit/41979433a414c72c2390f53dd9f3ec8c8f13afc4)]*
- Use ImmutableLists *[commit by [@mezz](https://github.com/mezz) in [c2c49fe](https://github.com/CleanroomMC/HadEnoughItems/commit/c2c49fe312ff270f0f5d6183766fc497dfcce794)]*
- Use Guava to simplify and improve the ItemFilter *[commit by [@mezz](https://github.com/mezz) in [57d56c5](https://github.com/CleanroomMC/HadEnoughItems/commit/57d56c5271d6a4b312c8d138672df8966717d131)]*
- Simplify RecipeMap by using Guava collections *[commit by [@mezz](https://github.com/mezz) in [9904176](https://github.com/CleanroomMC/HadEnoughItems/commit/99041769633d9b1fd98d71ca6985bea3722dc005)]*
- Add Forestry Centrifuge recipes *[commit by [@mezz](https://github.com/mezz) in [58b6a09](https://github.com/CleanroomMC/HadEnoughItems/commit/58b6a0929ab4f6d47f6d7fdd1a925e2117463c81)]*
- API Tweaking *[commit by [@mezz](https://github.com/mezz) in [da94371](https://github.com/CleanroomMC/HadEnoughItems/commit/da943713c2660264c6f2b2fa5f5e4fd79e89b8a7)]*
- Big refactor to break code into plugins by mod *[commit by [@mezz](https://github.com/mezz) in [c652fab](https://github.com/CleanroomMC/HadEnoughItems/commit/c652fabd2cd106249572c863d6219e57ae37d753)]*
- Fix #27. Show recipe types in a consistent order *[commit by [@mezz](https://github.com/mezz) in [e4be95f](https://github.com/CleanroomMC/HadEnoughItems/commit/e4be95f92875871fcc760959ed24ee7e46a64c9f), issue by [@Caedis](https://github.com/Caedis)]*
- Rename IRecipeHelper -> IRecipeHandler *[commit by [@mezz](https://github.com/mezz) in [de204df](https://github.com/CleanroomMC/HadEnoughItems/commit/de204dff24c2c418fd720988f107b29a997709ec)]*
- Close #24. Refactor mouse and keyboard, add hotkeys *[commit by [@mezz](https://github.com/mezz) in [d4a9bad](https://github.com/CleanroomMC/HadEnoughItems/commit/d4a9bad27b7d10a3d57428f1d0e2c8e1f0ecd10a), issue by [@HowardZHY](https://github.com/HowardZHY)]*
- Create StringUtil *[commit by [@mezz](https://github.com/mezz) in [33198e4](https://github.com/CleanroomMC/HadEnoughItems/commit/33198e4d52e2d26fc455c4fcd2d1f493bea2ff83)]*
- Clean up math *[commit by [@mezz](https://github.com/mezz) in [1b9d325](https://github.com/CleanroomMC/HadEnoughItems/commit/1b9d325f21c3d1fc0f301125d101a17462ddf1dc)]*
- Groundwork for #24. Requires GuiScreen keyboard events in Forge *[commit by [@mezz](https://github.com/mezz) in [0771108](https://github.com/CleanroomMC/HadEnoughItems/commit/07711085990ceb0f0f2b5493a1ae07f81126b807)]*
- Improve recipe item detection *[commit by [@mezz](https://github.com/mezz) in [07fcb7e](https://github.com/CleanroomMC/HadEnoughItems/commit/07fcb7eaef041bd776b69e00b20ba8d6f22513e7)]*
- Add support for forestry crafting table recipes *[commit by [@mezz](https://github.com/mezz) in [11363bd](https://github.com/CleanroomMC/HadEnoughItems/commit/11363bd99511e3fce1a0789097d827da0e3f4aae)]*
- Organize, preparing for plugins *[commit by [@mezz](https://github.com/mezz) in [610c248](https://github.com/CleanroomMC/HadEnoughItems/commit/610c2480bf2efbb3a0047fb48d15c23e239550a8)]*
- Lock down some classes to package-local *[commit by [@mezz](https://github.com/mezz) in [71ae99b](https://github.com/CleanroomMC/HadEnoughItems/commit/71ae99bfda278d6e6ccd4994d66a39ddcb585d53)]*
- Organize file structure *[commit by [@mezz](https://github.com/mezz) in [dc3896a](https://github.com/CleanroomMC/HadEnoughItems/commit/dc3896ad17e249f085d805c8c5c6f6fc579273ea)]*
- Make crafting implementation more independent, more reliant on API *[commit by [@mezz](https://github.com/mezz) in [012bce0](https://github.com/CleanroomMC/HadEnoughItems/commit/012bce06a7a1a70052ec09cfc410460270e32865)]*
- Fix mouse click positioning bugs in GUIs *[commit by [@mezz](https://github.com/mezz) in [ad714ca](https://github.com/CleanroomMC/HadEnoughItems/commit/ad714ca3d9390b3a1adec70e3a06e10248ff7bb7)]*
- Imports cleanup, more use of final and private *[commit by [@mezz](https://github.com/mezz) in [027eec5](https://github.com/CleanroomMC/HadEnoughItems/commit/027eec5c868e90bcacb44baaef07d71837d72248)]*
- Split up RecipeTypes and RecipeGuis *[commit by [@mezz](https://github.com/mezz) in [5d6f389](https://github.com/CleanroomMC/HadEnoughItems/commit/5d6f389fb5952783976cd6f2559910925fe28b45)]*
- Rename EnumRecipeType -> EnumRecipeTypeKey *[commit by [@mezz](https://github.com/mezz) in [764a2a7](https://github.com/CleanroomMC/HadEnoughItems/commit/764a2a73cc244704a1445cd1fca20e95d11e5876)]*
- Rearrange file structure a bit *[commit by [@mezz](https://github.com/mezz) in [fbae568](https://github.com/CleanroomMC/HadEnoughItems/commit/fbae568932efb8c11759e6f64e4a19d1c72ce708)]*
- Make IRecipeType more internal, move recipe backgrounds to types *[commit by [@mezz](https://github.com/mezz) in [650889b](https://github.com/CleanroomMC/HadEnoughItems/commit/650889ba425fbc45527c73d872fb2097a1c09039)]*
- Add IRecipeWrapper, combine similar guis *[commit by [@mezz](https://github.com/mezz) in [f06e4ff](https://github.com/CleanroomMC/HadEnoughItems/commit/f06e4ff2a87f2de7e0db613fe54d98e7906db546)]*
- Fix bug when selecting items with no recipe *[commit by [@mezz](https://github.com/mezz) in [49f5eb7](https://github.com/CleanroomMC/HadEnoughItems/commit/49f5eb75eb6c6a36a166b86a9e87e20208822a30)]*
- Fix #25. refactor IRecipeGui into IRecipeGuiHelper *[commit by [@mezz](https://github.com/mezz) in [ae795d2](https://github.com/CleanroomMC/HadEnoughItems/commit/ae795d26a297a5d9f4c868a46ba2c29ad3bddb5d), issue by [@XZYawa](https://github.com/XZYawa)]*
- Use IGuiItemStacks in API rather than IGuiItemStack *[commit by [@mezz](https://github.com/mezz) in [8cfd46f](https://github.com/CleanroomMC/HadEnoughItems/commit/8cfd46f3db389b764598432931eddf606da12284)]*
- Fix 2-wide crafting recipe display *[commit by [@mezz](https://github.com/mezz) in [fe31677](https://github.com/CleanroomMC/HadEnoughItems/commit/fe316778f901f17c4825c53c942cf68bb5947da5)]*
- Make use of Collections.singletonList *[commit by [@mezz](https://github.com/mezz) in [5ecbd80](https://github.com/CleanroomMC/HadEnoughItems/commit/5ecbd808f5f923d994dfca62bc00d4d7a8ed2157)]*
- Remove hasRecipe from IRecipeGui *[commit by [@mezz](https://github.com/mezz) in [6f792b6](https://github.com/CleanroomMC/HadEnoughItems/commit/6f792b608307e2d987bfaa6a27a436ce8f4307f0)]*
- Use existing resource backgrounds *[commit by [@mezz](https://github.com/mezz) in [1a4657f](https://github.com/CleanroomMC/HadEnoughItems/commit/1a4657f65294227d8dd458a55268bdada60f20e4)]*
- Add more type safety. Add Nullable and Nonnull annotations *[commit by [@mezz](https://github.com/mezz) in [6206999](https://github.com/CleanroomMC/HadEnoughItems/commit/6206999a5429627ffde8bcfdb72e400a5608db5f)]*
- #10 Add Fuel Recipes *[commit by [@mezz](https://github.com/mezz) in [4174e97](https://github.com/CleanroomMC/HadEnoughItems/commit/4174e97e012ad9bb6fe9022910f23b95a25c0b07)]*
- Keep focusStack naming consistent *[commit by [@mezz](https://github.com/mezz) in [83232a8](https://github.com/CleanroomMC/HadEnoughItems/commit/83232a81fe60e88f04a583dd1da441aaf89b8801)]*
- Tidy up GuiItemStack public/private and @Override *[commit by [@mezz](https://github.com/mezz) in [ab86627](https://github.com/CleanroomMC/HadEnoughItems/commit/ab866275dadbe129ce3ca3d5d876ec817f70dafb)]*
- #10 Add vanilla smelting recipes *[commit by [@mezz](https://github.com/mezz) in [d847789](https://github.com/CleanroomMC/HadEnoughItems/commit/d847789bda6eaf5c0966b50f7f7683314e0aba0c)]*
- Finalize some fields, minor cleanup *[commit by [@mezz](https://github.com/mezz) in [9597be3](https://github.com/CleanroomMC/HadEnoughItems/commit/9597be3c53c4121c04dc842891b5065ee9798c98)]*
- Clean up RecipeRegistry *[commit by [@mezz](https://github.com/mezz) in [0e04fdc](https://github.com/CleanroomMC/HadEnoughItems/commit/0e04fdc14ebc31fe7b410cfba25ebd880a115168)]*
- Expose IGuiItemStack in the API for convenient GUI implementation *[commit by [@mezz](https://github.com/mezz) in [9223fc2](https://github.com/CleanroomMC/HadEnoughItems/commit/9223fc2da0c972488ea5d06e1890b91908b9df35)]*
- Check recipe's superclasses when finding their recipe helpers *[commit by [@mezz](https://github.com/mezz) in [b550869](https://github.com/CleanroomMC/HadEnoughItems/commit/b5508691010750c663f277276b030b36c348e904)]*
- Rearrange files *[commit by [@mezz](https://github.com/mezz) in [4765a7e](https://github.com/CleanroomMC/HadEnoughItems/commit/4765a7eb0fda062238d632a0c5aabdaf0889e85f)]*
- Categorize by types of recipe instead of recipe Class *[commit by [@mezz](https://github.com/mezz) in [6929692](https://github.com/CleanroomMC/HadEnoughItems/commit/69296928fb209aaf4e275c8f18446550f52190ba)]*
- Show more recipes when there's enough screen space *[commit by [@mezz](https://github.com/mezz) in [ba472d9](https://github.com/CleanroomMC/HadEnoughItems/commit/ba472d9517f7112b1fb810b79488f543a2b193cc)]*
- Move .cfg to META-INF folder *[commit by [@mezz](https://github.com/mezz) in [e913d00](https://github.com/CleanroomMC/HadEnoughItems/commit/e913d00a7220531c4ceca0c734a6a78fbb9386ea)]*
- Fix issue when finding recipes for a stack of multiple of an item *[commit by [@mezz](https://github.com/mezz) in [029fa8d](https://github.com/CleanroomMC/HadEnoughItems/commit/029fa8d21860e8c454233272110f683cb3a13baf)]*
- Cleanup code *[commit by [@mezz](https://github.com/mezz) in [80ad8a8](https://github.com/CleanroomMC/HadEnoughItems/commit/80ad8a8844bb6bc3f0705bc637621fe7bbca0d24)]*
- Remove unused class *[commit by [@mezz](https://github.com/mezz) in [1223978](https://github.com/CleanroomMC/HadEnoughItems/commit/122397823b89e5c06e8e1dc35b3830ef9bfc4e47)]*
- Add recipes *[commit by [@mezz](https://github.com/mezz) in [6ecf1ca](https://github.com/CleanroomMC/HadEnoughItems/commit/6ecf1caedebb71e1765a7cf8f2d79b157014c3ee)]*
- Rename Defaults to Constants *[commit by [@mezz](https://github.com/mezz) in [9b665f3](https://github.com/CleanroomMC/HadEnoughItems/commit/9b665f3b47e95647066b3ec156d6dfb084811ca0)]*
- Use Access Transformers rather than reflection *[commit by [@mezz](https://github.com/mezz) in [985aff8](https://github.com/CleanroomMC/HadEnoughItems/commit/985aff84b69b3172ea04ec96605d25a563ca8917)]*
- Improve item detection *[commit by [@mezz](https://github.com/mezz) in [e2f0b2b](https://github.com/CleanroomMC/HadEnoughItems/commit/e2f0b2bb9bda7ee435a4c08da0b9ef3ab09ed860)]*
- Clean up GuiItemStacks, allow multiple item stacks *[commit by [@mezz](https://github.com/mezz) in [29510e9](https://github.com/CleanroomMC/HadEnoughItems/commit/29510e946149880e18153f46886c1005f8bff352)]*
- Updated fi_FI.lang *[commit by [@Juuxel](https://github.com/Juuxel) in [2b5671e](https://github.com/CleanroomMC/HadEnoughItems/commit/2b5671e62d97a75be2618fd5fa3e8413121d44b2)]*
- Created fi_FI.lang *[commit by [@Juuxel](https://github.com/Juuxel) in [67c59cf](https://github.com/CleanroomMC/HadEnoughItems/commit/67c59cf7b85001e3e000756c8e79e1bc068a9ebd)]*
- Create ko_KR.lang *[commit by [MMKP]Puyo061 in [0c5d4bf](https://github.com/CleanroomMC/HadEnoughItems/commit/0c5d4bfb399593d8b8a54ddf36a5b8846aba41ab)]*
- Fix #20 Reflection fails under obfuscated environment *[commit by [@mezz](https://github.com/mezz) in [8ebd064](https://github.com/CleanroomMC/HadEnoughItems/commit/8ebd0645e16f958206e2e8a2b9eb427b30c54568), issue by [@yor42](https://github.com/yor42)]*
- Rename GuiEventHandler's overlay to itemListOverlay *[commit by [@mezz](https://github.com/mezz) in [3bffd8c](https://github.com/CleanroomMC/HadEnoughItems/commit/3bffd8c0026a901724a69fe01da78b0b565233b8)]*
- Creates Defaults file for constants *[commit by [@mezz](https://github.com/mezz) in [f7da371](https://github.com/CleanroomMC/HadEnoughItems/commit/f7da371ea727811a9338ea845c06364112346e03)]*
- Rename GuiContainerOverlay to GuiItemListOverlay *[commit by [@mezz](https://github.com/mezz) in [f02244c](https://github.com/CleanroomMC/HadEnoughItems/commit/f02244cfb36b27cdbe456cc4089b8b36cfa04ab6)]*
- Create zh_CN.lang *[commit by [@crafteverywhere](https://github.com/crafteverywhere) in [5d691ed](https://github.com/CleanroomMC/HadEnoughItems/commit/5d691eddca3912fe2717f1ef726eca99d5528401)]*
- Create ru_RU.lang *[commit by Anton in [37af274](https://github.com/CleanroomMC/HadEnoughItems/commit/37af274ada53a417cd2b4481e8e3cbb80656f1a9)]*
- Remove references to buttonList *[commit by [@mezz](https://github.com/mezz) in [c5d8504](https://github.com/CleanroomMC/HadEnoughItems/commit/c5d8504853003b9204a16bc4ec9f4d99c9967490)]*
- Make key binding category name from the Mod ID and Mod Name *[commit by [@mezz](https://github.com/mezz) in [0974aa0](https://github.com/CleanroomMC/HadEnoughItems/commit/0974aa0d41d2335259eb894cf0680855ed1f71c3)]*
- Update de_DE.lang *[commit by [@Vexatos](https://github.com/Vexatos) in [f6cdd83](https://github.com/CleanroomMC/HadEnoughItems/commit/f6cdd838b7b6dea3522fecb0a2e1afdf01b97dbd)]*
- Add key bindings for recipes. #10 *[commit by [@mezz](https://github.com/mezz) in [81d1781](https://github.com/CleanroomMC/HadEnoughItems/commit/81d178120c53be1993b6308162f0a593de6298e8)]*
- Close #14: Option to turn off cheating items *[commit by [@mezz](https://github.com/mezz) in [491d8bf](https://github.com/CleanroomMC/HadEnoughItems/commit/491d8bf29e08d454b64902d1a8ff9f660473cc67), issue by [@WaitingIdly](https://github.com/WaitingIdly)]*
- Add key binding to toggle overlay on and off *[commit by [@mezz](https://github.com/mezz) in [f8ffd6d](https://github.com/CleanroomMC/HadEnoughItems/commit/f8ffd6dfdb78adbc8585c08843d84ce7522ea8d1)]*
- Fix alignment of Next button *[commit by [@mezz](https://github.com/mezz) in [4052fae](https://github.com/CleanroomMC/HadEnoughItems/commit/4052fae07dcb7bd2cd7d82c737f4983207dc4858)]*
- Prevent typing more characters when the search already returns 0 items *[commit by [@mezz](https://github.com/mezz) in [8a54ee9](https://github.com/CleanroomMC/HadEnoughItems/commit/8a54ee9b69f0d3e742b06e8e3188ca960b3b8a4c)]*
- Close #11. Add search box *[commit by [@mezz](https://github.com/mezz) in [6035958](https://github.com/CleanroomMC/HadEnoughItems/commit/6035958dc4fe988edf7e5599841ac035e8660134), issue by [@Tki-sor](https://github.com/Tki-sor)]*
- Don't attach item buttons to existing GUI *[commit by [@mezz](https://github.com/mezz) in [d2b12ef](https://github.com/CleanroomMC/HadEnoughItems/commit/d2b12ef6d3b9dfdd22c3f4a6b238cf2a740fe469)]*
- Update Forge *[commit by [@mezz](https://github.com/mezz) in [cb688d1](https://github.com/CleanroomMC/HadEnoughItems/commit/cb688d19b3889cc7be0caa0b6abfde0f890130ae)]*
- Start button IDs at a higher number to avoid conflicts *[commit by [@mezz](https://github.com/mezz) in [47e7a2c](https://github.com/CleanroomMC/HadEnoughItems/commit/47e7a2ce595337c603cd492c6ad02ca0314ff347)]*
- Make sure page count doesn't overflow on window resize *[commit by [@mezz](https://github.com/mezz) in [86560b1](https://github.com/CleanroomMC/HadEnoughItems/commit/86560b17b41712fde21a94b67996382fccef23bf)]*
- Make layout more flexible, tooltips don't have gaps between icons *[commit by [@mezz](https://github.com/mezz) in [7e7418d](https://github.com/CleanroomMC/HadEnoughItems/commit/7e7418de4988e5a99d2a2642cc311903dabb5041)]*
- Close #12 Add tooltips when hovering on an item *[commit by [@mezz](https://github.com/mezz) in [b3f3e57](https://github.com/CleanroomMC/HadEnoughItems/commit/b3f3e57666c442746ae19c5b51e0e74bed281ea8), issue by [@WaitingIdly](https://github.com/WaitingIdly)]*
- Scrap container wrappers and use an overlay *[commit by [@mezz](https://github.com/mezz) in [de0a2bf](https://github.com/CleanroomMC/HadEnoughItems/commit/de0a2bf7868b49ed1df8b9f7b06d639acd127aa9)]*
- Update forge, add more mod info *[commit by [@mezz](https://github.com/mezz) in [43d3b19](https://github.com/CleanroomMC/HadEnoughItems/commit/43d3b19e1f4524bcd86248bb081d2b5228cbb670)]*
- #8 wrap brewing stand *[commit by [@mezz](https://github.com/mezz) in [de1b22e](https://github.com/CleanroomMC/HadEnoughItems/commit/de1b22ed930b7d77fd0e3b27bf602cf1750f3126)]*
- #8 wrap creative inventory *[commit by [@mezz](https://github.com/mezz) in [74c6b0a](https://github.com/CleanroomMC/HadEnoughItems/commit/74c6b0a7ba4b5d5d2a651d32c9d9157c2c714476)]*
- Move GuiWrapperManager *[commit by [@mezz](https://github.com/mezz) in [74c1a46](https://github.com/CleanroomMC/HadEnoughItems/commit/74c1a4672e41277493516441ed2dff3c431c138f)]*
- #8 add furnace wrapper *[commit by [@mezz](https://github.com/mezz) in [38171fb](https://github.com/CleanroomMC/HadEnoughItems/commit/38171fbf62b18e56a6ffd8fa0e10c1e24a4f1fa4)]*
- Generalized the construction of gui wrappers *[commit by [@mezz](https://github.com/mezz) in [5376a3d](https://github.com/CleanroomMC/HadEnoughItems/commit/5376a3da46a5de1be9c261f7885aa816d7b5b16a)]*
- Added item list overlay for chest and crafting table *[commit by [@mezz](https://github.com/mezz) in [43a42f6](https://github.com/CleanroomMC/HadEnoughItems/commit/43a42f68d896c2933b717f0b2d9f6b1d40ee8448)]*
- Update README.md *[commit by [@mezz](https://github.com/mezz) in [e30a2a1](https://github.com/CleanroomMC/HadEnoughItems/commit/e30a2a15bb7672bcb88bca60eeef229fe514a0ec)]*
- Register recipes *[commit by [@mezz](https://github.com/mezz) in [841614c](https://github.com/CleanroomMC/HadEnoughItems/commit/841614c1e96511d567d70db663a6521009d30a7c)]*
- Create de_DE.lang *[commit by [@Vexatos](https://github.com/Vexatos) in [8711628](https://github.com/CleanroomMC/HadEnoughItems/commit/87116288ab04fc3b58237ca276b881f9018fadb0)]*
- Removed accidental doubling of adding the nbttagcompound *[commit by [@mezz](https://github.com/mezz) in [6a5a286](https://github.com/CleanroomMC/HadEnoughItems/commit/6a5a2861a637cb4565642ff17605712f4a823369)]*
- Get more items, include nbt variations in subitems and subblocks *[commit by [@mezz](https://github.com/mezz) in [d2901c8](https://github.com/CleanroomMC/HadEnoughItems/commit/d2901c8760ad9851af787fcd7cba02e50ed7bee6)]*
- Log tries to format nbt data strings and crashes *[commit by [@mezz](https://github.com/mezz) in [40fbaae](https://github.com/CleanroomMC/HadEnoughItems/commit/40fbaaececf63229f189bbd2d569bd644f0e6352)]*
- Successfully /give items with long nbt tag data *[commit by [@mezz](https://github.com/mezz) in [88a2781](https://github.com/CleanroomMC/HadEnoughItems/commit/88a2781401313ebf4655379dbc624db8590e931e)]*
- Don't give items if inventory has no empty slots *[commit by [@mezz](https://github.com/mezz) in [6869b35](https://github.com/CleanroomMC/HadEnoughItems/commit/6869b358ace8e18aa69929cea16b45e4871f13d6)]*
- Remove unused imports *[commit by [@mezz](https://github.com/mezz) in [b6d5a65](https://github.com/CleanroomMC/HadEnoughItems/commit/b6d5a6579d913f4cc11862285a49b9eab6bc0f4d)]*
- Add MIT License *[commit by [@mezz](https://github.com/mezz) in [f41438c](https://github.com/CleanroomMC/HadEnoughItems/commit/f41438ca13e9a484f97ecece1de259860dae32e0)]*
- Save page number when gui closes *[commit by [@mezz](https://github.com/mezz) in [b79a17b](https://github.com/CleanroomMC/HadEnoughItems/commit/b79a17bbb17a3954a3baf18ff8a140600ae10840)]*
- Localize strings *[commit by [@mezz](https://github.com/mezz) in [7bdd781](https://github.com/CleanroomMC/HadEnoughItems/commit/7bdd7818235d5b512af8267484c0c69380f37aa9)]*
- Clickable icons, /give items *[commit by [@mezz](https://github.com/mezz) in [391a55b](https://github.com/CleanroomMC/HadEnoughItems/commit/391a55b4154922d736526c618a6138697f63c3ea)]*
- Fixes to paging *[commit by [@mezz](https://github.com/mezz) in [ba3cd61](https://github.com/CleanroomMC/HadEnoughItems/commit/ba3cd6123f7ac23a4bd0a2af745488ed8b1f21d7)]*
- Add next and back buttons to scroll through items *[commit by [@mezz](https://github.com/mezz) in [6847eb6](https://github.com/CleanroomMC/HadEnoughItems/commit/6847eb62fa1a5de97c748cb77c5a595864f7cd97)]*
- Initial grid of items drawn on screen next to inventory *[commit by [@mezz](https://github.com/mezz) in [8c8dd94](https://github.com/CleanroomMC/HadEnoughItems/commit/8c8dd94bb4f822111618ea34e20730ea56452dfe)]*
- Make test changes to the inventory screen *[commit by [@mezz](https://github.com/mezz) in [6f7a104](https://github.com/CleanroomMC/HadEnoughItems/commit/6f7a1041c532437a1ccec537a6a4181bd2255aab)]*
- Fresh project *[commit by [@mezz](https://github.com/mezz) in [f4ef41f](https://github.com/CleanroomMC/HadEnoughItems/commit/f4ef41fe3eecee0cb3e19ba620ce4ad21261f96c)]*

### First-time Contributors

- **[@Juuxel](https://github.com/Juuxel) made their first contribution!**
- **[@crafteverywhere](https://github.com/crafteverywhere) made their first contribution!**
- **[@Vexatos](https://github.com/Vexatos) made their first contribution!**

**Full Changelog**: https://github.com/CleanroomMC/HadEnoughItems/compare/master...1.0.0

## master - 2014-09-30

### Other

- Initial commit *[commit by [@mezz](https://github.com/mezz) in [2fe051c](https://github.com/CleanroomMC/HadEnoughItems/commit/2fe051cf727adce1be210a46f778aa8fe031331e)]*


