package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abuc implements ehsn {
    public final Context a;
    public final fdjx b;
    public final fcsu c;
    public final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abuc(Context context, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar2.getClass();
        this.a = context;
        this.b = fdjxVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehsn
    public final ehsl b(ehsm ehsmVar) {
        return new abub(this, ehsmVar);
    }
}
