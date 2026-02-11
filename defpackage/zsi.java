package defpackage;

import com.google.android.apps.messaging.shared.conversation.draft.ComposeRowState;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zsi extends fcyz implements fdat {
    int a;
    final /* synthetic */ ztv b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ aaab e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zsi(ztv ztvVar, String str, String str2, aaab aaabVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ztvVar;
        this.c = str;
        this.d = str2;
        this.e = aaabVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((zsi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003d, code lost:
    
        if (r1.i(r6, r2, r3, r5) == r0) goto L13;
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
        eiju eijuVarB = this.b.h.h().b();
        eijuVarB.getClass();
        this.a = 1;
        obj = fdxs.c(eijuVarB, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        aoer aoerVarH = ((ajlk) obj).h();
        ztv ztvVar = this.b;
        String str = this.c;
        ComposeRowState composeRowStateO = ztv.o(this.d, this.e);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new zsi(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
