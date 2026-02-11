package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class tkj extends fcyz implements fdat {
    int a;
    final /* synthetic */ tkk b;
    final /* synthetic */ cpkh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkj(tkk tkkVar, cpkh cpkhVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = tkkVar;
        this.c = cpkhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((tkj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        if (r6.a(r2, null, r1, null, r5) == r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        alqm alqmVarG;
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
        tkk tkkVar = this.b;
        cpkh cpkhVar2 = this.c;
        ResolvedRecipient resolvedRecipient = cpkhVar2.f;
        alqj alqjVarG = (resolvedRecipient == null || (alqmVarG = resolvedRecipient.g()) == null) ? null : alqmVarG.G(true);
        tiy tiyVar = tkkVar.e;
        Boolean bool = cpkhVar2.b;
        String strValueOf = String.valueOf(alqjVarG);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new tkj(this.b, this.c, fcxyVar);
    }
}
