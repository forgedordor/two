package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class tkt extends fcyz implements fdat {
    int a;
    final /* synthetic */ tku b;
    final /* synthetic */ cpkh c;
    final /* synthetic */ ResolvedRecipient d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkt(tku tkuVar, cpkh cpkhVar, ResolvedRecipient resolvedRecipient, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = tkuVar;
        this.c = cpkhVar;
        this.d = resolvedRecipient;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((tkt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
    
        if (r8.g.a(r2, (java.lang.Boolean) r1.a, (java.lang.Boolean) r4, null, r7) == r0) goto L22;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        cpjw cpjwVar = (cpjw) this.b.d.b();
        cpkh cpkhVar = this.c;
        this.a = 1;
        if (cpjwVar.c(cpkhVar, this) != fcylVar) {
        }
        return fcylVar;
        cpkh cpkhVar2 = this.c;
        Boolean bool = cpkhVar2.b;
        bool.getClass();
        Boolean bool2 = cpkhVar2.a;
        boolean zBooleanValue = bool.booleanValue();
        fcti fctiVar = (fdbq.f(bool2, false) && zBooleanValue) ? new fcti(bool2, null) : (!fdbq.f(bool2, false) || zBooleanValue) ? new fcti(null, bool) : new fcti(bool2, false);
        tku tkuVar = this.b;
        ResolvedRecipient resolvedRecipient = this.d;
        Object obj2 = fctiVar.b;
        String string = resolvedRecipient.g().G(true).toString();
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new tkt(this.b, this.c, this.d, fcxyVar);
    }
}
