package androidx.compose.ui.focus;

import android.os.Trace;
import android.view.KeyEvent;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.platform.AndroidComposeView;
import defpackage.cuo;
import defpackage.cup;
import defpackage.cuu;
import defpackage.fctg;
import defpackage.fdae;
import defpackage.fdap;
import defpackage.fdat;
import defpackage.fdbq;
import defpackage.fdbs;
import defpackage.fdbt;
import defpackage.fdci;
import defpackage.hum;
import defpackage.icr;
import defpackage.ics;
import defpackage.ifn;
import defpackage.ifq;
import defpackage.ify;
import defpackage.ifz;
import defpackage.ige;
import defpackage.igf;
import defpackage.igh;
import defpackage.igi;
import defpackage.igj;
import defpackage.igk;
import defpackage.igl;
import defpackage.igo;
import defpackage.igr;
import defpackage.igx;
import defpackage.ihb;
import defpackage.ihc;
import defpackage.ihe;
import defpackage.ihf;
import defpackage.ihj;
import defpackage.ihl;
import defpackage.ihu;
import defpackage.iqi;
import defpackage.iqj;
import defpackage.iql;
import defpackage.itw;
import defpackage.jbg;
import defpackage.jbi;
import defpackage.jcr;
import defpackage.jdy;
import defpackage.jee;
import defpackage.kji;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class FocusOwnerImpl implements ige {
    public final fdat a;
    public final fdae b;
    public final ify d;
    public FocusTargetNode h;
    private final fdap i;
    private final fdae j;
    private final fdae k;
    private cup l;
    public final FocusTargetNode c = new FocusTargetNode(2, null, 6);
    public final ihc e = new ihc();
    public final ics f = new jdy<FocusTargetNode>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.jdy
        public final /* bridge */ /* synthetic */ icr d() {
            return this.a.c;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.jdy
        public final /* bridge */ /* synthetic */ void e(icr icrVar) {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            return obj == this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return this.a.c.hashCode();
        }
    };
    public final cuu g = new cuu(1);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FocusOwnerImpl(fdap fdapVar, fdat fdatVar, fdap fdapVar2, fdae fdaeVar, fdae fdaeVar2, fdae fdaeVar3) {
        this.a = fdatVar;
        this.i = fdapVar2;
        this.b = fdaeVar;
        this.j = fdaeVar2;
        this.k = fdaeVar3;
        this.d = new ify(fdapVar, new igf(this), new fdbt(this) { // from class: igg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdbt, defpackage.fdee
            public final Object a() {
                return ((FocusOwnerImpl) this.g).h;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i() {
        jee jeeVar;
        FocusTargetNode focusTargetNode = this.h;
        if (focusTargetNode == null) {
            return;
        }
        e(null);
        igx igxVar = igx.a;
        igx igxVar2 = igx.d;
        focusTargetNode.i(igxVar, igxVar2);
        if (!focusTargetNode.s.C) {
            itw.d("visitAncestors called on an unattached node");
        }
        icr icrVar = focusTargetNode.s.v;
        jcr jcrVarD = jbg.d(focusTargetNode);
        while (jcrVarD != null) {
            if ((jcrVarD.v.f.u & 1024) != 0) {
                while (icrVar != null) {
                    if ((icrVar.t & 1024) != 0) {
                        hum humVar = null;
                        icr icrVarA = icrVar;
                        while (icrVarA != null) {
                            if (icrVarA instanceof FocusTargetNode) {
                                ((FocusTargetNode) icrVarA).i(igx.b, igxVar2);
                            } else if ((icrVarA.t & 1024) != 0 && (icrVarA instanceof jbi)) {
                                int i = 0;
                                for (icr icrVar2 = ((jbi) icrVarA).E; icrVar2 != null; icrVar2 = icrVar2.w) {
                                    if ((icrVar2.t & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            icrVarA = icrVar2;
                                        } else {
                                            if (humVar == null) {
                                                humVar = new hum(new icr[16]);
                                            }
                                            if (icrVarA != null) {
                                                humVar.n(icrVarA);
                                            }
                                            humVar.n(icrVar2);
                                            icrVarA = null;
                                        }
                                    }
                                }
                                if (i != 1) {
                                }
                            }
                            icrVarA = jbg.a(humVar);
                        }
                    }
                    icrVar = icrVar.v;
                }
            }
            jcrVarD = jcrVarD.s();
            icrVar = (jcrVarD == null || (jeeVar = jcrVarD.v) == null) ? null : jeeVar.e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iga
    public final void a(boolean z) {
        g(z, true, 8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iga
    public final boolean b(int i) {
        Boolean boolD;
        fdci fdciVar = new fdci();
        fdciVar.a = false;
        ihc ihcVar = this.e;
        int i2 = ihcVar.a;
        FocusTargetNode focusTargetNode = this.h;
        Boolean boolD2 = d(i, (ihu) this.j.invoke(), new igi(fdciVar, i));
        int i3 = ihcVar.a;
        if (fdbq.f(boolD2, true) && focusTargetNode != this.h) {
            return true;
        }
        if (boolD2 != null && fdciVar.a != null) {
            if (fdbq.f(boolD2, true) && fdbq.f(fdciVar.a, true)) {
                return true;
            }
            if (igk.a(i)) {
                return g(false, false, i) && (boolD = d(i, null, new igj(i))) != null && boolD.booleanValue();
            }
            if (((Boolean) this.i.invoke(new ifq(i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ige
    public final ihu c() {
        FocusTargetNode focusTargetNodeH = h();
        if (focusTargetNodeH != null) {
            return ihf.c(focusTargetNodeH);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:181:0x01c3 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:182:0x01c3 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:187:0x0228 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:191:0x01dc */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:193:0x01dc */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:196:0x0223 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0141 A[RETURN] */
    /* JADX WARN: Type inference failed for: r3v12, types: [icr] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17, types: [icr] */
    /* JADX WARN: Type inference failed for: r4v10, types: [icr] */
    /* JADX WARN: Type inference failed for: r4v11, types: [androidx.compose.ui.focus.FocusTargetNode] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [icr] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [hum] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [hum] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.ige
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean d(int i, ihu ihuVar, fdap fdapVar) {
        Boolean bool;
        boolean zA;
        Boolean bool2;
        jee jeeVar;
        igr igrVar;
        FocusTargetNode focusTargetNodeH = h();
        int i2 = 4;
        if (focusTargetNodeH != null) {
            fdae fdaeVar = this.k;
            boolean zB = ifq.b(i, 1);
            Object objA = ((fdbs) fdaeVar).a();
            igl iglVarE = focusTargetNodeH.e();
            if (zB) {
                igrVar = ((igo) iglVarE).b;
            } else if (ifq.b(i, 2)) {
                igrVar = ((igo) iglVarE).c;
            } else if (ifq.b(i, 5)) {
                igrVar = ((igo) iglVarE).d;
            } else if (ifq.b(i, 6)) {
                igrVar = ((igo) iglVarE).e;
            } else if (ifq.b(i, 3)) {
                int iOrdinal = ((kji) objA).ordinal();
                if (iOrdinal == 0) {
                    igrVar = ((igo) iglVarE).h;
                } else {
                    if (iOrdinal != 1) {
                        throw new fctg();
                    }
                    igrVar = ((igo) iglVarE).i;
                }
                if (igrVar == igr.a) {
                    igrVar = null;
                }
                if (igrVar == null) {
                    igrVar = ((igo) iglVarE).f;
                }
            } else if (ifq.b(i, 4)) {
                int iOrdinal2 = ((kji) objA).ordinal();
                if (iOrdinal2 == 0) {
                    igrVar = ((igo) iglVarE).i;
                } else {
                    if (iOrdinal2 != 1) {
                        throw new fctg();
                    }
                    igrVar = ((igo) iglVarE).h;
                }
                if (igrVar == igr.a) {
                    igrVar = null;
                }
                if (igrVar == null) {
                    igrVar = ((igo) iglVarE).g;
                }
            } else {
                if (!ifq.b(i, 7) && !ifq.b(i, 8)) {
                    throw new IllegalStateException("invalid FocusDirection");
                }
                ifn ifnVar = new ifn(i);
                ihb.b(focusTargetNodeH);
                ige igeVar = ((AndroidComposeView) jbg.f(focusTargetNodeH)).i;
                boolean zB2 = ifq.b(i, 7);
                FocusOwnerImpl focusOwnerImpl = (FocusOwnerImpl) igeVar;
                bool = null;
                FocusTargetNode focusTargetNode = focusOwnerImpl.h;
                if (zB2) {
                    ((igo) iglVarE).j.invoke(ifnVar);
                } else {
                    ((igo) iglVarE).k.invoke(ifnVar);
                }
                igrVar = ifnVar.b ? igr.b : focusTargetNode != focusOwnerImpl.h ? igr.c : igr.a;
                if (!fdbq.f(igrVar, igr.b)) {
                    return bool;
                }
                if (fdbq.f(igrVar, igr.c)) {
                    FocusTargetNode focusTargetNodeH2 = h();
                    return focusTargetNodeH2 != null ? (Boolean) fdapVar.invoke(focusTargetNodeH2) : bool;
                }
                if (!fdbq.f(igrVar, igr.a)) {
                    return Boolean.valueOf(igrVar.a(fdapVar));
                }
            }
            bool = null;
            if (!fdbq.f(igrVar, igr.b)) {
            }
        } else {
            bool = null;
            focusTargetNodeH = null;
        }
        FocusTargetNode focusTargetNode2 = this.c;
        Object objA2 = ((fdbs) this.k).a();
        igh ighVar = new igh(focusTargetNodeH, this, fdapVar);
        if (ifq.b(i, 1) || ifq.b(i, 2)) {
            if (ifq.b(i, 1)) {
                zA = ihj.b(focusTargetNode2, ighVar);
            } else {
                if (!ifq.b(i, 2)) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search");
                }
                zA = ihj.a(focusTargetNode2, ighVar);
            }
            return Boolean.valueOf(zA);
        }
        if (ifq.b(i, 3) || ifq.b(i, 4) || ifq.b(i, 5) || ifq.b(i, 6)) {
            return ihl.a(focusTargetNode2, i, ihuVar, ighVar);
        }
        if (ifq.b(i, 7)) {
            int iOrdinal3 = ((kji) objA2).ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    throw new fctg();
                }
                i2 = 3;
            }
            FocusTargetNode focusTargetNodeA = ihf.a(focusTargetNode2);
            return focusTargetNodeA != null ? ihl.a(focusTargetNodeA, i2, ihuVar, ighVar) : bool;
        }
        if (!ifq.b(i, 8)) {
            String strA = ifq.a(i);
            Objects.toString(strA);
            throw new IllegalStateException("Focus search invoked with invalid FocusDirection ".concat(strA));
        }
        FocusTargetNode focusTargetNodeA2 = ihf.a(focusTargetNode2);
        boolean zBooleanValue = false;
        if (focusTargetNodeA2 == null) {
            bool2 = bool;
        } else {
            if (!focusTargetNodeA2.s.C) {
                itw.d("visitAncestors called on an unattached node");
            }
            ?? r3 = focusTargetNodeA2.s.v;
            jcr jcrVarD = jbg.d(focusTargetNodeA2);
            loop0: while (jcrVarD != null) {
                if ((jcrVarD.v.f.u & 1024) != 0) {
                    for (icr icrVar = r3; icrVar != null; icrVar = icrVar.v) {
                        if ((icrVar.t & 1024) != 0) {
                            jbi jbiVarA = icrVar;
                            ?? humVar = bool;
                            while (jbiVarA != 0) {
                                if (jbiVarA instanceof FocusTargetNode) {
                                    ?? r4 = (FocusTargetNode) jbiVarA;
                                    if (((igo) r4.e()).a) {
                                        bool2 = r4;
                                        break loop0;
                                    }
                                } else if ((jbiVarA.t & 1024) != 0 && (jbiVarA instanceof jbi)) {
                                    icr icrVar2 = jbiVarA.E;
                                    int i3 = 0;
                                    jbiVarA = jbiVarA;
                                    humVar = humVar;
                                    while (icrVar2 != null) {
                                        if ((icrVar2.t & 1024) != 0) {
                                            i3++;
                                            humVar = humVar;
                                            if (i3 == 1) {
                                                jbiVarA = icrVar2;
                                            } else {
                                                if (humVar == 0) {
                                                    humVar = new hum(new icr[16]);
                                                }
                                                if (jbiVarA != 0) {
                                                    humVar.n(jbiVarA);
                                                }
                                                humVar.n(icrVar2);
                                                jbiVarA = bool;
                                            }
                                        }
                                        icrVar2 = icrVar2.w;
                                        jbiVarA = jbiVarA;
                                        humVar = humVar;
                                    }
                                    if (i3 != 1) {
                                    }
                                }
                                jbiVarA = jbg.a(humVar);
                            }
                        }
                    }
                }
                jcrVarD = jcrVarD.s();
                r3 = (jcrVarD == null || (jeeVar = jcrVarD.v) == null) ? bool : jeeVar.e;
            }
            bool2 = bool;
        }
        if (bool2 != null && !fdbq.f(bool2, focusTargetNode2)) {
            zBooleanValue = ((Boolean) ighVar.invoke(bool2)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ige
    public final void e(FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNode2 = this.h;
        this.h = focusTargetNode;
        cuu cuuVar = this.g;
        Object[] objArr = cuuVar.b;
        int i = cuuVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((ifz) objArr[i2]).a(focusTargetNode2, focusTargetNode);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:422:0x042e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:425:0x03ef */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:427:0x03ef */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:430:0x0428 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:444:0x04b9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:446:0x047a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:448:0x047a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:451:0x04b3 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bb, code lost:
    
        r32 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c5, code lost:
    
        if (((((~r12) << 6) & r12) & (-9187201950435737472L)) == 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c7, code lost:
    
        r3 = r2.b(r33);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00cf, code lost:
    
        if (r2.e != 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e0, code lost:
    
        if (((r2.a[r3 >> 3] >> ((r3 & 7) << 3)) & 255) != 254) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e4, code lost:
    
        r3 = r2.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e6, code lost:
    
        if (r3 <= 8) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e8, code lost:
    
        r21 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0100, code lost:
    
        if (java.lang.Long.compare((r2.d * 32) ^ Long.MIN_VALUE, (r3 * 25) ^ Long.MIN_VALUE) <= 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0104, code lost:
    
        r3 = r2.a;
        r6 = r2.c;
        r8 = r2.b;
        r9 = (r6 + 7) >> 3;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0110, code lost:
    
        if (r10 >= r9) goto L456;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0112, code lost:
    
        r12 = r3[r10] & (-9187201950435737472L);
        r3[r10] = ((~r12) + (r12 >>> 7)) & (-72340172838076674L);
        r10 = r10 + 1;
        r8 = r8;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x012d, code lost:
    
        r31 = r8;
        r8 = defpackage.fcur.B(r3);
        r9 = r8 - 1;
        r3[r9] = (r3[r9] & 72057594037927935L) | (-72057594037927936L);
        r3[r8] = r3[0];
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x014a, code lost:
    
        if (r8 == r6) goto L457;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x014c, code lost:
    
        r9 = r8 >> 3;
        r10 = (r8 & 7) << 3;
        r12 = (r3[r9] >> r10) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0159, code lost:
    
        if (r12 != 128) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x015b, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0160, code lost:
    
        if (r12 == 254) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0163, code lost:
    
        r12 = defpackage.cuo.a(r31[r8]) * (-862048943);
        r12 = r12 ^ (r12 << 16);
        r13 = r12 >>> 7;
        r35 = r2.b(r13);
        r13 = r13 & r6;
        r37 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0182, code lost:
    
        if ((((r35 - r13) & r6) / 8) != (((r8 - r13) & r6) / 8)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0184, code lost:
    
        r3[r9] = ((~(255 << r10)) & r3[r9]) | ((r12 & 127) << r10);
        r3[defpackage.fcur.B(r3)] = (r3[0] & 72057594037927935L) | Long.MIN_VALUE;
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01a6, code lost:
    
        r11 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01a9, code lost:
    
        r36 = r8;
        r8 = r35 >> 3;
        r9 = r3[r8];
        r11 = r12 & 127;
        r12 = (r35 & 7) << 3;
        r8 = ~(255 << r12);
        r8 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01c8, code lost:
    
        if (((r9 >> r12) & 255) != 128) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01ca, code lost:
    
        r3[r8] = (r8 << r12) | (r9 & r8);
        r3[r9] = (r3[r9] & (~(255 << r10))) | (128 << r10);
        r31[r35] = r31[r36];
        r31[r36] = 0;
        r8 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01e4, code lost:
    
        r3[r8] = (r8 << r12) | (r9 & r8);
        r8 = r31[r35];
        r31[r35] = r31[r36];
        r31[r36] = r8;
        r8 = r36 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01f4, code lost:
    
        r3[defpackage.fcur.B(r3)] = (r3[0] & 72057594037927935L) | Long.MIN_VALUE;
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0203, code lost:
    
        r2.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0208, code lost:
    
        r21 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x020a, code lost:
    
        r3 = defpackage.cvp.b(r2.c);
        r6 = r2.a;
        r8 = r2.b;
        r9 = r2.c;
        r2.d(r3);
        r3 = r2.a;
        r10 = r2.b;
        r11 = r2.c;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0221, code lost:
    
        if (r12 >= r9) goto L453;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0231, code lost:
    
        if (((r6[r12 >> 3] >> ((r12 & 7) << 3)) & 255) >= r21) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0233, code lost:
    
        r24 = r8[r12];
        r13 = defpackage.cuo.a(r24) * (-862048943);
        r27 = r3;
        r3 = r2.b((r13 ^ (r13 << 16)) >>> 7);
        r28 = r3 >> 3;
        r29 = (r3 & 7) << 3;
        r33 = r8;
        r34 = r9;
        r8 = (r27[r28] & (~(255 << r29))) | ((r13 & 127) << r29);
        r27[r28] = r8;
        r27[(((r3 - 7) & r11) + (r11 & 7)) >> 3] = r8;
        r10[r3] = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0271, code lost:
    
        r27 = r3;
        r33 = r8;
        r34 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0277, code lost:
    
        r12 = r12 + 1;
        r3 = r27;
        r8 = r33;
        r9 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0280, code lost:
    
        r3 = r2.b(r33);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0285, code lost:
    
        r21 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0287, code lost:
    
        r31 = r3;
        r2.d++;
        r3 = r2.e;
        r6 = r2.a;
        r7 = r31 >> 3;
        r8 = r6[r7];
        r10 = (r31 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x02a1, code lost:
    
        if (((r8 >> r10) & 255) != r21) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x02a3, code lost:
    
        r11 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x02a6, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x02a8, code lost:
    
        r2.e = r3 - r11;
        r3 = r2.c;
        r8 = (r8 & (~(255 << r10))) | (r14 << r10);
        r6[r7] = r8;
        r6[(((r31 - 7) & r3) + (r3 & 7)) >> 3] = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x035b, code lost:
    
        if (((r11 & ((~r11) << 6)) & (-9187201950435737472L)) == 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x035d, code lost:
    
        r9 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0450 A[Catch: all -> 0x06b7, TryCatch #0 {all -> 0x06b7, blocks: (B:3:0x0009, B:5:0x000f, B:6:0x0019, B:8:0x0038, B:10:0x003c, B:11:0x0043, B:12:0x005a, B:15:0x009c, B:67:0x02c0, B:92:0x0392, B:95:0x039d, B:97:0x03a3, B:98:0x03a8, B:100:0x03b0, B:102:0x03b5, B:104:0x03bb, B:108:0x03c1, B:208:0x04dd, B:210:0x04e5, B:211:0x04e8, B:213:0x04f5, B:247:0x055b, B:249:0x0561, B:251:0x0565, B:217:0x0502, B:221:0x050c, B:224:0x0512, B:225:0x0517, B:245:0x0553, B:226:0x051b, B:228:0x0521, B:230:0x0525, B:232:0x052e, B:234:0x0534, B:238:0x053d, B:240:0x0546, B:241:0x0549, B:242:0x054d, B:246:0x0558, B:254:0x056c, B:256:0x0574, B:262:0x058a, B:263:0x059a, B:265:0x059e, B:267:0x05a2, B:296:0x05fd, B:270:0x05ab, B:272:0x05b4, B:274:0x05b8, B:276:0x05c0, B:278:0x05c6, B:280:0x05cb, B:281:0x05ce, B:283:0x05d4, B:284:0x05db, B:286:0x05e3, B:288:0x05e9, B:289:0x05ec, B:290:0x05ee, B:292:0x05f4, B:293:0x05f7, B:297:0x0608, B:300:0x0616, B:301:0x0626, B:303:0x062a, B:305:0x062e, B:336:0x068c, B:308:0x0638, B:310:0x0641, B:312:0x0645, B:314:0x064d, B:316:0x0653, B:318:0x0658, B:319:0x065b, B:321:0x0661, B:322:0x0668, B:324:0x0670, B:326:0x0676, B:327:0x0679, B:328:0x067b, B:330:0x0681, B:331:0x0684, B:339:0x069a, B:341:0x06a2, B:112:0x03c9, B:114:0x03cf, B:115:0x03d2, B:117:0x03da, B:149:0x0436, B:151:0x043c, B:153:0x0440, B:121:0x03e7, B:125:0x03f1, B:156:0x0446, B:158:0x044a, B:128:0x03f6, B:130:0x03fc, B:132:0x0400, B:134:0x0409, B:136:0x040f, B:140:0x0418, B:142:0x0421, B:143:0x0424, B:144:0x0428, B:147:0x042e, B:148:0x0433, B:159:0x0450, B:161:0x0458, B:162:0x045b, B:164:0x0465, B:196:0x04c1, B:198:0x04c7, B:200:0x04cb, B:168:0x0472, B:172:0x047c, B:203:0x04d1, B:205:0x04d5, B:175:0x0481, B:177:0x0487, B:179:0x048b, B:181:0x0494, B:183:0x049a, B:187:0x04a3, B:189:0x04ac, B:190:0x04af, B:191:0x04b3, B:194:0x04b9, B:195:0x04be, B:18:0x00b2, B:19:0x00bb, B:21:0x00c7, B:23:0x00d1, B:26:0x00e4, B:28:0x00e8, B:53:0x020a, B:55:0x0223, B:57:0x0233, B:59:0x0277, B:60:0x0280, B:62:0x0287, B:66:0x02a8, B:31:0x0104, B:33:0x0112, B:34:0x012d, B:36:0x014c, B:38:0x015b, B:42:0x0163, B:44:0x0184, B:46:0x01a9, B:48:0x01ca, B:50:0x01f4, B:49:0x01e4, B:51:0x0203, B:68:0x02c6, B:69:0x02d2, B:71:0x02e8, B:73:0x02ec, B:75:0x02f2, B:77:0x02f6, B:78:0x0306, B:81:0x033b, B:89:0x0361, B:84:0x034c, B:85:0x0353, B:90:0x0388), top: B:350:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04dd A[Catch: all -> 0x06b7, TryCatch #0 {all -> 0x06b7, blocks: (B:3:0x0009, B:5:0x000f, B:6:0x0019, B:8:0x0038, B:10:0x003c, B:11:0x0043, B:12:0x005a, B:15:0x009c, B:67:0x02c0, B:92:0x0392, B:95:0x039d, B:97:0x03a3, B:98:0x03a8, B:100:0x03b0, B:102:0x03b5, B:104:0x03bb, B:108:0x03c1, B:208:0x04dd, B:210:0x04e5, B:211:0x04e8, B:213:0x04f5, B:247:0x055b, B:249:0x0561, B:251:0x0565, B:217:0x0502, B:221:0x050c, B:224:0x0512, B:225:0x0517, B:245:0x0553, B:226:0x051b, B:228:0x0521, B:230:0x0525, B:232:0x052e, B:234:0x0534, B:238:0x053d, B:240:0x0546, B:241:0x0549, B:242:0x054d, B:246:0x0558, B:254:0x056c, B:256:0x0574, B:262:0x058a, B:263:0x059a, B:265:0x059e, B:267:0x05a2, B:296:0x05fd, B:270:0x05ab, B:272:0x05b4, B:274:0x05b8, B:276:0x05c0, B:278:0x05c6, B:280:0x05cb, B:281:0x05ce, B:283:0x05d4, B:284:0x05db, B:286:0x05e3, B:288:0x05e9, B:289:0x05ec, B:290:0x05ee, B:292:0x05f4, B:293:0x05f7, B:297:0x0608, B:300:0x0616, B:301:0x0626, B:303:0x062a, B:305:0x062e, B:336:0x068c, B:308:0x0638, B:310:0x0641, B:312:0x0645, B:314:0x064d, B:316:0x0653, B:318:0x0658, B:319:0x065b, B:321:0x0661, B:322:0x0668, B:324:0x0670, B:326:0x0676, B:327:0x0679, B:328:0x067b, B:330:0x0681, B:331:0x0684, B:339:0x069a, B:341:0x06a2, B:112:0x03c9, B:114:0x03cf, B:115:0x03d2, B:117:0x03da, B:149:0x0436, B:151:0x043c, B:153:0x0440, B:121:0x03e7, B:125:0x03f1, B:156:0x0446, B:158:0x044a, B:128:0x03f6, B:130:0x03fc, B:132:0x0400, B:134:0x0409, B:136:0x040f, B:140:0x0418, B:142:0x0421, B:143:0x0424, B:144:0x0428, B:147:0x042e, B:148:0x0433, B:159:0x0450, B:161:0x0458, B:162:0x045b, B:164:0x0465, B:196:0x04c1, B:198:0x04c7, B:200:0x04cb, B:168:0x0472, B:172:0x047c, B:203:0x04d1, B:205:0x04d5, B:175:0x0481, B:177:0x0487, B:179:0x048b, B:181:0x0494, B:183:0x049a, B:187:0x04a3, B:189:0x04ac, B:190:0x04af, B:191:0x04b3, B:194:0x04b9, B:195:0x04be, B:18:0x00b2, B:19:0x00bb, B:21:0x00c7, B:23:0x00d1, B:26:0x00e4, B:28:0x00e8, B:53:0x020a, B:55:0x0223, B:57:0x0233, B:59:0x0277, B:60:0x0280, B:62:0x0287, B:66:0x02a8, B:31:0x0104, B:33:0x0112, B:34:0x012d, B:36:0x014c, B:38:0x015b, B:42:0x0163, B:44:0x0184, B:46:0x01a9, B:48:0x01ca, B:50:0x01f4, B:49:0x01e4, B:51:0x0203, B:68:0x02c6, B:69:0x02d2, B:71:0x02e8, B:73:0x02ec, B:75:0x02f2, B:77:0x02f6, B:78:0x0306, B:81:0x033b, B:89:0x0361, B:84:0x034c, B:85:0x0353, B:90:0x0388), top: B:350:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x059e A[Catch: all -> 0x06b7, TryCatch #0 {all -> 0x06b7, blocks: (B:3:0x0009, B:5:0x000f, B:6:0x0019, B:8:0x0038, B:10:0x003c, B:11:0x0043, B:12:0x005a, B:15:0x009c, B:67:0x02c0, B:92:0x0392, B:95:0x039d, B:97:0x03a3, B:98:0x03a8, B:100:0x03b0, B:102:0x03b5, B:104:0x03bb, B:108:0x03c1, B:208:0x04dd, B:210:0x04e5, B:211:0x04e8, B:213:0x04f5, B:247:0x055b, B:249:0x0561, B:251:0x0565, B:217:0x0502, B:221:0x050c, B:224:0x0512, B:225:0x0517, B:245:0x0553, B:226:0x051b, B:228:0x0521, B:230:0x0525, B:232:0x052e, B:234:0x0534, B:238:0x053d, B:240:0x0546, B:241:0x0549, B:242:0x054d, B:246:0x0558, B:254:0x056c, B:256:0x0574, B:262:0x058a, B:263:0x059a, B:265:0x059e, B:267:0x05a2, B:296:0x05fd, B:270:0x05ab, B:272:0x05b4, B:274:0x05b8, B:276:0x05c0, B:278:0x05c6, B:280:0x05cb, B:281:0x05ce, B:283:0x05d4, B:284:0x05db, B:286:0x05e3, B:288:0x05e9, B:289:0x05ec, B:290:0x05ee, B:292:0x05f4, B:293:0x05f7, B:297:0x0608, B:300:0x0616, B:301:0x0626, B:303:0x062a, B:305:0x062e, B:336:0x068c, B:308:0x0638, B:310:0x0641, B:312:0x0645, B:314:0x064d, B:316:0x0653, B:318:0x0658, B:319:0x065b, B:321:0x0661, B:322:0x0668, B:324:0x0670, B:326:0x0676, B:327:0x0679, B:328:0x067b, B:330:0x0681, B:331:0x0684, B:339:0x069a, B:341:0x06a2, B:112:0x03c9, B:114:0x03cf, B:115:0x03d2, B:117:0x03da, B:149:0x0436, B:151:0x043c, B:153:0x0440, B:121:0x03e7, B:125:0x03f1, B:156:0x0446, B:158:0x044a, B:128:0x03f6, B:130:0x03fc, B:132:0x0400, B:134:0x0409, B:136:0x040f, B:140:0x0418, B:142:0x0421, B:143:0x0424, B:144:0x0428, B:147:0x042e, B:148:0x0433, B:159:0x0450, B:161:0x0458, B:162:0x045b, B:164:0x0465, B:196:0x04c1, B:198:0x04c7, B:200:0x04cb, B:168:0x0472, B:172:0x047c, B:203:0x04d1, B:205:0x04d5, B:175:0x0481, B:177:0x0487, B:179:0x048b, B:181:0x0494, B:183:0x049a, B:187:0x04a3, B:189:0x04ac, B:190:0x04af, B:191:0x04b3, B:194:0x04b9, B:195:0x04be, B:18:0x00b2, B:19:0x00bb, B:21:0x00c7, B:23:0x00d1, B:26:0x00e4, B:28:0x00e8, B:53:0x020a, B:55:0x0223, B:57:0x0233, B:59:0x0277, B:60:0x0280, B:62:0x0287, B:66:0x02a8, B:31:0x0104, B:33:0x0112, B:34:0x012d, B:36:0x014c, B:38:0x015b, B:42:0x0163, B:44:0x0184, B:46:0x01a9, B:48:0x01ca, B:50:0x01f4, B:49:0x01e4, B:51:0x0203, B:68:0x02c6, B:69:0x02d2, B:71:0x02e8, B:73:0x02ec, B:75:0x02f2, B:77:0x02f6, B:78:0x0306, B:81:0x033b, B:89:0x0361, B:84:0x034c, B:85:0x0353, B:90:0x0388), top: B:350:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0608 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x038e  */
    @Override // defpackage.ige
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(KeyEvent keyEvent, fdae fdaeVar) {
        int iNumberOfTrailingZeros;
        boolean z;
        Object obj;
        icr icrVarD;
        jee jeeVar;
        Object obj2;
        jee jeeVar2;
        fdci fdciVar;
        Object obj3;
        int size;
        jee jeeVar3;
        int iNumberOfTrailingZeros2;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                z = false;
            } else {
                long jB = iqj.b(keyEvent);
                int iA = iqj.a(keyEvent);
                char c = '\b';
                if (iqi.a(iA, 2)) {
                    cup cupVar = this.l;
                    if (cupVar == null) {
                        cupVar = new cup(3);
                        this.l = cupVar;
                    }
                    int iA2 = cuo.a(jB) * (-862048943);
                    int i = cupVar.c;
                    int i2 = iA2 ^ (iA2 << 16);
                    int i3 = i2 >>> 7;
                    int i4 = i3 & i;
                    int i5 = 0;
                    loop0: while (true) {
                        long[] jArr = cupVar.a;
                        int i6 = i4 >> 3;
                        int i7 = (i4 & 7) << 3;
                        long j = (jArr[i6] >>> i7) | ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63));
                        long j2 = i2 & 127;
                        int i8 = i3;
                        int i9 = 1;
                        long j3 = j ^ (72340172838076673L * j2);
                        long j4 = (j3 - 72340172838076673L) & (~j3) & (-9187201950435737472L);
                        while (true) {
                            if (j4 == 0) {
                                break;
                            }
                            iNumberOfTrailingZeros2 = (i4 + (Long.numberOfTrailingZeros(j4) >> 3)) & i;
                            int i10 = i9;
                            if (cupVar.b[iNumberOfTrailingZeros2] == jB) {
                                break loop0;
                            }
                            j4 &= j4 - 1;
                            i9 = i10;
                        }
                        i5 += 8;
                        i4 = (i4 + i5) & i;
                        i3 = i8;
                    }
                    cupVar.b[iNumberOfTrailingZeros2] = jB;
                } else if (iqi.a(iA, 1)) {
                    cup cupVar2 = this.l;
                    if (cupVar2 != null && cupVar2.a(jB)) {
                        cup cupVar3 = this.l;
                        if (cupVar3 != null) {
                            int iA3 = cuo.a(jB) * (-862048943);
                            int i11 = cupVar3.c;
                            int i12 = ((iA3 ^ (iA3 << 16)) >>> 7) & i11;
                            int i13 = 0;
                            loop24: while (true) {
                                long[] jArr2 = cupVar3.a;
                                int i14 = i12 >> 3;
                                int i15 = (i12 & 7) << 3;
                                long j5 = ((jArr2[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr2[i14] >>> i15);
                                long j6 = ((r3 & 127) * 72340172838076673L) ^ j5;
                                long j7 = (j6 - 72340172838076673L) & (~j6) & (-9187201950435737472L);
                                while (true) {
                                    if (j7 == 0) {
                                        break;
                                    }
                                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j7) >> 3) + i12) & i11;
                                    if (cupVar3.b[iNumberOfTrailingZeros] == jB) {
                                        break loop24;
                                    }
                                    j7 &= j7 - 1;
                                }
                                i13 += 8;
                                i12 = (i12 + i13) & i11;
                            }
                            if (iNumberOfTrailingZeros >= 0) {
                                cupVar3.d--;
                                long[] jArr3 = cupVar3.a;
                                int i16 = cupVar3.c;
                                int i17 = iNumberOfTrailingZeros >> 3;
                                int i18 = (iNumberOfTrailingZeros & 7) << 3;
                                long j8 = (jArr3[i17] & (~(255 << i18))) | (254 << i18);
                                jArr3[i17] = j8;
                                jArr3[(((iNumberOfTrailingZeros - 7) & i16) + (i16 & 7)) >> 3] = j8;
                            }
                        }
                    }
                    z = false;
                }
                FocusTargetNode focusTargetNodeH = h();
                if (focusTargetNodeH != null) {
                    if (!focusTargetNodeH.s.C) {
                        itw.d("visitLocalDescendants called on an unattached node");
                    }
                    icr icrVar = focusTargetNodeH.s;
                    if ((icrVar.u & 9216) != 0) {
                        icrVarD = null;
                        for (icr icrVar2 = icrVar.w; icrVar2 != null; icrVar2 = icrVar2.w) {
                            int i19 = icrVar2.t;
                            if ((i19 & 9216) != 0) {
                                if ((i19 & 1024) != 0) {
                                    break;
                                }
                                icrVarD = icrVar2;
                            }
                        }
                    } else {
                        icrVarD = null;
                    }
                    if (icrVarD == null) {
                    }
                    if (icrVarD == null) {
                    }
                } else if (focusTargetNodeH == null) {
                    FocusTargetNode focusTargetNode = this.c;
                    if (!focusTargetNode.s.C) {
                        itw.d("visitAncestors called on an unattached node");
                    }
                    icr icrVar3 = focusTargetNode.s.v;
                    jcr jcrVarD = jbg.d(focusTargetNode);
                    loop17: while (true) {
                        if (jcrVarD == null) {
                            obj = null;
                            break;
                        }
                        if ((jcrVarD.v.f.u & 8192) != 0) {
                            while (icrVar3 != null) {
                                if ((icrVar3.t & 8192) != 0) {
                                    hum humVar = null;
                                    icr icrVarA = icrVar3;
                                    while (icrVarA != null) {
                                        if (icrVarA instanceof iql) {
                                            obj = icrVarA;
                                            break loop17;
                                        }
                                        if ((icrVarA.t & 8192) != 0 && (icrVarA instanceof jbi)) {
                                            icr icrVar4 = ((jbi) icrVarA).E;
                                            int i20 = 0;
                                            icrVarA = icrVarA;
                                            humVar = humVar;
                                            while (icrVar4 != null) {
                                                if ((icrVar4.t & 8192) != 0) {
                                                    i20++;
                                                    humVar = humVar;
                                                    if (i20 == 1) {
                                                        icrVarA = icrVar4;
                                                    } else {
                                                        if (humVar == null) {
                                                            humVar = new hum(new icr[16]);
                                                        }
                                                        if (icrVarA != null) {
                                                            humVar.n(icrVarA);
                                                        }
                                                        humVar.n(icrVar4);
                                                        icrVarA = null;
                                                    }
                                                }
                                                icrVar4 = icrVar4.w;
                                                icrVarA = icrVarA;
                                                humVar = humVar;
                                            }
                                            if (i20 != 1) {
                                            }
                                        }
                                        icrVarA = jbg.a(humVar);
                                    }
                                }
                                icrVar3 = icrVar3.v;
                            }
                        }
                        jcrVarD = jcrVarD.s();
                        icrVar3 = (jcrVarD == null || (jeeVar = jcrVarD.v) == null) ? null : jeeVar.e;
                    }
                    iql iqlVar = (iql) obj;
                    icrVarD = iqlVar != null ? iqlVar.D() : null;
                    if (icrVarD == null) {
                        z = false;
                    } else {
                        if (!icrVarD.D().C) {
                            itw.d("visitAncestors called on an unattached node");
                        }
                        icr icrVar5 = icrVarD.D().v;
                        jcr jcrVarD2 = jbg.d(icrVarD);
                        ArrayList arrayList = null;
                        while (jcrVarD2 != null) {
                            if ((jcrVarD2.v.f.u & 8192) != 0) {
                                while (icrVar5 != null) {
                                    if ((icrVar5.t & 8192) != 0) {
                                        icr icrVarA2 = icrVar5;
                                        hum humVar2 = null;
                                        while (icrVarA2 != null) {
                                            if (icrVarA2 instanceof iql) {
                                                if (arrayList == null) {
                                                    arrayList = new ArrayList();
                                                }
                                                arrayList.add(icrVarA2);
                                            } else if ((icrVarA2.t & 8192) != 0 && (icrVarA2 instanceof jbi)) {
                                                int i21 = 0;
                                                for (icr icrVar6 = ((jbi) icrVarA2).E; icrVar6 != null; icrVar6 = icrVar6.w) {
                                                    if ((icrVar6.t & 8192) != 0) {
                                                        i21++;
                                                        if (i21 == 1) {
                                                            icrVarA2 = icrVar6;
                                                        } else {
                                                            if (humVar2 == null) {
                                                                humVar2 = new hum(new icr[16]);
                                                            }
                                                            if (icrVarA2 != null) {
                                                                humVar2.n(icrVarA2);
                                                            }
                                                            humVar2.n(icrVar6);
                                                            icrVarA2 = null;
                                                        }
                                                    }
                                                }
                                                if (i21 != 1) {
                                                }
                                            }
                                            icrVarA2 = jbg.a(humVar2);
                                        }
                                    }
                                    icrVar5 = icrVar5.v;
                                }
                            }
                            jcrVarD2 = jcrVarD2.s();
                            icrVar5 = (jcrVarD2 == null || (jeeVar3 = jcrVarD2.v) == null) ? null : jeeVar3.e;
                        }
                        if (arrayList == null || arrayList.size() - 1 < 0) {
                            icr icrVarD2 = icrVarD.D();
                            fdci fdciVar2 = new fdci();
                            fdciVar = new fdci();
                            fdciVar.a = icrVarD2;
                            while (true) {
                                obj3 = fdciVar.a;
                                if (obj3 == null) {
                                    if (obj3 instanceof iql) {
                                        if (((iql) obj3).x(keyEvent)) {
                                            break;
                                        }
                                    } else if ((((icr) obj3).t & 8192) != 0 && (obj3 instanceof jbi)) {
                                        int i22 = 0;
                                        for (icr icrVar7 = ((jbi) obj3).E; icrVar7 != null; icrVar7 = icrVar7.w) {
                                            if ((icrVar7.t & 8192) != 0) {
                                                i22++;
                                                if (i22 == 1) {
                                                    fdciVar.a = icrVar7;
                                                } else {
                                                    hum humVar3 = (hum) fdciVar2.a;
                                                    if (humVar3 == null) {
                                                        humVar3 = new hum(new icr[16]);
                                                    }
                                                    fdciVar2.a = humVar3;
                                                    icr icrVar8 = (icr) fdciVar.a;
                                                    if (icrVar8 != null) {
                                                        hum humVar4 = (hum) fdciVar2.a;
                                                        if (humVar4 != null) {
                                                            humVar4.n(icrVar8);
                                                        }
                                                        fdciVar.a = null;
                                                    }
                                                    hum humVar5 = (hum) fdciVar2.a;
                                                    if (humVar5 != null) {
                                                        humVar5.n(icrVar7);
                                                    }
                                                }
                                            }
                                        }
                                        if (i22 != 1) {
                                        }
                                    }
                                    fdciVar.a = jbg.a((hum) fdciVar2.a);
                                } else if (!((Boolean) fdaeVar.invoke()).booleanValue()) {
                                    icr icrVarD3 = icrVarD.D();
                                    fdci fdciVar3 = new fdci();
                                    fdci fdciVar4 = new fdci();
                                    fdciVar4.a = icrVarD3;
                                    while (true) {
                                        Object obj4 = fdciVar4.a;
                                        if (obj4 != null) {
                                            if (obj4 instanceof iql) {
                                                if (((iql) obj4).w(keyEvent)) {
                                                    break;
                                                }
                                            } else if ((((icr) obj4).t & 8192) != 0 && (obj4 instanceof jbi)) {
                                                int i23 = 0;
                                                for (icr icrVar9 = ((jbi) obj4).E; icrVar9 != null; icrVar9 = icrVar9.w) {
                                                    if ((icrVar9.t & 8192) != 0) {
                                                        i23++;
                                                        if (i23 == 1) {
                                                            fdciVar4.a = icrVar9;
                                                        } else {
                                                            hum humVar6 = (hum) fdciVar3.a;
                                                            if (humVar6 == null) {
                                                                humVar6 = new hum(new icr[16]);
                                                            }
                                                            fdciVar3.a = humVar6;
                                                            icr icrVar10 = (icr) fdciVar4.a;
                                                            if (icrVar10 != null) {
                                                                hum humVar7 = (hum) fdciVar3.a;
                                                                if (humVar7 != null) {
                                                                    humVar7.n(icrVar10);
                                                                }
                                                                fdciVar4.a = null;
                                                            }
                                                            hum humVar8 = (hum) fdciVar3.a;
                                                            if (humVar8 != null) {
                                                                humVar8.n(icrVar9);
                                                            }
                                                        }
                                                    }
                                                }
                                                if (i23 != 1) {
                                                    fdciVar4.a = jbg.a((hum) fdciVar3.a);
                                                }
                                            }
                                            fdciVar4.a = jbg.a((hum) fdciVar3.a);
                                        } else if (arrayList != null) {
                                            int size2 = arrayList.size();
                                            for (int i24 = 0; i24 < size2; i24++) {
                                                if (((iql) arrayList.get(i24)).w(keyEvent)) {
                                                    z = true;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            z = true;
                        } else {
                            while (true) {
                                int i25 = size - 1;
                                if (((iql) arrayList.get(size)).x(keyEvent)) {
                                    break;
                                }
                                if (i25 < 0) {
                                    break;
                                }
                                size = i25;
                            }
                            icr icrVarD22 = icrVarD.D();
                            fdci fdciVar22 = new fdci();
                            fdciVar = new fdci();
                            fdciVar.a = icrVarD22;
                            while (true) {
                                obj3 = fdciVar.a;
                                if (obj3 == null) {
                                }
                            }
                            z = true;
                        }
                    }
                } else {
                    if (!focusTargetNodeH.s.C) {
                        itw.d("visitAncestors called on an unattached node");
                    }
                    icr icrVar11 = focusTargetNodeH.s;
                    jcr jcrVarD3 = jbg.d(focusTargetNodeH);
                    loop13: while (true) {
                        if (jcrVarD3 == null) {
                            obj2 = null;
                            break;
                        }
                        if ((jcrVarD3.v.f.u & 8192) != 0) {
                            while (icrVar11 != null) {
                                if ((icrVar11.t & 8192) != 0) {
                                    hum humVar9 = null;
                                    icr icrVarA3 = icrVar11;
                                    while (icrVarA3 != null) {
                                        if (icrVarA3 instanceof iql) {
                                            obj2 = icrVarA3;
                                            break loop13;
                                        }
                                        if ((icrVarA3.t & 8192) != 0 && (icrVarA3 instanceof jbi)) {
                                            icr icrVar12 = ((jbi) icrVarA3).E;
                                            int i26 = 0;
                                            icrVarA3 = icrVarA3;
                                            humVar9 = humVar9;
                                            while (icrVar12 != null) {
                                                if ((icrVar12.t & 8192) != 0) {
                                                    i26++;
                                                    humVar9 = humVar9;
                                                    if (i26 == 1) {
                                                        icrVarA3 = icrVar12;
                                                    } else {
                                                        if (humVar9 == null) {
                                                            humVar9 = new hum(new icr[16]);
                                                        }
                                                        if (icrVarA3 != null) {
                                                            humVar9.n(icrVarA3);
                                                        }
                                                        humVar9.n(icrVar12);
                                                        icrVarA3 = null;
                                                    }
                                                }
                                                icrVar12 = icrVar12.w;
                                                icrVarA3 = icrVarA3;
                                                humVar9 = humVar9;
                                            }
                                            if (i26 != 1) {
                                            }
                                        }
                                        icrVarA3 = jbg.a(humVar9);
                                    }
                                }
                                icrVar11 = icrVar11.v;
                            }
                        }
                        jcrVarD3 = jcrVarD3.s();
                        icrVar11 = (jcrVarD3 == null || (jeeVar2 = jcrVarD3.v) == null) ? null : jeeVar2.e;
                    }
                    iql iqlVar2 = (iql) obj2;
                    if (iqlVar2 != null) {
                        icrVarD = iqlVar2.D();
                    }
                    if (icrVarD == null) {
                    }
                }
            }
            return z;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ige
    public final boolean g(boolean z, boolean z2, int i) {
        boolean z3;
        if (z) {
            i();
        } else {
            int iC = ihe.c(this.c, i);
            int i2 = iC - 1;
            if (iC == 0) {
                throw null;
            }
            if (i2 != 0) {
                if (i2 != 1 && i2 != 2) {
                    throw new fctg();
                }
                z3 = false;
                if (z3 || !z2) {
                    return z3;
                }
                this.b.invoke();
                return true;
            }
            i();
        }
        z3 = true;
        if (z3) {
        }
        return z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final FocusTargetNode h() {
        return ihf.a(this.c);
    }
}
