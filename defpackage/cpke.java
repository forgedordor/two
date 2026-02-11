package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpke implements cpjw {
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    private final dqsn j;
    private final fcsu k;
    private final fcyh l;
    private final fdjx m;
    private final fcyh n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpke(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, dqsn dqsnVar, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcyh fcyhVar, fdjx fdjxVar, fcyh fcyhVar2) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        dqsnVar.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        fcyhVar2.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
        this.e = fcsuVar5;
        this.f = fcsuVar6;
        this.g = fcsuVar7;
        this.h = fcsuVar8;
        this.j = dqsnVar;
        this.k = fcsuVar10;
        this.i = fcsuVar11;
        this.l = fcyhVar;
        this.m = fdjxVar;
        this.n = fcyhVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ConversationIdType e(cpkh cpkhVar) {
        ConversationId conversationId = cpkhVar.d;
        if (conversationId != null) {
            return barn.b(conversationId.b());
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpjw
    public final eiju a(cpkh cpkhVar) {
        return auvw.c(this.m, fcyi.a, fdjz.a, new cpkc(this, cpkhVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpjw
    public final Object b(cpkr cpkrVar, fcxy fcxyVar) {
        return eicj.a(this.n, new cpka(cpkrVar, this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpjw
    public final Object c(cpkh cpkhVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.l), new cpkb(null, this, cpkhVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(final cpkh cpkhVar, fcxy fcxyVar) {
        cpkd cpkdVar;
        ParticipantsTable.BindData bindDataN;
        Boolean bool;
        Boolean bool2;
        if (fcxyVar instanceof cpkd) {
            cpkdVar = (cpkd) fcxyVar;
            int i = cpkdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cpkdVar.c = i - Integer.MIN_VALUE;
            } else {
                cpkdVar = new cpkd(this, fcxyVar);
            }
        }
        Object objD = cpkdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cpkdVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            cpkdVar.d = cpkhVar;
            cpkdVar.c = 1;
            boolean z = cpkhVar.j;
            if (z) {
                bindDataN = ((bbca) this.a.b()).b(cpkhVar.e);
            } else {
                String str = cpkhVar.e;
                if (str != null) {
                    bindDataN = ((bbca) this.a.b()).b(str);
                } else {
                    anug anugVar = (anug) cpkhVar.f;
                    bindDataN = anugVar != null ? anugVar.n() : null;
                }
            }
            if (bindDataN == null) {
                ConversationIdType conversationIdTypeE = e(cpkhVar);
                if (conversationIdTypeE == null) {
                    objD = null;
                } else {
                    if (!z && (bool2 = cpkhVar.a) != null && bool2.booleanValue() && !fdbq.f(cpkhVar.b, true) && ((bakt) this.b.b()).d(conversationIdTypeE) != 1) {
                        throw new IllegalArgumentException("If no participant/recipient is supplied, and we're only blocking, then we must be blocking a 1:1 conversation.");
                    }
                    Boolean bool3 = cpkhVar.b;
                    if ((bool3 == null || !bool3.booleanValue()) && ((bool = cpkhVar.a) == null || !bool.booleanValue())) {
                        cpkp cpkpVar = (cpkp) this.k.b();
                        List listK = ((bakt) cpkpVar.a.b()).K(conversationIdTypeE);
                        listK.getClass();
                        objD = cpkpVar.d(listK, cpkdVar);
                    } else {
                        objD = ((cpkp) this.k.b()).b(conversationIdTypeE, cpkdVar);
                    }
                }
            } else {
                objD = bindDataN;
            }
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cpkhVar = cpkdVar.d;
            fctl.b(objD);
        }
        final ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) objD;
        return this.j.c("BlockAndReportSpamApi#updateStatusesSync", new ejxr() { // from class: cpjx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:108:0x0277  */
            /* JADX WARN: Removed duplicated region for block: B:130:0x02ca  */
            /* JADX WARN: Removed duplicated region for block: B:131:0x02cc  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x02e0  */
            /* JADX WARN: Removed duplicated region for block: B:99:0x0252  */
            @Override // defpackage.ejxr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() {
                bvdk bvdkVarS;
                cryl crylVarB;
                boolean z2;
                String str2;
                cryl crylVar;
                ParticipantsTable.BindData bindData2;
                cpke cpkeVar;
                cruf crufVar;
                boolean z3;
                crvl crvlVarB;
                String strT;
                cpjr cpjrVarB;
                String strT2;
                Boolean bool4;
                bvdk bvdkVarA;
                cpke cpkeVar2;
                ConversationIdType conversationIdType;
                String str3;
                cpkq cpkqVar = (cpkq) cpkr.a.createBuilder();
                cpkqVar.getClass();
                cpkh cpkhVar2 = cpkhVar;
                ConversationIdType conversationIdTypeE2 = cpke.e(cpkhVar2);
                if (conversationIdTypeE2 != null) {
                    cpkqVar.copyOnWrite();
                    cpkr cpkrVar = (cpkr) cpkqVar.instance;
                    cpkrVar.b |= 8;
                    cpkrVar.f = conversationIdTypeE2.a;
                }
                ParticipantsTable.BindData bindData3 = bindData;
                if (bindData3 != null) {
                    String strR = bindData3.R();
                    cpkqVar.copyOnWrite();
                    cpkr cpkrVar2 = (cpkr) cpkqVar.instance;
                    strR.getClass();
                    cpkrVar2.b |= 4;
                    cpkrVar2.e = strR;
                } else if (cpkhVar2.a != null || conversationIdTypeE2 == null) {
                    return null;
                }
                cpke cpkeVar3 = this.a;
                Boolean bool5 = cpkhVar2.a;
                if (bool5 == null || cpkhVar2.b == null || conversationIdTypeE2 == null) {
                    bvdkVarS = null;
                    crylVarB = null;
                } else {
                    bvdkVarS = ((bakt) cpkeVar3.b.b()).s(conversationIdTypeE2);
                    crylVarB = ((cryk) cpkeVar3.i.b()).b(bindData3, bvdkVarS);
                }
                ConversationIdType conversationIdTypeE3 = cpke.e(cpkhVar2);
                boolean z4 = cpkhVar2.j;
                if (z4) {
                    cpkr cpkrVar3 = cpkhVar2.k;
                    cpkrVar3.getClass();
                    if ((cpkrVar3.b & 2) != 0) {
                        cruf crufVar2 = (cruf) cpkeVar3.d.b();
                        crvl crvlVar = cpkrVar3.d;
                        if (crvlVar == null) {
                            crvlVar = crvl.a;
                        }
                        crvlVar.getClass();
                        crylVar = crylVarB;
                        elka elkaVar = cpkhVar2.h;
                        elkaVar.getClass();
                        int i3 = cpkhVar2.m;
                        bvdk bvdkVarA2 = (crvlVar.b & 16) != 0 ? bvdk.a(crvlVar.g) : null;
                        int i4 = crvlVar.b;
                        if ((i4 & 8) != 0) {
                            cpkeVar2 = cpkeVar3;
                            conversationIdType = new ConversationIdType(crvlVar.f);
                            if (conversationIdType.b()) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                        } else {
                            cpkeVar2 = cpkeVar3;
                            conversationIdType = null;
                        }
                        if ((i4 & 1) != 0) {
                            str3 = crvlVar.c;
                            if (str3.length() <= 0) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                        } else {
                            str3 = null;
                        }
                        boolean z5 = crvlVar.d;
                        csdn csdnVarA = csdm.a(crvlVar.e);
                        boolean z6 = crvlVar.h;
                        ConversationIdType conversationIdType2 = conversationIdType;
                        boolean z7 = crvlVar.i;
                        int iB = eofq.b(crvlVar.j);
                        String str4 = str3;
                        z2 = z4;
                        str2 = "Failed requirement.";
                        crvlVarB = crufVar2.b(new crui(z5, conversationIdType2, str4, null, z6, z7, elkaVar, crylVar, null, iB == 0 ? 2 : iB, i3, 2, true, bvdkVarA2, csdnVarA));
                        bindData2 = bindData3;
                        cpkeVar = cpkeVar2;
                    } else {
                        z2 = z4;
                        str2 = "Failed requirement.";
                        bindData2 = bindData3;
                        cpkeVar = cpkeVar3;
                        crylVar = crylVarB;
                        crvlVarB = null;
                    }
                } else {
                    z2 = z4;
                    str2 = "Failed requirement.";
                    crylVar = crylVarB;
                    Boolean bool6 = cpkhVar2.b;
                    if (bool6 != null) {
                        cruf crufVar3 = (cruf) cpkeVar3.d.b();
                        boolean zBooleanValue = bool6.booleanValue();
                        String strR2 = bindData3 != null ? bindData3.R() : null;
                        csdl csdlVar = cpkhVar2.c;
                        csdlVar.getClass();
                        String str5 = strR2;
                        boolean z8 = cpkhVar2.g;
                        if (bool5 == null) {
                            crufVar = crufVar3;
                            z3 = true;
                        } else {
                            crufVar = crufVar3;
                            z3 = false;
                        }
                        elka elkaVar2 = cpkhVar2.h;
                        elkaVar2.getClass();
                        bindData2 = bindData3;
                        cpkeVar = cpkeVar3;
                        crui cruiVarB = cruh.b(zBooleanValue, conversationIdTypeE3, str5, csdlVar, z8, z3, elkaVar2, crylVar, cpkhVar2.i, cpkhVar2.l, cpkhVar2.m, cpkhVar2.n, 20);
                        crylVar = crylVar;
                        crvlVarB = crufVar.b(cruiVarB);
                    } else {
                        bindData2 = bindData3;
                        cpkeVar = cpkeVar3;
                        crvlVarB = null;
                    }
                }
                if (crvlVarB != null) {
                    cpkqVar.copyOnWrite();
                    cpkr cpkrVar4 = (cpkr) cpkqVar.instance;
                    cpkrVar4.d = crvlVarB;
                    cpkrVar4.b |= 2;
                }
                if (z2) {
                    cpkr cpkrVar5 = cpkhVar2.k;
                    cpkrVar5.getClass();
                    if ((cpkrVar5.b & 1) != 0) {
                        cpjp cpjpVar = (cpjp) cpkeVar.c.b();
                        cpjr cpjrVar = cpkrVar5.c;
                        if (cpjrVar == null) {
                            cpjrVar = cpjr.a;
                        }
                        cpjrVar.getClass();
                        int i5 = cpkhVar2.m;
                        String str6 = cpjrVar.c;
                        str6.getClass();
                        if (str6.length() <= 0) {
                            throw new IllegalArgumentException(str2);
                        }
                        bvdk bvdkVarA3 = (cpjrVar.b & 4) != 0 ? bvdk.a(cpjrVar.e) : null;
                        boolean z9 = cpjrVar.d;
                        boolean z10 = cpjrVar.f;
                        boolean z11 = cpjrVar.g;
                        int iB2 = eofq.b(cpjrVar.h);
                        cpjrVarB = cpjpVar.b(new cpin(z9, str6, z10, z11, crylVar, iB2 == 0 ? 2 : iB2, i5, 2, true, bvdkVarA3));
                    } else {
                        cpjrVarB = null;
                    }
                } else if (bool5 != null && bindData2 != null && (strT = bindData2.T()) != null && strT.length() != 0) {
                    cpjp cpjpVar2 = (cpjp) cpkeVar.c.b();
                    boolean zBooleanValue2 = bool5.booleanValue();
                    String strT3 = bindData2.T();
                    strT3.getClass();
                    cpjrVarB = cpjpVar2.b(cpim.a(zBooleanValue2, strT3, cpkhVar2.b == null, false, crylVar, cpkhVar2.l, cpkhVar2.m, cpkhVar2.n, 4));
                }
                if (cpjrVarB != null) {
                    cpkqVar.copyOnWrite();
                    cpkr cpkrVar6 = (cpkr) cpkqVar.instance;
                    cpkrVar6.c = cpjrVarB;
                    cpkrVar6.b |= 1;
                }
                ConversationIdType conversationIdTypeE4 = cpke.e(cpkhVar2);
                if (cpkhVar2.l == 3 && conversationIdTypeE4 != null) {
                    if (cpke.e(cpkhVar2) != null) {
                        if (z2) {
                            cpkr cpkrVar7 = cpkhVar2.k;
                            bvdkVarA = (cpkrVar7 == null || (cpkrVar7.b & 16) == 0) ? null : bvdk.a(cpkrVar7.g);
                            if (bvdkVarA != null && ((cpgf) cpkeVar.e.b()).a(conversationIdTypeE4, bvdkVarA, cpkhVar2.h)) {
                                if (bvdkVarS != null && bvdkVarA == bvdk.SPAM_FOLDER) {
                                    int i6 = bvdk.UNARCHIVED.h;
                                    cpkqVar.copyOnWrite();
                                    cpkr cpkrVar8 = (cpkr) cpkqVar.instance;
                                    cpkrVar8.b |= 16;
                                    cpkrVar8.g = i6;
                                } else if (bvdkVarS != null) {
                                    int i7 = bvdk.SPAM_FOLDER.h;
                                    cpkqVar.copyOnWrite();
                                    cpkr cpkrVar9 = (cpkr) cpkqVar.instance;
                                    cpkrVar9.b |= 16;
                                    cpkrVar9.g = i7;
                                } else {
                                    cpkqVar.copyOnWrite();
                                    cpkr cpkrVar10 = (cpkr) cpkqVar.instance;
                                    cpkrVar10.b |= 16;
                                    cpkrVar10.g = bvdkVarS.h;
                                }
                            }
                        } else {
                            if (bool5 != null && (bool4 = cpkhVar2.b) != null) {
                                bvdkVarA = bool4.booleanValue() ? bvdk.SPAM_FOLDER : bvdk.UNARCHIVED;
                            }
                            if (bvdkVarA != null) {
                                if (bvdkVarS != null) {
                                    if (bvdkVarS != null) {
                                    }
                                }
                            }
                        }
                    }
                }
                final ConversationIdType conversationIdTypeE5 = cpke.e(cpkhVar2);
                if (((Boolean) ((cczi) crtr.b.get()).e()).booleanValue() && !z2 && cpkhVar2.b == null) {
                    bool5.getClass();
                    if (bool5.booleanValue() && bindData2 != null && (strT2 = bindData2.T()) != null && strT2.length() != 0 && conversationIdTypeE5 != null) {
                        Optional optional = (Optional) cpkeVar.h.b();
                        final fdap fdapVar = new fdap() { // from class: cpjy
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                csiw csiwVar = (csiw) obj;
                                csiwVar.getClass();
                                csiwVar.a(conversationIdTypeE5, true, csir.e);
                                return fctx.a;
                            }
                        };
                        optional.ifPresent(new Consumer() { // from class: cpjz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                fdapVar.invoke(obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }
                }
                return cpkqVar.build();
            }
        });
    }
}
