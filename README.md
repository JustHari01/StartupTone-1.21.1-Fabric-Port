# Startup Tone (UNOFFICIAL)

Client-only Fabric 1.21.1 port of [StartupToneFabric by KSmc_brigade](https://github.com/yiyuyan/StartupToneFabric/tree/de8990eb3cf2cc89fc61552f0b77e5d391ec0d6a). Original code licensed under MIT.

A short notification plays once when the title screen or accessibility onboarding opens. This port uses a newly synthesized notification sound. No Windows audio is included.

To customize it, close Minecraft and replace config/st-sound.wav with a short PCM WAV. The mod leaves an existing file alone. Java Sound uses your default audio device, independently of Minecraft volume controls. Playback runs on a separate thread and releases the clip on completion. A missing device or unreadable audio is logged without preventing startup.

Install on the client with Fabric Loader 0.16.14 or later and Java 21. Build with Gradle 8.14.3 and JDK 21 using `gradle build`. The remapped JAR is in build/libs.

AI tools assisted with porting, sound design, testing and documentation.
