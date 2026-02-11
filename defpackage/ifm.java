package defpackage;

import androidx.compose.ui.focus.FocusTargetNode;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ifm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3 A[PHI: r0
      0x00a3: PHI (r0v10 int) = (r0v5 int), (r0v6 int), (r0v7 int), (r0v8 int) binds: [B:55:0x00a1, B:58:0x00aa, B:61:0x00b2, B:64:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(FocusTargetNode focusTargetNode, int i, fdap fdapVar) {
        int i2;
        icr icrVarA;
        iuo iuoVarG;
        jee jeeVar;
        if (!focusTargetNode.s.C) {
            itw.d("visitAncestors called on an unattached node");
        }
        icr icrVar = focusTargetNode.s.v;
        jcr jcrVarD = jbg.d(focusTargetNode);
        loop0: while (true) {
            i2 = 1;
            if (jcrVarD == null) {
                icrVarA = null;
                break;
            }
            if ((jcrVarD.v.f.u & 1024) != 0) {
                while (icrVar != null) {
                    if ((icrVar.t & 1024) != 0) {
                        icrVarA = icrVar;
                        hum humVar = null;
                        while (icrVarA != null) {
                            if (icrVarA instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((icrVarA.t & 1024) != 0 && (icrVarA instanceof jbi)) {
                                int i3 = 0;
                                for (icr icrVar2 = ((jbi) icrVarA).E; icrVar2 != null; icrVar2 = icrVar2.w) {
                                    if ((icrVar2.t & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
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
                                if (i3 != 1) {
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
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) icrVarA;
        if ((focusTargetNode2 != null && fdbq.f(focusTargetNode2.g(), focusTargetNode.g())) || (iuoVarG = focusTargetNode.g()) == null) {
            return null;
        }
        int i4 = 5;
        if (ifq.b(i, 5)) {
            i2 = i4;
        } else {
            i4 = 6;
            if (!ifq.b(i, 6)) {
                i4 = 3;
                if (!ifq.b(i, 3)) {
                    i4 = 4;
                    if (!ifq.b(i, 4)) {
                        if (ifq.b(i, 1)) {
                            i2 = 2;
                        } else if (!ifq.b(i, 2)) {
                            throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                        }
                    }
                }
            }
        }
        return iuoVarG.a(i2, fdapVar);
    }
}
