package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kgg implements kgj {
    public hsf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kgg() {
        this.a = lpz.h() ? a() : null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final hsf a() {
        lpz lpzVarC = lpz.c();
        if (lpzVarC.b() == 1) {
            return new kgl(true);
        }
        hpl hplVar = new hpl(false, hsi.a);
        lpzVarC.f(new kgf(hplVar, this));
        return hplVar;
    }
}
