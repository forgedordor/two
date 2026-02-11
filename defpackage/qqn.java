package defpackage;

import java.util.Collections;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qqn extends qpv {
    private final Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qqn(qxc qxcVar) {
        this(qxcVar, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpv
    public final float a() {
        return 1.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpv
    public final Object e() {
        qxc qxcVar = this.d;
        Object obj = this.e;
        float f = this.c;
        return qxcVar.b(0.0f, 0.0f, obj, obj, f, f, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpv
    public final Object f(qxa qxaVar, float f) {
        return e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpv
    public final void i() {
        if (this.d != null) {
            super.i();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qpv
    public final void j(float f) {
        this.c = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public qqn(qxc qxcVar, Object obj) {
        super(Collections.EMPTY_LIST);
        this.d = qxcVar;
        this.e = obj;
    }
}
