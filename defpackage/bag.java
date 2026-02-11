package defpackage;

import android.util.Size;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bag implements bkt, bnh {
    public final bli a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bag() {
        this(bli.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static bag a(bjq bjqVar) {
        return new bag(bli.b(bjqVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c()Lbni; */
    @Override // defpackage.bnh
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bko c() {
        return new bko(blo.f(this.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: e(Lbvc;)V */
    @Override // defpackage.bkt
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void e(bvc bvcVar) {
        this.a.c(bku.N, bvcVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azw
    public final bli f() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkt
    @Deprecated
    public final /* bridge */ /* synthetic */ void g(Size size) {
        this.a.c(bku.J, size);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkt
    public final /* bridge */ /* synthetic */ void h(int i) {
        this.a.c(bku.G, Integer.valueOf(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private bag(bli bliVar) {
        this.a = bliVar;
        Class cls = (Class) bliVar.n(brm.n, null);
        if (cls != null && !cls.equals(baj.class)) {
            throw new IllegalArgumentException(a.i(cls, this, "Invalid target class configuration for ", ": "));
        }
        bliVar.c(bni.y, bnk.IMAGE_ANALYSIS);
        bliVar.c(bni.n, baj.class);
        bjo bjoVar = bni.m;
        if (bliVar.n(bjoVar, null) == null) {
            bliVar.c(bjoVar, a.w(baj.class));
        }
    }
}
