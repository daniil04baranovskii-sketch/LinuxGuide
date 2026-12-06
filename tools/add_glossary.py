import json

PATH = "app/src/main/assets/linux_reference.json"  # поправь, если файл называется иначе

glossary = [
    {"term": "Терминал (консоль)", "definition": "Окно-приложение, куда ты вводишь команды и видишь текстовый вывод. Не путай с shell: терминал — это «экран», а shell — «переводчик».", "related": ["CLI", "shell"]},
    {"term": "Оболочка (shell)", "definition": "Программа, которая читает твои команды и исполняет их: bash, zsh, fish. Терминал — лишь окно для неё.", "related": ["bash", "zsh"]},
    {"term": "Дистрибутив", "definition": "Готовый набор Linux: ядро + программы + установщик. Ubuntu, Fedora, Arch — всё Linux, но с разной «комплектацией».", "related": ["Ubuntu", "Fedora", "Arch"]},
    {"term": "Пакетный менеджер", "definition": "«Магазин приложений» в терминале: ставит, обновляет и удаляет программы вместе с зависимостями (apt, dnf, pacman).", "related": ["apt", "dnf", "pacman"]},
    {"term": "Репозиторий", "definition": "Удалённое хранилище пакетов, откуда пакетный менеджер качает программы. Бывают сторонние: PPA, AUR.", "related": ["PPA", "AUR"]},
    {"term": "sudo", "definition": "«Выполнить как администратор»: временно даёт команде права root. Просит твой пароль.", "related": ["root", "права"]},
    {"term": "root", "definition": "Главный пользователь с неограниченными правами. Одна неосторожная команда от root может сломать систему.", "related": ["sudo"]},
    {"term": "Процесс", "definition": "Запущенная программа. У каждого процесса есть номер PID и владелец.", "related": ["PID", "ps"]},
    {"term": "PID", "definition": "Номер процесса (Process ID). По нему «адресуют» процесс команды kill, top.", "related": ["процесс", "kill"]},
    {"term": "Демон", "definition": "Фоновый процесс без окна, обычно с окончанием -d: systemd, sshd. Работает сам, пока жива система.", "related": ["systemd"]},
    {"term": "Файловая система", "definition": "Порядок хранения файлов и папок: ext4, btrfs. В Linux всё начинается с корня «/», букв дисков нет.", "related": ["ext4", "mount"]},
    {"term": "Монтирование", "definition": "«Подключение» диска или флешки к общему дереву папок, чтобы система её увидела.", "related": ["mount", "fstab"]},
    {"term": "Права доступа", "definition": "Кто может читать, писать и исполнять файл: владелец, группа, остальные. Меняются командой chmod.", "related": ["chmod", "chown"]},
    {"term": "Пайп (|)", "definition": "Передаёт вывод одной команды на вход другой: ls | grep txt — конвейер из программ.", "related": ["перенаправление"]},
    {"term": "Перенаправление (>, >>)", "definition": "Пишет вывод команды в файл: > перезаписывает, >> дописывает в конец.", "related": ["пайп"]},
    {"term": "Переменная окружения", "definition": "«Настройка», видимая всем программам: PATH, HOME. Посмотреть все — команда env.", "related": ["PATH", "env"]},
    {"term": "alias", "definition": "Короткое имя для длинной команды: alias ll='ls -la'. Живёт в настройках оболочки.", "related": ["bash"]},
    {"term": "man-страница", "definition": "Встроенная справка по команде: man ls. Выход — клавиша q.", "related": ["help"]}
]

with open(PATH, encoding="utf-8") as f:
    d = json.load(f)

d["glossary"] = glossary

# патч chmod: пример с AppImage + упоминание AppImageLauncher в tip
for c in d["categories"]:
    if c.get("id") == "files":
        for cmd in c.get("commands", []):
            if cmd.get("name") == "chmod":
                examples = cmd.setdefault("examples", [])
                if not any(e.get("command", "").startswith("chmod +x ~/Downloads") for e in examples):
                    examples.append({
                        "command": "chmod +x ~/Downloads/Krita.AppImage",
                        "description": "Делаем AppImage исполняемым — без этого файл не запустится."
                    })
                tip = cmd.get("tip", "")
                if "AppImageLauncher" not in tip:
                    cmd["tip"] = (tip + " Для AppImage: после chmod +x запускай ./файл.AppImage; чтобы закрепить в меню — поставь AppImageLauncher.").strip()

with open(PATH, "w", encoding="utf-8") as f:
    json.dump(d, f, ensure_ascii=False, indent=2)

print("Готово: glossary добавлен (18 терминов), chmod пропатчен.")
