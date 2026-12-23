<p align="center">
  <img src="docs/logo.png" alt="Chroma Patch" width="55%"/>
</p>

<p align="center">
  <b>The OBS07 edit of Eclipse, Photon and Complementary, applied on your side.</b>
</p>

<p align="center">
  <sup><b><a href="https://github.com/Summxx/ChromaPatch/releases">Releases</a> · <a href="https://github.com/Summxx/PhotonicsNH">Photonics NH</a> · <a href="https://discord.gg/ZgXeQqePy3">Discord</a> · <a href="LICENSE.txt">License</a></b></sup>
</p>

<img src="docs/screenshots/gtnh-1.png" alt="Chroma Patch on GTNH" width="100%"/>

Edited shaders can't be reuploaded, so Chroma Patch does the editing on your side. You get the shader from its own page, drop it in `shaderpacks/`, and at startup the mod writes a patched copy next to it. Your original shader is never touched.

> **No shader is included in the mod.** Chroma Patch is an unofficial edit, not affiliated with or endorsed by the shader authors.

---

## What's in it

* Night fog lit by nearby lamps, godrays tinted by stained glass, dust in the light
* Neon blocks glow in their own colour and light the area around them
* Coloured light from modded lamps: ProjectRed, A Port Needed, candles, GregTech coils and machines
* About 1600 GTNH blocks handled: waving mod plants, tinted mod glass, slabs and cables that let light through, Thaumcraft jars
* Microblocks keep their face shading, lit microblocks give light
* Glowing Faces Light By Area and Sharp Bloom by Tipers, fixes by Neeyo (GTNH)
* **Performance Mode** for Eclipse by Tipers: Off, Safe (same look, faster) or Full (fastest)
* Nether portals that glow in their own colour, see-through Malisis forcefields and Carpenter's glass covers (GTNH)
* Colour LUTs, presets, and a **Chroma Settings** page where every effect can be turned down or off
* [Photonics NH](#photonics-nh-alpha) support on GTNH: traced lamp light and reflections

---

## Installation

1. Install **Forge 1.7.10 + Angelica** (GTNH), **Forge 1.20.1 + Oculus** or **NeoForge 1.21.1 + Iris**.
2. Put the Chroma Patch jar for your version in `mods/`.
3. Add the shader you want, still zipped (table below).
4. Start the game and pick the `[OBS07-Chroma Patch]` pack in the shader menu. The title screen tells you what was patched.
5. On GTNH, add KuramA's [resource packs](https://github.com/KuramA-777/GTNH-2.9.X-Shader-Edits-and-PBR-Packs) for neon emission and reflections.

| Shader | Minecraft | What to add | Patched pack |
| --- | --- | --- | --- |
| [Eclipse](https://github.com/Merlin1809/Eclipse-Shader) | 1.7.10, 1.20.1, 1.21.1 | the GitHub zip (Code > Download ZIP) in `shaderpacks/` | `Eclipse-Shader KuraEdit [OBS07-Chroma Patch]` |
| [Photon](https://modrinth.com/shader/photon-shader) v1.4 | 1.7.10 | `photon_v1.4.zip` in `shaderpacks/` | `Photon [OBS07-Chroma Patch]` |
| [Complementary Unbound](https://modrinth.com/shader/complementary-unbound) r5.10.1 | 1.7.10 | the zip in `shaderpacks/` and the [Euphoria Patcher](https://modrinth.com/mod/euphoria-patches) 1.11.7 jar for 1.7.10 in `mods/` | `Unbound GTNH [OBS07-Chroma Patch]` |

Patching takes a few seconds on the first launch, then only runs again when the shader or the patch changes. Newer shader version? Drop it in and restart, the newest one is used.

---

## Presets

| Shader | Presets |
| --- | --- |
| Eclipse | **OBS07 Ultimate Vanilla** (default) · OBS07 Ultimate (adds the fog, godrays, dust and light wells) · OBS07 Normal · OBS07 Performance · No Fog versions of both · KuraBalanced |
| Photon GTNH | Low · Medium · High · Ultra · the same four **+ Photonics** (High + Photonics by default) |
| Unbound GTNH | the Complementary profiles · Low · Medium · High · Ultra **+ Photonics** (SSR + Raytraced reflections by default with Photonics) |

---

## Photonics NH (alpha)

[Photonics NH](https://github.com/Summxx/PhotonicsNH) is a port of [Photonics](https://modrinth.com/mod/photonics) by Redi2Go and Essentuan to GTNH. It's a separate mod, under LGPL-3.0. Chroma Patch doesn't need it, but the GTNH patches use it when it's installed:

* Lamp light traced in the world, with shadows, in each lamp's colour
* Indirect light from the sky and from lamps
* Reflections of what's off screen

It's an alpha: expect lower fps in big bases, and report bugs on [Discord](https://discord.gg/ZgXeQqePy3).

---

## Known issues

* A much newer shader version may need a new version of the mod. The `.log` file in `shaderpacks/` lists what failed.
* On Windows the old patched pack can stay locked while the game runs. Restart if the log says so.
* Photon GTNH: Nuclear Control panel text can vanish when the camera is very close.
* Eclipse with Photonics NH: SSR + Raytraced and SSR Only are alpha.
* Photonics NH: glowing parts that mods draw without an emission map (GregTech LEDs, AE2 controller in Eclipse) don't give light yet.
* Photonics NH: Carpenter's Blocks with a glowing cover light in white instead of the cover's colour.
* Eclipse Performance Mode on Full: GTNH-HDR doesn't recognise the pack.

---

## Credits

| | |
| --- | --- |
| [Eclipse](https://github.com/Merlin1809/Eclipse-Shader) | Merlin1809, based on Chocapic13's work |
| [Photon](https://github.com/sixthsurge/photon) | SixthSurge |
| [Complementary](https://www.complementary.dev/) · [Euphoria Patches](https://www.euphoriapatches.com/) | EminGT · SpacEagle17 |
| [Photonics](https://modrinth.com/mod/photonics) | Redi2Go and Essentuan |
| KuraEdit | Kurama75: coloured candle light, Chisel antiblocks, GregTech coil colours, KuraBalanced |
| Tipers | Glowing Faces Light By Area, Sharp Bloom, Performance Mode |
| Neeyo | exposure guard, partial block light, clouds behind glass, Metal Base Colour |
| OBS07 | atmosphere, modded block support, the mod |

---

## Screenshots

| | |
| --- | --- |
| <img src="docs/screenshots/eclipse-photonics-1.1.0-water.jpg" alt="Eclipse with Photonics NH, city reflected in the water" width="100%"/> | <img src="docs/screenshots/photon-gtnh-1.1.0-hall.jpg" alt="Photon GTNH, neon hall" width="100%"/> |
| <img src="docs/screenshots/1.20.1-4.jpg" alt="Purple lamp in the night fog" width="100%"/> | <img src="docs/screenshots/gtnh-2.png" alt="Neon strips reflected in the water" width="100%"/> |

---

<details>
<summary><b>Updates and privacy</b></summary>

* New patches come with new versions of the mod. The mod never downloads code or patch data.
* On the first launch it asks whether it may check GitHub for a new version. Say no and it never goes online. Say yes and a signed notice shows up on the title screen when there's a new release, nothing more.
* Setting: `updates=ask|on|off` in `config/chromapatch.properties`.
* Release jars are built from this repository by GitHub Actions, hashes in `SHA256SUMS`. How the notice is checked and how shader zips are read: [MAINTAINING.md](MAINTAINING.md).

</details>

<details>
<summary><b>Contributing</b></summary>

The shaders are under their authors' licences, so their code and our edits to it can't be shared publicly, and there are no public pull requests.

Missing glowing blocks, wrong colours, bugs or ideas: come tell us on [Discord](https://discord.gg/ZgXeQqePy3), with a screenshot and the block name (F3 + H, or NEI). Accepted additions ship with the next release and contributors are credited.

</details>

<details>
<summary><b>Changelog</b></summary>

<!-- changelog -->

### Chroma Patch 1.2.2
- GTNH: the other animated multis look right with shaders too: Eye of Harmony, black hole, wormhole, Nano Forge, antimatter and the Space Elevator cable
- GTNH: Forge of the Gods can be seen through stained glass and water

### Chroma Patch 1.2.1
- GTNH: Forge of the Gods now looks right with shaders, it was pink on Photon, white on Eclipse and had black lines on Complementary
- Includes Eclipse GTNH patch 1.2.1 and Photon GTNH patch 1.2.1 (1.7.10)

### Eclipse GTNH patch 1.2.1
- LittleTiles lights don't flicker or disappear anymore

### Photon GTNH patch 1.2.1
- LittleTiles lights don't flicker or disappear anymore

### Chroma Patch 1.2.0
- GTNH: Complementary Unbound with Euphoria Patches is supported, the 1.7.10 jar writes "Unbound GTNH [OBS07-Chroma Patch]" next to the pack Euphoria Patcher makes
- Unzipped shaderpacks (folders) are patched too, links and hidden folders inside them are skipped
- Includes Eclipse GTNH patch 1.2.0, Photon GTNH patch 1.2.0 and Unbound GTNH patch 1.0.0 (1.7.10)

### Eclipse GTNH patch 1.2.0
- Performance Mode by Tipers at the top of Chroma Settings: Off, Safe (same look, faster) or Full (fastest, small look changes)
- AgX Punchy tone mapping, now the default: bright lights fade to white instead of a flat colour, purples are kept
- Held light matches placed torches with Photonics, new Handheld Light Strength option (0.4 in every preset)
- Carpenter's slopes, gates, doors and other partial shapes let light through
- Malisis forcefields are see-through (dithered, they were opaque)
- Nether portals glow in their own colour, see-through, with a bright rim against the obsidian, and light up more around them with Photonics
- Glowing glass covers on Carpenter's Blocks (Managlass) no longer light themselves white
- With Photonics, glass, water and other see-through blocks show up in traced reflections (Translucents in Reflections, now on in every preset)

### Photon GTNH patch 1.2.0
- New tonemaps AgX and AgX Punchy: very bright lights fade to white instead of flat colour, neons keep a white core with a coloured glow
- AgX Punchy is the default, Lottes and the others are still in Color Grading
- Malisis forcefields are see-through again (dithered, they were opaque)
- Nether portals glow less so they keep their colour
- Carpenter's Blocks with a glowing glass cover (Managlass) no longer turn pink, you can see through them again

### Unbound GTNH patch 1.0.0
- New: Complementary Unbound r5.10.1 with Euphoria Patches 1.11.7 on GTNH. Install both (Euphoria Patcher for 1.7.10 makes the pack), Chroma Patch writes "Unbound GTNH [OBS07-Chroma Patch]" next to it
- About 1360 GTNH blocks get a material: mod lamps glow in their colour, mod glass is tinted, plants wave, slabs and shapes let light through
- Microblocks and shapes keep their colours (no baked face shading)
- PBR resource packs keep their glow on modded lamps
- With Photonics NH: traced lamp light works (Euphoria 1.11.7 alone fails to build the lighting pass on GTNH), Basic by default, ReSTIR in the Photonics screen
- With Photonics NH: leaves keep part of the vanilla block light, traced light hardly reaches their inner faces
- With Photonics NH: see-through block entities like Malisis forcefields stay see-through (they hid the traced light of what is behind)
- With Photonics NH: about 50 fps where the old test pack ran at 33 with Reflection Mode on SSR Only (Cliffs of Greg, 1080p)
- Reflection Mode in Photonics > Reflections, like Eclipse: SSR + Raytraced on every smooth surface by default, SSR + Raytraced on water and glass only, or SSR Only for the best frame rate, with a Show Reflection Source view
- Presets Low, Medium, High and Ultra + Photonics next to the usual ones; the usual ones turn the Photonics lighting off

### Chroma Patch 1.1.0
- GTNH: Photon Shaders v1.4 is supported, the 1.7.10 jar writes "Photon [OBS07-Chroma Patch]" next to photon_v1.4.zip
- GTNH: Angelica font antialiasing is now turned off while the world is drawn (was only with a lower render resolution), so Nuclear Control panels and signs stay right in Photon. HUD and menus keep it
- Includes Photon GTNH patch 1.1.0 and Eclipse GTNH patch 1.1.0 (1.7.10), and Eclipse patch 1.1.0 (1.20.1, 1.21.1)

### Photon GTNH patch 1.1.0
- About 770 GTNH blocks supported: mod leaves and plants wave, mod lamps glow in their colour, mod glass is tinted like stained glass, portals
- Glow from PBR resource packs works out of the box: normal and specular maps are on by default
- Glowing microblocks and shapes (ForgeMultipart, ArchitectureCraft, Chisel glowstone) keep their colours
- Modded lamps glow again (Photon 1.4 gave them the glass material)
- Enchantment glint, block breaking cracks and translucent entities use the right render path on Angelica
- With Photonics on GTNH: traced lamp light and sky light work, the lighting mode is Basic
- With Photonics on GTNH: reflections continue in the voxel world where screen space reflections miss, on opaque blocks, water and glass (options in the Photonics screen)
- New presets Low, Medium, High and Ultra + Photonics: Photonics on with the stock lighting. The base presets turn Photonics off and use a dimmer, whiter block light (Blocklight Intensity 0.50, colour 1.00 / 0.85 / 0.78, Cave Lighting 0.50) so GTNH bases full of lamps are no longer washed out
- With Photonics: the AE2 controller lights its surroundings. Picture brightness 1.04 by default
- The patch version is shown at the top of the shader options
- New Chroma Settings page: every option the patch adds is in one place
- New option Color LUT in Chroma Settings: four colour looks (Glacier, Prism, Nostalgia, Blue Hour) and a strength slider, off by default
- Custom LUT: put your own 512x512 LUT image in place of shaders/image/lut/lut1.png and pick Custom

### Eclipse GTNH patch 1.1.0
- New option Color LUT in Chroma Settings: four colour looks (Glacier, Prism, Nostalgia, Blue Hour) and a strength setting, off by default
- Custom LUT: put your own 512x512 LUT image in place of shaders/texture/lut/lut1.png and pick Custom
- Softer night fog in all OBS07 presets: lamp light in the fog is five times weaker in Ultimate (Fog Light Propagation Brightness 10) and Night Fog Ambient is halved (0.25)
- Ultimate gets the 1.0.2 atmosphere back: godrays, fog drift, dust, lit fog and lamp light wells (heavier than 1.0.3, use Normal or Performance for more fps)
- Preset Atmosphere removed, Ultimate replaces it
- OBS07 Ultimate Vanilla is the default look on a fresh install (no night fog, godrays, dust or light wells), pick OBS07 Ultimate for the full atmosphere
- Stronger lamp glow in all OBS07 presets (Kura emission settings), Emission Multiplier 1.0 so it does not stack with Sharp Bloom, new steps 1.25 and 1.5
- With Photonics: lighting mode Basic by default, ReSTIR can be picked in the Photonics screen
- Glowing faces light by area (by Tipers): a glowing face lights its surroundings by how much of it glows, a small LED barely lights, a full panel lights the room. Options in Chroma Settings, Tipers
- Sharp Bloom (by Tipers) in Chroma Settings, Tipers: only light sources feed the bloom blur, the rest of the picture stays sharp. Surface Glow and Wide Glow set how far the glow goes
- Glowing Blocks Give Light is now deprecated and off: it lit every glowing block at full strength, even a tiny LED (red floods around GT casings)
- Keep Vanilla Block Light is off by default and in every preset: it left torch coloured patches under microblock lamps
- Jungle biome fog is off in Ultimate and Ultimate Vanilla (cyan haze in bases built in BoP jungle biomes)
- Fixes by Neeyo: no more black frames from a broken exposure value, clouds behind glass no longer draw over the pane, slabs, microblocks and shapes no longer go dark in patches (Partial Block Light)
- New option Metal Base Colour (by Neeyo) in Chroma Settings, Neeyo: metals keep part of their colour indoors, off by default
- Atmosphere page renamed Chroma Settings and reorganised: night fog, godrays and dust, light wells, glass light, with Tipers and Neeyo pages (credits on hover)
- With Photonics (alpha): new Reflection Mode in the Photonics screen. SSR + Raytraced finds reflections on screen first and traces the world only where the screen has nothing, SSR Only skips the trace. Raytraced stays the default
- Screen space reflections work again when Photonics is installed but turned off in the shader options

### Eclipse patch 1.1.0
- New option Colour LUT in the colour settings: four colour looks (Glacier, Prism, Nostalgia, Blue Hour) and a strength setting, off by default
- Custom LUT: put your own 512x512 LUT image in place of shaders/texture/lut/lut1.png and pick Custom
- Softer night fog in all OBS07 presets: lamp light in the fog is five times weaker in Ultimate (Fog Light Propagation Brightness 10) and Night Fog Ambient is halved (0.25)
- Ultimate gets the 1.0.2 atmosphere back: godrays, fog drift, dust, lit fog and lamp light wells (heavier than 1.0.3, use Normal or Performance for more fps)
- Preset Atmosphere removed, Ultimate replaces it
- Stronger lamp glow in all OBS07 presets (Kura emission settings)

### Chroma Patch 1.0.3
- GTNH: GregTech multiblock effects (space elevator, black hole, Godforge...) stay in place with shader packs that render at a lower resolution (FSR)
- GTNH: text on signs and Nuclear Control panels stays on its block with FSR too (font antialiasing is turned off while the world is drawn)
- The 1.7.10 jar now has its own GTNH patch, so GTNH changes no longer touch the 1.20.1 and 1.21.1 packs
- Includes Eclipse GTNH patch 1.0.3 (1.7.10) and Eclipse patch 1.0.3 (1.20.1, 1.21.1)

### Eclipse GTNH patch 1.0.3
- About 1600 more GTNH blocks supported: mod leaves and plants wave, mod glass (GregTech, BartWorks, Chisel, Tinkers...) is tinted like stained glass, mod lamps, torches, candles, lanterns, glowing flowers, crystals, fires and portals give light in their colour
- Slabs, stairs, fences, cables, pipes, rails and other partial blocks from mods no longer block coloured light
- Light sources the shader cannot see (invisible light blocks, Nitor, Thaumic Tinkerer gases, fireflies) keep their vanilla light, option Keep Vanilla Block Light
- Lanterns, soul torches, end rods and mod torches and candles light up when held in either hand
- Lanterns and torches worn on the belt light up when Dynamic Lights Shader Force is on in Angelica's video settings
- Thaumcraft jars and jars from other mods show their essentia and brains again, and their glass is clearer
- Glow berries, Biomes O' Plenty glowing coral and Twilight Forest firefly jars give coloured light
- Botania mana glass and elven glass are tinted glass
- Glowing slabs and stairs from resource packs light their surroundings
- White lamps are capped so they no longer drown coloured neon from far away
- The base Eclipse look is back by default: night light fog, fog drift, godrays, dust and lamp light wells are off in Ultimate, about twice the frame rate in our tests
- New preset Atmosphere: our night fog, godrays, dust and light wells, light fog at night only
- New preset Ultimate Vanilla: only the base Eclipse effects (no coloured translucent shadows, no glass light) for the best frame rate, modded and neon light support stays
- Lamp light wells are skipped by day, faster with Atmosphere
- Brighter nights: stronger moonlight and outdoor minimum light
- Less fog in Ultimate (fog density 0.85)
- Floodfill size 8 by default and in Ultimate, coloured light reaches further
- New option Night Vision Strength, night vision is no longer barely visible (also with fixed exposure presets like KuraBalanced)
- New option Far Lights Glow (Distant Horizons), off by default: far lights no longer show as strong white blobs
- Animated glowing textures (GregTech tank screens) no longer make their light blink
- Glowing microblocks and shapes light 80% as far as a full lamp (was 60%)
- Every preset now also resets coloured translucent shadows and glass light
- The patch version is shown at the top of the shader options, under the Eclipse version

### Eclipse patch 1.0.3
- The base Eclipse look is back by default: night light fog, fog drift, godrays, dust and lamp light wells are off in Ultimate, about twice the frame rate in our tests
- New preset Atmosphere: our night fog, godrays, dust and light wells, light fog at night only
- New preset Ultimate Vanilla: only the base Eclipse effects (no coloured translucent shadows, no glass light) for the best frame rate, modded and neon light support stays
- Lamp light wells are skipped by day, faster with Atmosphere
- Brighter nights: stronger moonlight and outdoor minimum light
- Less fog in Ultimate (fog density 0.85)
- Floodfill size 8 by default and in Ultimate, coloured light reaches further
- New option Night Vision Strength, night vision is no longer barely visible (also with fixed exposure presets like KuraBalanced)
- New option Far Lights Glow (Distant Horizons), off by default: far lights no longer show as strong white blobs
- Animated glowing textures (GregTech tank screens) no longer make their light blink
- Glowing microblocks and shapes light 80% as far as a full lamp (was 60%)
- Every preset now also resets coloured translucent shadows and glass light
- The patch version is shown at the top of the shader options, under the Eclipse version

### Chroma Patch 1.0.2
- GTNH: glowing blocks, microblocks and lamps light their surroundings again (Angelica ignored their ids since 1.0.1)
- Coloured lamps now light in their own colour without a preset (they were orange)
- Lamp light wells no longer flicker and are softer in dark places
- New GTNH glowing blocks by KuramA, glowing microblocks and ArchitectureCraft shapes
- Includes Eclipse patch 1.0.2

### Eclipse patch 1.0.2
- GTNH: block ids work again with Angelica, most GTNH lamps gave no light since 1.0.1
- Coloured candle light is on by default and in every preset
- GTNH glowing blocks by KuramA: Thaumcraft, AE2 crafting units and controller, Galacticraft glowstone torch, Extra Utilities and ArchitectureCraft shapes
- GTNH: ProjectRed lamps light in their own colour, white lamps glow without drowning other colours from far away
- Glowing microblocks and ArchitectureCraft shapes glow like their full block and light their surroundings, a bit less far than a full lamp
- ArchitectureCraft glow shapes give white light, Ztones Lave no longer glows
- ArchitectureCraft slopes are shaded correctly
- Lamp light wells: no more flickering, they pass through slopes, slabs and covers, no well under ceiling panels
- Glowing Blocks Give Light: machines with several glowing faces no longer flicker between colours
- GTNH: Storage Drawers items are no longer dark, no more puddles indoors

### Chroma Patch 1.0.1
- Fixed a crash when selecting the patched pack on Forge 1.20.1 and NeoForge 1.21.1
- New preset: KuraBalanced by KuramA
- Includes Eclipse patch 1.0.1
- Fixed jar builds depending on the JDK version

### Eclipse patch 1.0.1
- Fixed a crash when selecting the patched pack on Forge 1.20.1 and NeoForge 1.21.1 (GTNH block ids are now only used on 1.7.10)
- New preset: KuraBalanced by KuramA
- Presets now reset the Atmosphere settings, so switching presets no longer keeps values from the previous one

### Chroma Patch 1.0.0
- First release for Forge 1.7.10, Forge 1.20.1 and NeoForge 1.21.1
- Applies the OBS07 edit to the official Eclipse zip in shaderpacks
- Optional new version notice, disabled until allowed in game. The mod never downloads anything else
- Changelog shown in game after each new version
- Welcome page on first launch: patch result, what the patch adds, Discord link

### Eclipse patch 1.0.0
- Atmosphere page: lamp-lit night fog, godrays, dust, lamp light wells, glass light
- Neon blocks glow in their colour and light their surroundings
- Coloured light for ProjectRed, A Port Needed and coloured candle lamps
- GTNH glowing blocks sorted by colour, including Chisel antiblocks and GregTech coils
- CodeChicken microblock shading and light
- A Port Needed shapes let coloured light through, tinted glass works like stained glass
- Rain only wets surfaces exposed to the sky
- Presets: OBS07 Ultimate, Normal and Performance, with or without fog

<!-- /changelog -->

</details>
