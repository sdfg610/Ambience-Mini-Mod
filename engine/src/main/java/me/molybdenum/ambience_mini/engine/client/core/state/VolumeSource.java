package me.molybdenum.ambience_mini.engine.client.core.state;

public enum VolumeSource {
    MASTER(true),
    MUSIC(true),
    RECORD(false)

    ;

    private final boolean affectsMusic;


    VolumeSource(boolean affectsMusic) {
        this.affectsMusic = affectsMusic;
    }


    public boolean affectsMusic() {
        return affectsMusic;
    }
}
