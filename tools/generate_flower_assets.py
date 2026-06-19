from pathlib import Path
from PIL import Image, ImageDraw, ImageFilter
import math
import random

ROOT = Path(r"E:\Coding Exercise\Java\shangxuetang\AllJavaProjects\flower")

IMAGE_DIRS = [
    ROOT / "src/main/resources/static/upload",
    ROOT / "upload",
]

EXTRA_FILES = [
    ROOT / "src/main/resources/front/front/img/banner.jpg",
    ROOT / "src/main/resources/front/front/img/seckilling.jpg",
    ROOT / "src/main/resources/front/front/js/0.jpg",
    ROOT / "src/main/resources/front/front/xznstatic/img/20.jpg",
    ROOT / "src/main/resources/front/front/xznstatic/img/19.jpg",
    ROOT / "src/main/resources/front/front/xznstatic/img/162237296.jpg",
    ROOT / "src/main/resources/front/front/xznstatic/img/162240878.jpg",
    ROOT / "src/main/resources/front/front/xznstatic/img/1_092ZZ2503138.jpg",
    ROOT / "src/main/resources/front/front/xznstatic/img/service_img.png",
    ROOT / "src/main/resources/front/front/xznstatic/img/service_title.png",
    ROOT / "src/main/resources/front/front/xznstatic/img/news_list_time.jpg",
    ROOT / "src/main/resources/front/front/xznstatic/img/index_24.gif",
    ROOT / "src/main/resources/front/front/xznstatic/img/index_35.gif",
    ROOT / "src/main/resources/front/front/xznstatic/img/index_41.gif",
    ROOT / "src/main/resources/front/front/xznstatic/img/index_44.gif",
    ROOT / "src/main/resources/admin/admin/src/assets/img/bg.jpg",
    ROOT / "src/main/resources/admin/admin/src/assets/img/login.png",
    ROOT / "src/main/resources/admin/admin/src/assets/img/avator.png",
]

FLOWERS = [
    ("月季", (210, 72, 103), (255, 233, 240)),
    ("梅花", (204, 72, 92), (253, 240, 244)),
    ("桃花", (240, 120, 150), (255, 240, 245)),
    ("牡丹", (186, 70, 120), (251, 229, 238)),
    ("海棠", (230, 98, 118), (255, 238, 238)),
    ("玉兰", (245, 245, 235), (222, 234, 224)),
    ("紫荆", (160, 78, 148), (243, 233, 247)),
    ("连翘", (242, 191, 54), (255, 247, 216)),
    ("丁香", (163, 112, 201), (241, 235, 250)),
    ("紫藤", (142, 108, 214), (236, 232, 252)),
    ("杜鹃", (220, 66, 105), (253, 230, 238)),
    ("石榴花", (232, 84, 58), (255, 235, 224)),
    ("白兰", (246, 244, 231), (230, 238, 224)),
    ("茉莉", (248, 247, 240), (226, 235, 225)),
    ("栀子", (250, 248, 228), (236, 242, 224)),
    ("桂花", (237, 176, 55), (255, 244, 214)),
    ("山茶", (201, 55, 77), (253, 232, 235)),
    ("迎春", (246, 203, 49), (255, 247, 224)),
    ("春兰", (170, 193, 115), (240, 246, 229)),
    ("芍药", (228, 112, 142), (253, 237, 243)),
    ("风信子", (110, 145, 225), (232, 239, 255)),
    ("郁金香", (233, 88, 122), (255, 236, 242)),
    ("紫罗兰", (121, 103, 187), (236, 233, 248)),
    ("荷花", (236, 138, 164), (255, 239, 245)),
    ("睡莲", (242, 158, 171), (255, 241, 244)),
    ("铃兰", (241, 244, 235), (226, 238, 221)),
    ("百合", (248, 246, 236), (233, 240, 225)),
    ("玫瑰", (187, 36, 72), (251, 226, 235)),
    ("康乃馨", (234, 93, 133), (255, 235, 242)),
    ("满天星", (229, 230, 250), (245, 245, 255)),
    ("向日葵", (240, 176, 42), (255, 240, 196)),
    ("绣球", (105, 144, 214), (232, 240, 255)),
    ("薰衣草", (136, 117, 213), (237, 234, 252)),
    ("樱花", (244, 168, 188), (255, 240, 244)),
]

SKIP_NAMES = {"logo.png", "username.png", "password.png", "role.png", "captcha.jpg", "service_btn.png"}


def collect_files():
    files = []
    for directory in IMAGE_DIRS:
        if not directory.exists():
            continue
        for path in sorted(directory.iterdir()):
            if path.is_file() and path.name not in SKIP_NAMES:
                files.append(path)
    for path in EXTRA_FILES:
        if path.exists() and path.name not in SKIP_NAMES:
            files.append(path)
    return files


