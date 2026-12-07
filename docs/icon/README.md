# Launcher icon and logos

The icon, "The Hourglass Pawn": a pawn, the piece a gambit gives up, shaped like an hourglass. Its
upper bulb is gold and its lower bulb burns, with a spark at the waist where the colour turns and a
halo over its head, on the night sky of the menu. That's the game's time travel, its heavens and its
Inferno in one shape that still reads at the size of a launcher icon.

`build.py` draws it (with the path helpers in `shapes.py`) and writes:

* the adaptive icon's three vector drawables in `app/src/main/res/drawable/`
  (`ic_launcher_background.xml`, `ic_launcher_foreground.xml` and `ic_launcher_monochrome.xml`,
  for themed icons);
* the logos in `docs/brand/`: `icon.svg`, the README's title for dark and light themes
  (`logo-dark.svg`, `logo-light.svg`) and the card GitHub shows when the repository is shared
  (`social-preview.svg`).

`render.py` turns those into PNG files with headless Chrome, in the app's Lora typeface:
`icon-512.png` (store icon and avatar), `logo-dark.png` and `logo-light.png` (used by the README)
and `social-preview.png` (upload it under the repository's Settings > General > Social preview).

The pawn is drawn on a 1024 grid and scaled to 0.076 into the 108-unit viewport, so that its farthest
point stays within the 66-unit circle every launcher mask shows. Nothing needs downloading:

```
python docs/icon/build.py
python docs/icon/render.py
```
