package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ndc extends mpc implements Handler.Callback {
    private final ndb j;
    private final Handler k;
    private final nql l;
    private nqk m;
    private boolean n;
    private boolean o;
    private long p;
    private mbt q;
    private long r;
    private final mrk s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ndc(mrk mrkVar, Looper looper) {
        Handler handler;
        super(5);
        ndb ndbVar = ndb.a;
        mee.f(mrkVar);
        this.s = mrkVar;
        if (looper == null) {
            handler = null;
        } else {
            String str = mgb.a;
            handler = new Handler(looper, this);
        }
        this.k = handler;
        this.j = ndbVar;
        this.l = new nql();
        this.r = -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long W(long j) {
        mee.c(j != -9223372036854775807L);
        mee.c(this.r != -9223372036854775807L);
        return j - this.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void X(mbt mbtVar, List list) {
        for (int i = 0; i < mbtVar.a(); i++) {
            mau mauVarA = mbtVar.b(i).a();
            if (mauVarA != null) {
                ndb ndbVar = this.j;
                if (ndbVar.b(mauVarA)) {
                    nqk nqkVarA = ndbVar.a(mauVarA);
                    byte[] bArrC = mbtVar.b(i).c();
                    mee.f(bArrC);
                    nql nqlVar = this.l;
                    nqlVar.eP();
                    nqlVar.h(bArrC.length);
                    ByteBuffer byteBuffer = nqlVar.d;
                    String str = mgb.a;
                    byteBuffer.put(bArrC);
                    nqlVar.i();
                    mbt mbtVarA = nqkVarA.a(nqlVar);
                    if (mbtVarA != null) {
                        X(mbtVarA, list);
                    }
                } else {
                    list.add(mbtVar.b(i));
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void Y(final mbt mbtVar) {
        final mrk mrkVar = this.s;
        mrn mrnVar = mrkVar.a;
        mbq mbqVar = new mbq(mrnVar.B);
        for (int i = 0; i < mbtVar.a(); i++) {
            mbtVar.b(i).b(mbqVar);
        }
        mrnVar.B = new mbr(mbqVar);
        mbr mbrVarAc = mrnVar.ac();
        if (!mbrVarAc.equals(mrnVar.s)) {
            mrnVar.s = mbrVarAc;
            mrnVar.h.d(14, new mez() { // from class: mre
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.mez
                public final void a(Object obj) {
                    ((mce) obj).j(mrkVar.a.s);
                }
            });
        }
        mfc mfcVar = mrnVar.h;
        mfcVar.d(28, new mez() { // from class: mrf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.mez
            public final void a(Object obj) {
                int i2 = mrk.b;
                ((mce) obj).k(mbtVar);
            }
        });
        mfcVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void B(mau[] mauVarArr, long j, long j2, nen nenVar) {
        this.m = this.j.a(mauVarArr[0]);
        mbt mbtVar = this.q;
        if (mbtVar != null) {
            long j3 = this.r;
            long j4 = mbtVar.b;
            long j5 = (j3 + j4) - j2;
            if (j4 != j5) {
                mbtVar = new mbt(j5, mbtVar.a);
            }
            this.q = mbtVar;
        }
        this.r = j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth, defpackage.mtk
    public final String R() {
        return "MetadataRenderer";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth
    public final void S(long j, long j2) {
        boolean z;
        do {
            z = false;
            if (!this.n && this.q == null) {
                nql nqlVar = this.l;
                nqlVar.eP();
                msa msaVarJ = j();
                int iC = c(msaVarJ, nqlVar, 0);
                if (iC == -4) {
                    if (nqlVar.eS()) {
                        this.n = true;
                    } else if (nqlVar.f >= this.f) {
                        nqlVar.h = this.p;
                        nqlVar.i();
                        nqk nqkVar = this.m;
                        String str = mgb.a;
                        mbt mbtVarA = nqkVar.a(nqlVar);
                        if (mbtVarA != null) {
                            List arrayList = new ArrayList(mbtVarA.a());
                            X(mbtVarA, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.q = new mbt(W(nqlVar.f), (mbs[]) arrayList.toArray(new mbs[0]));
                            }
                        }
                    }
                } else if (iC == -5) {
                    mau mauVar = msaVarJ.b;
                    mee.f(mauVar);
                    this.p = mauVar.t;
                }
            }
            mbt mbtVar = this.q;
            if (mbtVar != null) {
                if (mbtVar.b <= W(j)) {
                    mbt mbtVar2 = this.q;
                    Handler handler = this.k;
                    if (handler != null) {
                        handler.obtainMessage(1, mbtVar2).sendToTarget();
                    } else {
                        Y(mbtVar2);
                    }
                    this.q = null;
                    z = true;
                }
            }
            if (this.n && this.q == null) {
                this.o = true;
            }
        } while (z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth
    public final boolean T() {
        return this.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth
    public final boolean U() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mtk
    public final int V(mau mauVar) {
        if (this.j.b(mauVar)) {
            return mti.a(mauVar.O == 0 ? 4 : 2);
        }
        return mti.a(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        Y((mbt) message.obj);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void u() {
        this.q = null;
        this.m = null;
        this.r = -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void w(long j, boolean z) {
        this.q = null;
        this.n = false;
        this.o = false;
    }
}
