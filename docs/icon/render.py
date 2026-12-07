"""Renders the logos in docs/brand/ to PNG files with headless Chrome, in the app's Lora typeface
(an SVG shown as an image can't load a font, so the README uses these PNGs).

Writes icon-512.png (the store icon and avatar), logo-dark.png and logo-light.png (the README's
title, at twice its size) and social-preview.png (for the repository's settings on GitHub).

Usage: python docs/icon/render.py [CHROME]
"""
import shutil
import subprocess
import sys
import tempfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
BRAND = ROOT / "docs/brand"
FONT = (ROOT / "app/src/main/res/font/lora.ttf").as_uri()

CHROME = sys.argv[1] if len(sys.argv) > 1 else next(
    (c for c in ("chrome", "google-chrome", "chromium", r"C:\Program Files\Google\Chrome\Application\chrome.exe",
                 "/Applications/Google Chrome.app/Contents/MacOS/Google Chrome") if shutil.which(c) or Path(c).exists()), None)
if not CHROME:
    sys.exit("Chrome not found; pass its path as the first argument.")

# (source, output, width, height, scale, transparent)
JOBS = [
    ("icon.svg", "icon-512.png", 512, 512, 1, False),
    ("logo-dark.svg", "logo-dark.png", 296, 128, 2, True),
    ("logo-light.svg", "logo-light.png", 296, 128, 2, True),
    ("social-preview.svg", "social-preview.png", 1280, 640, 1, False),
]

with tempfile.TemporaryDirectory() as tmp:
    for source, output, width, height, scale, transparent in JOBS:
        svg = (BRAND / source).read_text(encoding="utf-8")
        svg = svg.replace("<svg ", f'<svg style="display:block;width:{width}px;height:{height}px" ', 1)
        page = Path(tmp) / "page.html"
        page.write_text(
            f'<!DOCTYPE html><html><head><style>@font-face{{font-family:Lora;src:url("{FONT}");font-weight:400 700}}'
            f'html,body{{margin:0;overflow:hidden;background:transparent}}</style></head><body>{svg}</body></html>',
            encoding="utf-8")
        subprocess.run([CHROME, "--headless=new", "--disable-gpu", "--hide-scrollbars", "--allow-file-access-from-files",
                        f"--window-size={width},{height}", f"--force-device-scale-factor={scale}",
                        *(["--default-background-color=00000000"] if transparent else []),
                        "--virtual-time-budget=3000", f"--screenshot={BRAND / output}", page.as_uri()],
                       check=True, capture_output=True)
        print("wrote", output)
