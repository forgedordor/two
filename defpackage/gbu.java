package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gbu implements fdau {
    final /* synthetic */ dew a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public gbu(dew dewVar) {
        this.a = dewVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        dhe dheVar = (dhe) obj;
        hml hmlVar = (hml) obj2;
        ((Number) obj3).intValue();
        hmlVar.v(1780794470);
        Object objA = dheVar.a();
        jue jueVar = jue.b;
        Object dggVar = (objA != jueVar && dheVar.b() == jueVar) ? new dgg(100) : this.a;
        hmlVar.o();
        return dggVar;
    }
}
