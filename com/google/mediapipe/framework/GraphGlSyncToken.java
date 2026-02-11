package com.google.mediapipe.framework;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class GraphGlSyncToken implements GlSyncToken {
    private long a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GraphGlSyncToken(long j) {
        this.a = j;
    }

    private static native void nativeRelease(long j);

    private static native void nativeWaitOnCpu(long j);

    private static native void nativeWaitOnGpu(long j);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.mediapipe.framework.GlSyncToken
    public final long nativeToken() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.mediapipe.framework.GlSyncToken
    public final void release() {
        long j = this.a;
        if (j != 0) {
            nativeRelease(j);
            this.a = 0L;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.mediapipe.framework.GlSyncToken
    public final void waitOnCpu() {
        long j = this.a;
        if (j != 0) {
            nativeWaitOnCpu(j);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.mediapipe.framework.GlSyncToken
    public final void waitOnGpu() {
        long j = this.a;
        if (j != 0) {
            nativeWaitOnGpu(j);
        }
    }
}
