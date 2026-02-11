package defpackage;

import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.platform.AndroidComposeView;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ihf {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final FocusTargetNode a(FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNode2 = ((FocusOwnerImpl) ((AndroidComposeView) jbg.f(focusTargetNode)).i).h;
        if (focusTargetNode2 == null || !focusTargetNode2.C) {
            return null;
        }
        return focusTargetNode2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0062, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x001b, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final FocusTargetNode b(FocusTargetNode focusTargetNode) {
        icr icrVar = focusTargetNode.s;
        if (icrVar.C) {
            hum humVar = new hum(new icr[16]);
            icr icrVar2 = icrVar.w;
            if (icrVar2 == null) {
                jbg.j(humVar, icrVar);
            } else {
                humVar.n(icrVar2);
            }
            loop0: while (true) {
                int i = humVar.b;
                if (i == 0) {
                    break;
                }
                icr icrVarA = (icr) humVar.c(i - 1);
                if ((icrVarA.u & 1024) == 0) {
                    jbg.j(humVar, icrVarA);
                } else {
                    while (true) {
                        if (icrVarA == null) {
                            break;
                        }
                        if ((icrVarA.t & 1024) != 0) {
                            hum humVar2 = null;
                            while (icrVarA != null) {
                                if (icrVarA instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode2 = (FocusTargetNode) icrVarA;
                                    if (focusTargetNode2.s.C) {
                                        int iOrdinal = focusTargetNode2.f().ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            break loop0;
                                        }
                                        if (iOrdinal != 3) {
                                            throw new fctg();
                                        }
                                    }
                                } else if ((icrVarA.t & 1024) != 0 && (icrVarA instanceof jbi)) {
                                    int i2 = 0;
                                    for (icr icrVar3 = ((jbi) icrVarA).E; icrVar3 != null; icrVar3 = icrVar3.w) {
                                        if ((icrVar3.t & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                icrVarA = icrVar3;
                                            } else {
                                                if (humVar2 == null) {
                                                    humVar2 = new hum(new icr[16]);
                                                }
                                                if (icrVarA != null) {
                                                    humVar2.n(icrVarA);
                                                }
                                                humVar2.n(icrVar3);
                                                icrVarA = null;
                                            }
                                        }
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                icrVarA = jbg.a(humVar2);
                            }
                        } else {
                            icrVarA = icrVarA.w;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ihu c(FocusTargetNode focusTargetNode) {
        jer jerVar = focusTargetNode.y;
        return jerVar != null ? ivz.g(jerVar).o(jerVar, false) : ihu.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean d(FocusTargetNode focusTargetNode) {
        jcr jcrVar;
        jer jerVar;
        jcr jcrVar2;
        jer jerVar2 = focusTargetNode.y;
        return (jerVar2 == null || (jcrVar = jerVar2.t) == null || !jcrVar.f() || (jerVar = focusTargetNode.y) == null || (jcrVar2 = jerVar.t) == null || !jcrVar2.d()) ? false : true;
    }
}
