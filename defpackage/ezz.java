package defpackage;

import android.view.KeyEvent;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ezz implements ezu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015e  */
    @Override // defpackage.ezu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ezt a(KeyEvent keyEvent) {
        ezt eztVar;
        ezt eztVar2;
        if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
            long jB = iqj.b(keyEvent);
            if (iqg.a(jB, fax.i)) {
                eztVar = ezt.O;
            } else if (iqg.a(jB, fax.j)) {
                eztVar = ezt.P;
            } else if (iqg.a(jB, fax.k)) {
                eztVar = ezt.G;
            } else if (iqg.a(jB, fax.l)) {
                eztVar = ezt.H;
            }
        } else if (keyEvent.isAltPressed()) {
            long jB2 = iqj.b(keyEvent);
            eztVar = iqg.a(jB2, fax.i) ? ezt.i : iqg.a(jB2, fax.j) ? ezt.j : iqg.a(jB2, fax.k) ? ezt.o : iqg.a(jB2, fax.l) ? ezt.p : null;
        }
        if (eztVar != null) {
            return eztVar;
        }
        ezu ezuVar = ezy.a;
        if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
            long jB3 = iqj.b(keyEvent);
            if (iqg.a(jB3, fax.i)) {
                eztVar2 = ezt.I;
            } else if (iqg.a(jB3, fax.j)) {
                eztVar2 = ezt.J;
            } else if (iqg.a(jB3, fax.k)) {
                eztVar2 = ezt.L;
            } else if (iqg.a(jB3, fax.l)) {
                eztVar2 = ezt.K;
            }
        } else if (keyEvent.isCtrlPressed()) {
            long jB4 = iqj.b(keyEvent);
            eztVar2 = iqg.a(jB4, fax.i) ? ezt.d : iqg.a(jB4, fax.j) ? ezt.c : iqg.a(jB4, fax.k) ? ezt.f : iqg.a(jB4, fax.l) ? ezt.e : iqg.a(jB4, fax.c) ? ezt.t : iqg.a(jB4, fax.u) ? ezt.w : iqg.a(jB4, fax.t) ? ezt.v : iqg.a(jB4, fax.h) ? ezt.Q : null;
        } else if (keyEvent.isShiftPressed()) {
            long jB5 = iqj.b(keyEvent);
            if (iqg.a(jB5, fax.o)) {
                eztVar2 = ezt.M;
            } else if (iqg.a(jB5, fax.p)) {
                eztVar2 = ezt.N;
            }
        } else if (keyEvent.isAltPressed()) {
            long jB6 = iqj.b(keyEvent);
            if (iqg.a(jB6, fax.t)) {
                eztVar2 = ezt.x;
            } else if (iqg.a(jB6, fax.u)) {
                eztVar2 = ezt.y;
            }
        }
        if (eztVar2 != null) {
            return eztVar2;
        }
        ezu ezuVar2 = ((ezx) ezuVar).a;
        iqh iqhVar = new iqh(keyEvent);
        fdcb fdcbVar = (fdcb) ((ezv) ezuVar2).a;
        if (((Boolean) fdcbVar.a(iqhVar)).booleanValue() && keyEvent.isShiftPressed()) {
            if (iqg.a(iqj.b(keyEvent), fax.g)) {
                return ezt.U;
            }
            return null;
        }
        if (((Boolean) fdcbVar.a(new iqh(keyEvent))).booleanValue()) {
            long jB7 = iqj.b(keyEvent);
            if (iqg.a(jB7, fax.b) || iqg.a(jB7, fax.q)) {
                return ezt.q;
            }
            if (iqg.a(jB7, fax.d)) {
                return ezt.r;
            }
            if (iqg.a(jB7, fax.f)) {
                return ezt.s;
            }
            if (iqg.a(jB7, fax.a)) {
                return ezt.z;
            }
            if (iqg.a(jB7, fax.e)) {
                return ezt.U;
            }
            if (iqg.a(jB7, fax.g)) {
                return ezt.T;
            }
            return null;
        }
        if (keyEvent.isCtrlPressed()) {
            return null;
        }
        if (keyEvent.isShiftPressed()) {
            long jB8 = iqj.b(keyEvent);
            if (iqg.a(jB8, fax.i)) {
                return ezt.A;
            }
            if (iqg.a(jB8, fax.j)) {
                return ezt.B;
            }
            if (iqg.a(jB8, fax.k)) {
                return ezt.C;
            }
            if (iqg.a(jB8, fax.l)) {
                return ezt.D;
            }
            if (iqg.a(jB8, fax.m)) {
                return ezt.E;
            }
            if (iqg.a(jB8, fax.n)) {
                return ezt.F;
            }
            if (iqg.a(jB8, fax.o)) {
                return ezt.M;
            }
            if (iqg.a(jB8, fax.p)) {
                return ezt.N;
            }
            if (iqg.a(jB8, fax.q)) {
                return ezt.r;
            }
            return null;
        }
        long jB9 = iqj.b(keyEvent);
        if (iqg.a(jB9, fax.i)) {
            return ezt.a;
        }
        if (iqg.a(jB9, fax.j)) {
            return ezt.b;
        }
        if (iqg.a(jB9, fax.k)) {
            return ezt.k;
        }
        if (iqg.a(jB9, fax.l)) {
            return ezt.l;
        }
        if (iqg.a(jB9, fax.m)) {
            return ezt.m;
        }
        if (iqg.a(jB9, fax.n)) {
            return ezt.n;
        }
        if (iqg.a(jB9, fax.o)) {
            return ezt.g;
        }
        if (iqg.a(jB9, fax.p)) {
            return ezt.h;
        }
        if (iqg.a(jB9, fax.r) || iqg.a(jB9, fax.s)) {
            return ezt.R;
        }
        if (iqg.a(jB9, fax.t)) {
            return ezt.t;
        }
        if (iqg.a(jB9, fax.u)) {
            return ezt.u;
        }
        if (iqg.a(jB9, fax.v)) {
            return ezt.r;
        }
        if (iqg.a(jB9, fax.w)) {
            return ezt.s;
        }
        if (iqg.a(jB9, fax.x)) {
            return ezt.q;
        }
        if (iqg.a(jB9, fax.y)) {
            return ezt.S;
        }
        return null;
    }
}
