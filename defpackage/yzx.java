package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class yzx extends fcyz implements fdat {
    int a;
    final /* synthetic */ zaa b;
    final /* synthetic */ MessageId c;
    final /* synthetic */ agau d;
    final /* synthetic */ boolean e;
    final /* synthetic */ fduf f;
    final /* synthetic */ Long g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yzx(zaa zaaVar, MessageId messageId, agau agauVar, boolean z, fduf fdufVar, Long l, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = zaaVar;
        this.c = messageId;
        this.d = agauVar;
        this.e = z;
        this.f = fdufVar;
        this.g = l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((yzx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0059, code lost:
    
        if (r1.e((defpackage.adh) r8, r2, r6, r7) == r0) goto L13;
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
        zaa zaaVar = this.b;
        lwn lwnVar = zaaVar.k;
        lwnVar.d("has_pending_emotify_result", true);
        lwnVar.d("emotify_result_message_id", this.c);
        afzc afzcVar = (afzc) zaaVar.h.b();
        agau agauVar = this.d;
        this.a = 1;
        obj = afzcVar.f(agauVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        final zaa zaaVar2 = this.b;
        lwn lwnVar2 = zaaVar2.k;
        lwnVar2.d("has_pending_emotify_result", false);
        lwnVar2.d("emotify_result_message_id", null);
        MessageId messageId = this.c;
        final boolean z = this.e;
        final fduf fdufVar = this.f;
        final Long l = this.g;
        fdae fdaeVar = new fdae() { // from class: yzw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                zaa zaaVar3 = zaaVar2;
                if (z) {
                    zaaVar3.h();
                } else {
                    zaaVar3.g(fdufVar, false, l);
                    zaaVar3.e.b();
                }
                return fctx.a;
            }
        };
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new yzx(this.b, this.c, this.d, this.e, this.f, this.g, fcxyVar);
    }
}
