package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cryh extends fcyz implements fdat {
    int a;
    final /* synthetic */ csnx b;
    final /* synthetic */ cryk c;
    final /* synthetic */ cryl d;
    final /* synthetic */ ConversationIdType e;
    final /* synthetic */ MessageIdType f;
    Object g;
    Object h;
    Object i;
    private /* synthetic */ Object j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cryh(fcxy fcxyVar, csnx csnxVar, cryk crykVar, cryl crylVar, ConversationIdType conversationIdType, MessageIdType messageIdType) {
        super(2, fcxyVar);
        this.b = csnxVar;
        this.c = crykVar;
        this.d = crylVar;
        this.e = conversationIdType;
        this.f = messageIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cryh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r10v19. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r10v35. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r10v37. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r10v56. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r10v59. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r10v61. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r10v82. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r10v85. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r10v9. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r11v20. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r11v26. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r11v30. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r11v38. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r11v40. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r11v45. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r11v56. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r11v60. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r12v23. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r12v6. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r13v24. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r13v4. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r2v28. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r2v54. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v10. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v12. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v16. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r4v37. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r4v44. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r5v21. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r5v27. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r5v29. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r6v17. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r6v21. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r6v24. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r6v9. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r7v11. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r7v15. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r8v28. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r8v40. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r9v53. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r9v56. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0200, code lost:
    
        if (r2.d(r8, r10, r11, r25) != r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0217, code lost:
    
        if (r2.c(r8, r10, r11, r25) != r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0219, code lost:
    
        r1 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0412 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0477 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x049a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0285  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v58, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v59, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v58, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v60, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eofb eofbVar;
        boolean zE;
        Object obj2;
        eofb eofbVar2;
        eofb eofbVar3;
        Object objB;
        eofb eofbVar4;
        Object objA;
        eofb eofbVar5;
        eofb eofbVar6;
        eofb eofbVar7;
        eoes eoesVar;
        List list;
        List<csdr> list2;
        csdr csdrVar;
        csoc csocVar;
        eofm eofmVar;
        eofl eoflVar;
        long j;
        csdr csdrVar2;
        ?? r19;
        ?? r17;
        Iterator it;
        Object next;
        bqou bqouVar;
        ListIterator listIterator;
        Object objPrevious;
        int i;
        Iterator it2;
        Object next2;
        bqou bqouVar2;
        ListIterator listIterator2;
        Object objPrevious2;
        bqou bqouVar3;
        eofm eofmVar2;
        eoes eoesVar2;
        csoc csocVar2;
        eoew eoewVar;
        csoc csocVar3;
        bvdk bvdkVar;
        List list3;
        evsn evsnVarBuild;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Object obj3 = fcyl.a;
        int i7 = this.a;
        if (i7 == 0) {
            fctl.b(obj);
            Boolean boolA = csds.a();
            if (boolA.booleanValue() && this.b == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            cryk crykVar = this.c;
            cryl crylVar = this.d;
            ConversationIdType conversationIdType = this.e;
            cryk.j(crylVar, conversationIdType);
            crykVar.f(crylVar, conversationIdType);
            crykVar.h(crylVar, this.f, conversationIdType);
            crykVar.g(crylVar, conversationIdType);
            crykVar.i(crylVar, null, conversationIdType);
            crykVar.e(crylVar, conversationIdType);
            if (boolA.booleanValue()) {
                csnx csnxVar = this.b;
                csnxVar.getClass();
                if (crylVar.i == null) {
                    crzf crzfVar = (crzf) crykVar.a.b();
                    csdr csdrVar3 = crylVar.d;
                    crze crzeVarA = crzfVar.a(csnxVar, csdrVar3 != null ? csdrVar3.f() : null);
                    if (crzeVarA == null) {
                        crylVar.i = fcvo.a;
                    } else {
                        crylVar.i = fcva.b(crzeVarA);
                    }
                }
            } else if (crylVar.h == null) {
                crzf crzfVar2 = (crzf) crykVar.a.b();
                csdr csdrVar4 = crylVar.d;
                crzm crzmVarB = crzfVar2.b(conversationIdType, csdrVar4 != null ? csdrVar4.d() : null);
                if (crzmVarB == null) {
                    crylVar.h = fcvo.a;
                } else {
                    crylVar.h = fcva.b(crzmVarB);
                }
            }
            eofc eofcVar = (eofc) eofe.a.createBuilder();
            eoez eoezVar = (eoez) eofa.a.createBuilder();
            eoezVar.getClass();
            eofbVar = new eofb(eoezVar);
            if (crxi.a()) {
                csei cseiVar = (csei) crykVar.c.b();
                this.j = eofbVar;
                this.g = eofbVar;
                this.h = eofcVar;
                this.i = eofbVar;
                this.a = 1;
                objB = cseiVar.b(this);
                if (objB != obj3) {
                    obj2 = eofcVar;
                    eofb eofbVar8 = eofbVar;
                    eofbVar4 = eofbVar8;
                    eofbVar6 = eofbVar8;
                }
                return obj3;
            }
            zE = ((csel) crykVar.b.b()).e();
            obj2 = eofcVar;
            eofbVar2 = eofbVar;
            eofbVar3 = eofbVar2;
            eoez eoezVar2 = eofbVar.a;
            eoezVar2.copyOnWrite();
            eofa eofaVar = (eofa) eoezVar2.instance;
            eofa eofaVar2 = eofa.a;
            eofaVar.b |= 1;
            eofaVar.c = zE;
            cryk crykVar2 = this.c;
            boolean zC = ((afhk) crykVar2.d.b()).c();
            eoez eoezVar3 = eofbVar2.a;
            eoezVar3.copyOnWrite();
            eofa eofaVar3 = (eofa) eoezVar3.instance;
            eofaVar3.b |= 2;
            eofaVar3.d = zC;
            csjm csjmVar = (csjm) crykVar2.f.b();
            this.j = eofbVar3;
            this.g = eofbVar2;
            this.h = obj2;
            this.i = eofbVar2;
            this.a = 2;
            objA = csjmVar.a(this);
            if (objA != obj3) {
                eofbVar5 = eofbVar2;
                eofbVar7 = eofbVar3;
                boolean zBooleanValue = ((Boolean) objA).booleanValue();
                eoez eoezVar4 = ((eofb) eofbVar2).a;
                eoezVar4.copyOnWrite();
                eofa eofaVar4 = (eofa) eoezVar4.instance;
                eofa eofaVar5 = eofa.a;
                eofaVar4.b |= 4;
                eofaVar4.e = zBooleanValue;
                if (crxi.a()) {
                }
                evsn evsnVarBuild2 = eofbVar7.a.build();
                evsnVarBuild2.getClass();
                ((evsf) obj2).copyOnWrite();
                eofc eofcVar2 = (eofc) obj2;
                eofe eofeVar = (eofe) eofcVar2.instance;
                eofe eofeVar2 = eofe.a;
                eofeVar.i = (eofa) evsnVarBuild2;
                eofeVar.b |= 16;
                if (csds.a().booleanValue()) {
                }
                cryl crylVar2 = this.d;
                eoesVar = eoes.a;
                eoeq eoeqVar = (eoeq) eoesVar.createBuilder();
                eoeqVar.getClass();
                list = crylVar2.e;
                list.getClass();
                if (!list.isEmpty()) {
                }
                list2 = crylVar2.c;
                list2.getClass();
                if (!list2.isEmpty()) {
                }
                csdrVar = crylVar2.d;
                if (csdrVar != null) {
                }
                csocVar = crylVar2.f;
                if (csocVar != null) {
                }
            }
            return obj3;
        }
        if (i7 != 1) {
            if (i7 == 2) {
                eofbVar2 = this.i;
                Object obj4 = this.h;
                ?? r9 = this.g;
                eofb eofbVar9 = (eofb) this.j;
                fctl.b(obj);
                eofbVar7 = eofbVar9;
                eofbVar5 = r9;
                obj2 = obj4;
                objA = obj;
                boolean zBooleanValue2 = ((Boolean) objA).booleanValue();
                eoez eoezVar42 = ((eofb) eofbVar2).a;
                eoezVar42.copyOnWrite();
                eofa eofaVar42 = (eofa) eoezVar42.instance;
                eofa eofaVar52 = eofa.a;
                eofaVar42.b |= 4;
                eofaVar42.e = zBooleanValue2;
                if (crxi.a()) {
                    boolean zB = ((crxn) this.c.e.b()).b();
                    eoez eoezVar5 = eofbVar5.a;
                    eoezVar5.copyOnWrite();
                    eofa eofaVar6 = (eofa) eoezVar5.instance;
                    eofaVar6.b |= 8;
                    eofaVar6.f = zB;
                }
                evsn evsnVarBuild22 = eofbVar7.a.build();
                evsnVarBuild22.getClass();
                ((evsf) obj2).copyOnWrite();
                eofc eofcVar22 = (eofc) obj2;
                eofe eofeVar3 = (eofe) eofcVar22.instance;
                eofe eofeVar22 = eofe.a;
                eofeVar3.i = (eofa) evsnVarBuild22;
                eofeVar3.b |= 16;
                if (csds.a().booleanValue()) {
                    cryk crykVar3 = this.c;
                    ConversationIdType conversationIdType2 = this.e;
                    cryl crylVar3 = this.d;
                    this.j = obj2;
                    this.g = null;
                    this.h = null;
                    this.i = null;
                    this.a = 4;
                } else {
                    cryk crykVar4 = this.c;
                    csnx csnxVar2 = this.b;
                    csnxVar2.getClass();
                    cryl crylVar4 = this.d;
                    this.j = obj2;
                    this.g = null;
                    this.h = null;
                    this.i = null;
                    this.a = 3;
                }
                cryl crylVar22 = this.d;
                eoesVar = eoes.a;
                eoeq eoeqVar2 = (eoeq) eoesVar.createBuilder();
                eoeqVar2.getClass();
                list = crylVar22.e;
                list.getClass();
                if (!list.isEmpty()) {
                }
                list2 = crylVar22.c;
                list2.getClass();
                if (!list2.isEmpty()) {
                }
                csdrVar = crylVar22.d;
                if (csdrVar != null) {
                }
                csocVar = crylVar22.f;
                if (csocVar != null) {
                    if (csdrVar != null) {
                    }
                    eofmVar = eofm.a;
                    eoflVar = (eofl) eofmVar.createBuilder();
                    eoflVar.getClass();
                    j = crylVar22.a;
                    List list4 = crylVar22.b;
                    list4.getClass();
                    csdrVar2 = crylVar22.d;
                    if (csdrVar2 == null) {
                    }
                    it = list4.iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    bqouVar = (bqou) next;
                    listIterator = list4.listIterator(list4.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                        }
                    }
                    bqou bqouVar4 = (bqou) objPrevious;
                    if (bqouVar != null) {
                        i = 2;
                        eykc[] eykcVarArr = new eykc[3];
                        eykcVarArr[r17] = eykc.ALLOW;
                        eykcVarArr[r19] = eykc.SHOW_WARNING;
                        eykcVarArr[i] = eykc.MOVE_TO_SPAM_FOLDER;
                        List listG = fcva.g(eykcVarArr);
                        it2 = list4.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                            }
                        }
                        bqouVar2 = (bqou) next2;
                        listIterator2 = list4.listIterator(list4.size());
                        while (true) {
                            if (listIterator2.hasPrevious()) {
                            }
                        }
                        bqouVar3 = (bqou) objPrevious2;
                        if (bqouVar2 != null) {
                            long jP = j - bqouVar2.p();
                            eoflVar.copyOnWrite();
                            eofm eofmVar3 = (eofm) eoflVar.instance;
                            eofmVar3.b |= 8;
                            eofmVar3.f = jP;
                            long jP2 = j - bqouVar3.p();
                            eoflVar.copyOnWrite();
                            eofm eofmVar4 = (eofm) eoflVar.instance;
                            eofmVar4.b |= 16;
                            eofmVar4.g = jP2;
                        }
                        evsn evsnVarBuild3 = eoflVar.build();
                        evsnVarBuild3.getClass();
                        eofmVar2 = (eofm) evsnVarBuild3;
                        if (!fdbq.f(eofmVar2, eofmVar)) {
                        }
                        evsn evsnVarBuild4 = eoeqVar2.build();
                        evsnVarBuild4.getClass();
                        eoesVar2 = (eoes) evsnVarBuild4;
                        if (!fdbq.f(eoesVar2, eoesVar)) {
                        }
                        csocVar2 = crylVar22.f;
                        if (csocVar2 != null) {
                        }
                        cryk crykVar5 = this.c;
                        eoet eoetVar = (eoet) eoeu.a.createBuilder();
                        eoetVar.getClass();
                        boolean zW = ((cqey) ((cqbm) crykVar5.h.b()).a()).w();
                        eoetVar.copyOnWrite();
                        eoeu eoeuVar = (eoeu) eoetVar.instance;
                        eoeuVar.b |= 1;
                        eoeuVar.c = zW;
                        evsn evsnVarBuild5 = eoetVar.build();
                        evsnVarBuild5.getClass();
                        evsf evsfVar = (evsf) obj3;
                        evsfVar.copyOnWrite();
                        eofc eofcVar3 = (eofc) obj3;
                        eofe eofeVar4 = (eofe) eofcVar3.instance;
                        eofe eofeVar5 = eofe.a;
                        eofeVar4.k = (eoeu) evsnVarBuild5;
                        eofeVar4.b |= 64;
                        eoewVar = eoew.a;
                        eoev eoevVar = (eoev) eoewVar.createBuilder();
                        eoevVar.getClass();
                        csocVar3 = crylVar22.f;
                        if (csocVar3 != null) {
                        }
                        bvdkVar = crylVar22.g;
                        if (bvdkVar != null) {
                        }
                        list3 = crylVar22.b;
                        csdr csdrVar5 = crylVar22.d;
                        if (csdrVar5 == null) {
                        }
                        if (list3 != null) {
                        }
                        evsnVarBuild = eoevVar.build();
                        evsnVarBuild.getClass();
                        if (!fdbq.f((eoew) evsnVarBuild, eoewVar)) {
                        }
                    }
                }
                return obj3;
            }
            obj3 = (eofc) (i7 != 3 ? this.j : this.j);
            fctl.b(obj);
            cryl crylVar222 = this.d;
            eoesVar = eoes.a;
            eoeq eoeqVar22 = (eoeq) eoesVar.createBuilder();
            eoeqVar22.getClass();
            list = crylVar222.e;
            list.getClass();
            if (!list.isEmpty()) {
                int size = list.size();
                eoeqVar22.copyOnWrite();
                eoes eoesVar3 = (eoes) eoeqVar22.instance;
                eoesVar3.b |= 4;
                eoesVar3.e = size;
                if (list.isEmpty()) {
                    i6 = 0;
                } else {
                    Iterator it3 = list.iterator();
                    i6 = 0;
                    while (it3.hasNext()) {
                        if (((ParticipantsTable.BindData) it3.next()).S() != null && (i6 = i6 + 1) < 0) {
                            fcva.l();
                        }
                    }
                }
                eoeqVar22.copyOnWrite();
                eoes eoesVar4 = (eoes) eoeqVar22.instance;
                eoesVar4.b |= 8;
                eoesVar4.f = i6;
            }
            list2 = crylVar222.c;
            list2.getClass();
            if (!list2.isEmpty()) {
                if (list2.isEmpty()) {
                    i3 = 0;
                } else {
                    Iterator it4 = list2.iterator();
                    i3 = 0;
                    while (it4.hasNext()) {
                        if (((csdr) it4.next()).i() && (i3 = i3 + 1) < 0) {
                            fcva.l();
                        }
                    }
                }
                eoeqVar22.copyOnWrite();
                eoes eoesVar5 = (eoes) eoeqVar22.instance;
                eoesVar5.b |= 16;
                eoesVar5.g = i3;
                if (list2.isEmpty()) {
                    i4 = 0;
                } else {
                    Iterator it5 = list2.iterator();
                    i4 = 0;
                    while (it5.hasNext()) {
                        if (((csdr) it5.next()).j() && (i4 = i4 + 1) < 0) {
                            fcva.l();
                        }
                    }
                }
                eoeqVar22.copyOnWrite();
                eoes eoesVar6 = (eoes) eoeqVar22.instance;
                eoesVar6.b |= 32;
                eoesVar6.h = i4;
                cczi ccziVar = crtr.a;
                if (((Boolean) ((cczi) crtr.Y.get()).e()).booleanValue()) {
                    if (list2.isEmpty()) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                        for (csdr csdrVar6 : list2) {
                            if (csdrVar6.k() && csdrVar6.i() && (i5 = i5 + 1) < 0) {
                                fcva.l();
                            }
                        }
                    }
                    eoeqVar22.copyOnWrite();
                    eoes eoesVar7 = (eoes) eoeqVar22.instance;
                    eoesVar7.b |= 64;
                    eoesVar7.i = i5;
                }
            }
            csdrVar = crylVar222.d;
            if (csdrVar != null) {
                int i8 = true != csdrVar.h() ? 3 : 4;
                eoeqVar22.copyOnWrite();
                eoes eoesVar8 = (eoes) eoeqVar22.instance;
                eoesVar8.d = i8 - 2;
                eoesVar8.b |= 2;
            }
            csocVar = crylVar222.f;
            if (csocVar != null && ((csps) csocVar).f.A()) {
                eoer eoerVar = eoer.RBM;
                eoeqVar22.copyOnWrite();
                eoes eoesVar9 = (eoes) eoeqVar22.instance;
                eoesVar9.c = eoerVar.a();
                eoesVar9.b |= 1;
            } else if (csdrVar != null) {
                eoer eoerVarA = crxu.a(csdrVar.a());
                eoeqVar22.copyOnWrite();
                eoes eoesVar10 = (eoes) eoeqVar22.instance;
                eoesVar10.c = eoerVarA.a();
                eoesVar10.b |= 1;
            }
            eofmVar = eofm.a;
            eoflVar = (eofl) eofmVar.createBuilder();
            eoflVar.getClass();
            j = crylVar222.a;
            List list42 = crylVar222.b;
            list42.getClass();
            csdrVar2 = crylVar222.d;
            if (csdrVar2 == null) {
                r19 = 1;
                long jB = j - csdrVar2.b();
                eoflVar.copyOnWrite();
                eofm eofmVar5 = (eofm) eoflVar.instance;
                r17 = 0;
                eofmVar5.b |= 1;
                eofmVar5.c = jB;
            } else {
                r19 = 1;
                r17 = 0;
            }
            it = list42.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((bqou) next).p() != 0) {
                    break;
                }
            }
            bqouVar = (bqou) next;
            listIterator = list42.listIterator(list42.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                if (((bqou) objPrevious).p() != 0) {
                    break;
                }
            }
            bqou bqouVar42 = (bqou) objPrevious;
            if (bqouVar != null || bqouVar42 == null) {
                i = 2;
            } else {
                long jP3 = j - bqouVar.p();
                eoflVar.copyOnWrite();
                eofm eofmVar6 = (eofm) eoflVar.instance;
                i = 2;
                eofmVar6.b |= 2;
                eofmVar6.d = jP3;
                long jP4 = j - bqouVar42.p();
                eoflVar.copyOnWrite();
                eofm eofmVar7 = (eofm) eoflVar.instance;
                eofmVar7.b |= 4;
                eofmVar7.e = jP4;
            }
            eykc[] eykcVarArr2 = new eykc[3];
            eykcVarArr2[r17] = eykc.ALLOW;
            eykcVarArr2[r19] = eykc.SHOW_WARNING;
            eykcVarArr2[i] = eykc.MOVE_TO_SPAM_FOLDER;
            List listG2 = fcva.g(eykcVarArr2);
            it2 = list42.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                if (listG2.contains(((bqou) next2).u())) {
                    break;
                }
            }
            bqouVar2 = (bqou) next2;
            listIterator2 = list42.listIterator(list42.size());
            while (true) {
                if (listIterator2.hasPrevious()) {
                    objPrevious2 = null;
                    break;
                }
                objPrevious2 = listIterator2.previous();
                if (listG2.contains(((bqou) objPrevious2).u())) {
                    break;
                }
            }
            bqouVar3 = (bqou) objPrevious2;
            if (bqouVar2 != null && bqouVar3 != null) {
                long jP5 = j - bqouVar2.p();
                eoflVar.copyOnWrite();
                eofm eofmVar32 = (eofm) eoflVar.instance;
                eofmVar32.b |= 8;
                eofmVar32.f = jP5;
                long jP22 = j - bqouVar3.p();
                eoflVar.copyOnWrite();
                eofm eofmVar42 = (eofm) eoflVar.instance;
                eofmVar42.b |= 16;
                eofmVar42.g = jP22;
            }
            evsn evsnVarBuild32 = eoflVar.build();
            evsnVarBuild32.getClass();
            eofmVar2 = (eofm) evsnVarBuild32;
            if (!fdbq.f(eofmVar2, eofmVar)) {
                eoeqVar22.copyOnWrite();
                eoes eoesVar11 = (eoes) eoeqVar22.instance;
                eoesVar11.j = eofmVar2;
                eoesVar11.b |= 128;
            }
            evsn evsnVarBuild42 = eoeqVar22.build();
            evsnVarBuild42.getClass();
            eoesVar2 = (eoes) evsnVarBuild42;
            if (!fdbq.f(eoesVar2, eoesVar)) {
                ((evsf) obj3).copyOnWrite();
                eofe eofeVar6 = (eofe) ((eofc) obj3).instance;
                eofe eofeVar7 = eofe.a;
                eofeVar6.h = eoesVar2;
                eofeVar6.b |= 8;
            }
            csocVar2 = crylVar222.f;
            if (csocVar2 != null) {
                eofi eofiVar = (eofi) eofk.a.createBuilder();
                eofiVar.getClass();
                csps cspsVar = (csps) csocVar2;
                eofj eofjVar = cspsVar.g;
                eofjVar.getClass();
                eofiVar.copyOnWrite();
                eofk eofkVar = (eofk) eofiVar.instance;
                eofkVar.c = eofjVar.a();
                eofkVar.b |= 1;
                eofiVar.copyOnWrite();
                eofk eofkVar2 = (eofk) eofiVar.instance;
                eofkVar2.b |= 2;
                eofkVar2.d = cspsVar.k;
                evsn evsnVarBuild6 = eofiVar.build();
                evsnVarBuild6.getClass();
                ((evsf) obj3).copyOnWrite();
                eofe eofeVar8 = (eofe) ((eofc) obj3).instance;
                eofe eofeVar9 = eofe.a;
                eofeVar8.j = (eofk) evsnVarBuild6;
                eofeVar8.b |= 32;
            }
            cryk crykVar52 = this.c;
            eoet eoetVar2 = (eoet) eoeu.a.createBuilder();
            eoetVar2.getClass();
            boolean zW2 = ((cqey) ((cqbm) crykVar52.h.b()).a()).w();
            eoetVar2.copyOnWrite();
            eoeu eoeuVar2 = (eoeu) eoetVar2.instance;
            eoeuVar2.b |= 1;
            eoeuVar2.c = zW2;
            evsn evsnVarBuild52 = eoetVar2.build();
            evsnVarBuild52.getClass();
            evsf evsfVar2 = (evsf) obj3;
            evsfVar2.copyOnWrite();
            eofc eofcVar32 = (eofc) obj3;
            eofe eofeVar42 = (eofe) eofcVar32.instance;
            eofe eofeVar52 = eofe.a;
            eofeVar42.k = (eoeu) evsnVarBuild52;
            eofeVar42.b |= 64;
            eoewVar = eoew.a;
            eoev eoevVar2 = (eoev) eoewVar.createBuilder();
            eoevVar2.getClass();
            csocVar3 = crylVar222.f;
            if (csocVar3 != null) {
                csps cspsVar2 = (csps) csocVar3;
                boolean z = cspsVar2.h;
                boolean z2 = (z && cspsVar2.i.e()) ? r19 : r17;
                eoevVar2.copyOnWrite();
                eoew eoewVar2 = (eoew) eoevVar2.instance;
                eoewVar2.b |= 1;
                eoewVar2.c = z2;
                boolean z3 = cspsVar2.j;
                eoevVar2.copyOnWrite();
                eoew eoewVar3 = (eoew) eoevVar2.instance;
                eoewVar3.b |= 2;
                eoewVar3.d = z3;
                boolean z4 = (z && cspsVar2.i.d()) ? r19 : r17;
                eoevVar2.copyOnWrite();
                eoew eoewVar4 = (eoew) eoevVar2.instance;
                eoewVar4.b |= 4;
                eoewVar4.e = z4;
            }
            bvdkVar = crylVar222.g;
            if (bvdkVar != null) {
                bvdk[] bvdkVarArr = new bvdk[3];
                bvdkVarArr[r17] = bvdk.BLOCKED_FOLDER;
                bvdkVarArr[r19] = bvdk.SPAM_FOLDER;
                bvdkVarArr[i] = bvdk.CROSS_COUNTRY_FOLDER;
                boolean zContains = fcva.g(bvdkVarArr).contains(bvdkVar);
                eoevVar2.copyOnWrite();
                eoew eoewVar5 = (eoew) eoevVar2.instance;
                eoewVar5.b |= 8;
                eoewVar5.f = zContains;
                int iH = bvdk.h(bvdkVar);
                eoevVar2.copyOnWrite();
                eoew eoewVar6 = (eoew) eoevVar2.instance;
                eoewVar6.g = emtx.a(iH);
                eoewVar6.b |= 16;
            }
            list3 = crylVar222.b;
            csdr csdrVar52 = crylVar222.d;
            MessageIdType messageIdTypeD = csdrVar52 == null ? csdrVar52.d() : null;
            if (list3 != null) {
                ArrayList<bqou> arrayList = new ArrayList();
                for (Object obj5 : list3) {
                    bqou bqouVar5 = (bqou) obj5;
                    if (messageIdTypeD == null || fdbq.f(bqouVar5.q(), messageIdTypeD)) {
                        arrayList.add(obj5);
                    }
                }
                for (bqou bqouVar6 : arrayList) {
                    eoel eoelVar = (eoel) eoem.a.createBuilder();
                    csdl csdlVar = csdl.a;
                    eofd eofdVarA = csdk.a(bqouVar6.o()).a();
                    eoelVar.copyOnWrite();
                    eoem eoemVar = (eoem) eoelVar.instance;
                    eoemVar.c = eofdVarA.a();
                    eoemVar.b |= 1;
                    float fK = bqouVar6.k();
                    eoelVar.copyOnWrite();
                    eoem eoemVar2 = (eoem) eoelVar.instance;
                    eoemVar2.b |= 8;
                    eoemVar2.f = fK;
                    if (bqouVar6.s() != eoff.UNKNOWN_SPAM_VERDICT) {
                        eoff eoffVarS = bqouVar6.s();
                        eoelVar.copyOnWrite();
                        eoem eoemVar3 = (eoem) eoelVar.instance;
                        eoemVar3.e = eoffVarS.a();
                        eoemVar3.b |= 4;
                    }
                    if (bqouVar6.u() != eykc.UNKNOWN_SPAM_VERDICT_ENFORCEMENT_ACTION) {
                        eykc eykcVarU = bqouVar6.u();
                        eoelVar.copyOnWrite();
                        eoem eoemVar4 = (eoem) eoelVar.instance;
                        eoemVar4.g = eykcVarU.a();
                        eoemVar4.b |= 16;
                    }
                    csdn csdnVarA = csdm.a(bqouVar6.m());
                    if (!csdnVarA.g()) {
                        Set set = csdnVarA.a;
                        ArrayList arrayList2 = new ArrayList(fcva.p(set, 10));
                        Iterator it6 = set.iterator();
                        while (it6.hasNext()) {
                            arrayList2.add(((csdl) it6.next()).a());
                        }
                        eoelVar.a(arrayList2);
                    }
                    if (bqouVar6.t() != eofg.UNKNOWN_SPAM_ERROR) {
                        eofg eofgVarT = bqouVar6.t();
                        eoelVar.copyOnWrite();
                        eoem eoemVar5 = (eoem) eoelVar.instance;
                        eoemVar5.j = eofgVarT.a();
                        eoemVar5.b |= 64;
                    }
                    eoen eoenVar = (eoen) eoep.a.createBuilder();
                    eoeo eoeoVarR = bqouVar6.r();
                    eoenVar.copyOnWrite();
                    eoep eoepVar = (eoep) eoenVar.instance;
                    eoepVar.e = eoeoVarR.a();
                    eoepVar.b |= 1;
                    if (bqouVar6.r() == eoeo.RECLASSIFICATION) {
                        eoex eoexVar = (eoex) eoey.a.createBuilder();
                        int iN = bqouVar6.n();
                        eoexVar.copyOnWrite();
                        eoey eoeyVar = (eoey) eoexVar.instance;
                        eoeyVar.b |= 1;
                        eoeyVar.c = iN;
                        eoenVar.copyOnWrite();
                        eoep eoepVar2 = (eoep) eoenVar.instance;
                        eoey eoeyVar2 = (eoey) eoexVar.build();
                        eoeyVar2.getClass();
                        eoepVar2.d = eoeyVar2;
                        i2 = i;
                        eoepVar2.c = i2;
                    } else {
                        i2 = i;
                    }
                    eoelVar.copyOnWrite();
                    eoem eoemVar6 = (eoem) eoelVar.instance;
                    eoep eoepVar3 = (eoep) eoenVar.build();
                    eoepVar3.getClass();
                    eoemVar6.d = eoepVar3;
                    eoemVar6.b |= i2;
                    eoevVar2.copyOnWrite();
                    eoew eoewVar7 = (eoew) eoevVar2.instance;
                    eoem eoemVar7 = (eoem) eoelVar.build();
                    eoemVar7.getClass();
                    evtg evtgVar = eoewVar7.h;
                    if (!evtgVar.c()) {
                        eoewVar7.h = evsn.mutableCopy(evtgVar);
                    }
                    eoewVar7.h.add(eoemVar7);
                    i = i2;
                }
            }
            evsnVarBuild = eoevVar2.build();
            evsnVarBuild.getClass();
            if (!fdbq.f((eoew) evsnVarBuild, eoewVar)) {
                evsfVar2.copyOnWrite();
                eofe eofeVar10 = (eofe) eofcVar32.instance;
                eoew eoewVar8 = (eoew) eoevVar2.build();
                eoewVar8.getClass();
                eofeVar10.l = eoewVar8;
                eofeVar10.b |= 128;
            }
            return obj3;
        }
        ?? r2 = this.i;
        Object obj6 = this.h;
        ?? r92 = this.g;
        eofb eofbVar10 = (eofb) this.j;
        fctl.b(obj);
        eofbVar4 = eofbVar10;
        eofbVar = r92;
        obj2 = obj6;
        objB = obj;
        eofbVar6 = r2;
        zE = ((Boolean) objB).booleanValue();
        eofb eofbVar11 = eofbVar;
        eofbVar = eofbVar6;
        eofbVar2 = eofbVar11;
        eofbVar3 = eofbVar4;
        eoez eoezVar22 = eofbVar.a;
        eoezVar22.copyOnWrite();
        eofa eofaVar7 = (eofa) eoezVar22.instance;
        eofa eofaVar22 = eofa.a;
        eofaVar7.b |= 1;
        eofaVar7.c = zE;
        cryk crykVar22 = this.c;
        boolean zC2 = ((afhk) crykVar22.d.b()).c();
        eoez eoezVar32 = eofbVar2.a;
        eoezVar32.copyOnWrite();
        eofa eofaVar32 = (eofa) eoezVar32.instance;
        eofaVar32.b |= 2;
        eofaVar32.d = zC2;
        csjm csjmVar2 = (csjm) crykVar22.f.b();
        this.j = eofbVar3;
        this.g = eofbVar2;
        this.h = obj2;
        this.i = eofbVar2;
        this.a = 2;
        objA = csjmVar2.a(this);
        if (objA != obj3) {
        }
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cryh cryhVar = new cryh(fcxyVar, this.b, this.c, this.d, this.e, this.f);
        cryhVar.j = obj;
        return cryhVar;
    }
}
