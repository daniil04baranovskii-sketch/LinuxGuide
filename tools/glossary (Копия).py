import json

# Путь к JSON файлу
JSON_PATH = 'app/src/main/assets/linux_reference.json'

# Новые термины для glossary (концепции, не команды)
new_glossary = [
    {
        "term": "Ядро (kernel)",
        "definition": "Сердце системы: управляет памятью, процессами, устройствами. Без ядра Linux не работает — всё остальное строится поверх него.",
        "related": ["модуль", "syscall"]
    },
    {
        "term": "Дистрибутив",
        "definition": "Готовый набор Linux: ядро + программы + установщик + документация. Ubuntu, Fedora, Arch — всё это Linux, но с разной комплектацией.",
        "related": ["Ubuntu", "Fedora", "Arch"]
    },
    {
        "term": "Терминал vs Shell",
        "definition": "Терминал — это окно, куда ты печатаешь. Shell (bash, zsh) — программа внутри терминала, которая читает команды. Терминал можно сменить, shell тоже.",
        "related": ["bash", "zsh", "TTY"]
    },
    {
        "term": "TTY (телетайп)",
        "definition": "Виртуальная консоль: текстовый режим без графики. В Linux их несколько (Ctrl+Alt+F1…F6), можно переключаться между ними.",
        "related": ["терминал", "консоль"]
    },
    {
        "term": "Файловая система",
        "definition": "Способ хранения данных на диске: ext4, btrfs, xfs. Определяет как организованы файлы, какие права, как работают ссылки.",
        "related": ["ext4", "btrfs", "inode"]
    },
    {
        "term": "Точка монтирования",
        "definition": "Папка, куда «подключается» диск или флешка. В Linux нет букв дисков (C:, D:), всё начинается с корня «/».",
        "related": ["mount", "fstab"]
    },
    {
        "term": "Иерархия каталогов (FHS)",
        "definition": "Стандарт структуры папок Linux: /home для пользователей, /etc для конфигов, /var для логов, /bin для команд.",
        "related": ["корень", "home"]
    },
    {
        "term": "Корневая ФС (/)",
        "definition": "Главная файловая система, откуда начинается всё дерево папок. Сломать корень = сломать систему.",
        "related": ["FHS", "boot"]
    },
    {
        "term": "Home-директория (~)",
        "definition": "Личная папка пользователя: /home/jamal. Туда пишутся документы, конфиги, загрузки. Сокращение ~ = home текущего пользователя.",
        "related": ["PATH", "конфиг"]
    },
    {
        "term": "Скрытые файлы",
        "definition": "Файлы и папки, начинающиеся с точки: .bashrc, .config/. Не показываются в ls без флага -a.",
        "related": ["ls", "конфиг"]
    },
    {
        "term": "Процесс",
        "definition": "Запущенная программа. У каждого есть PID (номер), владелец, приоритет. Может быть в foreground (активный) или background (фон).",
        "related": ["PID", "ps", "top"]
    },
    {
        "term": "PID (Process ID)",
        "definition": "Уникальный номер процесса. По нему «адресуют» процесс команды kill, renice, strace.",
        "related": ["процесс", "kill"]
    },
    {
        "term": "Родительский процесс (PPID)",
        "definition": "Кто запустил этот процесс. Когда родитель умирает, ребёнок становится orphan и подхватывается init/systemd.",
        "related": ["процесс", "orphan"]
    },
    {
        "term": "Демон (daemon)",
        "definition": "Фоновый процесс без окна, обычно с окончанием -d: systemd, sshd, nginx. Работает сам, пока жива система.",
        "related": ["systemd", "сервис"]
    },
    {
        "term": "Сигналы (signals)",
        "definition": "Способ «постучаться» в процесс: SIGTERM (вежливая просьба завершиться), SIGKILL (принудительно), SIGHUP (перечитать конфиг).",
        "related": ["kill", "процесс"]
    },
    {
        "term": "Zombie-процесс",
        "definition": "Процесс завершился, но запись в таблице процессов осталась (родитель не забрал статус). Не потребляет ресурсы, но занимает слот.",
        "related": ["процесс", "orphan"]
    },
    {
        "term": "Orphan-процесс",
        "definition": "Родитель умер, процесс остался. Подхватывается init/systemd и работает дальше.",
        "related": ["процесс", "zombie"]
    },
    {
        "term": "Nice value",
        "definition": "Приоритет процесса от -20 (высокий) до 19 (низкий). По умолчанию 0. Команда nice запускает с пониженным приоритетом.",
        "related": ["renice", "процесс"]
    },
    {
        "term": "Job",
        "definition": "Задача в shell: запущенная команда. Ctrl+Z ставит на паузу (suspend), fg возвращает, bg запускает в фоне.",
        "related": ["jobs", "shell"]
    },
    {
        "term": "Foreground/Background",
        "definition": "Foreground — процесс на переднем плане, блокирует терминал. Background — в фоне, можно печатать дальше (& в конце команды).",
        "related": ["job", "&"]
    },
    {
        "term": "UID (User ID)",
        "definition": "Числовой номер пользователя. UID 0 = root (суперпользователь). UID 1000+ = обычные пользователи.",
        "related": ["root", "GID"]
    },
    {
        "term": "GID (Group ID)",
        "definition": "Номер группы. У каждого пользователя есть основная группа (primary) и дополнительные (supplementary).",
        "related": ["UID", "группа"]
    },
    {
        "term": "Root (суперпользователь)",
        "definition": "Пользователь с неограниченными правами. Может всё: удалять системные файлы, менять пароли, останавливать сервисы. Опасен.",
        "related": ["sudo", "UID"]
    },
    {
        "term": "Эскалация прав (sudo)",
        "definition": "Временное повышение прав до root для выполнения одной команды. Просит пароль текущего пользователя, не root.",
        "related": ["root", "sudoers"]
    },
    {
        "term": "Umask",
        "definition": "Маска создания файлов: какие права отнять от дефолтных. umask 022 → файлы 644 (rw-r--r--), папки 755 (rwxr-xr-x).",
        "related": ["chmod", "права"]
    },
    {
        "term": "SUID (Set User ID)",
        "definition": "Бит на исполняемом файле: запускается с правами владельца файла, а не того, кто запускает. Пример: /usr/bin/passwd.",
        "related": ["chmod", "SGID"]
    },
    {
        "term": "SGID (Set Group ID)",
        "definition": "Бит на папке: новые файлы в ней наследуют группу папки, а не группу создателя. Полезно для общих папок.",
        "related": ["chmod", "SUID"]
    },
    {
        "term": "Sticky bit",
        "definition": "Бит на папке: только владелец файла может его удалить, даже если у других есть права на запись. Пример: /tmp.",
        "related": ["chmod", "/tmp"]
    },
    {
        "term": "ACL (Access Control List)",
        "definition": "Расширенные права доступа: можно дать конкретному пользователю право на конкретный файл, тоньше чем chmod.",
        "related": ["chmod", "setfacl"]
    },
    {
        "term": "SELinux/AppArmor",
        "definition": "Системы мандатного контроля доступа: ограничивают даже root. SELinux в Fedora/RHEL, AppArmor в Ubuntu. Часто отключают «чтобы заработало», но это дыра в безопасности.",
        "related": ["безопасность", "мандатный доступ"]
    },
    {
        "term": "Репозиторий",
        "definition": "Удалённое хранилище пакетов, откуда пакетный менеджер качает программы. Бывают официальные и сторонние (PPA, AUR).",
        "related": ["apt", "dnf", "pacman"]
    },
    {
        "term": "PPA (Personal Package Archive)",
        "definition": "Сторонний репозиторий Ubuntu, поддерживаемый сообществом. Свежие версии программ, но без гарантии безопасности.",
        "related": ["apt", "репозиторий"]
    },
    {
        "term": "AUR (Arch User Repository)",
        "definition": "Пользовательские пакеты Arch Linux. Не проверяются разработчиками, нужно читать PKGBUILD перед сборкой.",
        "related": ["pacman", "yay"]
    },
    {
        "term": "Зависимость (dependency)",
        "definition": "Пакет, нужный для работы другого. apt ставит зависимости автоматически, dpkg — нет (отсюда сломанные пакеты).",
        "related": ["apt", "broken dependencies"]
    },
    {
        "term": "Broken dependencies",
        "definition": "Сломанные связи: пакет требует версию, которой нет. Лечится apt --fix-broken install.",
        "related": ["apt", "зависимость"]
    },
    {
        "term": "Rolling release",
        "definition": "Скользящие обновления: нет версий системы, только постоянное обновление. Arch, Manjaro. Свежий софт, но риск сломать.",
        "related": ["LTS", "Arch"]
    },
    {
        "term": "LTS (Long Term Support)",
        "definition": "Долгосрочная поддержка: стабильная версия с обновлениями безопасности 5 лет. Ubuntu LTS, Debian Stable.",
        "related": ["rolling release", "стабильность"]
    },
    {
        "term": "Flatpak",
        "definition": "Формат пакетов: приложение со всеми зависимостями, изолированное от системы. Работает на любом дистрибутиве.",
        "related": ["Snap", "AppImage"]
    },
    {
        "term": "Snap",
        "definition": "Формат пакетов от Canonical: автообновление, sandbox. Минусы: медленный первый запуск, больше места.",
        "related": ["Flatpak", "AppImage"]
    },
    {
        "term": "AppImage",
        "definition": "Формат пакетов: один файл, скачал → chmod +x → запустил. Не требует установки, не интегрируется в меню.",
        "related": ["Flatpak", "Snap"]
    },
    {
        "term": "DNS (Domain Name System)",
        "definition": "Преобразует имена (google.com) в IP-адреса (142.250.185.78). Если DNS сломан — интернет не работает, но ping 8.8.8.8 проходит.",
        "related": ["IP", "ping"]
    },
    {
        "term": "localhost (127.0.0.1)",
        "definition": "Адрес «этот компьютер». Используется для локальной разработки: сервер на 127.0.0.1:8080 виден только тебе.",
        "related": ["loopback", "сеть"]
    },
    {
        "term": "Hostname",
        "definition": "Имя компьютера в сети. Меняется командой hostnamectl set-hostname new-name.",
        "related": ["DNS", "сеть"]
    },
    {
        "term": "Firewall",
        "definition": "Фильтрация трафика: какие порты открыты, какие закрыты. iptables (низкий уровень), ufw (простой интерфейс).",
        "related": ["порт", "безопасность"]
    },
    {
        "term": "SSH keys",
        "definition": "Криптографические ключи для входа без пароля: публичный на сервере, приватный у тебя. Безопаснее паролей.",
        "related": ["ssh", "авторизация"]
    },
    {
        "term": "Proxy",
        "definition": "Промежуточный сервер для запросов: скрывает твой IP, обходит блокировки. Настройка через переменные http_proxy, https_proxy.",
        "related": ["сеть", "переменная окружения"]
    },
    {
        "term": "Loopback (lo)",
        "definition": "Виртуальный сетевой интерфейс 127.0.0.1. Всегда активен, используется для локального тестирования.",
        "related": ["localhost", "интерфейс"]
    },
    {
        "term": "Переменная окружения",
        "definition": "Настройка, видимая всем программам: PATH (где искать команды), HOME (домашняя папка), LANG (язык). Посмотреть все — команда env.",
        "related": ["env", "PATH"]
    },
    {
        "term": "PATH",
        "definition": "Список папок, где shell ищет команды. Если добавить ~/bin в PATH, можно запускать свои скрипты без полного пути.",
        "related": ["переменная окружения", "shell"]
    },
    {
        "term": "Alias",
        "definition": "Короткое имя для длинной команды: alias ll='ls -la'. Живёт в ~/.bashrc или ~/.zshrc.",
        "related": ["bash", "zsh"]
    },
    {
        "term": "Function (shell)",
        "definition": "Мини-скрипт внутри shell: можно передать аргументы, использовать циклы. Определяется в ~/.bashrc.",
        "related": ["alias", "скрипт"]
    },
    {
        "term": "Glob (wildcard)",
        "definition": "Шаблоны имён файлов: * (любые символы), ? (один символ), [abc] (один из a, b, c). Работает в ls, rm, cp.",
        "related": ["regex", "shell"]
    },
    {
        "term": "Regex (регулярные выражения)",
        "definition": "Мощный поиск по тексту: \\d+ (числа), ^start (начало строки), [A-Z] (заглавные). Используется в grep, sed, awk.",
        "related": ["grep", "glob"]
    },
    {
        "term": "Escape-последовательность",
        "definition": "Спецсимволы: \\n (новая строка), \\t (табуляция), \\\" (кавычка). Экранирование нужно чтобы символ не имел специального значения.",
        "related": ["shell", "кавычки"]
    },
    {
        "term": "Subshell",
        "definition": "Подооболочка, запущенная командой в скобках: (cd /tmp; ls). Переменные внутри не видны снаружи.",
        "related": ["shell", "()"]
    },
    {
        "term": "Command substitution",
        "definition": "Вывод команды как аргумент: echo $(date). Современный синтаксис, устаревший — обратные кавычки `date`.",
        "related": ["shell", "$()"]
    },
    {
        "term": "Process substitution",
        "definition": "Вывод команды как файл: diff <(ls dir1) <(ls dir2). Полезно для сравнения выводов команд.",
        "related": ["shell", "<()"]
    },
    {
        "term": "Bootloader (GRUB)",
        "definition": "Загрузчик, выбирает ОС при старте компьютера. В dual-boot показывает меню Windows/Linux.",
        "related": ["UEFI", "BIOS"]
    },
    {
        "term": "Initramfs",
        "definition": "Временная файловая система при загрузке: загружает драйверы дисков, потом переключается на основную ФС.",
        "related": ["boot", "ядро"]
    },
    {
        "term": "Kernel parameters",
        "definition": "Параметры, передаваемые ядру при загрузке: quiet (меньше логов), nomodeset (без видеодрайвера для troubleshooting).",
        "related": ["GRUB", "ядро"]
    },
    {
        "term": "Runlevel/Target",
        "definition": "Режим работы системы: multi-user (текст), graphical (графика). Меняется systemctl set-default.",
        "related": ["systemd", "boot"]
    },
    {
        "term": "UEFI vs BIOS",
        "definition": "Два стандарта загрузки: UEFI (современный, поддерживает Secure Boot), BIOS (устаревший, Legacy).",
        "related": ["bootloader", "Secure Boot"]
    },
    {
        "term": "Swap",
        "definition": "Раздел или файл подкачки: когда RAM заканчивается, система пишет туда неактивные страницы. Медленнее RAM, но спасает от OOM.",
        "related": ["RAM", "OOM"]
    },
    {
        "term": "Inode",
        "definition": "Номер файла в ФС: содержит метаданные (права, владелец, размер). Жёсткая ссылка указывает на тот же inode.",
        "related": ["жёсткая ссылка", "ФС"]
    },
    {
        "term": "Hard link vs symlink",
        "definition": "Жёсткая ссылка — вторая запись в ФС, указывает на тот же inode (нельзя на папку, нельзя между дисками). Символическая — ярлык, указывает на путь (можно куда угодно).",
        "related": ["inode", "ln"]
    },
    {
        "term": "Namespace",
        "definition": "Изоляция процессов: каждый контейнер видит своё дерево процессов, сеть, ФС. Основа Docker и Podman.",
        "related": ["cgroup", "контейнер"]
    },
    {
        "term": "Cgroup (control group)",
        "definition": "Ограничение ресурсов процесса: CPU, память, I/O. Используется systemd и контейнерами.",
        "related": ["namespace", "ресурсы"]
    },
    {
        "term": "Chroot",
        "definition": "Смена корневого каталога для процесса: процесс видит только поддерево. Используется для изоляции, восстановления сломанной системы.",
        "related": ["корень", "изоляция"]
    },
    {
        "term": "Container (контейнер)",
        "definition": "Изолированная среда с собственной ФС, сетью, процессами. Легче виртуалки (общее ядро). Docker, Podman, LXC.",
        "related": ["namespace", "cgroup"]
    },
    {
        "term": "Virtual machine (ВМ)",
        "definition": "Полная эмуляция компьютера: своё ядро, своя ФС. Тяжелее контейнера, но полная изоляция. VirtualBox, QEMU, KVM.",
        "related": ["контейнер", "гипервизор"]
    },
    {
        "term": "Cron",
        "definition": "Планировщик задач: запускает команды по расписанию. Формат: минута час день месяц день_недели команда.",
        "related": ["crontab", "systemd timer"]
    },
    {
        "term": "Systemd unit",
        "definition": "Описание сервиса/таймера/сокета в формате .ini. Управляется systemctl: start, stop, enable, status.",
        "related": ["systemd", "сервис"]
    },
    {
        "term": "Locale",
        "definition": "Языковые настройки: UTF-8, ru_RU.UTF-8. Определяют кодировку, формат даты, сортировку. Локаль C = английский.",
        "related": ["LANG", "кодировка"]
    },
    {
        "term": "Man-страница",
        "definition": "Встроенная справка по команде: man ls. Выход — клавиша q. Есть разделы: 1 (команды), 2 (syscall), 3 (библиотеки), 5 (форматы файлов).",
        "related": ["help", "документация"]
    }
]

# Читаем JSON
with open(JSON_PATH, 'r', encoding='utf-8') as f:
    data = json.load(f)

# Заменяем glossary
data['glossary'] = new_glossary

# Сохраняем обратно
with open(JSON_PATH, 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print(f'✅ Обновлено: {len(new_glossary)} терминов в glossary')
