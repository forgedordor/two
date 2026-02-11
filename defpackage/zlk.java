package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zlk extends fcyz implements fdat {
    int a;
    final /* synthetic */ zlz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlk(zlz zlzVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = zlzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((zlk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
    
        if (defpackage.fdxs.c(r5, r4) == r0) goto L15;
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
        zlz zlzVar = this.b;
        this.a = 1;
        obj = fdtc.a(zlzVar.d, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        ResolvedRecipient resolvedRecipient = (ResolvedRecipient) fcva.Y((List) obj);
        if (resolvedRecipient != null) {
            zlz zlzVar2 = this.b;
            eiju eijuVarB = ((ajln) zlzVar2.f.b()).B(zlzVar2.e, resolvedRecipient, crvz.c);
            eijuVarB.getClass();
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new zlk(this.b, fcxyVar);
    }
}
