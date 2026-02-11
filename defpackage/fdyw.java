package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fdyw {
    public final fdhz e;
    public final fdhz f;
    public final fdhz g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdyw() {
        fdia fdiaVar = fdia.a;
        this.e = new fdhz(this, fdiaVar);
        this.f = new fdhz(this, fdiaVar);
        this.g = new fdhz(null, fdiaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object f() {
        return this.e.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0018, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        if (r4.e.d(r3, ((defpackage.fdzc) r5).a) == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fdyw g() {
        while (true) {
            fdhz fdhzVar = this.f;
            fdyw fdywVar = (fdyw) fdhzVar.a;
            fdyw fdywVar2 = fdywVar;
            while (true) {
                fdyw fdywVar3 = null;
                while (true) {
                    Object obj = fdywVar2.e.a;
                    if (obj == this) {
                        if (fdywVar == fdywVar2 || fdhzVar.d(fdywVar, fdywVar2)) {
                            break;
                        }
                    } else {
                        if (hB()) {
                            return null;
                        }
                        if (!(obj instanceof fdzc)) {
                            obj.getClass();
                            fdywVar3 = fdywVar2;
                            fdywVar2 = (fdyw) obj;
                        } else {
                            if (fdywVar3 != null) {
                                break;
                            }
                            fdywVar2 = (fdyw) fdywVar2.f.a;
                        }
                    }
                }
                fdywVar2 = fdywVar3;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdyw h() {
        Object objF = f();
        fdzc fdzcVar = objF instanceof fdzc ? (fdzc) objF : null;
        if (fdzcVar != null) {
            return fdzcVar.a;
        }
        objF.getClass();
        return (fdyw) objF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean hB() {
        return f() instanceof fdzc;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:5:0x000c */
    public final fdyw i() {
        fdyw fdywVarG = g();
        if (fdywVarG != null) {
            return fdywVarG;
        }
        Object obj = this.f.a;
        while (true) {
            fdyw fdywVar = (fdyw) obj;
            if (!fdywVar.hB()) {
                return fdywVar;
            }
            obj = fdywVar.f.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(int i) {
        l(new fdyt(i), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(fdyw fdywVar) {
        fdhz fdhzVar;
        fdyw fdywVar2;
        do {
            fdhzVar = fdywVar.f;
            fdywVar2 = (fdyw) fdhzVar.a;
            if (f() != fdywVar) {
                return;
            }
        } while (!fdhzVar.d(fdywVar2, this));
        if (hB()) {
            fdywVar.g();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l(fdyw fdywVar, int i) {
        fdyw fdywVarI;
        do {
            fdywVarI = i();
            if (fdywVarI instanceof fdyt) {
                return (((fdyt) fdywVarI).a & i) == 0 && fdywVarI.l(fdywVar, i);
            }
            fdywVar.f.b(fdywVarI);
            fdywVar.e.b(this);
        } while (!fdywVarI.e.d(this, fdywVar));
        fdywVar.k(this);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        return new fdca(this) { // from class: fdyv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdca, defpackage.fdee
            public final Object a() {
                return fdkc.a(this.g);
            }
        } + "@" + fdkc.b(this);
    }
}
