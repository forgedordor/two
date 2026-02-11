package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.function.Consumer$CC;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cccm implements ccbo {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/ReceivedCommitProcessor");
    private final cbqj b;
    private final fcsu c;
    private final ccrj d;
    private final awlc e;
    private final ccpm f;
    private final atvy g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cccm(cbqj cbqjVar, fcsu fcsuVar, ccrj ccrjVar, awlc awlcVar, ccpm ccpmVar, atvy atvyVar) {
        cbqjVar.getClass();
        fcsuVar.getClass();
        ccrjVar.getClass();
        awlcVar.getClass();
        ccpmVar.getClass();
        atvyVar.getClass();
        this.b = cbqjVar;
        this.c = fcsuVar;
        this.d = ccrjVar;
        this.e = awlcVar;
        this.f = ccpmVar;
        this.g = atvyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object d(aufh aufhVar, ccep ccepVar) {
        String str = aufhVar.k;
        str.getClass();
        String str2 = aufhVar.j;
        str2.getClass();
        aubq aubqVar = aufhVar.d;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        aubqVar.getClass();
        cbqj cbqjVar = this.b;
        ConversationIdType conversationIdTypeB = cbqjVar.b(aubqVar, str);
        if (conversationIdTypeB == null) {
            throw new IllegalArgumentException("The RCS conversation does not exist for the incoming message ".concat(str2));
        }
        awjl awjlVarA = this.g.a(aufhVar);
        aubq aubqVar2 = aufhVar.h;
        if (aubqVar2 == null) {
            aubqVar2 = aubq.a;
        }
        aubq aubqVar3 = aubqVar2;
        aubqVar3.getClass();
        boolean zF = cbqjVar.f(conversationIdTypeB, awjlVarA, aubqVar3, cbqz.c, null, cbqw.a(ccepVar.a));
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleE2eeMls");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.s, conversationIdTypeB);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/ReceivedCommitProcessor", "upgrade", 188, "ReceivedCommitProcessor.kt")).t("New MLS update to conversation? %b.", Boolean.valueOf(zF));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:196:0x0033 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x00a7 */
    /* JADX DEBUG: Type inference failed for r11v2. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r2v23. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r9v2. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r9v8. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x036b, code lost:
    
        if (r0 != r4) goto L135;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03af A[Catch: all -> 0x0049, TryCatch #3 {all -> 0x0049, blocks: (B:17:0x0044, B:175:0x0443, B:169:0x0426, B:171:0x042b, B:149:0x03ab, B:151:0x03af, B:153:0x03b5, B:154:0x03b9, B:156:0x03bf, B:158:0x03ca, B:161:0x03da, B:78:0x024c), top: B:196:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03bf A[Catch: all -> 0x0049, TryCatch #3 {all -> 0x0049, blocks: (B:17:0x0044, B:175:0x0443, B:169:0x0426, B:171:0x042b, B:149:0x03ab, B:151:0x03af, B:153:0x03b5, B:154:0x03b9, B:156:0x03bf, B:158:0x03ca, B:161:0x03da, B:78:0x024c), top: B:196:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x042b A[Catch: all -> 0x0049, TryCatch #3 {all -> 0x0049, blocks: (B:17:0x0044, B:175:0x0443, B:169:0x0426, B:171:0x042b, B:149:0x03ab, B:151:0x03af, B:153:0x03b5, B:154:0x03b9, B:156:0x03bf, B:158:0x03ca, B:161:0x03da, B:78:0x024c), top: B:196:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x037d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x028a A[Catch: all -> 0x044f, TryCatch #8 {all -> 0x044f, blocks: (B:83:0x0286, B:85:0x028a, B:87:0x02af, B:89:0x02b3, B:91:0x02ba, B:93:0x02c5, B:106:0x02f1, B:125:0x0332, B:109:0x02f9, B:110:0x02fe, B:112:0x0304, B:114:0x0315, B:116:0x0319, B:96:0x02cd, B:97:0x02d3, B:99:0x02d9, B:101:0x02e6, B:103:0x02ea, B:90:0x02b8), top: B:207:0x0286 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b3 A[Catch: all -> 0x044f, TryCatch #8 {all -> 0x044f, blocks: (B:83:0x0286, B:85:0x028a, B:87:0x02af, B:89:0x02b3, B:91:0x02ba, B:93:0x02c5, B:106:0x02f1, B:125:0x0332, B:109:0x02f9, B:110:0x02fe, B:112:0x0304, B:114:0x0315, B:116:0x0319, B:96:0x02cd, B:97:0x02d3, B:99:0x02d9, B:101:0x02e6, B:103:0x02ea, B:90:0x02b8), top: B:207:0x0286 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02b8 A[Catch: all -> 0x044f, TryCatch #8 {all -> 0x044f, blocks: (B:83:0x0286, B:85:0x028a, B:87:0x02af, B:89:0x02b3, B:91:0x02ba, B:93:0x02c5, B:106:0x02f1, B:125:0x0332, B:109:0x02f9, B:110:0x02fe, B:112:0x0304, B:114:0x0315, B:116:0x0319, B:96:0x02cd, B:97:0x02d3, B:99:0x02d9, B:101:0x02e6, B:103:0x02ea, B:90:0x02b8), top: B:207:0x0286 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c5 A[Catch: all -> 0x044f, TryCatch #8 {all -> 0x044f, blocks: (B:83:0x0286, B:85:0x028a, B:87:0x02af, B:89:0x02b3, B:91:0x02ba, B:93:0x02c5, B:106:0x02f1, B:125:0x0332, B:109:0x02f9, B:110:0x02fe, B:112:0x0304, B:114:0x0315, B:116:0x0319, B:96:0x02cd, B:97:0x02d3, B:99:0x02d9, B:101:0x02e6, B:103:0x02ea, B:90:0x02b8), top: B:207:0x0286 }] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r23v0, types: [cccm] */
    /* JADX WARN: Type inference failed for: r2v0, types: [epun] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v60 */
    @Override // defpackage.ccbo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cbwd cbwdVar, epun epunVar, fcxy fcxyVar) throws Throwable {
        cccl ccclVar;
        eieu eieuVar;
        Throwable th;
        eput eputVar;
        ccep ccepVar;
        String str;
        String str2;
        Object obj;
        char c;
        int iA;
        char c2;
        int i;
        aufh aufhVar;
        eput eputVar2;
        ccep ccepVar2;
        ccep ccepVar3;
        cbyz cbyzVar;
        eieu eieuVar2;
        int i2;
        eieu eieuVar3;
        String str3;
        akim akimVar;
        eieu eieuVar4;
        String str4;
        String str5;
        Object obj2;
        Collection<eprf> collection;
        int i3;
        int i4;
        cbwd cbwdVar2;
        int i5;
        aufh aufhVar2;
        cbwd cbwdVar3;
        eieu eieuVar5;
        cbwd cbwdVar4;
        eieu eieuVar6;
        final ccep ccepVar4;
        eput eputVar3;
        int iA2;
        final aufh aufhVar3;
        eieu eieuVar7;
        eieu eieuVar8;
        eieu eieuVar9;
        cbwd cbwdVar5 = cbwdVar;
        ?? r2 = epunVar;
        if (fcxyVar instanceof cccl) {
            ccclVar = (cccl) fcxyVar;
            int i6 = ccclVar.f;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                ccclVar.f = i6 - Integer.MIN_VALUE;
            } else {
                ccclVar = new cccl(this, fcxyVar);
            }
        }
        cccl ccclVar2 = ccclVar;
        Object objD = ccclVar2.d;
        fcyl fcylVar = fcyl.a;
        int i7 = ccclVar2.f;
        ?? r6 = 4;
        int i8 = 1;
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            r6 = r2;
        }
        if (i7 != 0) {
            if (i7 == 1) {
                ?? r0 = ccclVar2.b;
                ccep ccepVar5 = (ccep) ccclVar2.a;
                ccep ccepVar6 = ccclVar2.j;
                aufh aufhVar4 = ccclVar2.i;
                eput eputVar4 = ccclVar2.h;
                eieu eieuVar10 = ccclVar2.k;
                cbwd cbwdVar6 = ccclVar2.g;
                try {
                    fctl.b(objD);
                    str = "ReceivedCommitProcessor.kt";
                    str2 = "com/google/android/apps/messaging/shared/e2ee/mls/core/processors/ReceivedCommitProcessor";
                    obj = "BugleE2eeMls";
                    i = 1;
                    c2 = 3;
                    aufhVar = aufhVar4;
                    eputVar2 = eputVar4;
                    ccepVar2 = ccepVar5;
                    ccepVar3 = ccepVar6;
                    eieuVar2 = eieuVar10;
                    c = 4;
                    cbyzVar = r0;
                    cbwdVar5 = cbwdVar6;
                    str3 = aufhVar.k;
                    str3.getClass();
                    akimVar = akim.g;
                    ccclVar2.g = cbwdVar5;
                    ccclVar2.k = eieuVar2;
                    ccclVar2.h = eputVar2;
                    ccclVar2.i = aufhVar;
                    ccclVar2.j = ccepVar3;
                    ccclVar2.a = null;
                    ccclVar2.b = null;
                    ccclVar2.f = 2;
                    int i9 = i;
                    if (cbyy.a(cbyzVar, ccepVar2, (ccpl) objD, str3, akimVar, ccclVar2) != fcylVar) {
                        ccepVar = ccepVar3;
                        eputVar = eputVar2;
                        i8 = i9;
                        i2 = 2;
                        eieuVar3 = eieuVar2;
                        if (eputVar.b == i8) {
                        }
                        collection = (eputVar.b == i2 ? (eprh) eputVar.c : eprh.a).b;
                        collection.getClass();
                        if (collection.isEmpty()) {
                        }
                    }
                    return fcylVar;
                } catch (Throwable th4) {
                    th = th4;
                    eieuVar = eieuVar10;
                }
            } else if (i7 == 2) {
                ccep ccepVar7 = ccclVar2.j;
                aufh aufhVar5 = ccclVar2.i;
                eput eputVar5 = ccclVar2.h;
                eieu eieuVar11 = ccclVar2.k;
                cbwd cbwdVar7 = ccclVar2.g;
                fctl.b(objD);
                ccepVar = ccepVar7;
                cbwdVar5 = cbwdVar7;
                eputVar = eputVar5;
                i2 = 2;
                str = "ReceivedCommitProcessor.kt";
                str2 = "com/google/android/apps/messaging/shared/e2ee/mls/core/processors/ReceivedCommitProcessor";
                obj = "BugleE2eeMls";
                aufhVar = aufhVar5;
                eieuVar3 = eieuVar11;
                try {
                    if (eputVar.b == i8) {
                        ekrw ekrwVarH = a.h();
                        obj2 = obj;
                        ekrwVarH.X(eksq.a, obj2);
                        str4 = str;
                        str5 = str2;
                        ((ekrd) ekrwVarH.h(str5, "process", 80, str4)).q("Self has been kicked out of the group.");
                    } else {
                        str4 = str;
                        str5 = str2;
                        obj2 = obj;
                    }
                    collection = (eputVar.b == i2 ? (eprh) eputVar.c : eprh.a).b;
                    collection.getClass();
                    if (collection.isEmpty()) {
                        eieuVar8 = eieuVar3;
                        r2 = eieuVar8;
                        if (eputVar.b == 3) {
                        }
                        ccag ccagVar = new ccag(cbwdVar5, ccam.c);
                        fczl.a(r2, null);
                        return ccagVar;
                    }
                    if (collection.isEmpty()) {
                        i3 = 0;
                    } else {
                        ?? it = collection.iterator();
                        int i10 = 0;
                        while (it.hasNext()) {
                            if (((eprf) it.next()).b == 6 && (i10 = i10 + 1) < 0) {
                                fcva.l();
                            }
                        }
                        i3 = i10;
                    }
                    if (collection.isEmpty()) {
                        i4 = 0;
                    } else {
                        Iterator it2 = collection.iterator();
                        int i11 = 0;
                        while (it2.hasNext()) {
                            Iterator it3 = it2;
                            int i12 = i11;
                            if (((eprf) it2.next()).b == 7) {
                                i11 = i12 + 1;
                                if (i11 < 0) {
                                    fcva.l();
                                }
                                it2 = it3;
                            } else {
                                it2 = it3;
                                i11 = i12;
                            }
                        }
                        i4 = i11;
                    }
                    if (i3 <= 0 && i4 <= 0) {
                        cbwdVar4 = cbwdVar5;
                        eieuVar6 = eieuVar3;
                        ccepVar4 = ccepVar;
                        eputVar3 = eputVar;
                        if (collection instanceof Collection) {
                        }
                        while (r3.hasNext()) {
                        }
                        eputVar = eputVar3;
                        eieuVar9 = eieuVar6;
                        ccepVar = ccepVar4;
                        cbwdVar5 = cbwdVar4;
                        eieuVar8 = eieuVar9;
                        r2 = eieuVar8;
                        if (eputVar.b == 3) {
                        }
                        ccag ccagVar2 = new ccag(cbwdVar5, ccam.c);
                        fczl.a(r2, null);
                        return ccagVar2;
                    }
                    if (i3 > 0) {
                        ccclVar2.g = cbwdVar5;
                        ccclVar2.k = eieuVar3;
                        ccclVar2.h = eputVar;
                        ccclVar2.i = aufhVar;
                        ccclVar2.j = ccepVar;
                        ccclVar2.a = collection;
                        ccclVar2.c = i4;
                        ccclVar2.f = 3;
                        ekrw ekrwVarH2 = a.h();
                        cbwdVar2 = cbwdVar5;
                        ekrwVarH2.X(eksq.a, obj2);
                        eieuVar4 = eieuVar3;
                        try {
                            ((ekrd) ekrwVarH2.h(str5, "handleAddedMember", 160, str4)).B("Number of members are added to MLS group %s: %d", ccepVar.a, i3);
                            Object objD2 = d(aufhVar, ccepVar);
                            if (objD2 != fcylVar) {
                                objD2 = fctx.a;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            th = th;
                            eieuVar = eieuVar4;
                            throw th;
                        }
                    } else {
                        cbwdVar2 = cbwdVar5;
                        eieuVar4 = eieuVar3;
                    }
                    i5 = i4;
                    aufhVar2 = aufhVar;
                    cbwdVar3 = cbwdVar2;
                    eieuVar5 = eieuVar4;
                    if (i5 <= 0) {
                    }
                    eieuVar6 = eieuVar7;
                    aufhVar = aufhVar2;
                    cbwdVar4 = cbwdVar3;
                    ccepVar4 = ccepVar;
                    eputVar3 = eputVar;
                    if (collection instanceof Collection) {
                    }
                    while (r3.hasNext()) {
                    }
                    eputVar = eputVar3;
                    eieuVar9 = eieuVar6;
                    ccepVar = ccepVar4;
                    cbwdVar5 = cbwdVar4;
                    eieuVar8 = eieuVar9;
                    r2 = eieuVar8;
                    if (eputVar.b == 3) {
                    }
                    ccag ccagVar22 = new ccag(cbwdVar5, ccam.c);
                    fczl.a(r2, null);
                    return ccagVar22;
                } catch (Throwable th6) {
                    th = th6;
                    eieuVar4 = eieuVar3;
                }
            } else {
                if (i7 != 3) {
                    if (i7 != 4) {
                        if (i7 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        eieu eieuVar12 = ccclVar2.k;
                        cbwdVar5 = ccclVar2.g;
                        fctl.b(objD);
                        r2 = eieuVar12;
                        ccag ccagVar222 = new ccag(cbwdVar5, ccam.c);
                        fczl.a(r2, null);
                        return ccagVar222;
                    }
                    ccepVar4 = ccclVar2.j;
                    aufhVar3 = ccclVar2.i;
                    eputVar3 = ccclVar2.h;
                    eieu eieuVar13 = ccclVar2.k;
                    cbwdVar4 = ccclVar2.g;
                    fctl.b(objD);
                    r6 = eieuVar13;
                    final ccpl ccplVar = (ccpl) objD;
                    this.e.d(new Consumer() { // from class: cccj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj3) {
                            ezol ezolVarA;
                            cbzl cbzlVar = (cbzl) obj3;
                            cbzlVar.getClass();
                            aubq aubqVar = aufhVar3.d;
                            if (aubqVar == null) {
                                aubqVar = aubq.a;
                            }
                            aubqVar.getClass();
                            aubp aubpVarB = aubp.b(aubqVar.c);
                            if (aubpVarB == null) {
                                aubpVarB = aubp.UNKNOWN_TYPE;
                            }
                            int iOrdinal = aubpVarB.ordinal();
                            if (iOrdinal == 1) {
                                ezok ezokVar = (ezok) ezol.a.createBuilder();
                                ezokVar.getClass();
                                eymt.d(felm.PHONE_NUMBER, ezokVar);
                                String str6 = aubqVar.d;
                                str6.getClass();
                                eymt.c(str6, ezokVar);
                                eymt.b("RCS", ezokVar);
                                ezolVarA = eymt.a(ezokVar);
                            } else {
                                if (iOrdinal != 2) {
                                    aubp aubpVarB2 = aubp.b(aubqVar.c);
                                    if (aubpVarB2 == null) {
                                        aubpVarB2 = aubp.UNKNOWN_TYPE;
                                    }
                                    Objects.toString(aubpVarB2);
                                    throw new IllegalStateException("Unsupported ChatEndpoint type: ".concat(String.valueOf(aubpVarB2)));
                                }
                                ezok ezokVar2 = (ezok) ezol.a.createBuilder();
                                ezokVar2.getClass();
                                eymt.d(felm.GROUP_ID, ezokVar2);
                                String str7 = aubqVar.d;
                                str7.getClass();
                                eymt.c(str7, ezokVar2);
                                eymt.b("RCS", ezokVar2);
                                ezolVarA = eymt.a(ezokVar2);
                            }
                            cbzlVar.e(ccepVar4, ezolVarA, ccplVar);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    aufhVar = aufhVar3;
                    eputVar = eputVar3;
                    eieuVar9 = r6;
                    ccepVar = ccepVar4;
                    cbwdVar5 = cbwdVar4;
                    eieuVar8 = eieuVar9;
                    r2 = eieuVar8;
                    if (eputVar.b == 3) {
                        ccclVar2.g = cbwdVar5;
                        ccclVar2.k = eieuVar8;
                        ccclVar2.h = null;
                        ccclVar2.i = null;
                        ccclVar2.j = null;
                        ccclVar2.a = null;
                        ccclVar2.f = 5;
                        if (c(aufhVar, ccepVar, eputVar, ccclVar2) != fcylVar) {
                            r2 = eieuVar8;
                        }
                        return fcylVar;
                    }
                    ccag ccagVar2222 = new ccag(cbwdVar5, ccam.c);
                    fczl.a(r2, null);
                    return ccagVar2222;
                }
                i5 = ccclVar2.c;
                Collection collection2 = (List) ccclVar2.a;
                ccepVar = ccclVar2.j;
                aufhVar2 = ccclVar2.i;
                eput eputVar6 = ccclVar2.h;
                eieu eieuVar14 = ccclVar2.k;
                cbwdVar3 = ccclVar2.g;
                try {
                    fctl.b(objD);
                    collection = collection2;
                    eieuVar5 = eieuVar14;
                    eputVar = eputVar6;
                    obj2 = "BugleE2eeMls";
                    str4 = "ReceivedCommitProcessor.kt";
                    str5 = "com/google/android/apps/messaging/shared/e2ee/mls/core/processors/ReceivedCommitProcessor";
                    if (i5 <= 0) {
                        try {
                            ekrw ekrwVarH3 = a.h();
                            ekrwVarH3.X(eksq.a, obj2);
                            eieuVar7 = eieuVar5;
                            try {
                                ((ekrd) ekrwVarH3.h(str5, "process", 95, str4)).B("Number of members are removed from MLS group %s: %d", ccepVar.a, i5);
                            } catch (Throwable th7) {
                                th = th7;
                                r6 = eieuVar7;
                                th = th;
                                eieuVar = r6;
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            eieuVar7 = eieuVar5;
                        }
                    } else {
                        eieuVar7 = eieuVar5;
                    }
                    eieuVar6 = eieuVar7;
                    aufhVar = aufhVar2;
                    cbwdVar4 = cbwdVar3;
                    ccepVar4 = ccepVar;
                    eputVar3 = eputVar;
                    if ((collection instanceof Collection) || !collection.isEmpty()) {
                        for (eprf eprfVar : collection) {
                            if (eprfVar.b == 4 && (iA2 = epuz.a(((Integer) eprfVar.c).intValue())) != 0 && iA2 == 4) {
                                ekrw ekrwVarH4 = a.h();
                                ekrwVarH4.X(eksq.a, obj2);
                                ((ekrd) ekrwVarH4.h(str5, "process", 110, str4)).t("Reviving MLS for group %s", ccepVar4.a);
                                ccpm ccpmVar = this.f;
                                ccclVar2.g = cbwdVar4;
                                ccclVar2.k = eieuVar6;
                                ccclVar2.h = eputVar3;
                                ccclVar2.i = aufhVar;
                                ccclVar2.j = ccepVar4;
                                ccclVar2.a = null;
                                ccclVar2.f = 4;
                                objD = ccpmVar.d(aufhVar);
                                if (objD != fcylVar) {
                                    r6 = eieuVar6;
                                    aufhVar3 = aufhVar;
                                    final ccpl ccplVar2 = (ccpl) objD;
                                    this.e.d(new Consumer() { // from class: cccj
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj3) {
                                            ezol ezolVarA;
                                            cbzl cbzlVar = (cbzl) obj3;
                                            cbzlVar.getClass();
                                            aubq aubqVar = aufhVar3.d;
                                            if (aubqVar == null) {
                                                aubqVar = aubq.a;
                                            }
                                            aubqVar.getClass();
                                            aubp aubpVarB = aubp.b(aubqVar.c);
                                            if (aubpVarB == null) {
                                                aubpVarB = aubp.UNKNOWN_TYPE;
                                            }
                                            int iOrdinal = aubpVarB.ordinal();
                                            if (iOrdinal == 1) {
                                                ezok ezokVar = (ezok) ezol.a.createBuilder();
                                                ezokVar.getClass();
                                                eymt.d(felm.PHONE_NUMBER, ezokVar);
                                                String str6 = aubqVar.d;
                                                str6.getClass();
                                                eymt.c(str6, ezokVar);
                                                eymt.b("RCS", ezokVar);
                                                ezolVarA = eymt.a(ezokVar);
                                            } else {
                                                if (iOrdinal != 2) {
                                                    aubp aubpVarB2 = aubp.b(aubqVar.c);
                                                    if (aubpVarB2 == null) {
                                                        aubpVarB2 = aubp.UNKNOWN_TYPE;
                                                    }
                                                    Objects.toString(aubpVarB2);
                                                    throw new IllegalStateException("Unsupported ChatEndpoint type: ".concat(String.valueOf(aubpVarB2)));
                                                }
                                                ezok ezokVar2 = (ezok) ezol.a.createBuilder();
                                                ezokVar2.getClass();
                                                eymt.d(felm.GROUP_ID, ezokVar2);
                                                String str7 = aubqVar.d;
                                                str7.getClass();
                                                eymt.c(str7, ezokVar2);
                                                eymt.b("RCS", ezokVar2);
                                                ezolVarA = eymt.a(ezokVar2);
                                            }
                                            cbzlVar.e(ccepVar4, ezolVarA, ccplVar2);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    aufhVar = aufhVar3;
                                    eputVar = eputVar3;
                                    eieuVar9 = r6;
                                    ccepVar = ccepVar4;
                                    cbwdVar5 = cbwdVar4;
                                    eieuVar8 = eieuVar9;
                                    r2 = eieuVar8;
                                    if (eputVar.b == 3) {
                                    }
                                    ccag ccagVar22222 = new ccag(cbwdVar5, ccam.c);
                                    fczl.a(r2, null);
                                    return ccagVar22222;
                                }
                                return fcylVar;
                            }
                        }
                    }
                    eputVar = eputVar3;
                    eieuVar9 = eieuVar6;
                    ccepVar = ccepVar4;
                    cbwdVar5 = cbwdVar4;
                    eieuVar8 = eieuVar9;
                    r2 = eieuVar8;
                    if (eputVar.b == 3) {
                    }
                    ccag ccagVar222222 = new ccag(cbwdVar5, ccam.c);
                    fczl.a(r2, null);
                    return ccagVar222222;
                } catch (Throwable th9) {
                    th = th9;
                    eieuVar = eieuVar14;
                }
            }
            try {
                throw th;
            } catch (Throwable th10) {
                fczl.a(eieuVar, th);
                throw th10;
            }
        }
        fctl.b(objD);
        if (!eicg.b(ccclVar2.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieu eieuVarH = eiiy.h("ReceivedCommitProcessor.process");
        try {
            if (cbwdVar5.c != 2) {
                throw new IllegalArgumentException("Context must contain an incoming request.");
            }
            if (r2.c != 5) {
                throw new IllegalArgumentException("Result must contain a received commit.");
            }
            ekrw ekrwVarH5 = a.h();
            ekrwVarH5.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/ReceivedCommitProcessor", "process", 54, "ReceivedCommitProcessor.kt")).q("The received commit has been applied. Handle it now.");
            eputVar = r2.c == 5 ? (eput) r2.d : eput.a;
            eputVar.getClass();
            aufh aufhVar6 = cbwdVar5.c == 2 ? (aufh) cbwdVar5.d : aufh.b;
            aufhVar6.getClass();
            ccepVar = new ccep(r2.f.E());
            ccrj ccrjVar = this.d;
            String str6 = aufhVar6.j;
            str6.getClass();
            String strE = r2.f.E();
            str = "ReceivedCommitProcessor.kt";
            int i13 = r2.h;
            str2 = "com/google/android/apps/messaging/shared/e2ee/mls/core/processors/ReceivedCommitProcessor";
            obj = "BugleE2eeMls";
            int i14 = (int) r2.g;
            enba enbaVarB = enba.b(cbwdVar5.g);
            if (enbaVarB == null) {
                enbaVarB = enba.UNKNOWN_OPERATION;
            }
            enbaVarB.getClass();
            emzy emzyVar = (emzy) enbu.a.createBuilder();
            emzyVar.getClass();
            emzt.g(str6, emzyVar);
            emzt.f(enbaVarB, emzyVar);
            emzt.d(strE, emzyVar);
            emzt.c(i13, emzyVar);
            emzt.b(i14, emzyVar);
            enab enabVar = (enab) enaq.a.createBuilder();
            enabVar.getClass();
            evrk evrkVar = (evrk) evrl.a.createBuilder();
            evrkVar.getClass();
            evrl evrlVarA = evrm.a(evrkVar);
            enabVar.copyOnWrite();
            enaq enaqVar = (enaq) enabVar.instance;
            enaqVar.c = evrlVarA;
            enaqVar.b = 3;
            emzt.e(emzu.a(enabVar), emzyVar);
            enbu enbuVarA = emzt.a(emzyVar);
            ellg ellgVar = (ellg) ellh.a.createBuilder();
            ellf ellfVar = ellf.BUGLE_MLS_EVENT;
            ellgVar.copyOnWrite();
            ellh ellhVar = (ellh) ellgVar.instance;
            ellhVar.j = ellfVar.f11do;
            ellhVar.b |= 1;
            ellgVar.copyOnWrite();
            ellh ellhVar2 = (ellh) ellgVar.instance;
            ellhVar2.cx = enbuVarA;
            ellhVar2.i |= 8;
            cbqh.b((cbqh) ccrjVar.a.b(), emxt.BUGLE_MLS_EVENT, ellgVar);
            evtg<eprf> evtgVar = (eputVar.b == 2 ? (eprh) eputVar.c : eprh.a).b;
            evtgVar.getClass();
            if (!evtgVar.isEmpty()) {
                for (eprf eprfVar2 : evtgVar) {
                    c = 4;
                    if (eprfVar2.b == 4 && (iA = epuz.a(((Integer) eprfVar2.c).intValue())) != 0) {
                        c2 = 3;
                        if (iA == 3) {
                            cbyz cbyzVar2 = (cbyz) this.c.b();
                            ccpm ccpmVar2 = this.f;
                            ccclVar2.g = cbwdVar5;
                            ccclVar2.k = eieuVarH;
                            ccclVar2.h = eputVar;
                            ccclVar2.i = aufhVar6;
                            ccclVar2.j = ccepVar;
                            ccclVar2.a = ccepVar;
                            ccclVar2.b = cbyzVar2;
                            i = 1;
                            ccclVar2.f = 1;
                            Object objD3 = ccpmVar2.d(aufhVar6);
                            if (objD3 != fcylVar) {
                                aufhVar = aufhVar6;
                                eputVar2 = eputVar;
                                ccepVar2 = ccepVar;
                                ccepVar3 = ccepVar2;
                                cbyzVar = cbyzVar2;
                                eieuVar2 = eieuVarH;
                                objD = objD3;
                                str3 = aufhVar.k;
                                str3.getClass();
                                akimVar = akim.g;
                                ccclVar2.g = cbwdVar5;
                                ccclVar2.k = eieuVar2;
                                ccclVar2.h = eputVar2;
                                ccclVar2.i = aufhVar;
                                ccclVar2.j = ccepVar3;
                                ccclVar2.a = null;
                                ccclVar2.b = null;
                                ccclVar2.f = 2;
                                int i92 = i;
                                if (cbyy.a(cbyzVar, ccepVar2, (ccpl) objD, str3, akimVar, ccclVar2) != fcylVar) {
                                }
                            }
                            return fcylVar;
                        }
                    }
                }
            }
            i8 = 1;
            i2 = 2;
            eieuVar3 = eieuVarH;
            aufhVar = aufhVar6;
            if (eputVar.b == i8) {
            }
            collection = (eputVar.b == i2 ? (eprh) eputVar.c : eprh.a).b;
            collection.getClass();
            if (collection.isEmpty()) {
            }
        } catch (Throwable th11) {
            th = th11;
            eieuVar = eieuVarH;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccbo
    public final /* synthetic */ boolean b() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(aufh aufhVar, ccep ccepVar, eput eputVar, fcxy fcxyVar) throws Throwable {
        ccck ccckVar;
        int i;
        if (fcxyVar instanceof ccck) {
            ccckVar = (ccck) fcxyVar;
            int i2 = ccckVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ccckVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ccckVar = new ccck(this, fcxyVar);
            }
        }
        Object obj = ccckVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = ccckVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            if (eputVar.b == 3) {
                int iIntValue = ((Integer) eputVar.c).intValue();
                i = iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? 0 : 5 : 4 : 3 : 2;
                if (i == 0) {
                    i = 1;
                }
            } else {
                i = 2;
            }
            int i4 = i - 2;
            if (i4 == -1) {
                throw new IllegalStateException("Unrecognized expected commit type.");
            }
            if (i4 == 1 || i4 == 2) {
                ccckVar.c = 1;
                if (d(aufhVar, ccepVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("Unknown expected commit type.");
                }
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/ReceivedCommitProcessor", "handleExpectedCommit", 141, "ReceivedCommitProcessor.kt")).q("Received expected end_mls commit");
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return fctx.a;
    }
}
