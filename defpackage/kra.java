package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kra implements kqz {
    final float a;
    float b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kra(float f, float f2) {
        this.a = f2;
        this.b = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kqz
    public final float a() {
        float f = this.b + this.a;
        this.b = f;
        return f;
    }
}
