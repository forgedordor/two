package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvqw implements tdg {
    public final Context a;
    public final fcsu b;
    public final fcsu c;
    private final fcyh d;
    private final fdjx e;
    private final cvra f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvqw(Context context, fcyh fcyhVar, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, cvra cvraVar) {
        context.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.a = context;
        this.d = fcyhVar;
        this.e = fdjxVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.f = cvraVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tdg
    public final fdvc a() {
        cvra cvraVar = this.f;
        return egwx.a(fdqc.b(new fdua(cvraVar.b, cvraVar.a, new cvqz(cvraVar, null)), this.d), this.e, new cvqv(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tdg
    public final boolean b() {
        cczi ccziVar = cvqy.a;
        Object objE = ((cczi) cvqy.c.get()).e();
        objE.getClass();
        return ((Boolean) objE).booleanValue();
    }
}
