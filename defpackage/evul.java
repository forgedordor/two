package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class evul implements evuz {
    private final evuh a;
    private final evvs b;
    private final boolean c;
    private final evrs d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evul(evvs evvsVar, evrs evrsVar, evuh evuhVar) {
        this.b = evvsVar;
        this.c = evuhVar instanceof evsi;
        this.d = evrsVar;
        this.a = evuhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evuz
    public final int a(Object obj) {
        evvt evvtVarK = evvu.k(obj);
        int iV = evvtVarK.e;
        if (iV == -1) {
            iV = 0;
            for (int i = 0; i < evvtVarK.b; i++) {
                int iA = evwj.a(evvtVarK.c[i]);
                evqs evqsVar = (evqs) evvtVarK.d[i];
                int iU = evrf.U(1);
                iV += iU + iU + evrf.V(2, iA) + evrf.B(3, evqsVar);
            }
            evvtVarK.e = iV;
        }
        if (!this.c) {
            return iV;
        }
        evry evryVarA = this.d.a(obj);
        evvf evvfVar = evryVarA.b;
        int i2 = evvfVar.b;
        int iC = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iC += evryVarA.c(evvfVar.d(i3));
        }
        Iterator it = evvfVar.a().iterator();
        while (it.hasNext()) {
            iC += evryVarA.c((Map.Entry) it.next());
        }
        return iV + iC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evuz
    public final int b(Object obj) {
        int iHashCode = evvu.k(obj).hashCode();
        return this.c ? (iHashCode * 53) + this.d.a(obj).hashCode() : iHashCode;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evuz
    public final Object e() {
        evuh evuhVar = this.a;
        return evuhVar instanceof evsn ? ((evsn) evuhVar).newMutableInstance() : evuhVar.newBuilderForType().buildPartial();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evuz
    public final void g(Object obj) {
        this.b.h(obj);
        this.d.c(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evuz
    public final void h(Object obj, Object obj2) {
        evva.J(obj, obj2);
        if (this.c) {
            evva.n(this.d, obj, obj2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evuz
    public final void i(Object obj, evut evutVar, evrr evrrVar) {
        boolean zP;
        evrs evrsVar = this.d;
        evvs evvsVar = this.b;
        Object objA = evvsVar.a(obj);
        evry evryVarB = evrsVar.b(obj);
        while (evutVar.c() != Integer.MAX_VALUE) {
            try {
                int i = ((evra) evutVar).b;
                if (i != evwj.a) {
                    if (evwj.b(i) == 2) {
                        evsl evslVarB = evrrVar.b(this.a, evwj.a(i));
                        if (evslVarB != null) {
                            evrsVar.d(evutVar, evslVarB, evrrVar, evryVarB);
                        } else {
                            zP = evvsVar.i(objA, evutVar, 0);
                        }
                    } else {
                        zP = evutVar.P();
                    }
                    if (!zP) {
                        break;
                    }
                } else {
                    evsl evslVarB2 = null;
                    evqs evqsVarO = null;
                    int i2 = 0;
                    while (evutVar.c() != Integer.MAX_VALUE) {
                        int i3 = ((evra) evutVar).b;
                        if (i3 == evwj.c) {
                            i2 = evutVar.i();
                            evslVarB2 = evrrVar.b(this.a, i2);
                        } else if (i3 == evwj.d) {
                            if (evslVarB2 != null) {
                                evrsVar.d(evutVar, evslVarB2, evrrVar, evryVarB);
                            } else {
                                evqsVarO = evutVar.o();
                            }
                        } else if (i3 == evwj.b || !evutVar.P()) {
                            break;
                        }
                    }
                    if (((evra) evutVar).b != evwj.b) {
                        throw new evtj("Protocol message end-group tag did not match expected tag.");
                    }
                    if (evqsVarO != null) {
                        if (evslVarB2 != null) {
                            evug evugVarNewBuilderForType = evslVarB2.c.newBuilderForType();
                            evqz evqzVarL = evqsVarO.l();
                            evugVarNewBuilderForType.mergeFrom(evqzVarL, evrrVar);
                            evryVarB.n(evslVarB2.d, evugVarNewBuilderForType.buildPartial());
                            evqzVarL.z(0);
                        } else {
                            evvsVar.f(objA, i2, evqsVarO);
                        }
                    }
                }
            } finally {
                evvu.l(obj, (evvt) objA);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bb A[EDGE_INSN: B:61:0x00bb->B:33:0x00bb BREAK  A[LOOP:1: B:17:0x0065->B:64:0x0065], SYNTHETIC] */
    @Override // defpackage.evuz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Object obj, byte[] bArr, int i, int i2, evqf evqfVar) throws evtj {
        int iT;
        evsn evsnVar = (evsn) obj;
        evvt evvtVar = evsnVar.unknownFields;
        if (evvtVar == evvt.a) {
            evvtVar = new evvt();
            evsnVar.unknownFields = evvtVar;
        }
        evvt evvtVar2 = evvtVar;
        evry evryVarA = ((evsi) obj).a();
        evsl evslVarB = null;
        while (i < i2) {
            int iT2 = evqg.t(bArr, i, evqfVar);
            int i3 = evqfVar.a;
            if (i3 == evwj.a) {
                int i4 = i2;
                evqf evqfVar2 = evqfVar;
                int i5 = 0;
                evqs evqsVar = null;
                while (true) {
                    if (iT2 >= i4) {
                        iT = iT2;
                        break;
                    }
                    iT = evqg.t(bArr, iT2, evqfVar2);
                    int i6 = evqfVar2.a;
                    int iA = evwj.a(i6);
                    int iB = evwj.b(i6);
                    if (iA != 2) {
                        if (iA == 3) {
                            if (evslVarB != null) {
                                iT2 = evqg.f(evuq.a.a(evslVarB.c.getClass()), bArr, iT, i4, evqfVar2);
                                evryVarA.n(evslVarB.d, evqfVar2.c);
                            } else if (iB == 2) {
                                iT2 = evqg.c(bArr, iT, evqfVar2);
                                evqsVar = (evqs) evqfVar2.c;
                            }
                        }
                        if (i6 != evwj.b) {
                            break;
                        } else {
                            iT2 = evqg.z(i6, bArr, iT, i4, evqfVar2);
                        }
                    } else if (iB == 0) {
                        iT2 = evqg.t(bArr, iT, evqfVar2);
                        i5 = evqfVar2.a;
                        evslVarB = evqfVar2.d.b(this.a, i5);
                    } else if (i6 != evwj.b) {
                    }
                }
                if (evqsVar != null) {
                    evvtVar2.f(evwj.c(i5, 2), evqsVar);
                }
                i = iT;
                i2 = i4;
                evqfVar = evqfVar2;
            } else if (evwj.b(i3) == 2) {
                evslVarB = evqfVar.d.b(this.a, evwj.a(i3));
                if (evslVarB != null) {
                    i = evqg.f(evuq.a.a(evslVarB.c.getClass()), bArr, iT2, i2, evqfVar);
                    evryVarA.n(evslVarB.d, evqfVar.c);
                } else {
                    i = evqg.s(i3, bArr, iT2, i2, evvtVar2, evqfVar);
                }
            } else {
                i = evqg.z(i3, bArr, iT2, i2, evqfVar);
            }
        }
        if (i != i2) {
            throw new evtj("Failed to parse the message.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evuz
    public final boolean k(Object obj, Object obj2) {
        if (!evvu.k(obj).equals(evvu.k(obj2))) {
            return false;
        }
        if (!this.c) {
            return true;
        }
        evrs evrsVar = this.d;
        return evrsVar.a(obj).equals(evrsVar.a(obj2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evuz
    public final boolean l(Object obj) {
        return this.d.a(obj).j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evuz
    public final void m(Object obj, evrg evrgVar) {
        Iterator itE = this.d.a(obj).e();
        while (itE.hasNext()) {
            Map.Entry entry = (Map.Entry) itE.next();
            evsk evskVar = (evsk) entry.getKey();
            if (evskVar.a() != evwi.MESSAGE || evskVar.d || evskVar.e) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof evtm) {
                evrgVar.l(evskVar.b, ((evto) ((evtm) entry).a.getValue()).a());
            } else {
                evrgVar.l(evskVar.b, entry.getValue());
            }
        }
        evvt evvtVarK = evvu.k(obj);
        for (int i = 0; i < evvtVarK.b; i++) {
            evrgVar.l(evwj.a(evvtVarK.c[i]), evvtVarK.d[i]);
        }
    }
}
