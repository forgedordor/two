package defpackage;

import androidx.compose.ui.focus.FocusTargetNode;

/* compiled from: PG */
/* loaded from: classes.dex */
final /* synthetic */ class ifx extends fdbo implements fdae {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ifx(Object obj) {
        super(0, obj, ify.class, "invalidateNodes", "invalidateNodes()V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: cva */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0135  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, jbf] */
    @Override // defpackage.fdae
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object invoke() {
        jee jeeVar;
        char c;
        long j;
        char c2;
        long j2;
        ify ifyVar = (ify) this.g;
        ?? A = ((fdbs) ifyVar.b).a();
        char c3 = 7;
        long j3 = -9187201950435737472L;
        if (A == 0) {
            cva cvaVar = ifyVar.d;
            Object[] objArr = cvaVar.b;
            long[] jArr = cvaVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j4 = jArr[i];
                    if ((((~j4) << c3) & j4 & j3) != j3) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        int i3 = 0;
                        while (i3 < i2) {
                            if ((j4 & 255) < 128) {
                                c2 = c3;
                                j2 = j3;
                                ((ift) objArr[(i << 3) + i3]).n(igx.d);
                            } else {
                                c2 = c3;
                                j2 = j3;
                            }
                            j4 >>= 8;
                            i3++;
                            c3 = c2;
                            j3 = j2;
                        }
                        c = c3;
                        j = j3;
                        if (i2 != 8) {
                            break;
                        }
                    } else {
                        c = c3;
                        j = j3;
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                    c3 = c;
                    j3 = j;
                }
            }
        } else {
            icr icrVar = (icr) A;
            if (icrVar.C) {
                if (ifyVar.c.j(A)) {
                    ((FocusTargetNode) A).h();
                }
                igx igxVarF = ((FocusTargetNode) A).f();
                if (!icrVar.s.C) {
                    itw.d("visitAncestors called on an unattached node");
                }
                icr icrVar2 = icrVar.s;
                jcr jcrVarD = jbg.d(A);
                int i4 = 0;
                while (jcrVarD != null) {
                    if ((jcrVarD.v.f.u & 5120) != 0) {
                        while (icrVar2 != null) {
                            int i5 = icrVar2.t;
                            if ((i5 & 5120) != 0) {
                                if ((i5 & 1024) != 0) {
                                    i4++;
                                }
                                if (icrVar2 instanceof ift) {
                                    cva cvaVar2 = ifyVar.d;
                                    if (cvaVar2.j(icrVar2)) {
                                        if (i4 <= 1) {
                                            ((ift) icrVar2).n(igxVarF);
                                        } else {
                                            ((ift) icrVar2).n(igx.b);
                                        }
                                        cvaVar2.i(icrVar2);
                                    }
                                }
                            }
                            icrVar2 = icrVar2.v;
                        }
                    }
                    jcrVarD = jcrVarD.s();
                    icrVar2 = null;
                    if (jcrVarD != null && (jeeVar = jcrVarD.v) != null) {
                        icrVar2 = jeeVar.e;
                    }
                }
                cva cvaVar3 = ifyVar.d;
                Object[] objArr2 = cvaVar3.b;
                long[] jArr2 = cvaVar3.a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j5 = jArr2[i6];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i7 = 8 - ((~(i6 - length2)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j5 & 255) < 128) {
                                    ((ift) objArr2[(i6 << 3) + i8]).n(igx.d);
                                }
                                j5 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            }
                            if (i6 == length2) {
                                break;
                            }
                            i6++;
                        }
                    }
                }
            }
        }
        ifyVar.a.invoke();
        ifyVar.c.a();
        ifyVar.d.a();
        ifyVar.e = false;
        return fctx.a;
    }
}
