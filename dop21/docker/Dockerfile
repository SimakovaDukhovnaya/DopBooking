# Используем официальный образ OpenJDK 21
FROM openjdk:21-jdk

# Устанавливаем утилиты wget, unzip и прочие необходимые пакеты
RUN apt-get update && apt-get install -y \
    wget \
    unzip \
    xvfb \
    libxi6 \
    libgconf-2-4 \
    curl \
    gnupg \
    && rm -rf /var/lib/apt/lists/*

# Устанавливаем Google Chrome
RUN wget https://dl.google.com/linux/direct/google-chrome-stable_current_amd64.deb \
    && apt install -y ./google-chrome-stable_current_amd64.deb \
    && rm google-chrome-stable_current_amd64.deb

# Создаем рабочую папку внутри контейнера
WORKDIR /app

# Копируем весь проект в контейнер
COPY . /app

# Устанавливаем Gradle Wrapper, если он есть
RUN ./gradlew --version

# По умолчанию контейнер будет открывать bash
CMD ["bash"]
