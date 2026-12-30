package cn.ksmcbrigade.stf;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.sound.sampled.*;
import java.io.*;
import java.nio.file.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class StartupToneFabric implements ClientModInitializer {
    private static final Logger LOG = LoggerFactory.getLogger("stf");
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("st-sound.wav");
    private static final AtomicBoolean attempted = new AtomicBoolean();

    @Override public void onInitializeClient() {
        try {
            Files.createDirectories(FILE.getParent());
            if (Files.notExists(FILE)) {
                try (InputStream in = StartupToneFabric.class.getResourceAsStream("/assets/stf/sound.wav")) {
                    if (in == null) throw new IOException("Missing default tone");
                    Files.copy(in, FILE);
                }
            }
        } catch (IOException | SecurityException e) {
            LOG.warn("Cannot install default tone", e);
        }
    }

    public static void playOnce() {
        if (!attempted.compareAndSet(false, true)) return;
        LOG.info("Startup Tone requested");
        Thread.ofPlatform().daemon().name("Startup Tone").start(() -> {
            Clip clip = null;
            try (AudioInputStream sound = AudioSystem.getAudioInputStream(FILE.toFile())) {
                clip = AudioSystem.getClip();
                Clip player = clip;
                player.addLineListener(event -> {
                    if (event.getType() == LineEvent.Type.STOP) player.close();
                });
                player.open(sound);
                player.start();
                LOG.info("Startup Tone playback started");
            } catch (Exception e) {
                if (clip != null) clip.close();
                LOG.warn("Cannot play config/st-sound.wav. Use a PCM WAV and an available audio device.", e);
            }
        });
    }
}
