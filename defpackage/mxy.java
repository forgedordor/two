package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mxy extends Exception {
    public final int a;
    public final boolean b;
    public final mau c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mxy(int i, mau mauVar, boolean z) {
        super(a.g(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = mauVar;
    }
}
