package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class ccqg extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ ccqh d;
    final /* synthetic */ ccep e;
    final /* synthetic */ MessageCoreData f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccqg(ccqh ccqhVar, ccep ccepVar, MessageCoreData messageCoreData, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = ccqhVar;
        this.e = ccepVar;
        this.f = messageCoreData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ccqg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0051, code lost:
    
        if (defpackage.cbyy.a(r2, (defpackage.ccep) r1, r4, r5, r6, r8) == r0) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        cbyz cbyzVar;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            ccqh ccqhVar = this.d;
            obj2 = this.e;
            MessageCoreData messageCoreData = this.f;
            cbyz cbyzVar2 = ccqhVar.a;
            this.a = cbyzVar2;
            this.b = obj2;
            this.c = 1;
            obj = ccqhVar.b.e(messageCoreData);
            if (obj != fcylVar) {
                cbyzVar = cbyzVar2;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        obj2 = this.b;
        Object obj3 = this.a;
        fctl.b(obj);
        cbyzVar = obj3;
        ccpl ccplVar = (ccpl) obj;
        String strA = this.f.A().a();
        strA.getClass();
        akim akimVar = akim.f;
        this.a = null;
        this.b = null;
        this.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ccqg(this.d, this.e, this.f, fcxyVar);
    }
}
