package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public enum rtf {
    RUNNING(false),
    PAUSED(false),
    CLEARED(false),
    SUCCESS(true),
    FAILED(true);

    public final boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    rtf(boolean z) {
        this.f = z;
    }
}
