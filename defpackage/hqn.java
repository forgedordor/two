package defpackage;

import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hqn extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ hqq c;
    final /* synthetic */ fdau d;
    final /* synthetic */ hoq e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hqn(hqq hqqVar, fdau fdauVar, hoq hoqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = hqqVar;
        this.d = fdauVar;
        this.e = hoqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((hqn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdlr fdlrVarC;
        fduf fdufVar;
        hwo hwoVar;
        hwo hwoVar2;
        Object obj2;
        List listG;
        hqq hqqVar;
        hqq hqqVar2;
        fcyl fcylVar = fcyl.a;
        if (this.b != 0) {
            obj2 = this.a;
            fdlrVarC = (fdlr) this.f;
            try {
                fctl.b(obj);
                ((hze) obj2).a();
                hqqVar2 = this.c;
                synchronized (hqqVar2.d) {
                    if (hqqVar2.e == fdlrVarC) {
                        hqqVar2.e = null;
                    }
                    hqqVar2.v();
                }
                hqg.a(this.c.r);
                return fctx.a;
            } catch (Throwable th) {
                th = th;
                ((hze) obj2).a();
                hqqVar = this.c;
                synchronized (hqqVar.d) {
                    if (hqqVar.e == fdlrVarC) {
                        hqqVar.e = null;
                    }
                    hqqVar.v();
                }
                hqg.a(this.c.r);
                throw th;
            }
        }
        fctl.b(obj);
        fdlrVarC = fdlw.c(((fdjx) this.f).hE());
        hqq hqqVar3 = this.c;
        synchronized (hqqVar3.d) {
            Throwable th2 = hqqVar3.f;
            if (th2 != null) {
                throw th2;
            }
            if (((hqj) hqqVar3.q.c()).compareTo(hqj.b) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (hqqVar3.e != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            hqqVar3.e = fdlrVarC;
            hqqVar3.v();
        }
        final hqq hqqVar4 = this.c;
        hze hzeVarI = hzf.i(new fdat() { // from class: hql
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj3, Object obj4) {
                fdis fdisVarV;
                int i;
                Set set = (Set) obj3;
                hqq hqqVar5 = hqqVar4;
                synchronized (hqqVar5.d) {
                    if (((hqj) hqqVar5.q.c()).compareTo(hqj.e) >= 0) {
                        cva cvaVar = hqqVar5.g;
                        if (set instanceof hup) {
                            cvr cvrVar = ((hup) set).a;
                            Object[] objArr = cvrVar.b;
                            long[] jArr = cvrVar.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i2 = 0;
                                while (true) {
                                    long j = jArr[i2];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i3 = i2 - length;
                                        int i4 = 0;
                                        while (true) {
                                            i = 8 - ((~i3) >>> 31);
                                            if (i4 >= i) {
                                                break;
                                            }
                                            if ((j & 255) < 128) {
                                                Object obj5 = objArr[(i2 << 3) + i4];
                                                if (!(obj5 instanceof iax) || ((iax) obj5).k(1)) {
                                                    cvaVar.g(obj5);
                                                }
                                            }
                                            j >>= 8;
                                            i4++;
                                        }
                                        if (i != 8) {
                                            break;
                                        }
                                    }
                                    if (i2 == length) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            for (Object obj6 : set) {
                                if (!(obj6 instanceof iax) || ((iax) obj6).k(1)) {
                                    cvaVar.g(obj6);
                                }
                            }
                        }
                        fdisVarV = hqqVar5.v();
                    } else {
                        fdisVarV = null;
                    }
                }
                if (fdisVarV != null) {
                    fdisVarV.w(fctx.a);
                }
                return fctx.a;
            }
        });
        try {
            do {
                hqi hqiVar = hqqVar4.r;
                fdufVar = hqq.a;
                hwoVar = (hwo) fdufVar.c();
                hvp hvpVar = hwoVar.d;
                if (hvpVar.containsKey(hqiVar)) {
                    hwoVar2 = hwoVar;
                } else if (hwoVar.isEmpty()) {
                    hwr hwrVar = hwr.a;
                    hwoVar2 = new hwo(hqiVar, hqiVar, hvpVar.c(hqiVar, new hwn(hwrVar, hwrVar)));
                } else {
                    Object obj3 = hwoVar.c;
                    Object obj4 = hvpVar.get(obj3);
                    obj4.getClass();
                    hwoVar2 = new hwo(hwoVar.b, hqiVar, hvpVar.c(obj3, ((hwn) obj4).a(hqiVar)).c(hqiVar, new hwn(obj3, hwr.a)));
                }
                if (hwoVar != hwoVar2) {
                }
                break;
            } while (!fdufVar.g(hwoVar, hwoVar2));
            break;
            synchronized (hqqVar4.d) {
                listG = hqqVar4.g();
            }
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                ((hnq) listG.get(i)).p();
            }
            hqm hqmVar = new hqm(this.d, this.e, null);
            this.f = fdlrVarC;
            this.a = hzeVarI;
            this.b = 1;
            if (fdjy.a(hqmVar, this) == fcylVar) {
                return fcylVar;
            }
            obj2 = hzeVarI;
            ((hze) obj2).a();
            hqqVar2 = this.c;
            synchronized (hqqVar2.d) {
            }
        } catch (Throwable th3) {
            th = th3;
            obj2 = hzeVarI;
            ((hze) obj2).a();
            hqqVar = this.c;
            synchronized (hqqVar.d) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        hqn hqnVar = new hqn(this.c, this.d, this.e, fcxyVar);
        hqnVar.f = obj;
        return hqnVar;
    }
}
