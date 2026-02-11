package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fcp implements dyb {
    private final /* synthetic */ dyb a;
    private final hsf b;
    private final hsf c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcp(dyb dybVar, final fcu fcuVar) {
        this.a = dybVar;
        fdae fdaeVar = new fdae() { // from class: fcn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                fcu fcuVar2 = fcuVar;
                return Boolean.valueOf(fcuVar2.b() < fcuVar2.a());
            }
        };
        hxn hxnVar = hrp.a;
        this.b = new hnt(fdaeVar, null);
        this.c = new hnt(new fdae() { // from class: fco
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Boolean.valueOf(fcuVar.b() > 0.0f);
            }
        }, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyb
    public final float a(float f) {
        return this.a.a(f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyb
    public final Object e(dod dodVar, fdat fdatVar, fcxy fcxyVar) {
        return this.a.e(dodVar, fdatVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyb
    public final boolean g() {
        return ((Boolean) this.c.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyb
    public final boolean h() {
        return ((Boolean) this.b.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyb
    public final boolean i() {
        return this.a.i();
    }
}
