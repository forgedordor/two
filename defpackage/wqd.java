package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.conversation.draft.ComposeRowState;
import com.google.android.apps.messaging.shared.conversation.draft.IncomingDraft;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wqd implements wrd {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser");
    public final lwn b;
    public final fcyh c;
    public final fcsu d;
    public final vuc e;
    private final whe f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final vth j;
    private final aqhi k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wqd(lwn lwnVar, whe wheVar, vuc vucVar, fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, vth vthVar, aqhi aqhiVar) {
        vucVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar4.getClass();
        vthVar.getClass();
        this.b = lwnVar;
        this.f = wheVar;
        this.e = vucVar;
        this.c = fcyhVar;
        this.g = fcsuVar;
        this.h = fcsuVar2;
        this.i = fcsuVar3;
        this.d = fcsuVar4;
        this.j = vthVar;
        this.k = aqhiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ad, code lost:
    
        if (r2 != r4) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0156, code lost:
    
        if (r0 != r4) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(IncomingDraft incomingDraft, fcxy fcxyVar) throws Throwable {
        wpr wprVar;
        int i;
        Object objG;
        aqhi aqhiVar;
        doig doigVarA;
        IncomingDraft incomingDraft2 = incomingDraft;
        if (fcxyVar instanceof wpr) {
            wprVar = (wpr) fcxyVar;
            int i2 = wprVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wprVar.c = i2 - Integer.MIN_VALUE;
            } else {
                wprVar = new wpr(this, fcxyVar);
            }
        }
        Object objB = wprVar.a;
        Object obj = fcyl.a;
        int i3 = wprVar.c;
        try {
            if (i3 == 0) {
                fctl.b(objB);
                aqhi aqhiVar2 = this.k;
                if (aqhiVar2.a()) {
                    List<IncomingDraft.Attachment> list = incomingDraft2.b;
                    List arrayList = new ArrayList(fcva.p(list, 10));
                    for (IncomingDraft.Attachment attachment : list) {
                        vth vthVar = this.j;
                        dlsx dlsxVar = wqz.a;
                        if (aqhiVar2.a()) {
                            aqhiVar = aqhiVar2;
                            doigVarA = dohx.a(attachment.a);
                        } else {
                            aqhiVar = aqhiVar2;
                            doigVarA = null;
                        }
                        arrayList.add(new fcti(attachment, vthVar.j(dlsxVar, doigVarA != null ? doigVarA.b : null)));
                        aqhiVar2 = aqhiVar;
                    }
                    wprVar.d = incomingDraft2;
                    wprVar.c = 1;
                    objB = b(arrayList, wprVar);
                } else {
                    i = 2;
                    wprVar.c = 2;
                    objG = g(incomingDraft2, wprVar);
                }
                return obj;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
                objG = objB;
                i = 2;
                return wrb.c((IncomingDraft) objG, i);
            }
            incomingDraft2 = wprVar.d;
            fctl.b(objB);
            final List list2 = (List) objB;
            try {
                ArrayList arrayList2 = new ArrayList(fcva.p(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add((IncomingDraft.Attachment) ((fcti) it.next()).a);
                }
                vvw vvwVarB = wrb.b(IncomingDraft.a(incomingDraft2, arrayList2, null, null, 125), 2, new fdat() { // from class: wpo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj2, Object obj3) {
                        int iIntValue = ((Integer) obj2).intValue();
                        ((IncomingDraft.Attachment) obj3).getClass();
                        vvl vvlVar = (vvl) ((fcti) list2.get(iIntValue)).b;
                        return vvlVar == null ? vuc.a() : vvlVar;
                    }
                });
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ArrayList arrayList3 = new ArrayList();
                int i4 = 0;
                for (vvs vvsVar : vvwVarB.b) {
                    int i5 = i4 + 1;
                    if (linkedHashSet.contains(vvsVar.fp())) {
                        this.j.b(vvsVar, i4);
                    } else {
                        linkedHashSet.add(vvsVar.fp());
                        arrayList3.add(vvsVar);
                    }
                    i4 = i5;
                }
                return vvw.c(vvwVarB, null, arrayList3, null, false, null, null, false, 0, null, 2045);
            } catch (avnw e) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "createDraftData", 210, "ComposeRowStateParser.kt")).q("Incoming draft was filtered out");
                return null;
            }
        } catch (avnw e2) {
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ((ekrd) ekrwVarJ2).g(e2).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "createDraftData", 226, "ComposeRowStateParser.kt")).q("Incoming draft was filtered out");
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0088 -> B:12:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, fcxy fcxyVar) throws Throwable {
        wps wpsVar;
        Iterator it;
        ArrayList arrayList;
        int i;
        if (fcxyVar instanceof wps) {
            wpsVar = (wps) fcxyVar;
            int i2 = wpsVar.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wpsVar.h = i2 - Integer.MIN_VALUE;
            } else {
                wpsVar = new wps(this, fcxyVar);
            }
        }
        Object objB = wpsVar.f;
        fcyl fcylVar = fcyl.a;
        int i3 = wpsVar.h;
        if (i3 == 0) {
            fctl.b(objB);
            ArrayList arrayList2 = new ArrayList();
            it = list.iterator();
            arrayList = arrayList2;
            i = 0;
            if (it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = wpsVar.e;
            int i4 = wpsVar.d;
            vvl vvlVar = wpsVar.j;
            IncomingDraft.Attachment attachment = wpsVar.i;
            Object next = wpsVar.c;
            Object obj = wpsVar.b;
            Object obj2 = wpsVar.a;
            fctl.b(objB);
            Iterator it2 = obj;
            ArrayList arrayList3 = obj2;
            Object obj3 = objB;
            int i5 = i;
            i = i4;
            wps wpsVar2 = wpsVar;
            if (((Boolean) obj3).booleanValue()) {
                ekrw ekrwVarI = a.i();
                ekrwVarI.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "filterForbiddenAttachments", 258, "ComposeRowStateParser.kt")).t("Attachment from IncomingDraft blocked by security filter: silently removing %s", attachment);
                if (vvlVar != null) {
                    this.j.b(wrb.a(attachment, vvlVar), i5);
                }
            } else {
                arrayList3.add(next);
            }
            wpsVar = wpsVar2;
            it = it2;
            arrayList = arrayList3;
            if (it.hasNext()) {
                next = it.next();
                i4 = i + 1;
                if (i < 0) {
                    fcva.m();
                }
                fcti fctiVar = (fcti) next;
                attachment = (IncomingDraft.Attachment) fctiVar.a;
                vvlVar = (vvl) fctiVar.b;
                whe wheVar = this.f;
                Uri uri = attachment.b;
                wpsVar.a = arrayList;
                wpsVar.b = it;
                wpsVar.c = next;
                wpsVar.i = attachment;
                wpsVar.j = vvlVar;
                wpsVar.d = i4;
                wpsVar.e = i;
                wpsVar.h = 1;
                objB = wheVar.b(uri, wpsVar);
                it2 = it;
                arrayList3 = arrayList;
                if (objB == fcylVar) {
                    return fcylVar;
                }
                Object obj32 = objB;
                int i52 = i;
                i = i4;
                wps wpsVar22 = wpsVar;
                if (((Boolean) obj32).booleanValue()) {
                }
                wpsVar = wpsVar22;
                it = it2;
                arrayList = arrayList3;
                if (it.hasNext()) {
                    return arrayList;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fdae fdaeVar, fcxy fcxyVar) {
        wpu wpuVar;
        ComposeRowState composeRowState;
        vvw vvwVar;
        avob avobVar;
        vwf vwfVar;
        if (fcxyVar instanceof wpu) {
            wpuVar = (wpu) fcxyVar;
            int i = wpuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wpuVar.c = i - Integer.MIN_VALUE;
            } else {
                wpuVar = new wpu(this, fcxyVar);
            }
        }
        Object objA = wpuVar.a;
        Object obj = fcyl.a;
        int i2 = wpuVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            composeRowState = (ComposeRowState) fdaeVar.invoke();
            if (composeRowState == null) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "parse", 173, "ComposeRowStateParser.kt")).q("ComposeRowStateParser found no incoming state");
                return null;
            }
            ekrw ekrwVarE2 = a.e();
            ekrwVarE2.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "parse", 177, "ComposeRowStateParser.kt")).t("Parsing incoming %s", composeRowState);
            IncomingDraft incomingDraft = composeRowState.a;
            if (incomingDraft == null) {
                vvwVar = null;
                avobVar = composeRowState.b;
                if (avobVar == null) {
                    int iOrdinal = avobVar.ordinal();
                    if (iOrdinal == 0) {
                        vwfVar = vwa.a;
                    } else {
                        if (iOrdinal != 1) {
                            throw new fctg();
                        }
                        vwfVar = vwc.a;
                    }
                } else {
                    vwfVar = null;
                }
                if (vvwVar == null || vwfVar != null) {
                    return new wrc(vvwVar, vwfVar);
                }
                return null;
            }
            wpuVar.d = composeRowState;
            wpuVar.c = 1;
            objA = a(incomingDraft, wpuVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            composeRowState = wpuVar.d;
            fctl.b(objA);
        }
        vvwVar = (vvw) objA;
        avobVar = composeRowState.b;
        if (avobVar == null) {
        }
        if (vvwVar == null) {
        }
        return new wrc(vvwVar, vwfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wrd
    public final Object d(fcxy fcxyVar) {
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "peek", 76, "ComposeRowStateParser.kt")).q("Starting ComposeRowStateParser.peek");
        return ((aqib) this.g.b()).a() ? f(new wpw(this, null), fcxyVar) : c(new fdae() { // from class: wpp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return avnt.a(this.a.b);
            }
        }, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wrd
    public final Object e(fcxy fcxyVar) {
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "pop", 61, "ComposeRowStateParser.kt")).q("Starting ComposeRowStateParser.pop");
        return ((aqib) this.g.b()).a() ? f(new wpy(this, null), fcxyVar) : c(new fdae() { // from class: wpq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return avnt.c(this.a.b);
            }
        }, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v3, types: [fdat] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fdat fdatVar, fcxy fcxyVar) throws Throwable {
        wpz wpzVar;
        Object objA;
        ?? r1;
        if (fcxyVar instanceof wpz) {
            wpzVar = (wpz) fcxyVar;
            int i = wpzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wpzVar.d = i - Integer.MIN_VALUE;
            } else {
                wpzVar = new wpz(this, fcxyVar);
            }
        }
        Object obj = wpzVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = wpzVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            fdat fdatVar2 = fdatVar;
            wpzVar.a = fdatVar2;
            wpzVar.d = 1;
            objA = fdin.a(this.c, new wpt(this, null), wpzVar);
            r1 = fdatVar2;
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(obj);
                return obj;
            }
            if (i2 == 3) {
                fctl.b(obj);
                return obj;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        Object obj2 = wpzVar.a;
        fctl.b(obj);
        objA = obj;
        r1 = obj2;
        Instant instant = (Instant) objA;
        Long l = (Long) this.b.b("intent_timestamp");
        Instant instantOfEpochMilli = l != null ? Instant.ofEpochMilli(l.longValue()) : null;
        if (instantOfEpochMilli == null) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "runIfFreshDraftExtra", 98, "ComposeRowStateParser.kt")).q("ComposeRowStateParser#runIfFreshDraftExtra: intent timestamp extra was null, accepting draft");
            Instant instantF = ((cogw) this.i.b()).f();
            instantF.getClass();
            wpzVar.a = null;
            wpzVar.d = 2;
            Object objA2 = r1.a(instantF, wpzVar);
            if (objA2 != fcylVar) {
                return objA2;
            }
        } else if (instant == null) {
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "runIfFreshDraftExtra", 107, "ComposeRowStateParser.kt")).q("ComposeRowStateParser#runIfFreshDraftExtra: last accepted draft timestamp was null, accepting draft");
            wpzVar.a = null;
            wpzVar.d = 3;
            Object objA3 = r1.a(instantOfEpochMilli, wpzVar);
            if (objA3 != fcylVar) {
                return objA3;
            }
        } else {
            ekrg ekrgVar = a;
            ekrw ekrwVarH3 = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH3.X(ekrzVar, "BugleComposeRow2");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "runIfFreshDraftExtra", 115, "ComposeRowStateParser.kt")).z("ComposeRowStateParser#runIfFreshDraftExtra: last accepted draft timestamp: %d, intent timestamp extra: %d", instant.toEpochMilli(), instantOfEpochMilli.toEpochMilli());
            if (instant.compareTo(instantOfEpochMilli) >= 0) {
                ekrw ekrwVarJ = ekrgVar.j();
                ekrwVarJ.X(ekrzVar, "BugleComposeRow2");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "runIfFreshDraftExtra", 131, "ComposeRowStateParser.kt")).q("ComposeRowStateParser#pop: incoming draft timestamp is stale, ignoring draft extra.");
                ((ains) this.h.b()).c("Bugle.ComposeRow.DraftProcessing.StaleDraft.Count");
                return null;
            }
            ekrw ekrwVarH4 = ekrgVar.h();
            ekrwVarH4.X(ekrzVar, "BugleComposeRow2");
            ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "runIfFreshDraftExtra", 124, "ComposeRowStateParser.kt")).q("ComposeRowStateParser#runIfFreshDraftExtra: incoming draft timestamp is newer, accepting draft extra.");
            wpzVar.a = null;
            wpzVar.d = 4;
            Object objA4 = r1.a(instantOfEpochMilli, wpzVar);
            if (objA4 != fcylVar) {
                return objA4;
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006d -> B:21:0x0071). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(IncomingDraft incomingDraft, fcxy fcxyVar) throws Throwable {
        wqa wqaVar;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof wqa) {
            wqaVar = (wqa) fcxyVar;
            int i = wqaVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                wqaVar.f = i - Integer.MIN_VALUE;
            } else {
                wqaVar = new wqa(this, fcxyVar);
            }
        }
        Object obj = wqaVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = wqaVar.f;
        if (i2 == 0) {
            fctl.b(obj);
            List list = incomingDraft.b;
            ArrayList arrayList2 = new ArrayList();
            it = list.iterator();
            arrayList = arrayList2;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            IncomingDraft.Attachment attachment = wqaVar.h;
            Object next = wqaVar.c;
            Object obj2 = wqaVar.b;
            Object obj3 = wqaVar.a;
            IncomingDraft incomingDraft2 = wqaVar.g;
            fctl.b(obj);
            Iterator it2 = obj2;
            ArrayList arrayList3 = obj3;
            if (((Boolean) obj).booleanValue()) {
                ekrw ekrwVarI = a.i();
                ekrwVarI.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser", "sanitizeAttachments", 239, "ComposeRowStateParser.kt")).t("Attachment from IncomingDraft blocked by security filter: silently removing %s", attachment);
            } else {
                arrayList3.add(next);
            }
            incomingDraft = incomingDraft2;
            it = it2;
            arrayList = arrayList3;
            if (it.hasNext()) {
                next = it.next();
                IncomingDraft.Attachment attachment2 = (IncomingDraft.Attachment) next;
                whe wheVar = this.f;
                Uri uri = attachment2.b;
                wqaVar.g = incomingDraft;
                wqaVar.a = arrayList;
                wqaVar.b = it;
                wqaVar.c = next;
                wqaVar.h = attachment2;
                wqaVar.f = 1;
                Object objB = wheVar.b(uri, wqaVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
                incomingDraft2 = incomingDraft;
                attachment = attachment2;
                obj = objB;
                it2 = it;
                arrayList3 = arrayList;
                if (((Boolean) obj).booleanValue()) {
                }
                incomingDraft = incomingDraft2;
                it = it2;
                arrayList = arrayList3;
                if (it.hasNext()) {
                    return IncomingDraft.a(incomingDraft, arrayList, null, null, 125);
                }
            }
        }
    }
}
