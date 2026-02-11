package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zcd implements zce {
    private final cqmb a;
    private final apsy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zcd(cqmb cqmbVar, apsy apsyVar) {
        cqmbVar.getClass();
        this.a = cqmbVar;
        this.b = apsyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a4  */
    @Override // defpackage.zce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dkpc a(ajlt ajltVar) {
        int i;
        ajltVar.getClass();
        amvr amvrVarG = ajltVar.g();
        if (ykm.x(ajltVar)) {
            return null;
        }
        boolean z = amvrVarG instanceof amwm;
        if (z && ykm.u(ajltVar)) {
            return null;
        }
        boolean zX = ajltVar.x();
        int i2 = 4;
        if (ykm.u(ajltVar)) {
            i = 3;
        } else if (ykm.w(ajltVar)) {
            i = 4;
        } else if (ykm.o(ajltVar)) {
            i = 1;
        } else {
            if (!ykm.r(ajltVar) || (ajltVar instanceof ajmy)) {
                return null;
            }
            ajmc ajmcVarD = ajltVar.d();
            ajmcVarD.getClass();
            if (((ajmr) ajmcVarD).a() != ajlq.SEEN) {
                return null;
            }
            i = 2;
        }
        if (amvrVarG instanceof amwf) {
            String strC = ((amwf) amvrVarG).c();
            strC.getClass();
            cqmb cqmbVar = this.a;
            if (!cqmbVar.f() || strC.length() <= 0 || !cqmbVar.g(strC) || ajltVar.e() != null) {
                if ((amvrVarG instanceof amvp) || (amvrVarG instanceof amwb) || (amvrVarG instanceof uin)) {
                    i2 = 2;
                } else if (z || (amvrVarG instanceof ytn)) {
                    i2 = 1;
                } else if (!(amvrVarG instanceof amsy) || (((amsy) amvrVarG).g().b & 1) == 0) {
                    i2 = 3;
                }
            }
        }
        return new dkpc(i, i2, zX, ((eoth) ((aoyy) this.b).a.b()).a("bugle.enable_read_receipt_animations"));
    }
}