def draw_background(draw, w, h, bg_color):
    top = tuple(min(255, c + 12) for c in bg_color)
    bottom = tuple(max(0, c - 10) for c in bg_color)
    for y in range(h):
        ratio = y / max(1, h - 1)
        color = tuple(int(top[i] * (1 - ratio) + bottom[i] * ratio) for i in range(3))
        draw.line((0, y, w, y), fill=color)


def draw_leaf(draw, x, y, scale, angle, color):
    rx = 26 * scale
    ry = 12 * scale
    pts = [(-rx, 0), (0, -ry), (rx, 0), (0, ry)]
    cos_a = math.cos(angle)
    sin_a = math.sin(angle)
    rotated = []
    for px, py in pts:
        rx2 = px * cos_a - py * sin_a + x
        ry2 = px * sin_a + py * cos_a + y
        rotated.append((rx2, ry2))
    draw.polygon(rotated, fill=color)
    draw.line((x - rx * cos_a, y - rx * sin_a, x + rx * cos_a, y + rx * sin_a), fill=(80, 130, 70), width=max(1, int(2 * scale)))


def draw_flower(draw, x, y, petal_color, center_color, petal_count, radius, seed):
    rnd = random.Random(seed)
    for i in range(petal_count):
        angle = (math.pi * 2 / petal_count) * i + rnd.uniform(-0.05, 0.05)
        px = x + math.cos(angle) * radius * 0.78
        py = y + math.sin(angle) * radius * 0.78
        rw = radius * rnd.uniform(0.62, 0.82)
        rh = radius * rnd.uniform(0.92, 1.18)
        draw.ellipse((px - rw, py - rh, px + rw, py + rh), fill=petal_color)
    draw.ellipse((x - radius * 0.58, y - radius * 0.58, x + radius * 0.58, y + radius * 0.58), fill=center_color)
    draw.ellipse((x - radius * 0.18, y - radius * 0.18, x + radius * 0.18, y + radius * 0.18), fill=(255, 255, 255, 90))


def build_image(path, flower_name, petal_color, bg_color):
    suffix = path.suffix.lower()
    if suffix == '.gif':
        size = (900, 520)
    elif path.name in {'bg.jpg', 'banner.jpg', '0.jpg', '20.jpg', '19.jpg', '162237296.jpg', '162240878.jpg', '1_092ZZ2503138.jpg', 'service_img.png'}:
        size = (1600, 900)
    elif 'touxiang' in path.name or path.name == 'avator.png':
        size = (640, 640)
    elif suffix == '.png':
        size = (1200, 720)
    else:
        size = (1280, 860)

    image = Image.new('RGB', size, bg_color)
    draw = ImageDraw.Draw(image)
    w, h = size
    draw_background(draw, w, h, bg_color)

    for idx in range(6):
        cx = int(w * (0.15 + idx * 0.14 + (0.03 if idx % 2 else 0)))
        cy = int(h * (0.78 - (idx % 3) * 0.06))
        stem_top = cy - int(h * 0.18)
        draw.line((cx, cy, cx, stem_top), fill=(82, 132, 72), width=max(4, w // 220))
        draw_leaf(draw, cx - w * 0.02, cy - h * 0.08, w / 1000, -0.7, (106, 160, 92))
        draw_leaf(draw, cx + w * 0.02, cy - h * 0.12, w / 980, 0.8, (126, 178, 108))
        draw_flower(draw, cx, stem_top, petal_color, tuple(min(255, c + 35) for c in petal_color), 8 + (idx % 4), max(28, w // 28), seed=idx * 19 + len(flower_name))

    for _ in range(24):
        px = random.randint(0, w)
        py = random.randint(0, h)
        r = random.randint(2, 6)
        color = tuple(min(255, c + random.randint(10, 35)) for c in petal_color)
        draw.ellipse((px - r, py - r, px + r, py + r), fill=color)

    overlay = Image.new('RGBA', size, (255, 255, 255, 0))
    odraw = ImageDraw.Draw(overlay)
    odraw.rounded_rectangle((int(w * 0.05), int(h * 0.06), int(w * 0.42), int(h * 0.22)), radius=24, fill=(255, 255, 255, 88))
    result = Image.alpha_composite(image.convert('RGBA'), overlay).filter(ImageFilter.GaussianBlur(radius=0.2))

    path.parent.mkdir(parents=True, exist_ok=True)
    if suffix in {'.jpg', '.jpeg'}:
        result.convert('RGB').save(path, quality=92)
    elif suffix == '.webp':
        result.save(path, quality=92)
    elif suffix == '.gif':
        result.convert('P', palette=Image.Palette.ADAPTIVE).save(path)
    else:
        result.save(path)


def main():
    files = collect_files()
    for idx, path in enumerate(files):
        flower_name, petal_color, bg_color = FLOWERS[idx % len(FLOWERS)]
        build_image(path, flower_name, petal_color, bg_color)
        print(f'generated: {path.relative_to(ROOT)} -> {flower_name}')


if __name__ == '__main__':
    main()
