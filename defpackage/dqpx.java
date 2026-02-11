package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class dqpx implements Supplier {
    public final /* synthetic */ dqqf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [dqqf.cQ():dqpd, dqqf.cS():dqpd, dqqf.cT():dqpd, dqqf.cU():dqpd, dqqf.cX():ekgb] */
    public /* synthetic */ dqpx(dqqf dqqfVar) {
        this.a = dqqfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        return this.a.b();
    }
}
