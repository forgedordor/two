package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class acbp extends ecdl implements eyhy {
    private eyhn o;
    private volatile eyhb p;
    private final Object q = new Object();
    public boolean n = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acbp() {
        x(new acbo(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method ecdl.B()V */
    protected eyhb B() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: ba()Leyhx; */
    /* JADX DEBUG: Possible override for method ecdl.C()V */
    @Override // defpackage.eyhy
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final eyhb ba() {
        if (this.p == null) {
            synchronized (this.q) {
                if (this.p == null) {
                    this.p = B();
                }
            }
        }
        return this.p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, defpackage.luv
    public final lxk R() {
        return eygu.a(this, super.R());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyhx
    public final Object bb() {
        return ba().bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, defpackage.eg, defpackage.abi, defpackage.hl, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getApplication() instanceof eyhx) {
            eyhn eyhnVarC = ba().c();
            this.o = eyhnVarC;
            if (eyhnVarC.b()) {
                this.o.a = T();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdl, defpackage.iy, defpackage.eg, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        eyhn eyhnVar = this.o;
        if (eyhnVar != null) {
            eyhnVar.a();
        }
    }
}
