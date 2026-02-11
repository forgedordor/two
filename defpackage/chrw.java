package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chrw implements chrj {
    public static final chrm a = new chrm();
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/profile/transport/ProfileActionSenderImpl");
    public final fcsu c;
    public final chlv d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    private final fdjx i;
    private final aujb j;
    private final fcsu k;
    private final fcsu l;
    private final aqny m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chrw(fdjx fdjxVar, aujb aujbVar, fcsu fcsuVar, fcsu fcsuVar2, chlv chlvVar, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, aqny aqnyVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        this.i = fdjxVar;
        this.j = aujbVar;
        this.k = fcsuVar;
        this.c = fcsuVar2;
        this.d = chlvVar;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = fcsuVar6;
        this.l = fcsuVar7;
        this.m = aqnyVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: aufy.a(aufs):aufx */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final aufx h() {
        aufs aufsVar = (aufs) aufx.a.createBuilder();
        aufsVar.getClass();
        aufy.c(aufw.CONTROL, aufsVar);
        aufy.b(aufu.NORMAL, aufsVar);
        aufy.d(aufsVar);
        return aufy.a(aufsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chrj
    public final void a(amlm amlmVar) {
        auvw.k(this.i, null, null, new chrs(amlmVar, this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chrj
    public final void b(ekgb ekgbVar, int i) {
        auvw.k(this.i, null, null, new chrp(ekgbVar, this, i, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chrj
    public final void c(ParticipantsTable.BindData bindData) {
        auvw.k(this.i, null, null, new chro(this, bindData, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(aoer aoerVar, fcxy fcxyVar) throws Throwable {
        chrn chrnVar;
        if (fcxyVar instanceof chrn) {
            chrnVar = (chrn) fcxyVar;
            int i = chrnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chrnVar.c = i - Integer.MIN_VALUE;
            } else {
                chrnVar = new chrn(this, fcxyVar);
            }
        }
        Object objC = chrnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chrnVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarD = ((chtk) this.l.b()).d(aoerVar.h());
            chrnVar.c = 1;
            objC = fdxs.c(eijuVarD, chrnVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Optional optional = (Optional) objC;
        if (!optional.isEmpty()) {
            return optional.get();
        }
        ekrw ekrwVarJ = b.j();
        ekrwVarJ.X(eksq.a, "BugleProfiles");
        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/profile/transport/ProfileActionSenderImpl", "asChatEndPoint", 238, "ProfileActionSenderImpl.kt")).q("Failed to get chat endpoint from self identity");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(chrh chrhVar, ResolvedRecipient resolvedRecipient, aubq aubqVar, boolean z, fcxy fcxyVar) throws Throwable {
        chrr chrrVar;
        aujb aujbVar;
        chrh chrhVar2;
        aubq aubqVar2;
        boolean z2;
        aujb aujbVar2;
        if (fcxyVar instanceof chrr) {
            chrrVar = (chrr) fcxyVar;
            int i = chrrVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                chrrVar.e = i - Integer.MIN_VALUE;
            } else {
                chrrVar = new chrr(this, fcxyVar);
            }
        }
        chrr chrrVar2 = chrrVar;
        Object objC = chrrVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = chrrVar2.e;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                if (this.m.a()) {
                    aujbVar = this.j;
                    eiju eijuVarR = resolvedRecipient.r();
                    eijuVarR.getClass();
                    chrhVar2 = chrhVar;
                    chrrVar2.a = chrhVar2;
                    aubqVar2 = aubqVar;
                    chrrVar2.f = aubqVar2;
                    chrrVar2.g = aujbVar;
                    chrrVar2.b = z;
                    chrrVar2.e = 1;
                    objC = fdxs.c(eijuVarR, chrrVar2);
                    if (objC != fcylVar) {
                        z2 = z;
                    }
                } else {
                    aujb aujbVar3 = this.j;
                    Object objOrElse = resolvedRecipient.g().e().orElse(((asqx) this.k.b()).c(resolvedRecipient.g().o()));
                    objOrElse.getClass();
                    aubq aubqVar3 = (aubq) objOrElse;
                    fcyh fcyhVar = aujbVar3.b;
                    aufx aufxVarH = h();
                    fcyh fcyhVarA = eicg.a(fcyhVar);
                    chrq chrqVar = new chrq(null, aujbVar3, aubqVar3, chrhVar, aubqVar, aufxVarH, z);
                    chrrVar2.e = 3;
                    Object objA = fdin.a(fcyhVarA, chrqVar, chrrVar2);
                    if (objA != fcylVar) {
                        return objA;
                    }
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    aujbVar2 = (aujb) chrrVar2.a;
                    fctl.b(objC);
                    return aujbVar2.b((chvf) objC, null);
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return objC;
            }
            boolean z3 = chrrVar2.b;
            aujbVar = chrrVar2.g;
            aubq aubqVar4 = chrrVar2.f;
            chrh chrhVar3 = (chrh) chrrVar2.a;
            fctl.b(objC);
            z2 = z3;
            aubqVar2 = aubqVar4;
            chrhVar2 = chrhVar3;
            objC.getClass();
            awjl awjlVar = (awjl) objC;
            aufx aufxVarH2 = h();
            Class<?> cls = chrhVar2.getClass();
            int i3 = fdcj.a;
            chfd chfdVar = new chfd(chrhVar2, new fdbi(chrh.class), aujbVar.e.b(new fdbi(cls)).b);
            chrrVar2.a = aujbVar;
            chrrVar2.f = null;
            chrrVar2.g = null;
            chrrVar2.e = 2;
            aubq aubqVar5 = aubqVar2;
            aujb aujbVar4 = aujbVar;
            objC = aujbVar4.e(chfdVar, aubqVar5, awjlVar, aufxVarH2, z2, chrrVar2);
            if (objC == fcylVar) {
                return fcylVar;
            }
            aujbVar2 = aujbVar4;
            return aujbVar2.b((chvf) objC, null);
        } catch (Exception e) {
            ((ekrd) ((ekrd) aujb.a.j()).g(e).h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler", "handleWorkForDestination$default", 92, "RcsProtoMessageSenderHandler.kt")).q("RCS proto message send failed.");
            return cbcw.k();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v12, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x010d, code lost:
    
        if (defpackage.fdxs.c(r13, r10) == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b4 -> B:30:0x00b6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(chpt chptVar, fcxy fcxyVar) throws Throwable {
        chrt chrtVar;
        aubq aubqVar;
        chrt chrtVar2;
        chpt chptVar2;
        Iterator it;
        List list;
        if (fcxyVar instanceof chrt) {
            chrtVar = (chrt) fcxyVar;
            int i = chrtVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                chrtVar.e = i - Integer.MIN_VALUE;
            } else {
                chrtVar = new chrt(this, fcxyVar);
            }
        }
        Object objD = chrtVar.c;
        Object obj = fcyl.a;
        int i2 = chrtVar.e;
        if (i2 == 0) {
            fctl.b(objD);
            aoer aoerVar = chptVar.c;
            chrtVar.f = chptVar;
            chrtVar.e = 1;
            objD = d(aoerVar, chrtVar);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objD);
                    return fctx.a;
                }
                Object obj2 = chrtVar.b;
                Object obj3 = chrtVar.a;
                aubq aubqVar2 = chrtVar.g;
                chpt chptVar3 = chrtVar.f;
                fctl.b(objD);
                chrtVar2 = chrtVar;
                aubqVar = aubqVar2;
                List list2 = obj3;
                Iterator it2 = obj2;
                chptVar2 = chptVar3;
                list = list2;
                it = it2;
                if (it.hasNext()) {
                    ResolvedRecipient resolvedRecipient = (ResolvedRecipient) it.next();
                    ekrw ekrwVarH = b.h();
                    ekrwVarH.X(eksq.a, "BugleProfiles");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/profile/transport/ProfileActionSenderImpl", "shareProfileToEligibleRecipients", 137, "ProfileActionSenderImpl.kt")).t("Sharing profile info for recipient=%s", resolvedRecipient.F().a);
                    chrh chrhVarB = chrm.b(chptVar2);
                    chrtVar2.f = chptVar2;
                    chrtVar2.g = aubqVar;
                    chrtVar2.a = list;
                    chrtVar2.b = it;
                    chrtVar2.e = 2;
                    Object objE = e(chrhVarB, resolvedRecipient, aubqVar, true, chrtVar2);
                    if (objE != obj) {
                        chptVar3 = chptVar2;
                        objD = objE;
                        list2 = list;
                        it2 = it;
                        chptVar2 = chptVar3;
                        list = list2;
                        it = it2;
                        if (it.hasNext()) {
                            anty antyVar = (anty) this.e.b();
                            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(((ResolvedRecipient) it3.next()).F());
                            }
                            eiju eijuVarJ = antyVar.J(ekfv.a(arrayList), chptVar2.c.h(), 5, chptVar2.f.a());
                            eijuVarJ.getClass();
                            chrtVar2.f = null;
                            chrtVar2.g = null;
                            chrtVar2.a = null;
                            chrtVar2.b = null;
                            chrtVar2.e = 3;
                        }
                    }
                }
                return obj;
            }
            chptVar = chrtVar.f;
            fctl.b(objD);
        }
        aubq aubqVar3 = (aubq) objD;
        if (aubqVar3 != null) {
            List list3 = chptVar.b;
            aubqVar = aubqVar3;
            chrtVar2 = chrtVar;
            chptVar2 = chptVar;
            it = list3.iterator();
            list = list3;
            if (it.hasNext()) {
            }
            return obj;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x0057 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:58:? */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01a7, code lost:
    
        if (defpackage.fdxs.c(r0, r10) == r3) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0175 A[LOOP:0: B:46:0x016f->B:48:0x0175, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r22v0, types: [chrw] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(chpt chptVar, ekgb ekgbVar, awjl awjlVar, fcxy fcxyVar) throws Throwable {
        chrv chrvVar;
        Object obj;
        chpt chptVar2;
        Object obj2;
        awjl awjlVar2;
        chpt chptVar3;
        Object obj3;
        chpt chptVar4;
        Object obj4;
        Object objE;
        aujb aujbVar;
        ?? r4;
        Iterator it;
        if (fcxyVar instanceof chrv) {
            chrvVar = (chrv) fcxyVar;
            int i = chrvVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                chrvVar.e = i - Integer.MIN_VALUE;
            } else {
                chrvVar = new chrv(this, fcxyVar);
            }
        }
        chrv chrvVar2 = chrvVar;
        Object obj5 = chrvVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = chrvVar2.e;
        if (i2 == 0) {
            fctl.b(obj5);
            aoer aoerVar = chptVar.c;
            chrvVar2.f = chptVar;
            obj = ekgbVar;
            chrvVar2.a = obj;
            chrvVar2.b = awjlVar;
            chrvVar2.e = 1;
            Object objD = d(aoerVar, chrvVar2);
            if (objD != fcylVar) {
                chptVar2 = chptVar;
                obj2 = objD;
                awjlVar2 = awjlVar;
            }
            return fcylVar;
        }
        if (i2 == 1) {
            awjl awjlVar3 = (awjl) chrvVar2.b;
            obj = chrvVar2.a;
            chpt chptVar5 = chrvVar2.f;
            fctl.b(obj5);
            awjlVar2 = awjlVar3;
            obj2 = obj5;
            chptVar2 = chptVar5;
        } else if (i2 == 2) {
            aujbVar = (aujb) chrvVar2.b;
            obj4 = chrvVar2.a;
            chptVar4 = chrvVar2.f;
            try {
                fctl.b(obj5);
                obj4 = obj4;
                aujbVar.b((chvf) obj5, null);
                r4 = obj4;
            } catch (Exception e) {
                e = e;
                ((ekrd) ((ekrd) aujb.a.j()).g(e).h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler", "handleWorkForDestination$default", 92, "RcsProtoMessageSenderHandler.kt")).q("RCS proto message send failed.");
                cbcw.k();
                r4 = obj4;
                anty antyVar = (anty) this.e.b();
                ArrayList arrayList = new ArrayList(fcva.p((Iterable) r4, 10));
                it = r4.iterator();
                while (it.hasNext()) {
                }
                eiju eijuVarJ = antyVar.J(ekfv.a(arrayList), chptVar4.c.h(), 5, chptVar4.f.a());
                eijuVarJ.getClass();
                chrvVar2.f = null;
                chrvVar2.a = null;
                chrvVar2.b = null;
                chrvVar2.e = 4;
            }
            anty antyVar2 = (anty) this.e.b();
            ArrayList arrayList2 = new ArrayList(fcva.p((Iterable) r4, 10));
            it = r4.iterator();
            while (it.hasNext()) {
            }
            eiju eijuVarJ2 = antyVar2.J(ekfv.a(arrayList2), chptVar4.c.h(), 5, chptVar4.f.a());
            eijuVarJ2.getClass();
            chrvVar2.f = null;
            chrvVar2.a = null;
            chrvVar2.b = null;
            chrvVar2.e = 4;
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj5);
                return fctx.a;
            }
            obj3 = chrvVar2.a;
            chptVar3 = chrvVar2.f;
            fctl.b(obj5);
            chptVar4 = chptVar3;
            r4 = obj3;
            anty antyVar22 = (anty) this.e.b();
            ArrayList arrayList22 = new ArrayList(fcva.p((Iterable) r4, 10));
            it = r4.iterator();
            while (it.hasNext()) {
                arrayList22.add(((ResolvedRecipient) it.next()).F());
            }
            eiju eijuVarJ22 = antyVar22.J(ekfv.a(arrayList22), chptVar4.c.h(), 5, chptVar4.f.a());
            eijuVarJ22.getClass();
            chrvVar2.f = null;
            chrvVar2.a = null;
            chrvVar2.b = null;
            chrvVar2.e = 4;
        }
        Object obj6 = obj;
        aubq aubqVar = (aubq) obj2;
        if (aubqVar != null) {
            ekrw ekrwVarH = b.h();
            ekrwVarH.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/profile/transport/ProfileActionSenderImpl", "shareProfileWithAllInGroup", 100, "ProfileActionSenderImpl.kt")).q("Sharing profile info to all recipients (server fan-out)");
            if (this.m.a()) {
                aujb aujbVar2 = this.j;
                chrh chrhVarB = chrm.b(chptVar2);
                Class<?> cls = chrhVarB.getClass();
                aufx aufxVarH = h();
                int i3 = fdcj.a;
                try {
                    chfd chfdVar = new chfd(chrhVarB, new fdbi(chrh.class), aujbVar2.e.b(new fdbi(cls)).b);
                    chrvVar2.f = chptVar2;
                    chrvVar2.a = obj6;
                    chrvVar2.b = aujbVar2;
                    chrvVar2.e = 2;
                    objE = aujbVar2.e(chfdVar, aubqVar, awjlVar2, aufxVarH, true, chrvVar2);
                } catch (Exception e2) {
                    e = e2;
                    chptVar4 = chptVar2;
                    obj4 = obj6;
                    ((ekrd) ((ekrd) aujb.a.j()).g(e).h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler", "handleWorkForDestination$default", 92, "RcsProtoMessageSenderHandler.kt")).q("RCS proto message send failed.");
                    cbcw.k();
                    r4 = obj4;
                    anty antyVar222 = (anty) this.e.b();
                    ArrayList arrayList222 = new ArrayList(fcva.p((Iterable) r4, 10));
                    it = r4.iterator();
                    while (it.hasNext()) {
                    }
                    eiju eijuVarJ222 = antyVar222.J(ekfv.a(arrayList222), chptVar4.c.h(), 5, chptVar4.f.a());
                    eijuVarJ222.getClass();
                    chrvVar2.f = null;
                    chrvVar2.a = null;
                    chrvVar2.b = null;
                    chrvVar2.e = 4;
                }
                if (objE != fcylVar) {
                    chptVar4 = chptVar2;
                    obj5 = objE;
                    aujbVar = aujbVar2;
                    obj4 = obj6;
                    aujbVar.b((chvf) obj5, null);
                    r4 = obj4;
                    anty antyVar2222 = (anty) this.e.b();
                    ArrayList arrayList2222 = new ArrayList(fcva.p((Iterable) r4, 10));
                    it = r4.iterator();
                    while (it.hasNext()) {
                    }
                    eiju eijuVarJ2222 = antyVar2222.J(ekfv.a(arrayList2222), chptVar4.c.h(), 5, chptVar4.f.a());
                    eijuVarJ2222.getClass();
                    chrvVar2.f = null;
                    chrvVar2.a = null;
                    chrvVar2.b = null;
                    chrvVar2.e = 4;
                }
            } else {
                aujb aujbVar3 = this.j;
                chrh chrhVarB2 = chrm.b(chptVar2);
                ConversationId conversationId = chptVar2.a;
                fcyh fcyhVar = aujbVar3.b;
                aufx aufxVarH2 = h();
                fcyh fcyhVarA = eicg.a(fcyhVar);
                chru chruVar = new chru(null, aujbVar3, chrhVarB2, aubqVar, (BugleConversationId) conversationId, (ekgb) obj6, aufxVarH2);
                chrvVar2.f = chptVar2;
                chrvVar2.a = obj6;
                chrvVar2.b = null;
                chrvVar2.e = 3;
                Object objA = fdin.a(fcyhVarA, chruVar, chrvVar2);
                if (objA != fcylVar) {
                    chptVar3 = chptVar2;
                    obj5 = objA;
                    obj3 = obj6;
                    chptVar4 = chptVar3;
                    r4 = obj3;
                    anty antyVar22222 = (anty) this.e.b();
                    ArrayList arrayList22222 = new ArrayList(fcva.p((Iterable) r4, 10));
                    it = r4.iterator();
                    while (it.hasNext()) {
                    }
                    eiju eijuVarJ22222 = antyVar22222.J(ekfv.a(arrayList22222), chptVar4.c.h(), 5, chptVar4.f.a());
                    eijuVarJ22222.getClass();
                    chrvVar2.f = null;
                    chrvVar2.a = null;
                    chrvVar2.b = null;
                    chrvVar2.e = 4;
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }
}
