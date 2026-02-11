package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ito extends icr implements ith, isn, kio {
    public Object a;
    public Object b;
    public Object[] c;
    public PointerInputEventHandler d;
    public irs e = itf.a;
    public final hum f;
    public final Object g;
    public long h;
    private fdlr i;
    private final hum j;
    private irs k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ito(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.a = obj;
        this.b = obj2;
        this.c = objArr;
        this.d = pointerInputEventHandler;
        hum humVar = new hum(new itl[16]);
        this.f = humVar;
        this.g = humVar;
        this.j = new hum(new itl[16]);
        this.h = 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:6:0x000d, B:13:0x001a, B:14:0x001f, B:15:0x0020, B:18:0x002d, B:19:0x0037, B:21:0x0040), top: B:31:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void t(irs irsVar, iru iruVar) {
        int i;
        int i2;
        synchronized (this.g) {
            hum humVar = this.j;
            humVar.o(humVar.b, this.f);
        }
        try {
            int iOrdinal = iruVar.ordinal();
            if (iOrdinal == 0) {
                hum humVar2 = this.j;
                Object[] objArr = humVar2.a;
                i = humVar2.b;
                for (i2 = 0; i2 < i; i2++) {
                    ((itl) objArr[i2]).v(irsVar, iruVar);
                }
            } else if (iOrdinal == 1) {
                hum humVar3 = this.j;
                int i3 = humVar3.b - 1;
                Object[] objArr2 = humVar3.a;
                if (i3 < objArr2.length) {
                    while (i3 >= 0) {
                        ((itl) objArr2[i3]).v(irsVar, iruVar);
                        i3--;
                    }
                }
            } else {
                if (iOrdinal != 2) {
                    throw new fctg();
                }
                hum humVar22 = this.j;
                Object[] objArr3 = humVar22.a;
                i = humVar22.b;
                while (i2 < i) {
                }
            }
        } finally {
            this.j.g();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final /* synthetic */ long a() {
        return jge.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.isn
    public final jou b() {
        return jbg.d(this).t;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void dM() {
        r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final void dV() {
        irs irsVar = this.k;
        if (irsVar == null) {
            return;
        }
        List list = irsVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((ise) list.get(i)).d) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ise iseVar = (ise) list.get(i2);
                    long j = iseVar.a;
                    long j2 = iseVar.c;
                    long j3 = iseVar.b;
                    float f = iseVar.e;
                    boolean z = iseVar.d;
                    arrayList.add(new ise(j, j3, j2, false, f, j3, j2, z, z, iseVar.i, 0L));
                }
                irs irsVar2 = new irs(arrayList);
                this.e = irsVar2;
                t(irsVar2, iru.a);
                t(irsVar2, iru.b);
                t(irsVar2, iru.c);
                this.k = null;
                return;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final void dW(irs irsVar, iru iruVar, long j) {
        this.h = j;
        if (iruVar == iru.a) {
            this.e = irsVar;
        }
        if (this.i == null) {
            this.i = fdil.d(E(), null, fdjz.d, new itn(this, null), 1);
        }
        t(irsVar, iruVar);
        List list = irsVar.a;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                irsVar = null;
                break;
            } else if (!irt.f((ise) list.get(i))) {
                break;
            } else {
                i++;
            }
        }
        this.k = irsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final void eb() {
        r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float ed() {
        return jbg.d(this).r.ed();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final float ee() {
        return jbg.d(this).r.ee();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final /* synthetic */ float eg(long j) {
        return kix.a(this, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ float eh(float f) {
        return kin.a(this, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ float el(int i) {
        return kin.b(this, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ float em(long j) {
        return kin.c(this, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ float en(float f) {
        return kin.d(this, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ int eo(long j) {
        return kin.e(this, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ int ep(float f) {
        return kin.f(this, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ long eq(long j) {
        return kin.g(this, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ long er(long j) {
        return kin.h(this, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final /* synthetic */ long es(float f) {
        return kix.b(this, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ long et(float f) {
        return kin.i(this, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.isn
    public final Object q(fdat fdatVar, fcxy fcxyVar) {
        fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
        fdiuVar.B();
        itl itlVar = new itl(this, fdiuVar);
        synchronized (this.g) {
            this.f.n(itlVar);
            new fcyk(fcym.c(fcym.b(fdatVar, itlVar, itlVar)), fcyl.a).w(fctx.a);
        }
        fdiuVar.d(new itm(itlVar));
        return fdiuVar.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ith
    public final void r() {
        fdlr fdlrVar = this.i;
        if (fdlrVar != null) {
            fdlrVar.t(new ism());
            this.i = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void s() {
        r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final /* synthetic */ boolean y() {
        return false;
    }

    @Override // defpackage.jfv
    public final /* synthetic */ void A() {
    }
}
