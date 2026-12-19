package io.github.mammut53.more_babies.legacy;

public interface BabyHeadState {
    // The complete model is already at half scale. Bring the head up to 3/4 adult size.
    float HEAD_SCALE = 1.5F;

    void more_babies$setLargeHead(boolean large);
    boolean more_babies$hasLargeHead();
}
