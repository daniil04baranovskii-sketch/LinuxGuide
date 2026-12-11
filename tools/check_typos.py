import json
import re

PATH = "app/src/main/assets/linux_reference.json"

BROKEN = [
    "те рминале", "пап ок", "и нтернета", "врем я", "вычи стить", "тре нируйся",
    "chm od", "2 00 тысяч", "выхо д", "по чти", "подсв ечивает", "ст олбец",
    "обяз ательно", "р едактор", "т ребует", "име нно", "s udo", "с прашиваешь",
    "п уть", "чт о сделал", "п ароль", "запомин анию", "с ама", "вс ей",
    "doc ker", "пр ямо", "д ругому", "ч ерез", "who ami", "мас ки", "твои х",
    "жив ое", "изме нить", "отде льный", "учебн ом", "правк и", "в ыключай",
    "интерф ейса", "разре шить", "слом ать", "пап ка", "т огда", "перех ода",
    "ya y", "препо даватель", "заб ыл", "тай линг", "ma njaro", "чит ать",
    "же лания", "усп ех", "? ?",
]
CJK = re.compile(r"[\u4e00-\u9fff]")


def walk(node, path):
    if isinstance(node, dict):
        for k, v in node.items():
            yield from walk(v, f"{path}.{k.strip()}")
    elif isinstance(node, list):
        for i, v in enumerate(node):
            yield from walk(v, f"{path}[{i}]")
    elif isinstance(node, str):
        yield path, node


def main():
    with open(PATH, encoding="utf-8") as f:
        data = json.load(f)
    found = 0
    for path, s in walk(data, ""):
        low = s.lower()
        for pat in BROKEN:
            idx = low.find(pat.lower())
            if idx != -1:
                found += 1
                snippet = s[max(0, idx - 30):idx + len(pat) + 30].replace("\n", " ")
                print(f"[РАЗРЫВ] {path}\n    ...{snippet}...   (искать: '{pat}')")
        m = CJK.search(s)
        if m:
            found += 1
            idx = m.start()
            snippet = s[max(0, idx - 30):idx + 30].replace("\n", " ")
            print(f"[CJK]    {path}\n    ...{snippet}...   (символ: '{m.group()}')")
    print(f"\nИтого подозрительных мест: {found}")
    if found == 0:
        print("Текст чистый 🎉")


if __name__ == "__main__":
    main()
