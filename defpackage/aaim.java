package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aaim implements tdg {
    public final Context a;
    public final aaiu b;
    public final afzc c;
    private final fdjx d;
    private final fcsu e;
    private final Boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aaim(Context context, fdjx fdjxVar, aaiu aaiuVar, afzc afzcVar, fcsu fcsuVar) {
        context.getClass();
        fdjxVar.getClass();
        aaiuVar.getClass();
        afzcVar.getClass();
        fcsuVar.getClass();
        this.a = context;
        this.d = fdjxVar;
        this.b = aaiuVar;
        this.c = afzcVar;
        this.e = fcsuVar;
        this.f = (Boolean) fcsuVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tdg
    public final fdvc a() {
        return egwx.a(new fdui(new aait(this.b, null)), this.d, new aaik(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tdg
    public final /* synthetic */ boolean b() {
        return this.f.booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        auvw.k(this.d, null, null, new aail(this, null), 3);
    }
}
