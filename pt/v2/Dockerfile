FROM eclipse-temurin:21-jdk

RUN apt-get update \
 && DEBIAN_FRONTEND=noninteractive apt-get install -y \
    --no-install-recommends \
    curl unzip xvfb xdotool imagemagick \
    fonts-noto-core libgl1 libxrender1 libxtst6 libxi6 \
 && rm -rf /var/lib/apt/lists/*

ARG GRADLE=9.9.1
ARG GURL=https://services.gradle.org/distributions
RUN curl -fsSL -o /tmp/g.zip $GURL/gradle-$GRADLE-bin.zip \
 && unzip -q /tmp/g.zip -d /opt && rm /tmp/g.zip \
 && ln -s /opt/gradle-$GRADLE/bin/gradle /usr/local/bin/gradle

ENV ANDROID_HOME=/opt/android-sdk
ENV PATH=$ANDROID_HOME/cmdline-tools/latest/bin:$PATH
ARG TOOLS=commandlinetools-linux-16111833_latest.zip
RUN mkdir -p $ANDROID_HOME/cmdline-tools \
 && curl -fsSL -o /tmp/t.zip \
    https://dl.google.com/android/repository/$TOOLS \
 && unzip -q /tmp/t.zip -d $ANDROID_HOME/cmdline-tools \
 && mv $ANDROID_HOME/cmdline-tools/cmdline-tools \
    $ANDROID_HOME/cmdline-tools/latest \
 && rm /tmp/t.zip \
 && yes | sdkmanager --licenses > /dev/null \
 && sdkmanager "platforms;android-37.0" \
    "build-tools;36.0.0" "platform-tools" > /dev/null

WORKDIR /projeto
