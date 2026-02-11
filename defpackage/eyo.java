package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class eyo implements fdpm {
    final /* synthetic */ faj a;
    final /* synthetic */ key b;
    final /* synthetic */ fmx c;
    final /* synthetic */ kdy d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eyo(faj fajVar, key keyVar, fmx fmxVar, kdy kdyVar) {
        this.a = fajVar;
        this.b = keyVar;
        this.c = fmxVar;
        this.d = kdyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        if (((Boolean) obj).booleanValue()) {
            faj fajVar = this.a;
            if (fajVar.p()) {
                key keyVar = this.b;
                fmx fmxVar = this.c;
                ezh.f(keyVar, fajVar, fmxVar.f(), this.d, fmxVar.b);
            } else {
                ezh.d(this.a);
            }
        }
        return fctx.a;
    }
}
