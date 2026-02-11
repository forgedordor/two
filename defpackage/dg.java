package defpackage;

import android.transition.Transition;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dg extends ct {
    public final Object b;
    public final boolean c;
    public final Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dg(hi hiVar, boolean z, boolean z2) {
        Object objW;
        dv dvVar;
        Object obj;
        super(hiVar);
        hiVar.getClass();
        boolean z3 = false;
        Object obj2 = null;
        if (hiVar.h == 2) {
            if (z) {
                ea eaVar = hiVar.a;
                dv dvVar2 = eaVar.T;
                if (dvVar2 == null) {
                    objW = null;
                } else {
                    objW = dvVar2.l;
                    if (objW == ea.f) {
                        objW = eaVar.W();
                    }
                }
                z3 = true;
            } else {
                objW = hiVar.a.V();
            }
        } else if (z) {
            ea eaVar2 = hiVar.a;
            dv dvVar3 = eaVar2.T;
            if (dvVar3 != null) {
                objW = dvVar3.j;
                if (objW == ea.f) {
                    objW = eaVar2.V();
                }
            }
            z3 = true;
        } else {
            objW = hiVar.a.W();
        }
        this.b = objW;
        this.c = true;
        if (z2 && z3 && (dvVar = hiVar.a.T) != null && (obj = dvVar.m) != ea.f) {
            obj2 = obj;
        }
        this.d = obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final gp d(Object obj) {
        if (obj == null) {
            return null;
        }
        gp gpVar = gh.a;
        if (obj instanceof Transition) {
            return gpVar;
        }
        gp gpVar2 = gh.b;
        if (gpVar2 != null && gpVar2.l(obj)) {
            return gpVar2;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.a.a + " is not a valid framework Transition or AndroidX Transition");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final gp a() {
        Object obj = this.d;
        Object obj2 = this.b;
        gp gpVarD = d(obj2);
        gp gpVarD2 = d(obj);
        if (gpVarD == null || gpVarD2 == null || gpVarD == gpVarD2) {
            return gpVarD == null ? gpVarD2 : gpVarD;
        }
        throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.a.a + " returned Transition " + obj2 + " which uses a different Transition  type than its shared element transition " + obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return this.d != null;
    }
}
