package defpackage;

/* compiled from: PG */
@fcsv
/* loaded from: classes.dex */
public abstract class pdn extends pfn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pdn(pex pexVar) {
        super(pexVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Object obj) {
        pkl pklVarD = d();
        try {
            b(pklVarD, obj);
            pklVarD.a.executeInsert();
        } finally {
            f(pklVarD);
        }
    }

    protected abstract void b(pkl pklVar, Object obj);
}
