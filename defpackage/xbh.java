package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.R;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xbh {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator");
    public final zue a;
    private final fdjx c;
    private final cogw d;
    private final wli e;
    private final wmp f;
    private final efwo g;
    private final fcsu h;
    private final fcsu i;
    private final ardn j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xbh(fdjx fdjxVar, zue zueVar, cqdr cqdrVar, cogw cogwVar, wli wliVar, wmp wmpVar, efwo efwoVar, fcsu fcsuVar, fcsu fcsuVar2, ardn ardnVar) {
        fdjxVar.getClass();
        zueVar.getClass();
        cqdrVar.getClass();
        cogwVar.getClass();
        efwoVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        ardnVar.getClass();
        this.c = fdjxVar;
        this.a = zueVar;
        this.d = cogwVar;
        this.e = wliVar;
        this.f = wmpVar;
        this.g = efwoVar;
        this.h = fcsuVar;
        this.i = fcsuVar2;
        this.j = ardnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        xbd xbdVar;
        if (fcxyVar instanceof xbd) {
            xbdVar = (xbd) fcxyVar;
            int i = xbdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xbdVar.c = i - Integer.MIN_VALUE;
            } else {
                xbdVar = new xbd(this, fcxyVar);
            }
        }
        Object objC = xbdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xbdVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            if (crtr.e()) {
                csmf csmfVar = (csmf) this.h.b();
                efwo efwoVar = this.g;
                xbdVar.c = 1;
                objC = csmfVar.c(efwoVar, xbdVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        if (((csmb) objC).a) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fhaz fhazVar, fcxy fcxyVar) throws Throwable {
        xbf xbfVar;
        fhaz fhazVar2;
        if (fcxyVar instanceof xbf) {
            xbfVar = (xbf) fcxyVar;
            int i = xbfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xbfVar.c = i - Integer.MIN_VALUE;
            } else {
                xbfVar = new xbf(this, fcxyVar);
            }
        }
        Object obj = xbfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xbfVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdjx fdjxVar = this.c;
            fhaz fhazVarA = cqdr.a();
            fcyh fcyhVarA = eicg.a(fdjxVar.hE());
            xbe xbeVar = new xbe(null, this, fhazVar, fhazVarA);
            xbfVar.d = fhazVarA;
            xbfVar.c = 1;
            if (fdin.a(fcyhVarA, xbeVar, xbfVar) == fcylVar) {
                return fcylVar;
            }
            fhazVar2 = fhazVarA;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fhazVar2 = xbfVar.d;
            fctl.b(obj);
        }
        fhazVar2.getClass();
        return fhazVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:170:0x03cb */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02cb, code lost:
    
        if (r2 != r4) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x025b, code lost:
    
        if (r2 != r4) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0344 A[PHI: r1 r2 r5 r11
      0x0344: PHI (r1v50 fhaz) = (r1v48 fhaz), (r1v51 fhaz) binds: [B:136:0x0342, B:15:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0344: PHI (r2v62 java.lang.Object) = (r2v61 java.lang.Object), (r2v1 java.lang.Object) binds: [B:136:0x0342, B:15:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0344: PHI (r5v41 vwv) = (r5v57 vwv), (r5v58 vwv) binds: [B:136:0x0342, B:15:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0344: PHI (r11v23 vvw) = (r11v21 vvw), (r11v24 vvw) binds: [B:136:0x0342, B:15:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x039c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x024e  */
    /* JADX WARN: Type inference failed for: r1v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v47, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v63, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r22v0, types: [xbh] */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v48, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(vvw vvwVar, vwv vwvVar, fhaz fhazVar, fcxy fcxyVar) throws Throwable {
        xbg xbgVar;
        wmr wmrVar;
        vwv vwvVar2;
        fhaz fhazVar2;
        vvw vvwVar2;
        fhaz fhazVar3;
        fhaz fhazVar4;
        vwv vwvVar3;
        vvw vvwVar3;
        vwv vwvVar4;
        vwv vwvVar5;
        Iterable iterable;
        Iterator it;
        vwv vwvVar6;
        Object obj;
        ?? r1;
        vvw vvwVar4;
        if (fcxyVar instanceof xbg) {
            xbgVar = (xbg) fcxyVar;
            int i = xbgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                xbgVar.d = i - Integer.MIN_VALUE;
            } else {
                xbgVar = new xbg(this, fcxyVar);
            }
        }
        Object objB = xbgVar.b;
        Object obj2 = fcyl.a;
        switch (xbgVar.d) {
            case 0:
                fctl.b(objB);
                if (!vvwVar.b()) {
                    ekrw ekrwVarJ = b.j();
                    ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 57, "DraftSendValidator.kt")).q("Sending not accepted: draft has no sendable content");
                    return null;
                }
                List list = vvwVar.b;
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (!(((vvs) it2.next()) instanceof vvr)) {
                            ekrw ekrwVarJ2 = b.j();
                            ekrwVarJ2.X(eksq.a, "BugleComposeRow2");
                            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 61, "DraftSendValidator.kt")).q("Sending not accepted: draft contains pending attachments");
                            return null;
                        }
                    }
                }
                if (vvwVar.e != null && !vwvVar.v()) {
                    ekrw ekrwVarJ3 = b.j();
                    ekrwVarJ3.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 65, "DraftSendValidator.kt")).q("Sending not accepted: reply without rich transport");
                    wmp wmpVar = this.f;
                    wmp.m(wmpVar, wmp.n(wmpVar, R.string.send_reply_without_rcs_notice_text), null, null, null, 14);
                    return null;
                }
                if (((Boolean) this.i.b()).booleanValue() && vvwVar.f != null && !vwvVar.m()) {
                    ekrw ekrwVarJ4 = b.j();
                    ekrwVarJ4.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarJ4.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 70, "DraftSendValidator.kt")).q("Sending not accepted: edit without rich transport");
                    wmp wmpVar2 = this.f;
                    wmp.m(wmpVar2, wmp.n(wmpVar2, R.string.send_edit_without_rcs_notice_text), null, null, null, 14);
                    return null;
                }
                Instant instant = vvwVar.g;
                if (instant != null && instant.isBefore(this.d.f())) {
                    ekrw ekrwVarJ5 = b.j();
                    ekrwVarJ5.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarJ5.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 75, "DraftSendValidator.kt")).q("Sending not accepted: scheduled time is before now");
                    this.f.h();
                    return null;
                }
                wli wliVar = this.e;
                wlk wlkVarI = vwvVar.i();
                wlkVarI.getClass();
                if (list.isEmpty()) {
                    wmrVar = wmr.g;
                } else {
                    wlh wlhVarA = wliVar.a(wlkVarI, list);
                    if (wlhVarA == wlh.f) {
                        if (wlkVarI.a || list.isEmpty()) {
                            wmrVar = wmr.g;
                        } else {
                            Iterator it3 = list.iterator();
                            int i2 = 0;
                            while (it3.hasNext()) {
                                if (fdbq.f(vvt.b((vvs) it3.next()), doie.a) && (i2 = i2 + 1) < 0) {
                                    fcva.l();
                                }
                            }
                            if (i2 > 1) {
                                wmrVar = wmr.f;
                            }
                        }
                        if (this.j.a() || vvwVar2.j == null || vwvVar4.s()) {
                            ekrw ekrwVarF = b.f();
                            ekrwVarF.X(eksq.a, "BugleComposeRow2");
                            ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 141, "DraftSendValidator.kt")).q("Sending accepted");
                            return fhazVar4;
                        }
                        ekrw ekrwVarJ6 = b.j();
                        ekrwVarJ6.X(eksq.a, "BugleComposeRow2");
                        ((ekrd) ekrwVarJ6.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 136, "DraftSendValidator.kt")).q("Sending not accepted: mentions in a unsupported conversation");
                        wmp wmpVar3 = this.f;
                        wmp.m(wmpVar3, wmp.n(wmpVar3, R.string.send_mentions_in_unsupported_conversations_text), null, null, null, 14);
                        return null;
                    }
                    wmrVar = wlhVarA.h;
                }
                if (wmrVar != wmr.g) {
                    ekrw ekrwVarJ7 = b.j();
                    ekrwVarJ7.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarJ7.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 86, "DraftSendValidator.kt")).t("Sending not accepted: attachments %s", wmrVar);
                    wmp wmpVar4 = this.f;
                    wlk wlkVarI2 = vwvVar.i();
                    xbgVar.e = vvwVar;
                    vwvVar2 = vwvVar;
                    xbgVar.a = vwvVar2;
                    fhazVar3 = fhazVar;
                    xbgVar.f = fhazVar3;
                    xbgVar.d = 1;
                    wmq wmqVar = wmq.a;
                    switch (wmrVar.ordinal()) {
                        case 0:
                            wmpVar4.e();
                            objB = false;
                            if (objB != obj2) {
                                vvwVar2 = vvwVar;
                                if (((Boolean) objB).booleanValue()) {
                                    return null;
                                }
                                xbgVar.e = vvwVar2;
                                xbgVar.a = vwvVar2;
                                xbgVar.f = null;
                                xbgVar.d = 2;
                                objB = b(fhazVar3, xbgVar);
                                break;
                            }
                            return obj2;
                        case 1:
                        case 3:
                        case 4:
                            objB = wmpVar4.b(xbgVar);
                            if (objB != obj2) {
                            }
                            return obj2;
                        case 2:
                            wmpVar4.l(wlkVarI2);
                            objB = false;
                            if (objB != obj2) {
                            }
                            return obj2;
                        case 5:
                            wmp.m(wmpVar4, wmp.n(wmpVar4, R.string.send_too_many_attachments_video_limit_notice_text), wmp.n(wmpVar4, R.string.attachment_limit_reached_notice_title), null, null, 12);
                            objB = false;
                            if (objB != obj2) {
                            }
                            return obj2;
                        case 6:
                            throw new IllegalArgumentException("Cannot show send notice for ACCEPTED");
                        default:
                            throw new fctg();
                    }
                }
                vwvVar2 = vwvVar;
                fhazVar2 = fhazVar;
                vvwVar2 = vvwVar;
                if (!vvwVar2.h && !vwvVar2.n()) {
                    ekrw ekrwVarJ8 = b.j();
                    ekrwVarJ8.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarJ8.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "DraftSendValidator.kt")).q("Sending not accepted: encrypted draft without encrypted transport");
                    wmp wmpVar5 = this.f;
                    xbgVar.e = vvwVar2;
                    xbgVar.a = vwvVar2;
                    xbgVar.f = fhazVar2;
                    xbgVar.d = 3;
                    objB = wmpVar5.a(xbgVar);
                    if (objB != obj2) {
                        vwvVar3 = vwvVar2;
                        vvwVar3 = vvwVar2;
                        if (((Boolean) objB).booleanValue()) {
                            return null;
                        }
                        xbgVar.e = vvwVar3;
                        xbgVar.a = vwvVar3;
                        xbgVar.f = null;
                        xbgVar.d = 4;
                        objB = b(fhazVar2, xbgVar);
                        vwvVar5 = vwvVar3;
                        break;
                    }
                    return obj2;
                }
                fhazVar4 = fhazVar2;
                xbgVar.e = vvwVar2;
                xbgVar.a = vwvVar2;
                xbgVar.f = fhazVar4;
                xbgVar.d = 5;
                objB = a(xbgVar);
                if (objB != obj2) {
                    vwvVar4 = vwvVar2;
                    if (((Boolean) objB).booleanValue() && !vvwVar2.i) {
                        List<vvs> list2 = vvwVar2.b;
                        ArrayList arrayList = new ArrayList();
                        for (vvs vvsVar : list2) {
                            vvr vvrVar = vvsVar instanceof vvr ? (vvr) vvsVar : null;
                            fdkf fdkfVar = vvrVar != null ? vvrVar.b.e : null;
                            if (fdkfVar != null) {
                                arrayList.add(fdkfVar);
                            }
                        }
                        xbgVar.e = vvwVar2;
                        xbgVar.a = vwvVar4;
                        xbgVar.f = fhazVar4;
                        xbgVar.d = 6;
                        objB = fdii.a(arrayList, xbgVar);
                        vwvVar4 = vwvVar4;
                        if (objB != obj2) {
                            iterable = (Iterable) objB;
                            if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                it = iterable.iterator();
                                while (it.hasNext()) {
                                    if (((Boolean) it.next()).booleanValue()) {
                                        ekrw ekrwVarF2 = b.f();
                                        ekrwVarF2.X(eksq.a, "BugleComposeRow2");
                                        ((ekrd) ekrwVarF2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 118, "DraftSendValidator.kt")).q("Requesting for confirmation with Spatula speedbump");
                                        wmp wmpVar6 = this.f;
                                        xbgVar.e = vvwVar2;
                                        xbgVar.a = vwvVar4;
                                        xbgVar.f = fhazVar4;
                                        xbgVar.d = 7;
                                        objB = wmpVar6.c(xbgVar);
                                        vwvVar6 = vwvVar4;
                                        if (objB != obj2) {
                                            obj = objB;
                                            fhaz fhazVar5 = fhazVar4;
                                            r1 = vwvVar6;
                                            if (((Boolean) obj).booleanValue()) {
                                                return null;
                                            }
                                            xbgVar.e = vvwVar2;
                                            xbgVar.a = r1;
                                            xbgVar.f = null;
                                            xbgVar.d = 8;
                                            objB = b(fhazVar5, xbgVar);
                                            if (objB != obj2) {
                                                vvwVar4 = vvwVar2;
                                                ekrw ekrwVarF3 = b.f();
                                                ekrwVarF3.X(eksq.a, "BugleComposeRow2");
                                                ((ekrd) ekrwVarF3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 127, "DraftSendValidator.kt")).q("Send anyways clicked for spatula speedbump");
                                                vwvVar4 = r1;
                                                fhazVar4 = (fhaz) objB;
                                                vvwVar2 = vvwVar4;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (this.j.a()) {
                    }
                    ekrw ekrwVarF4 = b.f();
                    ekrwVarF4.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarF4.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 141, "DraftSendValidator.kt")).q("Sending accepted");
                    return fhazVar4;
                }
                return obj2;
            case 1:
                fhaz fhazVar6 = xbgVar.f;
                ?? r5 = xbgVar.a;
                vvwVar2 = xbgVar.e;
                fctl.b(objB);
                fhazVar3 = fhazVar6;
                vwvVar2 = r5;
                if (((Boolean) objB).booleanValue()) {
                }
                break;
            case 2:
                ?? r12 = xbgVar.a;
                vvw vvwVar5 = xbgVar.e;
                fctl.b(objB);
                vwvVar2 = r12;
                vvwVar2 = vvwVar5;
                fhaz fhazVar7 = (fhaz) objB;
                ekrw ekrwVarF5 = b.f();
                ekrwVarF5.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF5.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 97, "DraftSendValidator.kt")).q("Send anyways clicked for attachments");
                fhazVar2 = fhazVar7;
                if (!vvwVar2.h) {
                    break;
                }
                fhazVar4 = fhazVar2;
                xbgVar.e = vvwVar2;
                xbgVar.a = vwvVar2;
                xbgVar.f = fhazVar4;
                xbgVar.d = 5;
                objB = a(xbgVar);
                if (objB != obj2) {
                }
                return obj2;
            case 3:
                fhaz fhazVar8 = xbgVar.f;
                ?? r52 = xbgVar.a;
                vvwVar2 = xbgVar.e;
                fctl.b(objB);
                fhazVar2 = fhazVar8;
                vwvVar3 = r52;
                vvwVar3 = vvwVar2;
                if (((Boolean) objB).booleanValue()) {
                }
                break;
            case 4:
                ?? r13 = xbgVar.a;
                vvwVar3 = xbgVar.e;
                fctl.b(objB);
                vwvVar5 = r13;
                ekrw ekrwVarF6 = b.f();
                ekrwVarF6.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF6.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 108, "DraftSendValidator.kt")).q("Send anyways clicked for lost encryption");
                vwvVar2 = vwvVar5;
                fhazVar4 = (fhaz) objB;
                vvwVar2 = vvwVar3;
                xbgVar.e = vvwVar2;
                xbgVar.a = vwvVar2;
                xbgVar.f = fhazVar4;
                xbgVar.d = 5;
                objB = a(xbgVar);
                if (objB != obj2) {
                }
                return obj2;
            case 5:
                fhazVar4 = xbgVar.f;
                ?? r53 = xbgVar.a;
                vvwVar2 = xbgVar.e;
                fctl.b(objB);
                vwvVar4 = r53;
                if (((Boolean) objB).booleanValue()) {
                    List<vvs> list22 = vvwVar2.b;
                    ArrayList arrayList2 = new ArrayList();
                    while (r2.hasNext()) {
                    }
                    xbgVar.e = vvwVar2;
                    xbgVar.a = vwvVar4;
                    xbgVar.f = fhazVar4;
                    xbgVar.d = 6;
                    objB = fdii.a(arrayList2, xbgVar);
                    vwvVar4 = vwvVar4;
                    if (objB != obj2) {
                    }
                    return obj2;
                }
                if (this.j.a()) {
                }
                ekrw ekrwVarF42 = b.f();
                ekrwVarF42.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF42.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 141, "DraftSendValidator.kt")).q("Sending accepted");
                return fhazVar4;
            case 6:
                fhazVar4 = xbgVar.f;
                ?? r54 = xbgVar.a;
                vvwVar2 = xbgVar.e;
                fctl.b(objB);
                vwvVar4 = r54;
                iterable = (Iterable) objB;
                if (iterable instanceof Collection) {
                    it = iterable.iterator();
                    while (it.hasNext()) {
                    }
                    break;
                }
                if (this.j.a()) {
                }
                ekrw ekrwVarF422 = b.f();
                ekrwVarF422.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF422.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 141, "DraftSendValidator.kt")).q("Sending accepted");
                return fhazVar4;
            case 7:
                fhazVar4 = xbgVar.f;
                ?? r55 = xbgVar.a;
                vvwVar2 = xbgVar.e;
                fctl.b(objB);
                vwvVar6 = r55;
                obj = objB;
                fhaz fhazVar52 = fhazVar4;
                r1 = vwvVar6;
                if (((Boolean) obj).booleanValue()) {
                }
                break;
            case 8:
                r1 = xbgVar.a;
                vvwVar4 = xbgVar.e;
                fctl.b(objB);
                ekrw ekrwVarF32 = b.f();
                ekrwVarF32.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF32.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 127, "DraftSendValidator.kt")).q("Send anyways clicked for spatula speedbump");
                vwvVar4 = r1;
                fhazVar4 = (fhaz) objB;
                vvwVar2 = vvwVar4;
                if (this.j.a()) {
                }
                ekrw ekrwVarF4222 = b.f();
                ekrwVarF4222.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF4222.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendValidator", "validateSendingDraft", 141, "DraftSendValidator.kt")).q("Sending accepted");
                return fhazVar4;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
