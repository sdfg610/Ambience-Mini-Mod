package me.molybdenum.ambience_mini.engine.client.core.state;

import java.util.HashSet;
import java.util.function.Consumer;

public class VolumeState {
    private static float _masterVolume;
    private static float _musicVolume;
    private static float _recordVolume;

    private static final HashSet<Consumer<VolumeSource>> volumeChangedListeners = new HashSet<>();


    public static void init(float master, float music, float record) {
        _masterVolume = master;
        _musicVolume = music;
        _recordVolume = record;
    }


    public static float getMasterVolume() {
        return _masterVolume;
    }

    public static void setMasterVolume(float volume) {
        _masterVolume = volume;
        fireVolumeChanged(VolumeSource.MASTER);
    }


    public static float getMusicVolume() {
        return _musicVolume;
    }

    public static void setMusicVolume(float volume) {
        _musicVolume = volume;
        fireVolumeChanged(VolumeSource.MUSIC);
    }


    public static float getTrueRecordVolume() {
        return _masterVolume * _recordVolume;
    }

    public static void setRecordVolume(float volume) {
        _recordVolume = volume;
        fireVolumeChanged(VolumeSource.RECORD);
    }


    public static void registerVolumeListener(Consumer<VolumeSource> consumer) {
        volumeChangedListeners.add(consumer);
    }

    public static void unregisterVolumeListener(Consumer<VolumeSource> consumer) {
        volumeChangedListeners.remove(consumer);
    }

    private static void fireVolumeChanged(VolumeSource source) {
        volumeChangedListeners.forEach(listener -> listener.accept(source));
    }
}
