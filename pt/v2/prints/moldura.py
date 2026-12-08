"""Moldura ilustrativa de celular Android em volta da captura real da janela.
Uso: celular.py <entrada.png> <saida.png> [escala]"""
import sys
from PIL import Image, ImageDraw, ImageFilter, ImageFont

ent, sai = sys.argv[1], sys.argv[2]
k = int(sys.argv[3]) if len(sys.argv) > 3 else 2
tela = Image.open(ent).convert("RGB")
w, h = tela.size
cor_fundo = tela.getpixel((4, 4))
tinta = (245, 245, 248) if sum(cor_fundo[:3]) < 384 else (15, 15, 20)

topo, base, aro, margem = 54 * k, 30 * k, 12 * k, 40 * k
raio_tela, raio_aro = 44 * k, 56 * k
W, H = w + 2 * aro + 2 * margem, h + topo + base + 2 * aro + 2 * margem


def fonte(tam):
    for nome in ("segoeuisb.ttf", "seguisb.ttf", "arialbd.ttf", "DejaVuSans-Bold.ttf"):
        try:
            return ImageFont.truetype(nome, tam)
        except OSError:
            pass
    return ImageFont.load_default()


img = Image.new("RGBA", (W, H), (0, 0, 0, 0))
# sombra
sombra = Image.new("RGBA", (W, H), (0, 0, 0, 0))
ImageDraw.Draw(sombra).rounded_rectangle(
    [margem, margem + 10 * k, W - margem, H - margem + 10 * k], raio_aro, fill=(0, 0, 0, 90))
img.alpha_composite(sombra.filter(ImageFilter.GaussianBlur(18 * k)))
d = ImageDraw.Draw(img)
# corpo
d.rounded_rectangle([margem, margem, W - margem, H - margem], raio_aro, fill=(28, 28, 32, 255))
d.rounded_rectangle([margem + 3 * k, margem + 3 * k, W - margem - 3 * k, H - margem - 3 * k],
                    raio_aro - 3 * k, outline=(70, 70, 78, 255), width=2 * k)
# tela
x0, y0 = margem + aro, margem + aro
area = Image.new("RGB", (w, h + topo + base), cor_fundo)
area.paste(tela, (0, topo))
da = ImageDraw.Draw(area)
f = fonte(15 * k)
da.text((30 * k, 18 * k), "9:30", font=f, fill=tinta)
# câmera em furo
da.ellipse([w // 2 - 11 * k, 17 * k, w // 2 + 11 * k, 39 * k], fill=(0, 0, 0))
# sinal, wifi e bateria, em formas simples
bx = w - 34 * k
da.rounded_rectangle([bx - 18 * k, 21 * k, bx + 8 * k, 33 * k], 3 * k, outline=tinta, width=k + 1)
da.rectangle([bx - 16 * k, 23 * k, bx + 4 * k, 31 * k], fill=tinta)
for i in range(4):
    xx = bx - 62 * k + i * 6 * k
    da.rectangle([xx, 33 * k - (4 + i * 3) * k, xx + 3 * k, 33 * k], fill=tinta)
da.pieslice([bx - 42 * k, 18 * k, bx - 24 * k, 36 * k], 225, 315, fill=tinta)
# barra de início
da.rounded_rectangle([w // 2 - 70 * k, h + topo + base - 14 * k, w // 2 + 70 * k, h + topo + base - 9 * k],
                     3 * k, fill=tinta)
mascara = Image.new("L", area.size, 0)
ImageDraw.Draw(mascara).rounded_rectangle([0, 0, area.size[0] - 1, area.size[1] - 1], raio_tela, fill=255)
img.paste(area, (x0, y0), mascara)
import io, time
buf = io.BytesIO()
img.save(buf, format="PNG", dpi=(144 * k, 144 * k))
for tentativa in range(40):
    try:
        with open(sai, "wb") as fh:
            fh.write(buf.getvalue())
        break
    except OSError:
        time.sleep(0.5)
print(sai, img.size)
