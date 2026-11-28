package me.molybdenum.ambience_mini.engine.client.core.music.player;

import me.molybdenum.ambience_mini.engine.shared.core.music.Music;

public interface Channel extends PlayState
{
    // State
    Music music();

    boolean isPlaying();
    boolean isPaused();
    boolean isStopped();
    boolean isInitialized();

    // Control
    void setVolume(float volume);
    void resume(int fadeTimeMillis);
    void pause(int fadeTimeMillis);
    void stopAndClose(int fadeTimeMillis);

    // Buffering
    void initBuffers();

    void updateBuffers();
}
