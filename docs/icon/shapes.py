"""Path data for the icon's shapes, shared by the SVG files and the Android vectors (which only
take paths).

A shape is a dict: d (path data) and fill, either a colour ("#RRGGBB", alpha) or a gradient:
{"type": "linear", "start": (x, y), "end": (x, y), "stops": [(offset, "#RRGGBB", alpha)]} or
{"type": "radial", "center": (x, y), "radius": r, "stops": [...]}.
"""


def f(v):
    return f"{v:.2f}".rstrip("0").rstrip(".")


def ellipse(cx, cy, rx, ry, reverse=False):
    sweep = 1 if reverse else 0
    return (f"M{f(cx - rx)},{f(cy)}a{f(rx)},{f(ry)} 0 1,{sweep} {f(2 * rx)},0"
            f"a{f(rx)},{f(ry)} 0 1,{sweep} -{f(2 * rx)},0z")


def circle(cx, cy, r):
    return ellipse(cx, cy, r, r)


def ellipse_ring(cx, cy, rx, ry, width):
    """An elliptical ring [width] thick: the outer ellipse, and the inner one wound the other way."""
    w = width / 2
    return ellipse(cx, cy, rx + w, ry + w) + ellipse(cx, cy, rx - w, ry - w, reverse=True)


def rounded_rect(x, y, w, h, r):
    return (f"M{f(x + r)},{f(y)}h{f(w - 2 * r)}a{f(r)},{f(r)} 0 0,1 {f(r)},{f(r)}v{f(h - 2 * r)}"
            f"a{f(r)},{f(r)} 0 0,1 -{f(r)},{f(r)}h-{f(w - 2 * r)}a{f(r)},{f(r)} 0 0,1 -{f(r)},-{f(r)}"
            f"v-{f(h - 2 * r)}a{f(r)},{f(r)} 0 0,1 {f(r)},-{f(r)}z")
