package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public enum cedo {
    CACHE_ALLOWED(true, true),
    FORCE_REFRESH(false, true),
    REFRESH_WITHOUT_REREGISTER(false, false);

    public final boolean d;
    public final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    cedo(boolean z, boolean z2) {
        this.d = z;
        this.e = z2;
    }
}
