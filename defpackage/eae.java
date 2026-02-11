package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class eae {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int a(kio kioVar, float f) {
        if (Math.abs(f) < kioVar.en(400.0f)) {
            return 0;
        }
        return f > 0.0f ? 1 : 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int b(eja ejaVar) {
        return (int) (ejaVar.h() == dwm.a ? ejaVar.g() & 4294967295L : ejaVar.g() >> 32);
    }
}
