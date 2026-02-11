package defpackage;

import androidx.compose.ui.focus.FocusTargetNode;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class igr {
    public static final igr a = new igr();
    public static final igr b = new igr();
    public static final igr c = new igr();
    public final hum d = new hum(new igu[16]);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x004c, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(fdap fdapVar) {
        if (this == a) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        hum humVar = this.d;
        int i = humVar.b;
        if (i == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        Object[] objArr = humVar.a;
        boolean z = false;
        for (int i2 = 0; i2 < i; i2++) {
            igu iguVar = (igu) objArr[i2];
            if (!iguVar.D().C) {
                itw.d("visitChildren called on an unattached node");
            }
            hum humVar2 = new hum(new icr[16]);
            icr icrVar = iguVar.D().w;
            if (icrVar == null) {
                jbg.j(humVar2, iguVar.D());
            } else {
                humVar2.n(icrVar);
            }
            while (true) {
                int i3 = humVar2.b;
                if (i3 != 0) {
                    icr icrVarA = (icr) humVar2.c(i3 - 1);
                    if ((icrVarA.u & 1024) == 0) {
                        jbg.j(humVar2, icrVarA);
                    } else {
                        while (true) {
                            if (icrVarA == null) {
                                break;
                            }
                            if ((icrVarA.t & 1024) != 0) {
                                hum humVar3 = null;
                                while (icrVarA != null) {
                                    if (icrVarA instanceof FocusTargetNode) {
                                        FocusTargetNode focusTargetNode = (FocusTargetNode) icrVarA;
                                        if (((igo) focusTargetNode.e()).a ? ((Boolean) fdapVar.invoke(focusTargetNode)).booleanValue() : ihl.b(focusTargetNode, 7, fdapVar)) {
                                            z = true;
                                            break;
                                        }
                                    } else if ((icrVarA.t & 1024) != 0 && (icrVarA instanceof jbi)) {
                                        int i4 = 0;
                                        for (icr icrVar2 = ((jbi) icrVarA).E; icrVar2 != null; icrVar2 = icrVar2.w) {
                                            if ((icrVar2.t & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    icrVarA = icrVar2;
                                                } else {
                                                    if (humVar3 == null) {
                                                        humVar3 = new hum(new icr[16]);
                                                    }
                                                    if (icrVarA != null) {
                                                        humVar3.n(icrVarA);
                                                    }
                                                    humVar3.n(icrVar2);
                                                    icrVarA = null;
                                                }
                                            }
                                        }
                                        if (i4 != 1) {
                                        }
                                    }
                                    icrVarA = jbg.a(humVar3);
                                }
                            } else {
                                icrVarA = icrVarA.w;
                            }
                        }
                    }
                }
            }
        }
        return z;
    }
}
