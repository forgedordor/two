package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class afqp implements fdpm {
    final /* synthetic */ afrd a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afqp(afrd afrdVar) {
        this.a = afrdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        dnih dnihVar = this.a.h.f;
        String str = (String) obj;
        if (!fdbq.f(str, dnihVar.b(false))) {
            if (str == null) {
                dnihVar.e();
            } else {
                dnihVar.k(str);
            }
        }
        return fctx.a;
    }
}
