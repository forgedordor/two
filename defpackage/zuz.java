package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zuz extends fcyz implements fdat {
    int a;
    final /* synthetic */ zvc b;
    final /* synthetic */ MessageId c;
    final /* synthetic */ agau d;
    final /* synthetic */ fdae e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zuz(zvc zvcVar, MessageId messageId, agau agauVar, fdae fdaeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = zvcVar;
        this.c = messageId;
        this.d = agauVar;
        this.e = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((zuz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0050, code lost:
    
        if (r1.b((defpackage.adh) r7, r2, r3, r6) == r0) goto L13;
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
        zvc zvcVar = this.b;
        lwn lwnVar = zvcVar.e;
        lwnVar.d("has_pending_emotify_result", true);
        lwnVar.d("emotify_result_message_id", this.c);
        afzc afzcVar = (afzc) zvcVar.c.b();
        agau agauVar = this.d;
        this.a = 1;
        obj = afzcVar.f(agauVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        zvc zvcVar2 = this.b;
        lwn lwnVar2 = zvcVar2.e;
        lwnVar2.d("has_pending_emotify_result", false);
        lwnVar2.d("emotify_result_message_id", null);
        MessageId messageId = this.c;
        fdae fdaeVar = this.e;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new zuz(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
