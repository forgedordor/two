package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final /* synthetic */ class ejk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void a(eio eioVar, final Object obj, fdau fdauVar, int i) {
        if (1 == (i & 1)) {
            obj = null;
        }
        eioVar.a.b(1, new eik(obj != null ? new fdap() { // from class: eil
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                ((Integer) obj2).intValue();
                return obj;
            }
        } : null, new fdap() { // from class: eim
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                ((Integer) obj2).intValue();
                return null;
            }
        }, new hxd(-857469575, true, new ein(fdauVar))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void b(eio eioVar, int i, fdap fdapVar, fdav fdavVar, int i2) {
        if ((i2 & 2) != 0) {
            fdapVar = null;
        }
        eioVar.a(i, fdapVar, ejl.a, fdavVar);
    }
}
