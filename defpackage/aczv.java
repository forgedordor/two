package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aczv implements anpj {
    public final aofc a;
    public final ejxr b;
    private final fdjx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aczv(fdjx fdjxVar, aofc aofcVar) {
        fdjxVar.getClass();
        aofcVar.getClass();
        this.c = fdjxVar;
        this.a = aofcVar;
        ejxr ejxrVarA = ejxx.a(new ejxr() { // from class: aczt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.a.d();
            }
        });
        ejxrVarA.getClass();
        this.b = ejxrVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(anpi anpiVar) {
        cquc cqucVarA = ((anpj) this.b.get()).a(anpiVar);
        cqucVarA.getClass();
        return cqucVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final eiju b() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new aczu(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final /* bridge */ /* synthetic */ Object c() {
        throw new UnsupportedOperationException();
    }
}
