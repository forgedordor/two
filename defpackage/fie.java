package defpackage;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fie implements fjz {
    private final ctq a;
    private final List b;
    private final int c;
    private final int d;
    private final boolean e;
    private final fil f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fie(ctq ctqVar, List list, int i, int i2, boolean z, fil filVar) {
        this.a = ctqVar;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = filVar;
        if (list.size() > 1) {
            return;
        }
        ebs.d("MultiSelectionLayout requires an infoList size greater than 1, was " + list.size() + '.');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void n(cun cunVar, fil filVar, fij fijVar, int i, int i2) {
        fil filVarC = filVar.c ? fijVar.c(i2, i) : fijVar.c(i, i2);
        if (i > i2) {
            Objects.toString(filVarC);
            ebs.d("minOffset should be less than or equal to maxOffset: ".concat(filVarC.toString()));
        }
        cunVar.g(fijVar.a, filVarC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int p(long j) {
        try {
            return this.a.b(j);
        } catch (NoSuchElementException e) {
            throw new IllegalStateException(a.u(j, "Invalid selectableId: "), e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    private final int q(int i, boolean z) {
        int iO = o() - 1;
        int i2 = z;
        if (iO != 1) {
            i2 = (iO == 2 || z == 0) ? 1 : 0;
        }
        return (i - (i2 ^ 1)) / 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final int a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final int b() {
        return this.b.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final int c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    @Override // defpackage.fjz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ctu d(final fil filVar) {
        fik fikVar = filVar.a;
        fik fikVar2 = filVar.b;
        long j = fikVar.b;
        if (j == fikVar2.b) {
            if (filVar.c) {
                if (fikVar.a < fikVar2.a) {
                    Objects.toString(filVar);
                    ebs.d("unexpectedly miss-crossed selection: ".concat(filVar.toString()));
                }
            } else {
                if (fikVar.a > fikVar2.a) {
                }
            }
            return ctv.b(j, filVar);
        }
        int i = ctv.a;
        final cun cunVar = new cun((byte[]) null);
        boolean z = filVar.c;
        n(cunVar, filVar, g(), (true != z ? fikVar : fikVar2).a, g().a());
        k(new fdap() { // from class: fid
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                fij fijVar = (fij) obj;
                fie.n(cunVar, filVar, fijVar, 0, fijVar.a());
                return fctx.a;
            }
        });
        if (true != z) {
            fikVar = fikVar2;
        }
        n(cunVar, filVar, h(), 0, fikVar.a);
        return cunVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final fij e() {
        return this.e ? i() : f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final fij f() {
        return (fij) this.b.get(q(this.d, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final fij g() {
        return o() == 1 ? f() : i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fij h() {
        return o() == 1 ? i() : f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final fij i() {
        return (fij) this.b.get(q(this.c, true));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final fil j() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final void k(fdap fdapVar) {
        int iP = p(g().a);
        int iP2 = p(h().a);
        int i = iP + 1;
        if (i < iP2) {
            while (i < iP2) {
                fdapVar.invoke(this.b.get(i));
                i++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final boolean l() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final boolean m(fjz fjzVar) {
        if (this.f == null || fjzVar == null || !(fjzVar instanceof fie)) {
            return true;
        }
        fie fieVar = (fie) fjzVar;
        if (this.e != fieVar.e || this.c != fieVar.c || this.d != fieVar.d || b() != fieVar.b()) {
            return true;
        }
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((fij) list.get(i)).e((fij) fieVar.b.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final int o() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return 2;
        }
        if (i > i2) {
            return 1;
        }
        return ((fij) this.b.get(i / 2)).f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb.append(this.e);
        sb.append(", startPosition=");
        boolean z = true;
        sb.append((this.c + 1) / 2.0f);
        sb.append(", endPosition=");
        sb.append((this.d + 1) / 2.0f);
        sb.append(", crossed=");
        sb.append((Object) fhz.a(o()));
        sb.append(", infos=");
        StringBuilder sb2 = new StringBuilder("[\n\t");
        List list = this.b;
        int size = list.size();
        int i = 0;
        while (i < size) {
            fij fijVar = (fij) list.get(i);
            if (!z) {
                sb2.append(",\n\t");
            }
            StringBuilder sb3 = new StringBuilder();
            i++;
            sb3.append(i);
            sb3.append(" -> ");
            sb3.append(fijVar);
            sb2.append(sb3.toString());
            z = false;
        }
        sb2.append("\n]");
        sb.append(sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
