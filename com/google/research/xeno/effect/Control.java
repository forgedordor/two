package com.google.research.xeno.effect;

import android.util.Pair;
import com.google.mediapipe.framework.GraphGlSyncToken;
import com.google.mediapipe.framework.TextureReleaseCallback;
import defpackage.exji;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class Control {
    public final FloatSetting a;

    /* compiled from: PG */
    public static class BoolSetting extends exji {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private BoolSetting(long j) {
        }
    }

    /* compiled from: PG */
    public static class ColorSetting {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private ColorSetting(long j) {
        }
    }

    /* compiled from: PG */
    public static class DoubleSetting extends exji {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private DoubleSetting(long j) {
            Control.nativeGetDoubleRange(j);
        }
    }

    /* compiled from: PG */
    public static class FloatSetting extends exji {
        public final long b;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private FloatSetting(long j) {
            this.b = j;
            Control.nativeGetFloatRange(j);
        }
    }

    /* compiled from: PG */
    public static class GpuBufferSetting {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private GpuBufferSetting(long j) {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private static void releaseWithSyncToken(long j, TextureReleaseCallback textureReleaseCallback) {
            textureReleaseCallback.release(new GraphGlSyncToken(j));
        }
    }

    /* compiled from: PG */
    public static class IntSetting extends exji {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private IntSetting(long j) {
            Control.nativeGetIntRange(j);
        }
    }

    /* compiled from: PG */
    public static class RuntimeOptionsSetting {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private RuntimeOptionsSetting(long j) {
        }
    }

    /* compiled from: PG */
    public static class StringSetting extends exji {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private StringSetting(long j) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private Control(BoolSetting boolSetting, FloatSetting floatSetting, GpuBufferSetting gpuBufferSetting, IntSetting intSetting, RuntimeOptionsSetting runtimeOptionsSetting, StringSetting stringSetting, ColorSetting colorSetting, DoubleSetting doubleSetting) {
        this.a = floatSetting;
    }

    public static native Pair<Double, Double> nativeGetDoubleRange(long j);

    public static native Pair<Float, Float> nativeGetFloatRange(long j);

    public static native float nativeGetFloatValue(long j);

    public static native Pair<Integer, Integer> nativeGetIntRange(long j);

    public static native void nativeSetFloatValue(long j, float f);
}
