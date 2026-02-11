package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class chrp extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    int g;
    final /* synthetic */ ekgb h;
    final /* synthetic */ chrw i;
    final /* synthetic */ int j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chrp(ekgb ekgbVar, chrw chrwVar, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = ekgbVar;
        this.i = chrwVar;
        this.j = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((chrp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:68:0x02e8) to fix multi-entry loop: BACK_EDGE: B:68:0x02e8 -> B:42:0x01c6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:73:0x01c6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:? */
    /* JADX DEBUG: Type inference failed for r7v14. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00e5, code lost:
    
        if (r0 != r6) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x011b, code lost:
    
        if (r3 != r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x01ac, code lost:
    
        if (r1 != r6) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0300  */
    /* JADX WARN: Type inference failed for: r0v70, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v43, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x011b -> B:22:0x011d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0163 -> B:31:0x0166). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x02fb -> B:58:0x0290). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Collection arrayList;
        Iterator it;
        Collection arrayList2;
        Iterator it2;
        Object next;
        Object objC2;
        Iterator it3;
        List list;
        Object objA;
        Object objC3;
        Iterator it4;
        aoer aoerVar;
        Collection collection;
        Iterator it5;
        chnc chncVar;
        char c;
        char c2;
        Object objD;
        Boolean bool;
        Iterator it6;
        aoer aoerVar2;
        chnc chncVar2;
        aubq aubqVar;
        Collection collection2;
        Iterator it7;
        Iterator it8;
        Boolean bool2;
        aubq aubqVar2;
        chrp chrpVar = this;
        fcyl fcylVar = fcyl.a;
        char c3 = 2;
        switch (chrpVar.g) {
            case 0:
                fctl.b(obj);
                if (!chrpVar.h.isEmpty()) {
                    ekrw ekrwVarH = chrw.b.h();
                    ekrwVarH.X(eksq.a, "BugleProfiles");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/profile/transport/ProfileActionSenderImpl$revokeProfileInfoFromRecipients$1", "invokeSuspend", 185, "ProfileActionSenderImpl.kt")).q("Starting profile action sender: revoke");
                    eiju eijuVarB = ((aofc) chrpVar.i.c.b()).a().b();
                    eijuVarB.getClass();
                    chrpVar.g = 1;
                    objC = fdxs.c(eijuVarB, chrpVar);
                    break;
                } else {
                    break;
                }
            case 1:
                fctl.b(obj);
                objC = obj;
                objC.getClass();
                arrayList = new ArrayList();
                it = ((Iterable) objC).iterator();
                if (!it.hasNext()) {
                    next = it.next();
                    eiju eijuVarB2 = ((aoer) next).f().b();
                    eijuVarB2.getClass();
                    chrpVar.a = arrayList;
                    chrpVar.b = it;
                    chrpVar.c = next;
                    chrpVar.g = 2;
                    objC2 = fdxs.c(eijuVarB2, chrpVar);
                    it3 = it;
                    break;
                } else {
                    List list2 = (List) arrayList;
                    arrayList2 = new ArrayList(fcva.p(list2, 10));
                    it2 = list2.iterator();
                    if (it2.hasNext()) {
                        aoer aoerVar3 = (aoer) it2.next();
                        eiju eijuVarB3 = aoerVar3.g().b();
                        eijuVarB3.getClass();
                        chrpVar.a = arrayList2;
                        chrpVar.b = it2;
                        chrpVar.c = aoerVar3;
                        chrpVar.d = arrayList2;
                        chrpVar.g = 3;
                        objC3 = fdxs.c(eijuVarB3, chrpVar);
                        if (objC3 != fcylVar) {
                            it4 = it2;
                            aoerVar = aoerVar3;
                            collection = arrayList2;
                            arrayList2.add(new fcti(aoerVar, objC3));
                            arrayList2 = collection;
                            it2 = it4;
                            if (it2.hasNext()) {
                                list = (List) arrayList2;
                                if (!list.isEmpty()) {
                                    chna chnaVar = (chna) chrpVar.i.h.b();
                                    chrpVar.a = list;
                                    chrpVar.b = null;
                                    chrpVar.c = null;
                                    chrpVar.d = null;
                                    chrpVar.g = 4;
                                    objA = chnaVar.a(chrpVar);
                                    break;
                                } else {
                                    ekrw ekrwVarH2 = chrw.b.h();
                                    ekrwVarH2.X(eksq.a, "BugleProfiles");
                                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/profile/transport/ProfileActionSenderImpl$revokeProfileInfoFromRecipients$1", "invokeSuspend", 195, "ProfileActionSenderImpl.kt")).q("Not revoking profile info, no valid self identities");
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                next = chrpVar.c;
                ?? r1 = chrpVar.b;
                arrayList = (Collection) chrpVar.a;
                fctl.b(obj);
                objC2 = obj;
                it3 = r1;
                it = it3;
                if (((aoio) objC2).a()) {
                    arrayList.add(next);
                    it = it3;
                }
                if (!it.hasNext()) {
                }
                break;
            case 3:
                arrayList2 = (Collection) chrpVar.d;
                aoer aoerVar4 = (aoer) chrpVar.c;
                ?? r2 = chrpVar.b;
                Collection collection3 = (Collection) chrpVar.a;
                fctl.b(obj);
                it4 = r2;
                aoerVar = aoerVar4;
                collection = collection3;
                objC3 = obj;
                arrayList2.add(new fcti(aoerVar, objC3));
                arrayList2 = collection;
                it2 = it4;
                if (it2.hasNext()) {
                }
                break;
            case 4:
                list = (List) chrpVar.a;
                fctl.b(obj);
                objA = obj;
                chnc chncVarB = chnc.b(((chmw) objA).c);
                if (chncVarB == null) {
                    chncVarB = chnc.SHARE_TO_UNKNOWN;
                }
                chncVarB.getClass();
                it5 = list.iterator();
                chncVar = chncVarB;
                c = 4;
                c2 = 2;
                if (it5.hasNext()) {
                    fcti fctiVar = (fcti) it5.next();
                    aoerVar2 = (aoer) fctiVar.a;
                    Boolean bool3 = (Boolean) fctiVar.b;
                    chrw chrwVar = chrpVar.i;
                    aoerVar2.getClass();
                    chrpVar.a = chncVar;
                    chrpVar.b = it5;
                    chrpVar.c = aoerVar2;
                    chrpVar.d = bool3;
                    chrpVar.e = null;
                    chrpVar.f = null;
                    chrpVar.g = 5;
                    objD = chrwVar.d(aoerVar2, chrpVar);
                    if (objD != fcylVar) {
                        it6 = it5;
                        bool = bool3;
                        aubqVar2 = (aubq) objD;
                        if (aubqVar2 == null) {
                            ekgb ekgbVar = chrpVar.h;
                            chrm chrmVar = chrw.a;
                            aoerVar2.getClass();
                            int i = chrpVar.j;
                            chrpVar.a = chncVar;
                            chrpVar.b = it6;
                            chrpVar.c = bool;
                            chrpVar.d = aubqVar2;
                            chrpVar.g = 6;
                            Object objC4 = chrmVar.c(ekgbVar, aoerVar2, chncVar, i, chrpVar);
                            if (objC4 != fcylVar) {
                                chncVar2 = chncVar;
                                aubqVar = aubqVar2;
                                Iterator it9 = it6;
                                collection2 = (List) objC4;
                                Boolean bool4 = bool;
                                it7 = collection2.iterator();
                                it8 = it9;
                                bool2 = bool4;
                                chrpVar = this;
                                c3 = c2;
                                while (it7.hasNext()) {
                                    fcti fctiVar2 = (fcti) it7.next();
                                    ResolvedRecipient resolvedRecipient = (ResolvedRecipient) fctiVar2.a;
                                    anyy anyyVar = (anyy) fctiVar2.b;
                                    ekrw ekrwVarH3 = chrw.b.h();
                                    ekrwVarH3.X(eksq.a, "BugleProfiles");
                                    ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/profile/transport/ProfileActionSenderImpl$revokeProfileInfoFromRecipients$1", "invokeSuspend", 205, "ProfileActionSenderImpl.kt")).t("Revoking profile info for recipient=%s", resolvedRecipient.F().a);
                                    chrw chrwVar2 = chrpVar.i;
                                    chrg chrgVar = (chrg) chrh.a.createBuilder();
                                    chrgVar.getClass();
                                    chri.b(4, chrgVar);
                                    chse chseVar = (chse) chsf.a.createBuilder();
                                    chseVar.getClass();
                                    evsn evsnVarBuild = chseVar.build();
                                    evsnVarBuild.getClass();
                                    chrgVar.copyOnWrite();
                                    chrh chrhVar = (chrh) chrgVar.instance;
                                    chrhVar.c = (chsf) evsnVarBuild;
                                    chrhVar.b = 2;
                                    chrh chrhVarA = chri.a(chrgVar);
                                    boolean z = false;
                                    if (anyyVar.m() && bool2.booleanValue()) {
                                        z = true;
                                    }
                                    chrpVar.a = chncVar2;
                                    chrpVar.b = it8;
                                    chrpVar.c = bool2;
                                    chrpVar.d = aubqVar;
                                    chrpVar.e = collection2;
                                    chrpVar.f = it7;
                                    chrpVar.g = 7;
                                    Boolean bool5 = bool2;
                                    boolean z2 = z;
                                    chnc chncVar3 = chncVar2;
                                    Object obj2 = collection2;
                                    Iterator it10 = it8;
                                    if (chrwVar2.e(chrhVarA, resolvedRecipient, aubqVar, z2, chrpVar) == fcylVar) {
                                        break;
                                    } else {
                                        it8 = it10;
                                        collection2 = obj2;
                                        c3 = 2;
                                        bool2 = bool5;
                                        chncVar2 = chncVar3;
                                    }
                                }
                                chnc chncVar4 = chncVar2;
                                c2 = c3;
                                Iterator it11 = it8;
                                if (collection2.isEmpty()) {
                                    c = 4;
                                } else {
                                    c = 4;
                                    ((chjq) chrpVar.i.f.b()).c(4);
                                }
                                it5 = it11;
                                chncVar = chncVar4;
                                if (it5.hasNext()) {
                                    ekrw ekrwVarH4 = chrw.b.h();
                                    ekrwVarH4.X(eksq.a, "BugleProfiles");
                                    ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/profile/transport/ProfileActionSenderImpl$revokeProfileInfoFromRecipients$1", "invokeSuspend", 225, "ProfileActionSenderImpl.kt")).q("Finished profile action sender: revoke");
                                    break;
                                }
                            }
                        } else {
                            chrpVar = this;
                            it5 = it6;
                            if (it5.hasNext()) {
                            }
                        }
                    }
                }
                break;
            case 5:
                Boolean bool6 = (Boolean) chrpVar.d;
                aoer aoerVar5 = (aoer) chrpVar.c;
                ?? r22 = chrpVar.b;
                chncVar = (chnc) chrpVar.a;
                fctl.b(obj);
                objD = obj;
                bool = bool6;
                c = 4;
                c2 = 2;
                it6 = r22;
                aoerVar2 = aoerVar5;
                aubqVar2 = (aubq) objD;
                if (aubqVar2 == null) {
                }
                break;
            case 6:
                aubq aubqVar3 = (aubq) chrpVar.d;
                Boolean bool7 = (Boolean) chrpVar.c;
                ?? r23 = chrpVar.b;
                chnc chncVar5 = (chnc) chrpVar.a;
                fctl.b(obj);
                chncVar2 = chncVar5;
                aubqVar = aubqVar3;
                collection2 = (List) obj;
                it7 = collection2.iterator();
                it8 = r23;
                bool2 = bool7;
                chrpVar = this;
                c3 = 2;
                while (it7.hasNext()) {
                }
                chnc chncVar42 = chncVar2;
                c2 = c3;
                Iterator it112 = it8;
                if (collection2.isEmpty()) {
                }
                it5 = it112;
                chncVar = chncVar42;
                if (it5.hasNext()) {
                }
                break;
            default:
                ?? r0 = chrpVar.f;
                collection2 = chrpVar.e;
                aubq aubqVar4 = (aubq) chrpVar.d;
                Boolean bool8 = (Boolean) chrpVar.c;
                ?? r4 = chrpVar.b;
                chnc chncVar6 = (chnc) chrpVar.a;
                fctl.b(obj);
                it7 = r0;
                it8 = r4;
                chncVar2 = chncVar6;
                aubqVar = aubqVar4;
                bool2 = bool8;
                while (it7.hasNext()) {
                }
                chnc chncVar422 = chncVar2;
                c2 = c3;
                Iterator it1122 = it8;
                if (collection2.isEmpty()) {
                }
                it5 = it1122;
                chncVar = chncVar422;
                if (it5.hasNext()) {
                }
                break;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new chrp(this.h, this.i, this.j, fcxyVar);
    }
}
