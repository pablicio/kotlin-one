# Bancada do Kotlin One: Java 17 (o do jar de 2014) e o kotlinc da linha 2.4.
#   docker build -t kotlin-one .
#   docker run --rm -it -v "${PWD}:/projeto" kotlin-one bash
FROM eclipse-temurin:17-jdk
ARG KOTLIN=2.4.21
RUN apt-get update && apt-get install -y --no-install-recommends unzip curl \
 && curl -fsSL -o /tmp/k.zip \
    https://github.com/JetBrains/kotlin/releases/download/v${KOTLIN}/kotlin-compiler-${KOTLIN}.zip \
 && unzip -q /tmp/k.zip -d /opt && rm /tmp/k.zip \
 && rm -rf /var/lib/apt/lists/*
ENV K=/opt/kotlinc
ENV PATH="/opt/kotlinc/bin:${PATH}"
WORKDIR /projeto
